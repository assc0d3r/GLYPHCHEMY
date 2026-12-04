package dev.jason.gboardpatches.extension.calculator;

import dev.jason.gboardpatches.extension.settings.GboardSettingsTextFiles;
import org.junit.Assert;
import org.junit.Test;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;

public final class GboardCalculatorSettingsContractTest {
    @Test
    public void keyboardToolsGroupEndsWithCalculator() throws Exception {
        String group = read("src/main/java/dev/jason/gboardpatches/extension/keyboard/"
                + "GboardKeyboardToolsSettingsGroupFeature.java");

        int webSearch = group.indexOf("new GboardFloatingWebSearchSettingsFeature(context)");
        int calculator = group.indexOf("new GboardCalculatorSettingsFeature(context)");
        Assert.assertTrue(webSearch >= 0);
        Assert.assertTrue(calculator > webSearch);
        Assert.assertEquals(calculator,
                group.lastIndexOf("new GboardCalculatorSettingsFeature(context)"));
    }

    @Test
    public void usageSectionContainsTheTwoRequestedRowsAndAllLimits() throws Exception {
        String feature = read("src/main/java/dev/jason/gboardpatches/extension/calculator/"
                + "GboardCalculatorSettingsFeature.java");
        String text = GboardSettingsTextFiles.englishAndTraditionalChinese();

        Assert.assertTrue(feature.indexOf("usageTitle,") < feature.indexOf("limitsTitle,"));
        Assert.assertTrue(text.contains("Inline result suggestion"));
        Assert.assertTrue(text.contains("Supported range and limits"));
        Assert.assertTrue(text.contains("Expression length: Up to 128 characters"));
        Assert.assertTrue(text.contains("Binary operations: Up to 63"));
        Assert.assertTrue(text.contains("Parentheses depth: Up to 16 levels"));
        Assert.assertTrue(text.contains("16 significant digits, HALF_EVEN"));
        Assert.assertTrue(text.contains("Up to 3 decimal places, HALF_UP"));
        Assert.assertTrue(text.contains("Scientific notation from 10¹²"));
        Assert.assertTrue(text.contains("Operators: + - * / − × ÷"));
        Assert.assertTrue(text.contains("full-width （）"));
    }

    @Test
    public void calculatorToggleDefaultsToDisabledInSettingsAndLifecycle() {
        Assert.assertFalse(GboardCalculatorSettings.DEFAULT_ENABLED);
    }

    private static String read(String path) throws Exception {
        return new String(Files.readAllBytes(Paths.get(path)), StandardCharsets.UTF_8);
    }
}
