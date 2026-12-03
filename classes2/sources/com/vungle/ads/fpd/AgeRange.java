package com.vungle.ads.fpd;

import defpackage.d50;
import defpackage.qz0;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public enum AgeRange {
    AGE_18_20(1, new qz0(18, 20)),
    AGE_21_30(2, new qz0(21, 30)),
    AGE_31_40(3, new qz0(31, 40)),
    AGE_41_50(4, new qz0(41, 50)),
    AGE_51_60(5, new qz0(51, 60)),
    AGE_61_70(6, new qz0(61, 70)),
    AGE_71_75(7, new qz0(71, 75)),
    OTHERS(0, new qz0(Integer.MIN_VALUE, Integer.MAX_VALUE));

    public static final Companion Companion = new Companion(null);
    public final int a;
    public final qz0 b;

    AgeRange(int i, qz0 qz0Var) {
        this.a = i;
        this.b = qz0Var;
    }

    public final int getId() {
        return this.a;
    }

    public final qz0 getRange() {
        return this.b;
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class Companion {
        public /* synthetic */ Companion(d50 d50Var) {
            this();
        }

        public final AgeRange fromAge$vungle_ads_release(int i) {
            AgeRange ageRange;
            AgeRange[] ageRangeArrValues = AgeRange.values();
            int length = ageRangeArrValues.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    ageRange = null;
                    break;
                }
                ageRange = ageRangeArrValues[i2];
                qz0 range = ageRange.getRange();
                int iF = range.f();
                if (i <= range.g() && iF <= i) {
                    break;
                }
                i2++;
            }
            return ageRange == null ? AgeRange.OTHERS : ageRange;
        }

        public Companion() {
        }
    }
}
