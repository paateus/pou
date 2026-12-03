package com.vungle.ads.fpd;

import defpackage.d50;
import defpackage.i92;
import defpackage.j92;
import defpackage.rz0;
import defpackage.y61;
import defpackage.y82;
import defpackage.yx;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@i92
/* loaded from: /content/classes2.dex */
public final class Demographic {
    public static final Companion Companion = new Companion(null);
    public Integer a;
    public Integer b;

    public /* synthetic */ Demographic(int i, Integer num, Integer num2, j92 j92Var) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = num;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = num2;
        }
    }

    public static final void write$Self(Demographic demographic, yx yxVar, y82 y82Var) {
        demographic.getClass();
        yxVar.getClass();
        y82Var.getClass();
        if (yxVar.e(y82Var, 0) || demographic.a != null) {
            yxVar.x(y82Var, 0, rz0.a, demographic.a);
        }
        if (!yxVar.e(y82Var, 1) && demographic.b == null) {
            return;
        }
        yxVar.x(y82Var, 1, rz0.a, demographic.b);
    }

    public final Demographic setAgeRange(int i) {
        this.a = Integer.valueOf(AgeRange.Companion.fromAge$vungle_ads_release(i).getId());
        return this;
    }

    public final Demographic setGender(LiftoffGender liftoffGender) {
        liftoffGender.getClass();
        this.b = Integer.valueOf(liftoffGender.getValue());
        return this;
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class Companion {
        public /* synthetic */ Companion(d50 d50Var) {
            this();
        }

        public final y61 serializer() {
            return Demographic$$serializer.INSTANCE;
        }

        public Companion() {
        }
    }

    public final Demographic setLengthOfResidence(int i) {
        return this;
    }

    public final Demographic setMedianHomeValueUSD(int i) {
        return this;
    }

    public final Demographic setMonthlyHousingCosts(int i) {
        return this;
    }

    public Demographic() {
    }
}
