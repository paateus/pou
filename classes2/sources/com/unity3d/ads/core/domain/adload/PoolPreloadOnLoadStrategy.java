package com.unity3d.ads.core.domain.adload;

import com.unity3d.ads.adplayer.AdPlayer;
import com.unity3d.ads.adplayer.AndroidWebViewContainer;
import com.unity3d.ads.adplayer.webviewpool.PoolEntry;
import com.unity3d.ads.adplayer.webviewpool.PooledWebViewContainerFactory;
import com.unity3d.ads.adplayer.webviewpool.WebViewPool;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.domain.adload.WebViewContainerResult;
import defpackage.bn0;
import defpackage.bo;
import defpackage.j03;
import defpackage.l32;
import defpackage.lt2;
import defpackage.n32;
import defpackage.o20;
import defpackage.r10;
import defpackage.r40;
import defpackage.s10;
import defpackage.xz0;
import gatewayprotocol.v1.AdResponseOuterClass;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class PoolPreloadOnLoadStrategy extends PoolAcquireAtShowStrategy {

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.core.domain.adload.PoolPreloadOnLoadStrategy", f = "PoolPreloadOnLoadStrategy.kt", l = {45, 46}, m = "acquireForShow")
    /* renamed from: com.unity3d.ads.core.domain.adload.PoolPreloadOnLoadStrategy$acquireForShow$1, reason: invalid class name */
    public static final class AnonymousClass1 extends s10 {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(r10 r10Var) {
            super(r10Var);
        }

        @Override // defpackage.ok
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PoolPreloadOnLoadStrategy.this.acquireForShow(null, null, this);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.core.domain.adload.PoolPreloadOnLoadStrategy", f = "PoolPreloadOnLoadStrategy.kt", l = {29, 31}, m = "onLoadSuccess")
    /* renamed from: com.unity3d.ads.core.domain.adload.PoolPreloadOnLoadStrategy$onLoadSuccess$1, reason: invalid class name and case insensitive filesystem */
    public static final class C01141 extends s10 {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C01141(r10 r10Var) {
            super(r10Var);
        }

        @Override // defpackage.ok
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PoolPreloadOnLoadStrategy.this.onLoadSuccess(null, null, null, null, null, this);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.core.domain.adload.PoolPreloadOnLoadStrategy$onLoadSuccess$2", f = "PoolPreloadOnLoadStrategy.kt", l = {35, 39, 40}, m = "invokeSuspend")
    /* renamed from: com.unity3d.ads.core.domain.adload.PoolPreloadOnLoadStrategy$onLoadSuccess$2, reason: invalid class name */
    public static final class AnonymousClass2 extends lt2 implements bn0 {
        final /* synthetic */ AndroidWebViewContainer $container;
        final /* synthetic */ PoolEntry $freshEntry;
        final /* synthetic */ bn0 $loadWebView;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(PoolEntry poolEntry, bn0 bn0Var, AndroidWebViewContainer androidWebViewContainer, r10 r10Var) {
            super(2, r10Var);
            this.$freshEntry = poolEntry;
            this.$loadWebView = bn0Var;
            this.$container = androidWebViewContainer;
        }

        @Override // defpackage.ok
        public final r10 create(Object obj, r10 r10Var) {
            AnonymousClass2 anonymousClass2 = PoolPreloadOnLoadStrategy.this.new AnonymousClass2(this.$freshEntry, this.$loadWebView, this.$container, r10Var);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // defpackage.bn0
        public final Object invoke(o20 o20Var, r10 r10Var) {
            return ((AnonymousClass2) create(o20Var, r10Var)).invokeSuspend(j03.a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:34:0x0076, code lost:
        
            if (r8.enqueueRecycled(r1, r7) != r0) goto L36;
         */
        @Override // defpackage.ok
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objB;
            AdPlayer adPlayer;
            Object objF = xz0.f();
            int i = this.label;
            try {
            } catch (Throwable th) {
                l32.a aVar = l32.b;
                objB = l32.b(n32.a(th));
            }
            if (i == 0) {
                n32.b(obj);
                bn0 bn0Var = this.$loadWebView;
                AndroidWebViewContainer androidWebViewContainer = this.$container;
                l32.a aVar2 = l32.b;
                this.label = 1;
                obj = bn0Var.invoke(androidWebViewContainer, this);
                if (obj == objF) {
                    return objF;
                }
            } else if (i == 1) {
                n32.b(obj);
            } else {
                if (i != 2) {
                    if (i == 3) {
                        n32.b(obj);
                        return j03.a;
                    }
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                n32.b(obj);
                WebViewPool pool = PoolPreloadOnLoadStrategy.this.getPool();
                PoolEntry poolEntry = this.$freshEntry;
                this.label = 3;
            }
            objB = l32.b((PreloadedWebView) obj);
            PreloadedWebView preloadedWebView = (PreloadedWebView) (l32.g(objB) ? null : objB);
            if (preloadedWebView != null && (adPlayer = preloadedWebView.getAdPlayer()) != null) {
                this.label = 2;
                if (adPlayer.destroy(this) != objF) {
                }
                return objF;
            }
            WebViewPool pool2 = PoolPreloadOnLoadStrategy.this.getPool();
            PoolEntry poolEntry2 = this.$freshEntry;
            this.label = 3;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoolPreloadOnLoadStrategy(WebViewPool webViewPool, int i, PooledWebViewContainerFactory pooledWebViewContainerFactory) {
        super(webViewPool, i, pooledWebViewContainerFactory);
        webViewPool.getClass();
        pooledWebViewContainerFactory.getClass();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.unity3d.ads.core.domain.adload.PoolAcquireAtShowStrategy, com.unity3d.ads.core.domain.adload.PreShowWebViewStrategy
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object acquireForShow(o20 o20Var, AdObject adObject, r10 r10Var) throws Throwable {
        AnonymousClass1 anonymousClass1;
        o20 o20Var2;
        AdObject adObject2;
        if (r10Var instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) r10Var;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(r10Var);
            }
        }
        Object objAcquireForShow = anonymousClass1.result;
        Object objF = xz0.f();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            n32.b(objAcquireForShow);
            WebViewPool pool = getPool();
            anonymousClass1.L$0 = o20Var;
            anonymousClass1.L$1 = adObject;
            anonymousClass1.label = 1;
            objAcquireForShow = pool.acquireForShow(anonymousClass1);
            if (objAcquireForShow != objF) {
            }
            return objF;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            adObject2 = (AdObject) anonymousClass1.L$1;
            o20Var2 = (o20) anonymousClass1.L$0;
            n32.b(objAcquireForShow);
            PoolEntry poolEntry = (PoolEntry) objAcquireForShow;
            getClaimedEntries().put(adObject2.getOpportunityId(), poolEntry);
            return new WebViewContainerResult.FromPool(getContainerFactory().create(poolEntry, o20Var2, adObject2));
        }
        adObject = (AdObject) anonymousClass1.L$1;
        o20Var = (o20) anonymousClass1.L$0;
        n32.b(objAcquireForShow);
        WebViewPool pool2 = getPool();
        anonymousClass1.L$0 = o20Var;
        anonymousClass1.L$1 = adObject;
        anonymousClass1.label = 2;
        objAcquireForShow = pool2.resetEntry((PoolEntry) objAcquireForShow, anonymousClass1);
        if (objAcquireForShow != objF) {
            AdObject adObject3 = adObject;
            o20Var2 = o20Var;
            adObject2 = adObject3;
            PoolEntry poolEntry2 = (PoolEntry) objAcquireForShow;
            getClaimedEntries().put(adObject2.getOpportunityId(), poolEntry2);
            return new WebViewContainerResult.FromPool(getContainerFactory().create(poolEntry2, o20Var2, adObject2));
        }
        return objF;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    @Override // com.unity3d.ads.core.domain.adload.PoolAcquireAtShowStrategy, com.unity3d.ads.core.domain.adload.PreShowWebViewStrategy
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object onLoadSuccess(AdObject adObject, String str, AdResponseOuterClass.AdResponse adResponse, o20 o20Var, bn0 bn0Var, r10 r10Var) throws Throwable {
        C01141 c01141;
        AdObject adObject2;
        o20 o20Var2;
        bn0 bn0Var2;
        o20 o20Var3;
        AdObject adObject3;
        bn0 bn0Var3;
        PoolEntry poolEntry;
        if (r10Var instanceof C01141) {
            c01141 = (C01141) r10Var;
            int i = c01141.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01141.label = i - Integer.MIN_VALUE;
            } else {
                c01141 = new C01141(r10Var);
            }
        }
        Object objAcquireFreshEntry = c01141.result;
        Object objF = xz0.f();
        int i2 = c01141.label;
        if (i2 == 0) {
            n32.b(objAcquireFreshEntry);
            WebViewPool pool = getPool();
            int poolSize = getPoolSize();
            c01141.L$0 = adObject;
            c01141.L$1 = o20Var;
            c01141.L$2 = bn0Var;
            c01141.label = 1;
            if (pool.initialize(poolSize, c01141) != objF) {
                adObject2 = adObject;
                o20Var2 = o20Var;
                bn0Var2 = bn0Var;
            }
            return objF;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            bn0Var3 = (bn0) c01141.L$2;
            o20Var3 = (o20) c01141.L$1;
            adObject3 = (AdObject) c01141.L$0;
            n32.b(objAcquireFreshEntry);
            poolEntry = (PoolEntry) objAcquireFreshEntry;
            if (poolEntry != null) {
                return j03.a;
            }
            bo.d(o20Var3, null, null, new AnonymousClass2(poolEntry, bn0Var3, getContainerFactory().create(poolEntry, o20Var3, adObject3), null), 3, null);
            return j03.a;
        }
        bn0 bn0Var4 = (bn0) c01141.L$2;
        o20Var2 = (o20) c01141.L$1;
        adObject2 = (AdObject) c01141.L$0;
        n32.b(objAcquireFreshEntry);
        bn0Var2 = bn0Var4;
        WebViewPool pool2 = getPool();
        c01141.L$0 = adObject2;
        c01141.L$1 = o20Var2;
        c01141.L$2 = bn0Var2;
        c01141.label = 2;
        objAcquireFreshEntry = pool2.acquireFreshEntry(c01141);
        if (objAcquireFreshEntry != objF) {
            o20Var3 = o20Var2;
            adObject3 = adObject2;
            bn0Var3 = bn0Var2;
            poolEntry = (PoolEntry) objAcquireFreshEntry;
            if (poolEntry != null) {
            }
        }
        return objF;
    }
}
