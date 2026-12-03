package com.unity3d.ads.core.domain.adload;

import com.google.protobuf.ByteString;
import com.unity3d.ads.adplayer.webviewpool.PoolEntry;
import com.unity3d.ads.adplayer.webviewpool.PooledWebViewContainerFactory;
import com.unity3d.ads.adplayer.webviewpool.WebViewPool;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.domain.adload.WebViewContainerResult;
import defpackage.bn0;
import defpackage.j03;
import defpackage.n32;
import defpackage.o20;
import defpackage.r10;
import defpackage.r40;
import defpackage.s10;
import defpackage.xz0;
import gatewayprotocol.v1.AdResponseOuterClass;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class PoolAcquireAtShowStrategy implements PreShowWebViewStrategy {
    private final ConcurrentHashMap<ByteString, PoolEntry> claimedEntries;
    private final PooledWebViewContainerFactory containerFactory;
    private final WebViewPool pool;
    private final int poolSize;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.core.domain.adload.PoolAcquireAtShowStrategy", f = "PoolAcquireAtShowStrategy.kt", l = {29}, m = "acquireForShow$suspendImpl")
    /* renamed from: com.unity3d.ads.core.domain.adload.PoolAcquireAtShowStrategy$acquireForShow$1, reason: invalid class name */
    public static final class AnonymousClass1 extends s10 {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(r10 r10Var) {
            super(r10Var);
        }

        @Override // defpackage.ok
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PoolAcquireAtShowStrategy.acquireForShow$suspendImpl(PoolAcquireAtShowStrategy.this, null, null, this);
        }
    }

    public PoolAcquireAtShowStrategy(WebViewPool webViewPool, int i, PooledWebViewContainerFactory pooledWebViewContainerFactory) {
        webViewPool.getClass();
        pooledWebViewContainerFactory.getClass();
        this.pool = webViewPool;
        this.poolSize = i;
        this.containerFactory = pooledWebViewContainerFactory;
        this.claimedEntries = new ConcurrentHashMap<>();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ Object acquireForShow$suspendImpl(PoolAcquireAtShowStrategy poolAcquireAtShowStrategy, o20 o20Var, AdObject adObject, r10 r10Var) throws Throwable {
        AnonymousClass1 anonymousClass1;
        if (r10Var instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) r10Var;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = poolAcquireAtShowStrategy.new AnonymousClass1(r10Var);
            }
        }
        Object objAcquireForShow = anonymousClass1.result;
        Object objF = xz0.f();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            n32.b(objAcquireForShow);
            WebViewPool webViewPool = poolAcquireAtShowStrategy.pool;
            anonymousClass1.L$0 = poolAcquireAtShowStrategy;
            anonymousClass1.L$1 = o20Var;
            anonymousClass1.L$2 = adObject;
            anonymousClass1.label = 1;
            objAcquireForShow = webViewPool.acquireForShow(anonymousClass1);
            if (objAcquireForShow == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            adObject = (AdObject) anonymousClass1.L$2;
            o20Var = (o20) anonymousClass1.L$1;
            poolAcquireAtShowStrategy = (PoolAcquireAtShowStrategy) anonymousClass1.L$0;
            n32.b(objAcquireForShow);
        }
        PoolEntry poolEntry = (PoolEntry) objAcquireForShow;
        poolAcquireAtShowStrategy.claimedEntries.put(adObject.getOpportunityId(), poolEntry);
        return new WebViewContainerResult.FromPool(poolAcquireAtShowStrategy.containerFactory.create(poolEntry, o20Var, adObject));
    }

    public static /* synthetic */ Object onAdExpired$suspendImpl(PoolAcquireAtShowStrategy poolAcquireAtShowStrategy, AdObject adObject, r10 r10Var) {
        Object objOnShowComplete = poolAcquireAtShowStrategy.onShowComplete(adObject, r10Var);
        return objOnShowComplete == xz0.f() ? objOnShowComplete : j03.a;
    }

    public static /* synthetic */ Object onLoadSuccess$suspendImpl(PoolAcquireAtShowStrategy poolAcquireAtShowStrategy, AdObject adObject, String str, AdResponseOuterClass.AdResponse adResponse, o20 o20Var, bn0 bn0Var, r10 r10Var) {
        Object objInitialize = poolAcquireAtShowStrategy.pool.initialize(poolAcquireAtShowStrategy.poolSize, r10Var);
        return objInitialize == xz0.f() ? objInitialize : j03.a;
    }

    public static /* synthetic */ Object onShowComplete$suspendImpl(PoolAcquireAtShowStrategy poolAcquireAtShowStrategy, AdObject adObject, r10 r10Var) {
        Object objRelease;
        PoolEntry poolEntryRemove = poolAcquireAtShowStrategy.claimedEntries.remove(adObject.getOpportunityId());
        return (poolEntryRemove == null || (objRelease = poolAcquireAtShowStrategy.pool.release(poolEntryRemove, r10Var)) != xz0.f()) ? j03.a : objRelease;
    }

    @Override // com.unity3d.ads.core.domain.adload.PreShowWebViewStrategy
    public Object acquireForShow(o20 o20Var, AdObject adObject, r10 r10Var) {
        return acquireForShow$suspendImpl(this, o20Var, adObject, r10Var);
    }

    public final ConcurrentHashMap<ByteString, PoolEntry> getClaimedEntries() {
        return this.claimedEntries;
    }

    public final PooledWebViewContainerFactory getContainerFactory() {
        return this.containerFactory;
    }

    public final WebViewPool getPool() {
        return this.pool;
    }

    public final int getPoolSize() {
        return this.poolSize;
    }

    @Override // com.unity3d.ads.core.domain.adload.PreShowWebViewStrategy
    public Object onAdExpired(AdObject adObject, r10 r10Var) {
        return onAdExpired$suspendImpl(this, adObject, r10Var);
    }

    @Override // com.unity3d.ads.core.domain.adload.PreShowWebViewStrategy
    public Object onLoadSuccess(AdObject adObject, String str, AdResponseOuterClass.AdResponse adResponse, o20 o20Var, bn0 bn0Var, r10 r10Var) {
        return onLoadSuccess$suspendImpl(this, adObject, str, adResponse, o20Var, bn0Var, r10Var);
    }

    @Override // com.unity3d.ads.core.domain.adload.PreShowWebViewStrategy
    public Object onShowComplete(AdObject adObject, r10 r10Var) {
        return onShowComplete$suspendImpl(this, adObject, r10Var);
    }
}
