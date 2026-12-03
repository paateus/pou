package com.vungle.ads.fpd;

import com.unity3d.services.UnityAdsConstants;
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
public final class SessionContext {
    public static final Companion Companion = new Companion(null);
    public Float a;

    public /* synthetic */ SessionContext(int i, Float f, j92 j92Var) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = f;
        }
    }

    public static final void write$Self(SessionContext sessionContext, yx yxVar, y82 y82Var) {
        sessionContext.getClass();
        yxVar.getClass();
        y82Var.getClass();
        if (!yxVar.e(y82Var, 0) && sessionContext.a == null) {
            return;
        }
        yxVar.x(y82Var, 0, fh0.a, sessionContext.a);
    }

    public final SessionContext setLevelPercentile(float f) {
        if (UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT <= f && f <= 100.0f) {
            this.a = Float.valueOf(f);
        }
        return this;
    }

    public final SessionContext setPage(String str) {
        str.getClass();
        return this;
    }

    public final SessionContext setUserID(String str) {
        str.getClass();
        return this;
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class Companion {
        public /* synthetic */ Companion(d50 d50Var) {
            this();
        }

        public final y61 serializer() {
            return SessionContext$$serializer.INSTANCE;
        }

        public Companion() {
        }
    }

    public SessionContext() {
    }

    public final SessionContext setFriends(List<String> list) {
        return this;
    }

    public final SessionContext setHealthPercentile(float f) {
        return this;
    }

    public final SessionContext setInGamePurchasesUSD(float f) {
        return this;
    }

    public final SessionContext setSessionDuration(int i) {
        return this;
    }

    public final SessionContext setSessionStartTime(int i) {
        return this;
    }

    public final SessionContext setSignupDate(int i) {
        return this;
    }

    public final SessionContext setTimeSpent(int i) {
        return this;
    }

    public final SessionContext setUserLevelPercentile(float f) {
        return this;
    }

    public final SessionContext setUserScorePercentile(float f) {
        return this;
    }
}
