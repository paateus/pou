package com.unity3d.ads.core.domain;

import android.graphics.Bitmap;
import android.os.SystemClock;
import android.view.View;
import android.webkit.WebView;
import com.unity3d.ads.adplayer.AdPlayer;
import com.unity3d.ads.adplayer.AndroidWebViewContainer;
import com.unity3d.ads.adplayer.WebViewContainer;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.domain.WebViewScreenCapture;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.at2;
import defpackage.b21;
import defpackage.bn0;
import defpackage.bo;
import defpackage.d50;
import defpackage.dd1;
import defpackage.fn;
import defpackage.h02;
import defpackage.h20;
import defpackage.j03;
import defpackage.l32;
import defpackage.lm0;
import defpackage.lt2;
import defpackage.n32;
import defpackage.o20;
import defpackage.p20;
import defpackage.r10;
import defpackage.r40;
import defpackage.s10;
import defpackage.t50;
import defpackage.tg1;
import defpackage.xz0;
import defpackage.zn;
import gatewayprotocol.v1.DiagnosticEventRequestOuterClass;
import java.io.ByteArrayOutputStream;
import java.lang.ref.WeakReference;
import java.util.UUID;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class WebViewScreenCapture {
    public static final long CACHE_TTL_MS = 2000;
    public static final Companion Companion = new Companion(null);
    public static final int DEFAULT_QUALITY = 50;
    public static final double DEFAULT_SAMPLING_RATE = 1.0d;
    public static final int DEFAULT_THRESHOLD = 10;
    public static final int PNG_QUALITY = 100;
    private final o20 backgroundScope;
    private long cacheTimestamp;
    private final long cacheTtlMs;
    private Bitmap cachedBitmap;
    private WeakReference<View> cachedViewRef;
    private final lm0 elapsedRealtimeMs;
    private b21 evictionJob;
    private final h20 ioDispatcher;
    private final h20 mainDispatcher;
    private final ng1 mutex;
    private final AndroidScreenshotUploader uploader;
    private final AndroidViewCapturer viewCapturer;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.core.domain.WebViewScreenCapture", f = "WebViewScreenCapture.kt", l = {67, 67}, m = "captureScreenshot")
    /* renamed from: com.unity3d.ads.core.domain.WebViewScreenCapture$captureScreenshot$1, reason: invalid class name */
    public static final class AnonymousClass1 extends s10 {
        double D$0;
        int I$0;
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
            return WebViewScreenCapture.this.captureScreenshot(null, 0, 0.0d, this);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.core.domain.WebViewScreenCapture$captureScreenshot$2", f = "WebViewScreenCapture.kt", l = {91}, m = "invokeSuspend")
    /* renamed from: com.unity3d.ads.core.domain.WebViewScreenCapture$captureScreenshot$2, reason: invalid class name */
    public static final class AnonymousClass2 extends lt2 implements bn0 {
        final /* synthetic */ Bitmap $bitmap;
        final /* synthetic */ String $id;
        final /* synthetic */ boolean $isPng;
        final /* synthetic */ int $quality;
        final /* synthetic */ double $samplingRate;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ WebViewScreenCapture this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(double d, Bitmap bitmap, boolean z, int i, WebViewScreenCapture webViewScreenCapture, String str, r10 r10Var) {
            super(2, r10Var);
            this.$samplingRate = d;
            this.$bitmap = bitmap;
            this.$isPng = z;
            this.$quality = i;
            this.this$0 = webViewScreenCapture;
            this.$id = str;
        }

        @Override // defpackage.ok
        public final r10 create(Object obj, r10 r10Var) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$samplingRate, this.$bitmap, this.$isPng, this.$quality, this.this$0, this.$id, r10Var);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // defpackage.bn0
        public final Object invoke(o20 o20Var, r10 r10Var) {
            return ((AnonymousClass2) create(o20Var, r10Var)).invokeSuspend(j03.a);
        }

        @Override // defpackage.ok
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objF = xz0.f();
            int i = this.label;
            try {
                if (i == 0) {
                    n32.b(obj);
                    double d = this.$samplingRate;
                    Bitmap bitmap = this.$bitmap;
                    boolean z = this.$isPng;
                    int i2 = this.$quality;
                    WebViewScreenCapture webViewScreenCapture = this.this$0;
                    String str = this.$id;
                    l32.a aVar = l32.b;
                    Bitmap bitmapCreateScaledBitmap = d >= 1.0d ? bitmap : Bitmap.createScaledBitmap(bitmap, h02.c(dd1.c(bitmap.getWidth() * d), 1), h02.c(dd1.c(bitmap.getHeight() * d), 1), true);
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    if (z) {
                        bitmapCreateScaledBitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
                    } else {
                        bitmapCreateScaledBitmap.compress(Bitmap.CompressFormat.JPEG, i2, byteArrayOutputStream);
                    }
                    if (bitmapCreateScaledBitmap != bitmap) {
                        bitmapCreateScaledBitmap.recycle();
                    }
                    AndroidScreenshotUploader androidScreenshotUploader = webViewScreenCapture.uploader;
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    byteArray.getClass();
                    String str2 = z ? "image/png" : "image/jpeg";
                    this.label = 1;
                    if (androidScreenshotUploader.invoke(str, byteArray, str2, this) == objF) {
                        return objF;
                    }
                } else {
                    if (i != 1) {
                        t72.a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    n32.b(obj);
                }
                l32.b(j03.a);
            } catch (Throwable th) {
                l32.a aVar2 = l32.b;
                l32.b(n32.a(th));
            }
            return j03.a;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.core.domain.WebViewScreenCapture", f = "WebViewScreenCapture.kt", l = {49, 49, 50}, m = "getBlackPixelPercentage")
    /* renamed from: com.unity3d.ads.core.domain.WebViewScreenCapture$getBlackPixelPercentage$1, reason: invalid class name and case insensitive filesystem */
    public static final class C01061 extends s10 {
        int I$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C01061(r10 r10Var) {
            super(r10Var);
        }

        @Override // defpackage.ok
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WebViewScreenCapture.this.getBlackPixelPercentage(null, 0, this);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.core.domain.WebViewScreenCapture$getBlackPixelPercentage$2", f = "WebViewScreenCapture.kt", l = {}, m = "invokeSuspend")
    /* renamed from: com.unity3d.ads.core.domain.WebViewScreenCapture$getBlackPixelPercentage$2, reason: invalid class name and case insensitive filesystem */
    public static final class C01072 extends lt2 implements bn0 {
        final /* synthetic */ Bitmap $bitmap;
        final /* synthetic */ int $threshold;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C01072(Bitmap bitmap, int i, r10 r10Var) {
            super(2, r10Var);
            this.$bitmap = bitmap;
            this.$threshold = i;
        }

        @Override // defpackage.ok
        public final r10 create(Object obj, r10 r10Var) {
            return new C01072(this.$bitmap, this.$threshold, r10Var);
        }

        @Override // defpackage.bn0
        public final Object invoke(o20 o20Var, r10 r10Var) {
            return ((C01072) create(o20Var, r10Var)).invokeSuspend(j03.a);
        }

        @Override // defpackage.ok
        public final Object invokeSuspend(Object obj) throws Throwable {
            xz0.f();
            if (this.label != 0) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            n32.b(obj);
            int width = this.$bitmap.getWidth();
            int height = this.$bitmap.getHeight();
            if (width <= 0 || height <= 0) {
                return fn.b(0.0d);
            }
            int[] iArr = new int[width * height];
            this.$bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
            return fn.b(WebViewScreenCaptureKt.countBlackPixelRatio(iArr, this.$threshold));
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.core.domain.WebViewScreenCapture", f = "WebViewScreenCapture.kt", l = {172, Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE}, m = "getOrCapture")
    /* renamed from: com.unity3d.ads.core.domain.WebViewScreenCapture$getOrCapture$1, reason: invalid class name and case insensitive filesystem */
    public static final class C01081 extends s10 {
        long J$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C01081(r10 r10Var) {
            super(r10Var);
        }

        @Override // defpackage.ok
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WebViewScreenCapture.this.getOrCapture(null, this);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.core.domain.WebViewScreenCapture", f = "WebViewScreenCapture.kt", l = {Sdk.SDKError.Reason.API_FAILED_STATUS_CODE_VALUE}, m = "resolveTargetView")
    /* renamed from: com.unity3d.ads.core.domain.WebViewScreenCapture$resolveTargetView$1, reason: invalid class name and case insensitive filesystem */
    public static final class C01091 extends s10 {
        int label;
        /* synthetic */ Object result;

        public C01091(r10 r10Var) {
            super(r10Var);
        }

        @Override // defpackage.ok
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WebViewScreenCapture.this.resolveTargetView(null, this);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.core.domain.WebViewScreenCapture$resolveTargetView$2", f = "WebViewScreenCapture.kt", l = {}, m = "invokeSuspend")
    /* renamed from: com.unity3d.ads.core.domain.WebViewScreenCapture$resolveTargetView$2, reason: invalid class name and case insensitive filesystem */
    public static final class C01102 extends lt2 implements bn0 {
        final /* synthetic */ AdObject $adObject;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C01102(AdObject adObject, r10 r10Var) {
            super(2, r10Var);
            this.$adObject = adObject;
        }

        @Override // defpackage.ok
        public final r10 create(Object obj, r10 r10Var) {
            return new C01102(this.$adObject, r10Var);
        }

        @Override // defpackage.bn0
        public final Object invoke(o20 o20Var, r10 r10Var) {
            return ((C01102) create(o20Var, r10Var)).invokeSuspend(j03.a);
        }

        @Override // defpackage.ok
        public final Object invokeSuspend(Object obj) throws Throwable {
            WebView webView;
            xz0.f();
            if (this.label != 0) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            n32.b(obj);
            AdPlayer adPlayer = this.$adObject.getAdPlayer();
            WebViewContainer webViewContainer = adPlayer != null ? adPlayer.getWebViewContainer() : null;
            AndroidWebViewContainer androidWebViewContainer = webViewContainer instanceof AndroidWebViewContainer ? (AndroidWebViewContainer) webViewContainer : null;
            if (androidWebViewContainer == null || (webView = androidWebViewContainer.getWebView()) == null) {
                t72.a("No web view container available to capture");
                return null;
            }
            if (this.$adObject.getAdType() != DiagnosticEventRequestOuterClass.DiagnosticAdType.DIAGNOSTIC_AD_TYPE_BANNER) {
                return webView.getRootView();
            }
            Object parent = webView.getParent();
            View view = parent instanceof View ? (View) parent : null;
            return view == null ? webView : view;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.core.domain.WebViewScreenCapture$scheduleEviction$1", f = "WebViewScreenCapture.kt", l = {Sdk.SDKError.Reason.TPAT_RETRY_FAILED_VALUE, 172}, m = "invokeSuspend")
    /* renamed from: com.unity3d.ads.core.domain.WebViewScreenCapture$scheduleEviction$1, reason: invalid class name and case insensitive filesystem */
    public static final class C01111 extends lt2 implements bn0 {
        Object L$0;
        Object L$1;
        int label;

        public C01111(r10 r10Var) {
            super(2, r10Var);
        }

        @Override // defpackage.ok
        public final r10 create(Object obj, r10 r10Var) {
            return WebViewScreenCapture.this.new C01111(r10Var);
        }

        @Override // defpackage.bn0
        public final Object invoke(o20 o20Var, r10 r10Var) {
            return ((C01111) create(o20Var, r10Var)).invokeSuspend(j03.a);
        }

        @Override // defpackage.ok
        public final Object invokeSuspend(Object obj) throws Throwable {
            ng1 ng1Var;
            WebViewScreenCapture webViewScreenCapture;
            Object objF = xz0.f();
            int i = this.label;
            if (i == 0) {
                n32.b(obj);
                long j = WebViewScreenCapture.this.cacheTtlMs;
                this.label = 1;
                if (t50.a(j, this) != objF) {
                }
                return objF;
            }
            if (i != 1) {
                if (i != 2) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                webViewScreenCapture = (WebViewScreenCapture) this.L$1;
                ng1Var = (ng1) this.L$0;
                n32.b(obj);
                try {
                    webViewScreenCapture.cachedBitmap = null;
                    webViewScreenCapture.cachedViewRef = null;
                    j03 j03Var = j03.a;
                    ng1Var.b((Object) null);
                    return j03.a;
                } catch (Throwable th) {
                    ng1Var.b((Object) null);
                    throw th;
                }
            }
            n32.b(obj);
            ng1 ng1Var2 = WebViewScreenCapture.this.mutex;
            WebViewScreenCapture webViewScreenCapture2 = WebViewScreenCapture.this;
            this.L$0 = ng1Var2;
            this.L$1 = webViewScreenCapture2;
            this.label = 2;
            if (ng1Var2.c((Object) null, this) != objF) {
                ng1Var = ng1Var2;
                webViewScreenCapture = webViewScreenCapture2;
                webViewScreenCapture.cachedBitmap = null;
                webViewScreenCapture.cachedViewRef = null;
                j03 j03Var2 = j03.a;
                ng1Var.b((Object) null);
                return j03.a;
            }
            return objF;
        }
    }

    public /* synthetic */ WebViewScreenCapture(h20 h20Var, h20 h20Var2, AndroidViewCapturer androidViewCapturer, AndroidScreenshotUploader androidScreenshotUploader, long j, lm0 lm0Var, o20 o20Var, int i, d50 d50Var) {
        this(h20Var, h20Var2, androidViewCapturer, androidScreenshotUploader, (i & 16) != 0 ? 2000L : j, (i & 32) != 0 ? new lm0() { // from class: x63
            @Override // defpackage.lm0
            public final Object invoke() {
                return Long.valueOf(WebViewScreenCapture.a());
            }
        } : lm0Var, (i & 64) != 0 ? p20.a(at2.b(null, 1, null).plus(h20Var)) : o20Var);
    }

    public static long a() {
        return SystemClock.elapsedRealtime();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object getOrCapture(View view, r10 r10Var) throws Throwable {
        C01081 c01081;
        ng1 ng1Var;
        ng1 ng1Var2;
        View view2;
        long j;
        if (r10Var instanceof C01081) {
            c01081 = (C01081) r10Var;
            int i = c01081.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01081.label = i - Integer.MIN_VALUE;
            } else {
                c01081 = new C01081(r10Var);
            }
        }
        Object obj = c01081.result;
        Object objF = xz0.f();
        int i2 = c01081.label;
        try {
            if (i2 == 0) {
                n32.b(obj);
                ng1Var = this.mutex;
                c01081.L$0 = view;
                c01081.L$1 = ng1Var;
                c01081.label = 1;
                if (ng1Var.c((Object) null, c01081) != objF) {
                }
                return objF;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                j = c01081.J$0;
                ng1Var2 = (ng1) c01081.L$1;
                view2 = (View) c01081.L$0;
                try {
                    n32.b(obj);
                    this.cachedBitmap = (Bitmap) obj;
                    this.cachedViewRef = new WeakReference<>(view2);
                    this.cacheTimestamp = j;
                    scheduleEviction();
                    Bitmap bitmap = (Bitmap) obj;
                    ng1Var2.b((Object) null);
                    return bitmap;
                } catch (Throwable th) {
                    th = th;
                    ng1Var2.b((Object) null);
                    throw th;
                }
            }
            ng1 ng1Var3 = (ng1) c01081.L$1;
            View view3 = (View) c01081.L$0;
            n32.b(obj);
            ng1Var = ng1Var3;
            view = view3;
            long jLongValue = ((Number) this.elapsedRealtimeMs.invoke()).longValue();
            Bitmap bitmap2 = this.cachedBitmap;
            if (bitmap2 != null) {
                WeakReference<View> weakReference = this.cachedViewRef;
                if ((weakReference != null ? weakReference.get() : null) == view && jLongValue - this.cacheTimestamp < this.cacheTtlMs) {
                    ng1Var.b((Object) null);
                    return bitmap2;
                }
            }
            AndroidViewCapturer androidViewCapturer = this.viewCapturer;
            c01081.L$0 = view;
            c01081.L$1 = ng1Var;
            c01081.J$0 = jLongValue;
            c01081.label = 2;
            Object objInvoke = androidViewCapturer.invoke(view, c01081);
            if (objInvoke != objF) {
                view2 = view;
                ng1Var2 = ng1Var;
                obj = objInvoke;
                j = jLongValue;
                this.cachedBitmap = (Bitmap) obj;
                this.cachedViewRef = new WeakReference<>(view2);
                this.cacheTimestamp = j;
                scheduleEviction();
                Bitmap bitmap3 = (Bitmap) obj;
                ng1Var2.b((Object) null);
                return bitmap3;
            }
            return objF;
        } catch (Throwable th2) {
            th = th2;
            ng1Var2 = ng1Var;
            ng1Var2.b((Object) null);
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object resolveTargetView(AdObject adObject, r10 r10Var) throws Throwable {
        C01091 c01091;
        if (r10Var instanceof C01091) {
            c01091 = (C01091) r10Var;
            int i = c01091.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01091.label = i - Integer.MIN_VALUE;
            } else {
                c01091 = new C01091(r10Var);
            }
        }
        Object objG = c01091.result;
        Object objF = xz0.f();
        int i2 = c01091.label;
        if (i2 == 0) {
            n32.b(objG);
            h20 h20Var = this.mainDispatcher;
            C01102 c01102 = new C01102(adObject, null);
            c01091.label = 1;
            objG = zn.g(h20Var, c01102, c01091);
            if (objG == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            n32.b(objG);
        }
        objG.getClass();
        return objG;
    }

    private final void scheduleEviction() {
        b21 b21Var = this.evictionJob;
        if (b21Var != null) {
            b21.a.a(b21Var, null, 1, null);
        }
        this.evictionJob = bo.d(this.backgroundScope, null, null, new C01111(null), 3, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object captureScreenshot(AdObject adObject, int i, double d, r10 r10Var) throws Throwable {
        AnonymousClass1 anonymousClass1;
        double d2;
        Object objResolveTargetView;
        WebViewScreenCapture webViewScreenCapture;
        int i2;
        int i3;
        double d3;
        if (r10Var instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) r10Var;
            int i4 = anonymousClass1.label;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i4 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(r10Var);
            }
        }
        Object obj = anonymousClass1.result;
        Object objF = xz0.f();
        int i5 = anonymousClass1.label;
        if (i5 == 0) {
            n32.b(obj);
            anonymousClass1.L$0 = this;
            anonymousClass1.I$0 = i;
            d2 = d;
            anonymousClass1.D$0 = d2;
            anonymousClass1.label = 1;
            objResolveTargetView = resolveTargetView(adObject, anonymousClass1);
            if (objResolveTargetView != objF) {
                webViewScreenCapture = this;
                i2 = i;
            }
            return objF;
        }
        if (i5 != 1) {
            if (i5 != 2) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            double d4 = anonymousClass1.D$0;
            int i6 = anonymousClass1.I$0;
            n32.b(obj);
            i3 = i6;
            d3 = d4;
            Bitmap bitmap = (Bitmap) obj;
            String string = UUID.randomUUID().toString();
            string.getClass();
            bo.d(this.backgroundScope, null, null, new AnonymousClass2(d3, bitmap, i3 >= 100, i3, this, string, null), 3, null);
            return string;
        }
        d2 = anonymousClass1.D$0;
        int i7 = anonymousClass1.I$0;
        webViewScreenCapture = (WebViewScreenCapture) anonymousClass1.L$0;
        n32.b(obj);
        objResolveTargetView = obj;
        i2 = i7;
        anonymousClass1.L$0 = null;
        anonymousClass1.I$0 = i2;
        anonymousClass1.D$0 = d2;
        anonymousClass1.label = 2;
        Object orCapture = webViewScreenCapture.getOrCapture((View) objResolveTargetView, anonymousClass1);
        if (orCapture != objF) {
            i3 = i2;
            obj = orCapture;
            d3 = d2;
            Bitmap bitmap2 = (Bitmap) obj;
            String string2 = UUID.randomUUID().toString();
            string2.getClass();
            bo.d(this.backgroundScope, null, null, new AnonymousClass2(d3, bitmap2, i3 >= 100, i3, this, string2, null), 3, null);
            return string2;
        }
        return objF;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0079 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object getBlackPixelPercentage(AdObject adObject, int i, r10 r10Var) throws Throwable {
        C01061 c01061;
        WebViewScreenCapture webViewScreenCapture;
        int i2;
        if (r10Var instanceof C01061) {
            c01061 = (C01061) r10Var;
            int i3 = c01061.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c01061.label = i3 - Integer.MIN_VALUE;
            } else {
                c01061 = new C01061(r10Var);
            }
        }
        Object objResolveTargetView = c01061.result;
        Object objF = xz0.f();
        int i4 = c01061.label;
        if (i4 == 0) {
            n32.b(objResolveTargetView);
            c01061.L$0 = this;
            c01061.I$0 = i;
            c01061.label = 1;
            objResolveTargetView = resolveTargetView(adObject, c01061);
            if (objResolveTargetView != objF) {
                webViewScreenCapture = this;
            }
        }
        if (i4 != 1) {
            if (i4 != 2) {
                if (i4 == 3) {
                    n32.b(objResolveTargetView);
                    return objResolveTargetView;
                }
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i2 = c01061.I$0;
            n32.b(objResolveTargetView);
            h20 h20Var = this.ioDispatcher;
            C01072 c01072 = new C01072((Bitmap) objResolveTargetView, i2, null);
            c01061.label = 3;
            Object objG = zn.g(h20Var, c01072, c01061);
            return objG != objF ? objF : objG;
        }
        i = c01061.I$0;
        webViewScreenCapture = (WebViewScreenCapture) c01061.L$0;
        n32.b(objResolveTargetView);
        c01061.L$0 = null;
        c01061.I$0 = i;
        c01061.label = 2;
        objResolveTargetView = webViewScreenCapture.getOrCapture((View) objResolveTargetView, c01061);
        if (objResolveTargetView != objF) {
            i2 = i;
            h20 h20Var2 = this.ioDispatcher;
            C01072 c010722 = new C01072((Bitmap) objResolveTargetView, i2, null);
            c01061.label = 3;
            Object objG2 = zn.g(h20Var2, c010722, c01061);
            if (objG2 != objF) {
            }
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class Companion {
        public /* synthetic */ Companion(d50 d50Var) {
            this();
        }

        private Companion() {
        }
    }

    public WebViewScreenCapture(h20 h20Var, h20 h20Var2, AndroidViewCapturer androidViewCapturer, AndroidScreenshotUploader androidScreenshotUploader, long j, lm0 lm0Var, o20 o20Var) {
        h20Var.getClass();
        h20Var2.getClass();
        androidViewCapturer.getClass();
        androidScreenshotUploader.getClass();
        lm0Var.getClass();
        o20Var.getClass();
        this.ioDispatcher = h20Var;
        this.mainDispatcher = h20Var2;
        this.viewCapturer = androidViewCapturer;
        this.uploader = androidScreenshotUploader;
        this.cacheTtlMs = j;
        this.elapsedRealtimeMs = lm0Var;
        this.backgroundScope = o20Var;
        this.mutex = tg1.b(false, 1, null);
    }
}
