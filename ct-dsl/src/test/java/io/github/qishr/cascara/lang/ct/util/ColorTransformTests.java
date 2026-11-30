package io.github.qishr.cascara.lang.ct.util;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import io.github.qishr.cascara.common.color.Ansi256Color;
import io.github.qishr.cascara.common.color.ColorUtils;
import io.github.qishr.cascara.common.color.RgbaColor;

public class ColorTransformTests {
    @Test
    void test_brightness() {
        RgbaColor original = Ansi256Color.HONEYDEW_2.toRgbaColor();

        System.out.println("Darkening:");
        RgbaColor color = original;
        System.out.println("  Original: " + ColorUtils.toAnsiString(color));
        color = ColorTransform.brightness(color, NumericParameter.percent(-25));
        System.out.println("  Result  : " + ColorUtils.toAnsiString(color));

        System.out.println("Brightening:");
        System.out.println("  Original: " + ColorUtils.toAnsiString(color));
        color = ColorTransform.brightness(color, NumericParameter.percent(+25));
        System.out.println("  Result  : " + ColorUtils.toAnsiString(color));
    }

    @Test
    void test_translucent() {
        RgbaColor original = Ansi256Color.HONEYDEW_2.toRgbaColor();
        RgbaColor result = ColorTransform.translucent(original);
        assertEquals(0.65, result.getAlpha());
    }
}
