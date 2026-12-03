package com.unity3d.ads.core.domain;

import com.unity3d.ads.adplayer.AdPlayer;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.domain.CleanUpWhenOpportunityExpires;
import com.unity3d.ads.core.domain.adload.PreShowWebViewStrategy;
import com.unity3d.ads.core.log.Logger;
import defpackage.at2;
import defpackage.b21;
import defpackage.bo;
import defpackage.h20;
import defpackage.i20;
import defpackage.j03;
import defpackage.j21;
import defpackage.nm0;
import defpackage.o20;
import defpackage.p20;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class CleanUpWhenOpportunityExpires {
    private final i20 coroutineExceptionHandler;
    private final o20 coroutineScope;
    private final Logger logger;
    private final PreShowWebViewStrategy preShowStrategy;

    public CleanUpWhenOpportunityExpires(h20 h20Var, Logger logger, PreShowWebViewStrategy preShowWebViewStrategy) {
        h20Var.getClass();
        logger.getClass();
        preShowWebViewStrategy.getClass();
        this.logger = logger;
        this.preShowStrategy = preShowWebViewStrategy;
        CleanUpWhenOpportunityExpires$special$$inlined$CoroutineExceptionHandler$1 cleanUpWhenOpportunityExpires$special$$inlined$CoroutineExceptionHandler$1 = new CleanUpWhenOpportunityExpires$special$$inlined$CoroutineExceptionHandler$1(i20.Ro, this);
        this.coroutineExceptionHandler = cleanUpWhenOpportunityExpires$special$$inlined$CoroutineExceptionHandler$1;
        this.coroutineScope = p20.a(at2.b(null, 1, null).plus(h20Var).plus(cleanUpWhenOpportunityExpires$special$$inlined$CoroutineExceptionHandler$1));
    }

    public static j03 a(b21 b21Var, Throwable th) {
        b21.a.a(b21Var, null, 1, null);
        return j03.a;
    }

    public final void invoke(AdObject adObject) {
        o20 adScope;
        adObject.getClass();
        if (adObject.getAdScope() == null) {
            kn.a("AdObject does not have an adScope.");
            return;
        }
        final b21 b21VarD = bo.d(this.coroutineScope, null, null, new CleanUpWhenOpportunityExpires$invoke$job$1(adObject, this, null), 3, null);
        AdPlayer adPlayer = adObject.getAdPlayer();
        if (adPlayer == null || (adScope = adPlayer.getScope()) == null) {
            adScope = adObject.getAdScope();
        }
        j21.h(adScope.getCoroutineContext()).a0(new nm0() { // from class: ut
            @Override // defpackage.nm0
            public final Object invoke(Object obj) {
                return CleanUpWhenOpportunityExpires.a(b21VarD, (Throwable) obj);
            }
        });
    }
}
