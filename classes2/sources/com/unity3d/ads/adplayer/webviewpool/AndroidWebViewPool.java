package com.unity3d.ads.adplayer.webviewpool;

import android.content.Context;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.ValueCallback;
import android.webkit.WebSettings;
import android.webkit.WebView;
import androidx.webkit.WebViewClientCompat;
import com.unity3d.ads.adplayer.AndroidWebViewClient;
import com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool;
import com.unity3d.ads.core.domain.GetCachedAsset;
import com.unity3d.ads.core.domain.SendDiagnosticEvent;
import com.unity3d.services.UnityAdsConstants;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.ax;
import defpackage.bn0;
import defpackage.cx;
import defpackage.d50;
import defpackage.fn;
import defpackage.fw2;
import defpackage.h20;
import defpackage.j03;
import defpackage.lt2;
import defpackage.n32;
import defpackage.o20;
import defpackage.r10;
import defpackage.r40;
import defpackage.s10;
import defpackage.tv;
import defpackage.vz0;
import defpackage.xz0;
import defpackage.zn;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class AndroidWebViewPool implements WebViewPool {
    private static final long ACQUIRE_TIMEOUT_MS = 2000;
    public static final Companion Companion = new Companion(null);
    private static final long HEALTH_CHECK_TIMEOUT_MS = 500;
    private final Context context;
    private final ConcurrentLinkedQueue<PoolEntry> freshViews;
    private final GetCachedAsset getCachedAsset;
    private final AtomicBoolean isInitialized;
    private final h20 mainDispatcher;
    private volatile int poolSize;
    private final ConcurrentLinkedQueue<PoolEntry> recycledViews;
    private final SendDiagnosticEvent sendDiagnosticEvent;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool", f = "AndroidWebViewPool.kt", l = {58, 69}, m = "acquireForShow$suspendImpl")
    /* renamed from: com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool$acquireForShow$1, reason: invalid class name */
    public static final class AnonymousClass1 extends s10 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(r10 r10Var) {
            super(r10Var);
        }

        @Override // defpackage.ok
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidWebViewPool.acquireForShow$suspendImpl(AndroidWebViewPool.this, this);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool$acquireForShow$2", f = "AndroidWebViewPool.kt", l = {62, 63}, m = "invokeSuspend")
    /* renamed from: com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool$acquireForShow$2, reason: invalid class name */
    public static final class AnonymousClass2 extends lt2 implements bn0 {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;

        public AnonymousClass2(r10 r10Var) {
            super(2, r10Var);
        }

        @Override // defpackage.ok
        public final r10 create(Object obj, r10 r10Var) {
            return AndroidWebViewPool.this.new AnonymousClass2(r10Var);
        }

        @Override // defpackage.bn0
        public final Object invoke(o20 o20Var, r10 r10Var) {
            return ((AnonymousClass2) create(o20Var, r10Var)).invokeSuspend(j03.a);
        }

        /* JADX WARN: Removed duplicated region for block: B:13:0x0053  */
        /* JADX WARN: Removed duplicated region for block: B:17:0x0062  */
        /* JADX WARN: Removed duplicated region for block: B:23:0x0081 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:24:0x0082  */
        /* JADX WARN: Removed duplicated region for block: B:28:0x0096 A[RETURN] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x0053 -> B:14:0x0059). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x0093 -> B:14:0x0059). Please report as a decompilation issue!!! */
        @Override // defpackage.ok
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            Iterator it;
            Iterator it2;
            ConcurrentLinkedQueue concurrentLinkedQueue;
            PoolEntry poolEntry;
            Object objF = xz0.f();
            int i = this.label;
            if (i == 0) {
                n32.b(obj);
                it = tv.o(AndroidWebViewPool.this.freshViews, AndroidWebViewPool.this.recycledViews).iterator();
                if (it.hasNext()) {
                }
            } else if (i == 1) {
                poolEntry = (PoolEntry) this.L$2;
                concurrentLinkedQueue = (ConcurrentLinkedQueue) this.L$1;
                it2 = (Iterator) this.L$0;
                n32.b(obj);
                if (!((Boolean) obj).booleanValue()) {
                }
            } else {
                if (i != 2) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ConcurrentLinkedQueue concurrentLinkedQueue2 = (ConcurrentLinkedQueue) this.L$1;
                Iterator it3 = (Iterator) this.L$0;
                n32.b(obj);
                it = it3;
                PoolEntry poolEntry2 = (PoolEntry) concurrentLinkedQueue2.poll();
                if (poolEntry2 != null) {
                    AndroidWebViewPool androidWebViewPool = AndroidWebViewPool.this;
                    this.L$0 = it;
                    this.L$1 = concurrentLinkedQueue2;
                    this.L$2 = poolEntry2;
                    this.label = 1;
                    Object objIsHealthy = androidWebViewPool.isHealthy(poolEntry2, this);
                    if (objIsHealthy != objF) {
                        it2 = it;
                        obj = objIsHealthy;
                        concurrentLinkedQueue = concurrentLinkedQueue2;
                        poolEntry = poolEntry2;
                        if (!((Boolean) obj).booleanValue()) {
                            return poolEntry;
                        }
                        AndroidWebViewPool androidWebViewPool2 = AndroidWebViewPool.this;
                        this.L$0 = it2;
                        this.L$1 = concurrentLinkedQueue;
                        this.L$2 = null;
                        this.label = 2;
                        if (androidWebViewPool2.destroyEntry(poolEntry, this) != objF) {
                            concurrentLinkedQueue2 = concurrentLinkedQueue;
                            it = it2;
                            PoolEntry poolEntry22 = (PoolEntry) concurrentLinkedQueue2.poll();
                            if (poolEntry22 != null) {
                            }
                        }
                    }
                    return objF;
                }
                if (it.hasNext()) {
                    concurrentLinkedQueue2 = (ConcurrentLinkedQueue) it.next();
                    PoolEntry poolEntry222 = (PoolEntry) concurrentLinkedQueue2.poll();
                    if (poolEntry222 != null) {
                    }
                    if (it.hasNext()) {
                        return null;
                    }
                }
            }
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool$acquireFreshEntry$2", f = "AndroidWebViewPool.kt", l = {49, 50}, m = "invokeSuspend")
    /* renamed from: com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool$acquireFreshEntry$2, reason: invalid class name and case insensitive filesystem */
    public static final class C00662 extends lt2 implements bn0 {
        Object L$0;
        int label;

        public C00662(r10 r10Var) {
            super(2, r10Var);
        }

        @Override // defpackage.ok
        public final r10 create(Object obj, r10 r10Var) {
            return AndroidWebViewPool.this.new C00662(r10Var);
        }

        @Override // defpackage.bn0
        public final Object invoke(o20 o20Var, r10 r10Var) {
            return ((C00662) create(o20Var, r10Var)).invokeSuspend(j03.a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x0053, code lost:
        
            if (r6.destroyEntry(r1, r5) == r0) goto L20;
         */
        /* JADX WARN: Removed duplicated region for block: B:12:0x0033  */
        /* JADX WARN: Removed duplicated region for block: B:17:0x0048 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:18:0x0049  */
        /* JADX WARN: Removed duplicated region for block: B:22:0x0064 A[RETURN] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0053 -> B:21:0x0056). Please report as a decompilation issue!!! */
        @Override // defpackage.ok
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            PoolEntry poolEntry;
            Object objF = xz0.f();
            int i = this.label;
            if (i == 0) {
                n32.b(obj);
                poolEntry = (PoolEntry) AndroidWebViewPool.this.freshViews.poll();
                if (poolEntry != null) {
                }
            } else {
                if (i != 1) {
                    if (i != 2) {
                        t72.a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    n32.b(obj);
                    poolEntry = (PoolEntry) AndroidWebViewPool.this.freshViews.poll();
                    if (poolEntry != null) {
                        return null;
                    }
                    AndroidWebViewPool androidWebViewPool = AndroidWebViewPool.this;
                    this.L$0 = poolEntry;
                    this.label = 1;
                    obj = androidWebViewPool.isHealthy(poolEntry, this);
                    if (obj != objF) {
                        if (!((Boolean) obj).booleanValue()) {
                            return poolEntry;
                        }
                        AndroidWebViewPool androidWebViewPool2 = AndroidWebViewPool.this;
                        this.L$0 = null;
                        this.label = 2;
                    }
                    return objF;
                }
                poolEntry = (PoolEntry) this.L$0;
                n32.b(obj);
                if (!((Boolean) obj).booleanValue()) {
                }
            }
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool$createWebView$2", f = "AndroidWebViewPool.kt", l = {}, m = "invokeSuspend")
    /* renamed from: com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool$createWebView$2, reason: invalid class name and case insensitive filesystem */
    public static final class C00672 extends lt2 implements bn0 {
        final /* synthetic */ AndroidWebViewClient $client;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00672(AndroidWebViewClient androidWebViewClient, r10 r10Var) {
            super(2, r10Var);
            this.$client = androidWebViewClient;
        }

        @Override // defpackage.ok
        public final r10 create(Object obj, r10 r10Var) {
            return AndroidWebViewPool.this.new C00672(this.$client, r10Var);
        }

        @Override // defpackage.bn0
        public final Object invoke(o20 o20Var, r10 r10Var) {
            return ((C00672) create(o20Var, r10Var)).invokeSuspend(j03.a);
        }

        @Override // defpackage.ok
        public final Object invokeSuspend(Object obj) throws Throwable {
            xz0.f();
            if (this.label != 0) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            n32.b(obj);
            WebView webView = new WebView(AndroidWebViewPool.this.context);
            WebViewClientCompat webViewClientCompat = this.$client;
            WebSettings settings = webView.getSettings();
            settings.setAllowFileAccess(false);
            settings.setBlockNetworkImage(false);
            settings.setBlockNetworkLoads(false);
            settings.setBuiltInZoomControls(false);
            settings.setCacheMode(-1);
            settings.setDatabaseEnabled(false);
            settings.setDisplayZoomControls(false);
            settings.setDomStorageEnabled(false);
            settings.setGeolocationEnabled(false);
            settings.setJavaScriptCanOpenWindowsAutomatically(false);
            settings.setJavaScriptEnabled(true);
            settings.setLoadWithOverviewMode(false);
            settings.setLoadsImagesAutomatically(true);
            settings.setMediaPlaybackRequiresUserGesture(false);
            settings.setMixedContentMode(1);
            settings.setNeedInitialFocus(true);
            settings.setSupportMultipleWindows(false);
            settings.setSupportZoom(false);
            settings.setUseWideViewPort(true);
            webView.setWebViewClient(webViewClientCompat);
            webView.setHorizontalScrollBarEnabled(false);
            webView.setVerticalScrollBarEnabled(false);
            webView.setInitialScale(0);
            webView.setBackgroundColor(0);
            webView.setBackgroundResource(0);
            return webView;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool$destroyEntry$2", f = "AndroidWebViewPool.kt", l = {}, m = "invokeSuspend")
    /* renamed from: com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool$destroyEntry$2, reason: invalid class name and case insensitive filesystem */
    public static final class C00682 extends lt2 implements bn0 {
        final /* synthetic */ PoolEntry $entry;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00682(PoolEntry poolEntry, r10 r10Var) {
            super(2, r10Var);
            this.$entry = poolEntry;
        }

        @Override // defpackage.ok
        public final r10 create(Object obj, r10 r10Var) {
            return new C00682(this.$entry, r10Var);
        }

        @Override // defpackage.bn0
        public final Object invoke(o20 o20Var, r10 r10Var) {
            return ((C00682) create(o20Var, r10Var)).invokeSuspend(j03.a);
        }

        @Override // defpackage.ok
        public final Object invokeSuspend(Object obj) throws Throwable {
            xz0.f();
            if (this.label != 0) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            n32.b(obj);
            this.$entry.getWebView().destroy();
            return j03.a;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool", f = "AndroidWebViewPool.kt", l = {41}, m = "initialize$suspendImpl")
    /* renamed from: com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool$initialize$1, reason: invalid class name and case insensitive filesystem */
    public static final class C00691 extends s10 {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C00691(r10 r10Var) {
            super(r10Var);
        }

        @Override // defpackage.ok
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidWebViewPool.initialize$suspendImpl(AndroidWebViewPool.this, 0, this);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool", f = "AndroidWebViewPool.kt", l = {Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE}, m = "isHealthy")
    /* renamed from: com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool$isHealthy$1, reason: invalid class name and case insensitive filesystem */
    public static final class C00701 extends s10 {
        int label;
        /* synthetic */ Object result;

        public C00701(r10 r10Var) {
            super(r10Var);
        }

        @Override // defpackage.ok
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidWebViewPool.this.isHealthy(null, this);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool$isHealthy$2", f = "AndroidWebViewPool.kt", l = {Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE, Sdk.SDKError.Reason.INVALID_LOG_ERROR_ENDPOINT_VALUE}, m = "invokeSuspend")
    /* renamed from: com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool$isHealthy$2, reason: invalid class name and case insensitive filesystem */
    public static final class C00712 extends lt2 implements bn0 {
        final /* synthetic */ PoolEntry $entry;
        Object L$0;
        int label;

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        @r40(c = "com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool$isHealthy$2$1", f = "AndroidWebViewPool.kt", l = {}, m = "invokeSuspend")
        /* renamed from: com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool$isHealthy$2$1, reason: invalid class name */
        public static final class AnonymousClass1 extends lt2 implements bn0 {
            final /* synthetic */ PoolEntry $entry;
            final /* synthetic */ ax $result;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(PoolEntry poolEntry, ax axVar, r10 r10Var) {
                super(2, r10Var);
                this.$entry = poolEntry;
                this.$result = axVar;
            }

            public static void f(ax axVar, String str) {
                axVar.L(Boolean.valueOf(str != null));
            }

            @Override // defpackage.ok
            public final r10 create(Object obj, r10 r10Var) {
                return new AnonymousClass1(this.$entry, this.$result, r10Var);
            }

            @Override // defpackage.bn0
            public final Object invoke(o20 o20Var, r10 r10Var) {
                return ((AnonymousClass1) create(o20Var, r10Var)).invokeSuspend(j03.a);
            }

            @Override // defpackage.ok
            public final Object invokeSuspend(Object obj) throws Throwable {
                xz0.f();
                if (this.label != 0) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                n32.b(obj);
                WebView webView = this.$entry.getWebView();
                final ax axVar = this.$result;
                webView.evaluateJavascript(UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION, new ValueCallback() { // from class: com.unity3d.ads.adplayer.webviewpool.a
                    @Override // android.webkit.ValueCallback
                    public final void onReceiveValue(Object obj2) {
                        AndroidWebViewPool.C00712.AnonymousClass1.f(axVar, (String) obj2);
                    }
                });
                return j03.a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00712(PoolEntry poolEntry, r10 r10Var) {
            super(2, r10Var);
            this.$entry = poolEntry;
        }

        @Override // defpackage.ok
        public final r10 create(Object obj, r10 r10Var) {
            return AndroidWebViewPool.this.new C00712(this.$entry, r10Var);
        }

        @Override // defpackage.bn0
        public final Object invoke(o20 o20Var, r10 r10Var) {
            return ((C00712) create(o20Var, r10Var)).invokeSuspend(j03.a);
        }

        @Override // defpackage.ok
        public final Object invokeSuspend(Object obj) throws Throwable {
            ax axVarC;
            Object objF = xz0.f();
            int i = this.label;
            if (i == 0) {
                n32.b(obj);
                axVarC = cx.c(null, 1, null);
                h20 h20Var = AndroidWebViewPool.this.mainDispatcher;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$entry, axVarC, null);
                this.L$0 = axVarC;
                this.label = 1;
                if (zn.g(h20Var, anonymousClass1, this) != objF) {
                }
            }
            if (i != 1) {
                if (i == 2) {
                    n32.b(obj);
                    return obj;
                }
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            axVarC = (ax) this.L$0;
            n32.b(obj);
            this.L$0 = null;
            this.label = 2;
            Object objG = axVarC.G(this);
            return objG == objF ? objF : objG;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool", f = "AndroidWebViewPool.kt", l = {Sdk.SDKError.Reason.ASSET_RESPONSE_DATA_ERROR_VALUE, Sdk.SDKError.Reason.ASSET_RESPONSE_DATA_ERROR_VALUE}, m = "release$suspendImpl")
    /* renamed from: com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool$release$1, reason: invalid class name and case insensitive filesystem */
    public static final class C00721 extends s10 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C00721(r10 r10Var) {
            super(r10Var);
        }

        @Override // defpackage.ok
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidWebViewPool.release$suspendImpl(AndroidWebViewPool.this, null, this);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool", f = "AndroidWebViewPool.kt", l = {83, 95, 97}, m = "resetEntry$suspendImpl")
    /* renamed from: com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool$resetEntry$1, reason: invalid class name and case insensitive filesystem */
    public static final class C00731 extends s10 {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C00731(r10 r10Var) {
            super(r10Var);
        }

        @Override // defpackage.ok
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidWebViewPool.resetEntry$suspendImpl(AndroidWebViewPool.this, null, this);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool$resetEntry$2", f = "AndroidWebViewPool.kt", l = {}, m = "invokeSuspend")
    /* renamed from: com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool$resetEntry$2, reason: invalid class name and case insensitive filesystem */
    public static final class C00742 extends lt2 implements bn0 {
        final /* synthetic */ PoolEntry $entry;
        final /* synthetic */ AndroidWebViewPool$resetEntry$resetClient$1 $resetClient;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00742(PoolEntry poolEntry, AndroidWebViewPool$resetEntry$resetClient$1 androidWebViewPool$resetEntry$resetClient$1, r10 r10Var) {
            super(2, r10Var);
            this.$entry = poolEntry;
            this.$resetClient = androidWebViewPool$resetEntry$resetClient$1;
        }

        @Override // defpackage.ok
        public final r10 create(Object obj, r10 r10Var) {
            return new C00742(this.$entry, this.$resetClient, r10Var);
        }

        @Override // defpackage.bn0
        public final Object invoke(o20 o20Var, r10 r10Var) {
            return ((C00742) create(o20Var, r10Var)).invokeSuspend(j03.a);
        }

        @Override // defpackage.ok
        public final Object invokeSuspend(Object obj) throws Throwable {
            xz0.f();
            if (this.label != 0) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            n32.b(obj);
            ViewParent parent = this.$entry.getWebView().getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                viewGroup.removeView(this.$entry.getWebView());
            }
            this.$entry.getWebView().removeJavascriptInterface("webviewbridge");
            this.$entry.getWebView().setWebViewClient(this.$resetClient);
            this.$entry.getWebView().loadUrl(AndroidWebViewClient.BLANK_PAGE);
            this.$entry.getWebView().clearHistory();
            return j03.a;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool$resetEntry$3", f = "AndroidWebViewPool.kt", l = {95}, m = "invokeSuspend")
    /* renamed from: com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool$resetEntry$3, reason: invalid class name */
    public static final class AnonymousClass3 extends lt2 implements bn0 {
        final /* synthetic */ ax $blankLoaded;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(ax axVar, r10 r10Var) {
            super(2, r10Var);
            this.$blankLoaded = axVar;
        }

        @Override // defpackage.ok
        public final r10 create(Object obj, r10 r10Var) {
            return new AnonymousClass3(this.$blankLoaded, r10Var);
        }

        @Override // defpackage.bn0
        public final Object invoke(o20 o20Var, r10 r10Var) {
            return ((AnonymousClass3) create(o20Var, r10Var)).invokeSuspend(j03.a);
        }

        @Override // defpackage.ok
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objF = xz0.f();
            int i = this.label;
            if (i == 0) {
                n32.b(obj);
                ax axVar = this.$blankLoaded;
                this.label = 1;
                if (axVar.G(this) == objF) {
                    return objF;
                }
            } else {
                if (i != 1) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                n32.b(obj);
            }
            return j03.a;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool$resetEntry$4", f = "AndroidWebViewPool.kt", l = {}, m = "invokeSuspend")
    /* renamed from: com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool$resetEntry$4, reason: invalid class name */
    public static final class AnonymousClass4 extends lt2 implements bn0 {
        final /* synthetic */ PoolEntry $entry;
        final /* synthetic */ AndroidWebViewClient $freshClient;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(PoolEntry poolEntry, AndroidWebViewClient androidWebViewClient, r10 r10Var) {
            super(2, r10Var);
            this.$entry = poolEntry;
            this.$freshClient = androidWebViewClient;
        }

        @Override // defpackage.ok
        public final r10 create(Object obj, r10 r10Var) {
            return new AnonymousClass4(this.$entry, this.$freshClient, r10Var);
        }

        @Override // defpackage.bn0
        public final Object invoke(o20 o20Var, r10 r10Var) {
            return ((AnonymousClass4) create(o20Var, r10Var)).invokeSuspend(j03.a);
        }

        @Override // defpackage.ok
        public final Object invokeSuspend(Object obj) throws Throwable {
            xz0.f();
            if (this.label != 0) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            n32.b(obj);
            this.$entry.getWebView().setWebViewClient(this.$freshClient);
            return j03.a;
        }
    }

    public AndroidWebViewPool(Context context, h20 h20Var, GetCachedAsset getCachedAsset, SendDiagnosticEvent sendDiagnosticEvent) {
        context.getClass();
        h20Var.getClass();
        getCachedAsset.getClass();
        sendDiagnosticEvent.getClass();
        this.context = context;
        this.mainDispatcher = h20Var;
        this.getCachedAsset = getCachedAsset;
        this.sendDiagnosticEvent = sendDiagnosticEvent;
        this.freshViews = new ConcurrentLinkedQueue<>();
        this.recycledViews = new ConcurrentLinkedQueue<>();
        this.isInitialized = new AtomicBoolean(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ Object acquireForShow$suspendImpl(AndroidWebViewPool androidWebViewPool, r10 r10Var) throws Throwable {
        AnonymousClass1 anonymousClass1;
        if (r10Var instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) r10Var;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = androidWebViewPool.new AnonymousClass1(r10Var);
            }
        }
        Object objE = anonymousClass1.result;
        Object objF = xz0.f();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            n32.b(objE);
            AnonymousClass2 anonymousClass2 = androidWebViewPool.new AnonymousClass2(null);
            anonymousClass1.L$0 = androidWebViewPool;
            anonymousClass1.label = 1;
            objE = fw2.e(2000L, anonymousClass2, anonymousClass1);
            if (objE != objF) {
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                n32.b(objE);
                return objE;
            }
            t72.a("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        androidWebViewPool = (AndroidWebViewPool) anonymousClass1.L$0;
        n32.b(objE);
        PoolEntry poolEntry = (PoolEntry) objE;
        if (poolEntry != null) {
            return poolEntry;
        }
        anonymousClass1.L$0 = null;
        anonymousClass1.label = 2;
        Object objCreateFreshEntry$unity_ads_defaultRelease = androidWebViewPool.createFreshEntry$unity_ads_defaultRelease(anonymousClass1);
        return objCreateFreshEntry$unity_ads_defaultRelease == objF ? objF : objCreateFreshEntry$unity_ads_defaultRelease;
    }

    public static /* synthetic */ Object acquireFreshEntry$suspendImpl(AndroidWebViewPool androidWebViewPool, r10 r10Var) {
        return fw2.e(2000L, androidWebViewPool.new C00662(null), r10Var);
    }

    private final AndroidWebViewClient createClient() {
        return new AndroidWebViewClient(this.getCachedAsset, this.sendDiagnosticEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ Object createFreshEntry$suspendImpl(AndroidWebViewPool androidWebViewPool, r10 r10Var) throws Throwable {
        AndroidWebViewPool$createFreshEntry$1 androidWebViewPool$createFreshEntry$1;
        AndroidWebViewClient androidWebViewClient;
        if (r10Var instanceof AndroidWebViewPool$createFreshEntry$1) {
            androidWebViewPool$createFreshEntry$1 = (AndroidWebViewPool$createFreshEntry$1) r10Var;
            int i = androidWebViewPool$createFreshEntry$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                androidWebViewPool$createFreshEntry$1.label = i - Integer.MIN_VALUE;
            } else {
                androidWebViewPool$createFreshEntry$1 = new AndroidWebViewPool$createFreshEntry$1(androidWebViewPool, r10Var);
            }
        }
        Object obj = androidWebViewPool$createFreshEntry$1.result;
        Object objF = xz0.f();
        int i2 = androidWebViewPool$createFreshEntry$1.label;
        if (i2 == 0) {
            n32.b(obj);
            AndroidWebViewClient androidWebViewClientCreateClient = androidWebViewPool.createClient();
            androidWebViewPool$createFreshEntry$1.L$0 = androidWebViewClientCreateClient;
            androidWebViewPool$createFreshEntry$1.label = 1;
            Object objCreateWebView = androidWebViewPool.createWebView(androidWebViewClientCreateClient, androidWebViewPool$createFreshEntry$1);
            if (objCreateWebView == objF) {
                return objF;
            }
            obj = objCreateWebView;
            androidWebViewClient = androidWebViewClientCreateClient;
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            androidWebViewClient = (AndroidWebViewClient) androidWebViewPool$createFreshEntry$1.L$0;
            n32.b(obj);
        }
        return new PoolEntry((WebView) obj, androidWebViewClient);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object createWebView(AndroidWebViewClient androidWebViewClient, r10 r10Var) {
        return zn.g(this.mainDispatcher, new C00672(androidWebViewClient, null), r10Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object destroyEntry(PoolEntry poolEntry, r10 r10Var) {
        Object objG = zn.g(this.mainDispatcher, new C00682(poolEntry, null), r10Var);
        return objG == xz0.f() ? objG : j03.a;
    }

    public static /* synthetic */ Object enqueueRecycled$suspendImpl(AndroidWebViewPool androidWebViewPool, PoolEntry poolEntry, r10 r10Var) {
        if (androidWebViewPool.recycledViews.size() < androidWebViewPool.poolSize) {
            androidWebViewPool.recycledViews.offer(poolEntry);
            return j03.a;
        }
        Object objDestroyEntry = androidWebViewPool.destroyEntry(poolEntry, r10Var);
        return objDestroyEntry == xz0.f() ? objDestroyEntry : j03.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x006a -> B:12:0x0037). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ Object initialize$suspendImpl(AndroidWebViewPool androidWebViewPool, int i, r10 r10Var) throws Throwable {
        C00691 c00691;
        int i2;
        AndroidWebViewPool androidWebViewPool2;
        int i3;
        if (r10Var instanceof C00691) {
            c00691 = (C00691) r10Var;
            int i4 = c00691.label;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c00691.label = i4 - Integer.MIN_VALUE;
            } else {
                c00691 = androidWebViewPool.new C00691(r10Var);
            }
        }
        Object obj = c00691.result;
        Object objF = xz0.f();
        int i5 = c00691.label;
        if (i5 == 0) {
            n32.b(obj);
            androidWebViewPool.poolSize = i;
            if (!androidWebViewPool.isInitialized.compareAndSet(false, true)) {
                return j03.a;
            }
            i2 = i;
            androidWebViewPool2 = androidWebViewPool;
            i3 = 0;
            if (i3 < i2) {
            }
        } else {
            if (i5 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i3 = c00691.I$1;
            int i6 = c00691.I$0;
            ConcurrentLinkedQueue<PoolEntry> concurrentLinkedQueue = (ConcurrentLinkedQueue) c00691.L$1;
            AndroidWebViewPool androidWebViewPool3 = (AndroidWebViewPool) c00691.L$0;
            n32.b(obj);
            C00691 c006912 = c00691;
            int i7 = i6;
            androidWebViewPool2 = androidWebViewPool3;
            ConcurrentLinkedQueue concurrentLinkedQueue2 = concurrentLinkedQueue;
            C00691 c006913 = c006912;
            concurrentLinkedQueue2.offer(obj);
            i3++;
            i2 = i7;
            c00691 = c006913;
            if (i3 < i2) {
                concurrentLinkedQueue = androidWebViewPool2.freshViews;
                c00691.L$0 = androidWebViewPool2;
                c00691.L$1 = concurrentLinkedQueue;
                c00691.I$0 = i2;
                c00691.I$1 = i3;
                c00691.label = 1;
                Object objCreateFreshEntry$unity_ads_defaultRelease = androidWebViewPool2.createFreshEntry$unity_ads_defaultRelease(c00691);
                if (objCreateFreshEntry$unity_ads_defaultRelease == objF) {
                    return objF;
                }
                c006912 = c00691;
                i7 = i2;
                obj = objCreateFreshEntry$unity_ads_defaultRelease;
                ConcurrentLinkedQueue concurrentLinkedQueue22 = concurrentLinkedQueue;
                C00691 c0069132 = c006912;
                concurrentLinkedQueue22.offer(obj);
                i3++;
                i2 = i7;
                c00691 = c0069132;
                if (i3 < i2) {
                    return j03.a;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object isHealthy(PoolEntry poolEntry, r10 r10Var) throws Throwable {
        C00701 c00701;
        if (r10Var instanceof C00701) {
            c00701 = (C00701) r10Var;
            int i = c00701.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00701.label = i - Integer.MIN_VALUE;
            } else {
                c00701 = new C00701(r10Var);
            }
        }
        Object objE = c00701.result;
        Object objF = xz0.f();
        int i2 = c00701.label;
        if (i2 == 0) {
            n32.b(objE);
            C00712 c00712 = new C00712(poolEntry, null);
            c00701.label = 1;
            objE = fw2.e(500L, c00712, c00701);
            if (objE == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            n32.b(objE);
        }
        Boolean bool = (Boolean) objE;
        return fn.a(bool != null ? bool.booleanValue() : false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0053, code lost:
    
        if (r6.enqueueRecycled((com.unity3d.ads.adplayer.webviewpool.PoolEntry) r8, r0) == r1) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ Object release$suspendImpl(AndroidWebViewPool androidWebViewPool, PoolEntry poolEntry, r10 r10Var) throws Throwable {
        C00721 c00721;
        if (r10Var instanceof C00721) {
            c00721 = (C00721) r10Var;
            int i = c00721.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00721.label = i - Integer.MIN_VALUE;
            } else {
                c00721 = androidWebViewPool.new C00721(r10Var);
            }
        }
        Object objResetEntry = c00721.result;
        Object objF = xz0.f();
        int i2 = c00721.label;
        if (i2 == 0) {
            n32.b(objResetEntry);
            c00721.L$0 = androidWebViewPool;
            c00721.label = 1;
            objResetEntry = androidWebViewPool.resetEntry(poolEntry, c00721);
            if (objResetEntry != objF) {
            }
            return objF;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                n32.b(objResetEntry);
                return j03.a;
            }
            t72.a("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        androidWebViewPool = (AndroidWebViewPool) c00721.L$0;
        n32.b(objResetEntry);
        c00721.L$0 = null;
        c00721.label = 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r2v1, types: [com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool$resetEntry$resetClient$1] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ Object resetEntry$suspendImpl(AndroidWebViewPool androidWebViewPool, PoolEntry poolEntry, r10 r10Var) throws Throwable {
        C00731 c00731;
        AndroidWebViewPool androidWebViewPool2;
        ax axVar;
        PoolEntry poolEntry2;
        AndroidWebViewPool androidWebViewPool3;
        h20 h20Var;
        AnonymousClass4 anonymousClass4;
        PoolEntry poolEntry3;
        AndroidWebViewClient androidWebViewClient;
        if (r10Var instanceof C00731) {
            c00731 = (C00731) r10Var;
            int i = c00731.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00731.label = i - Integer.MIN_VALUE;
            } else {
                c00731 = androidWebViewPool.new C00731(r10Var);
            }
        }
        Object obj = c00731.result;
        Object objF = xz0.f();
        int i2 = c00731.label;
        if (i2 == 0) {
            n32.b(obj);
            final ax axVarC = cx.c(null, 1, null);
            ?? r2 = new WebViewClientCompat() { // from class: com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool$resetEntry$resetClient$1
                public void onPageFinished(WebView webView, String str) {
                    webView.getClass();
                    str.getClass();
                    if (vz0.a(str, AndroidWebViewClient.BLANK_PAGE)) {
                        axVarC.L(j03.a);
                    }
                }
            };
            h20 h20Var2 = androidWebViewPool.mainDispatcher;
            C00742 c00742 = new C00742(poolEntry, r2, null);
            c00731.L$0 = androidWebViewPool;
            c00731.L$1 = poolEntry;
            c00731.L$2 = axVarC;
            c00731.label = 1;
            if (zn.g(h20Var2, c00742, c00731) != objF) {
                androidWebViewPool2 = androidWebViewPool;
                axVar = axVarC;
            }
            return objF;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                androidWebViewClient = (AndroidWebViewClient) c00731.L$1;
                poolEntry3 = (PoolEntry) c00731.L$0;
                n32.b(obj);
                return new PoolEntry(poolEntry3.getWebView(), androidWebViewClient);
            }
            poolEntry2 = (PoolEntry) c00731.L$1;
            androidWebViewPool3 = (AndroidWebViewPool) c00731.L$0;
            n32.b(obj);
            AndroidWebViewClient androidWebViewClientCreateClient = androidWebViewPool3.createClient();
            h20Var = androidWebViewPool3.mainDispatcher;
            anonymousClass4 = new AnonymousClass4(poolEntry2, androidWebViewClientCreateClient, null);
            c00731.L$0 = poolEntry2;
            c00731.L$1 = androidWebViewClientCreateClient;
            c00731.label = 3;
            if (zn.g(h20Var, anonymousClass4, c00731) != objF) {
                poolEntry3 = poolEntry2;
                androidWebViewClient = androidWebViewClientCreateClient;
                return new PoolEntry(poolEntry3.getWebView(), androidWebViewClient);
            }
            return objF;
        }
        axVar = (ax) c00731.L$2;
        poolEntry = (PoolEntry) c00731.L$1;
        androidWebViewPool2 = (AndroidWebViewPool) c00731.L$0;
        n32.b(obj);
        AnonymousClass3 anonymousClass3 = new AnonymousClass3(axVar, null);
        c00731.L$0 = androidWebViewPool2;
        c00731.L$1 = poolEntry;
        c00731.L$2 = null;
        c00731.label = 2;
        if (fw2.e(500L, anonymousClass3, c00731) != objF) {
            poolEntry2 = poolEntry;
            androidWebViewPool3 = androidWebViewPool2;
            AndroidWebViewClient androidWebViewClientCreateClient2 = androidWebViewPool3.createClient();
            h20Var = androidWebViewPool3.mainDispatcher;
            anonymousClass4 = new AnonymousClass4(poolEntry2, androidWebViewClientCreateClient2, null);
            c00731.L$0 = poolEntry2;
            c00731.L$1 = androidWebViewClientCreateClient2;
            c00731.label = 3;
            if (zn.g(h20Var, anonymousClass4, c00731) != objF) {
            }
        }
        return objF;
    }

    @Override // com.unity3d.ads.adplayer.webviewpool.WebViewPool
    public Object acquireForShow(r10 r10Var) {
        return acquireForShow$suspendImpl(this, r10Var);
    }

    @Override // com.unity3d.ads.adplayer.webviewpool.WebViewPool
    public Object acquireFreshEntry(r10 r10Var) {
        return acquireFreshEntry$suspendImpl(this, r10Var);
    }

    public Object createFreshEntry$unity_ads_defaultRelease(r10 r10Var) {
        return createFreshEntry$suspendImpl(this, r10Var);
    }

    @Override // com.unity3d.ads.adplayer.webviewpool.WebViewPool
    public Object enqueueRecycled(PoolEntry poolEntry, r10 r10Var) {
        return enqueueRecycled$suspendImpl(this, poolEntry, r10Var);
    }

    @Override // com.unity3d.ads.adplayer.webviewpool.WebViewPool
    public Object initialize(int i, r10 r10Var) {
        return initialize$suspendImpl(this, i, r10Var);
    }

    @Override // com.unity3d.ads.adplayer.webviewpool.WebViewPool
    public Object release(PoolEntry poolEntry, r10 r10Var) {
        return release$suspendImpl(this, poolEntry, r10Var);
    }

    @Override // com.unity3d.ads.adplayer.webviewpool.WebViewPool
    public Object resetEntry(PoolEntry poolEntry, r10 r10Var) {
        return resetEntry$suspendImpl(this, poolEntry, r10Var);
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class Companion {
        public /* synthetic */ Companion(d50 d50Var) {
            this();
        }

        private Companion() {
        }
    }
}
