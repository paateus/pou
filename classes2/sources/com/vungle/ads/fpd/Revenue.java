package com.vungle.ads.fpd;

import com.unity3d.services.UnityAdsConstants;
import defpackage.an;
import defpackage.d50;
import defpackage.fh0;
import defpackage.i92;
import defpackage.j92;
import defpackage.y61;
import defpackage.y82;
import defpackage.yx;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@i92
/* loaded from: /content/classes2.dex */
public final class Revenue {
    public static final Companion Companion = new Companion(null);
    public Float a;
    public Float b;
    public Float c;
    public Boolean d;

    public /* synthetic */ Revenue(int i, Float f, Float f2, Float f3, Boolean bool, j92 j92Var) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = f;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = f2;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = f3;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = bool;
        }
    }

    public static final void write$Self(Revenue revenue, yx yxVar, y82 y82Var) {
        revenue.getClass();
        yxVar.getClass();
        y82Var.getClass();
        if (yxVar.e(y82Var, 0) || revenue.a != null) {
            yxVar.x(y82Var, 0, fh0.a, revenue.a);
        }
        if (yxVar.e(y82Var, 1) || revenue.b != null) {
            yxVar.x(y82Var, 1, fh0.a, revenue.b);
        }
        if (yxVar.e(y82Var, 2) || revenue.c != null) {
            yxVar.x(y82Var, 2, fh0.a, revenue.c);
        }
        if (!yxVar.e(y82Var, 3) && revenue.d == null) {
            return;
        }
        yxVar.x(y82Var, 3, an.a, revenue.d);
    }

    public final Revenue setIAARevenueUSD(float f) {
        if (UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT <= f && f <= Float.MAX_VALUE) {
            this.a = Float.valueOf(f);
        }
        return this;
    }

    public final Revenue setIAPRevenueUSD(float f) {
        if (UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT <= f && f <= Float.MAX_VALUE) {
            this.b = Float.valueOf(f);
        }
        return this;
    }

    public final Revenue setIsUserAPurchaser(boolean z) {
        this.d = Boolean.valueOf(z);
        return this;
    }

    public final Revenue setTotalRevenueUSD(float f) {
        if (UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT <= f && f <= Float.MAX_VALUE) {
            this.c = Float.valueOf(f);
        }
        return this;
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class Companion {
        public /* synthetic */ Companion(d50 d50Var) {
            this();
        }

        public final y61 serializer() {
            return Revenue$$serializer.INSTANCE;
        }

        public Companion() {
        }
    }

    public final Revenue setEarningsByPlacement(float f) {
        return this;
    }

    public final Revenue setIsUserASubscriber(boolean z) {
        return this;
    }

    public final Revenue setLast30DaysMeanSpendUsd(float f) {
        return this;
    }

    public final Revenue setLast30DaysMedianSpendUsd(float f) {
        return this;
    }

    public final Revenue setLast30DaysPlacementFillRate(float f) {
        return this;
    }

    public final Revenue setLast30DaysTotalSpendUsd(float f) {
        return this;
    }

    public final Revenue setLast30DaysUserLtvUsd(float f) {
        return this;
    }

    public final Revenue setLast30DaysUserPltvUsd(float f) {
        return this;
    }

    public final Revenue setLast7DaysMeanSpendUsd(float f) {
        return this;
    }

    public final Revenue setLast7DaysMedianSpendUsd(float f) {
        return this;
    }

    public final Revenue setLast7DaysPlacementFillRate(float f) {
        return this;
    }

    public final Revenue setLast7DaysTotalSpendUsd(float f) {
        return this;
    }

    public final Revenue setLast7DaysUserLtvUsd(float f) {
        return this;
    }

    public final Revenue setLast7DaysUserPltvUsd(float f) {
        return this;
    }

    public final Revenue setTopNAdomain(List<String> list) {
        return this;
    }

    public final Revenue setTotalEarningsUsd(float f) {
        return this;
    }

    public Revenue() {
    }
}
