package com.unity3d.ads.core.data.datasource;

import com.unity3d.ads.datastore.WebviewConfigurationStore;
import defpackage.bn0;
import defpackage.cn0;
import defpackage.j03;
import defpackage.lt2;
import defpackage.n32;
import defpackage.nh0;
import defpackage.r10;
import defpackage.r40;
import defpackage.rh0;
import defpackage.u20;
import defpackage.xz0;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class WebviewConfigurationDataSource {
    private final n40 webviewConfigurationStore;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.core.data.datasource.WebviewConfigurationDataSource$get$2", f = "WebviewConfigurationDataSource.kt", l = {15}, m = "invokeSuspend")
    /* renamed from: com.unity3d.ads.core.data.datasource.WebviewConfigurationDataSource$get$2, reason: invalid class name */
    public static final class AnonymousClass2 extends lt2 implements cn0 {
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        public AnonymousClass2(r10 r10Var) {
            super(3, r10Var);
        }

        @Override // defpackage.cn0
        public final Object invoke(nh0 nh0Var, Throwable th, r10 r10Var) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(r10Var);
            anonymousClass2.L$0 = nh0Var;
            anonymousClass2.L$1 = th;
            return anonymousClass2.invokeSuspend(j03.a);
        }

        @Override // defpackage.ok
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objF = xz0.f();
            int i = this.label;
            if (i == 0) {
                n32.b(obj);
                nh0 nh0Var = (nh0) this.L$0;
                Throwable th = (Throwable) this.L$1;
                if (!(th instanceof u20)) {
                    throw th;
                }
                WebviewConfigurationStore.WebViewConfigurationStore defaultInstance = WebviewConfigurationStore.WebViewConfigurationStore.getDefaultInstance();
                defaultInstance.getClass();
                this.L$0 = null;
                this.label = 1;
                if (nh0Var.emit(defaultInstance, this) == objF) {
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
    @r40(c = "com.unity3d.ads.core.data.datasource.WebviewConfigurationDataSource$set$2", f = "WebviewConfigurationDataSource.kt", l = {}, m = "invokeSuspend")
    /* renamed from: com.unity3d.ads.core.data.datasource.WebviewConfigurationDataSource$set$2, reason: invalid class name and case insensitive filesystem */
    public static final class C00792 extends lt2 implements bn0 {
        final /* synthetic */ WebviewConfigurationStore.WebViewConfigurationStore $data;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00792(WebviewConfigurationStore.WebViewConfigurationStore webViewConfigurationStore, r10 r10Var) {
            super(2, r10Var);
            this.$data = webViewConfigurationStore;
        }

        @Override // defpackage.ok
        public final r10 create(Object obj, r10 r10Var) {
            return new C00792(this.$data, r10Var);
        }

        @Override // defpackage.bn0
        public final Object invoke(WebviewConfigurationStore.WebViewConfigurationStore webViewConfigurationStore, r10 r10Var) {
            return ((C00792) create(webViewConfigurationStore, r10Var)).invokeSuspend(j03.a);
        }

        @Override // defpackage.ok
        public final Object invokeSuspend(Object obj) throws Throwable {
            xz0.f();
            if (this.label == 0) {
                n32.b(obj);
                return this.$data;
            }
            t72.a("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    public WebviewConfigurationDataSource(n40 n40Var) {
        n40Var.getClass();
        this.webviewConfigurationStore = n40Var;
    }

    public final Object get(r10 r10Var) {
        return rh0.r(rh0.f(this.webviewConfigurationStore.getData(), new AnonymousClass2(null)), r10Var);
    }

    public final Object set(WebviewConfigurationStore.WebViewConfigurationStore webViewConfigurationStore, r10 r10Var) {
        Object objA = this.webviewConfigurationStore.a(new C00792(webViewConfigurationStore, null), r10Var);
        return objA == xz0.f() ? objA : j03.a;
    }
}
