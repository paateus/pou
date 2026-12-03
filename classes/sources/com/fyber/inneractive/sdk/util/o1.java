package com.fyber.inneractive.sdk.util;

import com.fyber.inneractive.sdk.config.enums.UnitDisplayType;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class o1 {
    public static void a(UnitDisplayType unitDisplayType, i1 i1Var, int i, int i2, int i3, int i4) {
        if (i > 0 && i2 > 0) {
            float f = i;
            float f2 = i2;
            float f3 = f / f2;
            if (unitDisplayType == UnitDisplayType.SQUARE) {
                i3 = (int) (i4 * f3);
            } else {
                if (Math.abs(f3 - 1.7777778f) >= 0.1f) {
                    Math.abs(f3 - 1.3333334f);
                }
                float fMin = Math.min(i3 / f, 10.0f);
                float f4 = i4;
                float f5 = fMin * f2;
                if (f4 > f5) {
                    i3 = (int) (fMin * f);
                    i4 = (int) f5;
                } else {
                    float fMin2 = Math.min(f4 / f2, 10.0f);
                    i3 = (int) (f * fMin2);
                    i4 = (int) (fMin2 * f2);
                }
            }
        }
        i1Var.a = i3;
        i1Var.b = i4;
    }
}
