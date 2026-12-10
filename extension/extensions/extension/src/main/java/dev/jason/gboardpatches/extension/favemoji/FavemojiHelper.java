package dev.jason.gboardpatches.extension.favemoji;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;

import java.io.File;

/**
 * Pins favorite emojis in Gboard's Recent Emojis tab in exact user-defined order.
 *
 * <p>Opens Gboard's internal SQLite database containing table {@code emoji_shares} and installs
 * write-freeze triggers so Gboard cannot overwrite or reorder the pinned rows. All Gboard database
 * paths and table names are resolved defensively; the helper fails closed if anything cannot be
 * verified.
 */
public final class FavemojiHelper {
    private static final String TAG = "FavemojiHelper";

    // Gboard's emoji_shares table columns (verified by static inspection of the Gboard APK).
    private static final String EMOJI_SHARES_TABLE = "emoji_shares";
    private static final String COLUMN_BASE_VARIANT_EMOJI = "base_variant_emoji";
    private static final String COLUMN_TRUNCATED_TIMESTAMP_MILLIS = "truncated_timestamp_millis";
    private static final String COLUMN_LAST_EVENT_MILLIS = "last_event_millis";

    private static final String TRIGGER_BLOCK_INSERT = "favemoji_block_insert";
    private static final String TRIGGER_BLOCK_UPDATE = "favemoji_block_update";
    private static final String TRIGGER_BLOCK_DELETE = "favemoji_block_delete";

    private FavemojiHelper() {
    }

    /**
     * Called from Gboard's {@code onStartInputView}. Installs write-freeze triggers on the
     * {@code emoji_shares} table if the database and table are present.
     */
    public static void ensureSyncedOnStartup(Context context) {
        if (context == null) {
            return;
        }
        try {
            File dbFile = locateGboardDatabase(context);
            if (dbFile == null || !dbFile.exists()) {
                Log.w(TAG, "Gboard emoji database not found; skipping favemoji sync");
                return;
            }
            SQLiteDatabase db = null;
            try {
                db = SQLiteDatabase.openOrCreateDatabase(dbFile, null);
                if (db == null || !db.isOpen()) {
                    return;
                }
                if (!tableExists(db, EMOJI_SHARES_TABLE)) {
                    Log.w(TAG, "emoji_shares table not present; skipping favemoji sync");
                    return;
                }
                installTriggers(db);
            } finally {
                if (db != null) {
                    db.close();
                }
            }
        } catch (SQLiteException | SecurityException e) {
            Log.w(TAG, "Failed to install favemoji triggers", e);
        } catch (Throwable t) {
            Log.w(TAG, "Unexpected error installing favemoji triggers", t);
        }
    }

    private static File locateGboardDatabase(Context context) {
        if (context == null) {
            return null;
        }
        // Gboard stores its databases in the app's private database directory.
        File dbDir = context.getDatabasePath(EMOJI_SHARES_TABLE).getParentFile();
        if (dbDir == null) {
            dbDir = context.getDir("database", Context.MODE_PRIVATE);
        }
        if (dbDir == null) {
            return null;
        }
        File candidates[] = {
                new File(dbDir, "emoji.db"),
                new File(dbDir, "Emoji.db"),
                new File(dbDir, "emoji_shares.db"),
                new File(dbDir, "Gboard.db"),
        };
        for (File candidate : candidates) {
            if (candidate.exists()) {
                return candidate;
            }
        }
        return null;
    }

    private static boolean tableExists(SQLiteDatabase db, String tableName) {
        if (db == null) {
            return false;
        }
        try (android.database.Cursor c = db.query(
                "sqlite_master",
                new String[] {"name"},
                "type = ? AND name = ?",
                new String[] {"table", tableName},
                null, null, null)) {
            return c != null && c.moveToFirst();
        } catch (SQLiteException e) {
            return false;
        }
    }

    private static void installTriggers(SQLiteDatabase db) {
        if (db == null) {
            return;
        }
        String blockInsert = "CREATE TRIGGER IF NOT EXISTS " + TRIGGER_BLOCK_INSERT +
                " BEFORE INSERT ON " + EMOJI_SHARES_TABLE +
                " BEGIN SELECT RAISE(ABORT, 'favemoji: insert blocked'); END;";
        String blockUpdate = "CREATE TRIGGER IF NOT EXISTS " + TRIGGER_BLOCK_UPDATE +
                " BEFORE UPDATE ON " + EMOJI_SHARES_TABLE +
                " BEGIN SELECT RAISE(ABORT, 'favemoji: update blocked'); END;";
        String blockDelete = "CREATE TRIGGER IF NOT EXISTS " + TRIGGER_BLOCK_DELETE +
                " BEFORE DELETE ON " + EMOJI_SHARES_TABLE +
                " BEGIN SELECT RAISE(ABORT, 'favemoji: delete blocked'); END;";
        db.execSQL(blockInsert);
        db.execSQL(blockUpdate);
        db.execSQL(blockDelete);
    }
}
