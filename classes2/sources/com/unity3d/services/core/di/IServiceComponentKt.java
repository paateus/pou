package com.unity3d.services.core.di;

import defpackage.g12;
import defpackage.i81;
import defpackage.k81;
import defpackage.lm0;
import defpackage.vz0;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class IServiceComponentKt {

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    /* renamed from: com.unity3d.services.core.di.IServiceComponentKt$inject$1, reason: invalid class name */
    public static final class AnonymousClass1 implements lm0 {
        final /* synthetic */ String $named;
        final /* synthetic */ IServiceComponent $this_inject;

        public AnonymousClass1(IServiceComponent iServiceComponent, String str) {
            this.$this_inject = iServiceComponent;
            this.$named = str;
        }

        /* JADX WARN: Type inference failed for: r3v2, types: [T, java.lang.Object] */
        @Override // defpackage.lm0
        public final T invoke() {
            IServiceComponent iServiceComponent = this.$this_inject;
            String str = this.$named;
            IServicesRegistry registry = iServiceComponent.getServiceProvider().getRegistry();
            vz0.e(4, "T");
            return registry.getService(str, g12.b(Object.class));
        }
    }

    public static final /* synthetic */ <T> T get(IServiceComponent iServiceComponent, String str) {
        iServiceComponent.getClass();
        str.getClass();
        IServicesRegistry registry = iServiceComponent.getServiceProvider().getRegistry();
        vz0.e(4, "T");
        return (T) registry.getService(str, g12.b(Object.class));
    }

    public static /* synthetic */ Object get$default(IServiceComponent iServiceComponent, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "";
        }
        iServiceComponent.getClass();
        str.getClass();
        IServicesRegistry registry = iServiceComponent.getServiceProvider().getRegistry();
        vz0.e(4, "T");
        return registry.getService(str, g12.b(Object.class));
    }

    public static final /* synthetic */ <T> g81 inject(IServiceComponent iServiceComponent, String str, k81 k81Var) {
        iServiceComponent.getClass();
        str.getClass();
        k81Var.getClass();
        vz0.d();
        return i81.b(k81Var, new AnonymousClass1(iServiceComponent, str));
    }

    public static /* synthetic */ g81 inject$default(IServiceComponent iServiceComponent, String str, k81 k81Var, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "";
        }
        if ((i & 2) != 0) {
            k81Var = k81.c;
        }
        iServiceComponent.getClass();
        str.getClass();
        k81Var.getClass();
        vz0.d();
        return i81.b(k81Var, new AnonymousClass1(iServiceComponent, str));
    }
}
