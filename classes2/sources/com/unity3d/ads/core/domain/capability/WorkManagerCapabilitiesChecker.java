package com.unity3d.ads.core.domain.capability;

import android.content.ComponentName;
import android.content.Context;
import defpackage.d50;
import defpackage.l32;
import defpackage.n32;
import defpackage.nm0;
import defpackage.nn0;
import defpackage.sv;
import gatewayprotocol.v1.InitializationRequestOuterClass;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class WorkManagerCapabilitiesChecker implements CapabilitiesChecker {
    public static final Companion Companion = new Companion(null);
    private static final int NO_MATCH_FLAGS = 0;
    public static final String STARTUP_PROVIDER_CLASS = "androidx.startup.InitializationProvider";
    public static final String WORK_DATABASE_IMPL = "androidx.work.impl.WorkDatabase_Impl";
    public static final String WORK_MANAGER = "androidx.work.WorkManager";
    private final Context context;
    private final nm0 isClassPresent;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    /* renamed from: com.unity3d.ads.core.domain.capability.WorkManagerCapabilitiesChecker$1, reason: invalid class name */
    public /* synthetic */ class AnonymousClass1 extends nn0 implements nm0 {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        public AnonymousClass1() {
            super(1, CapabilitiesCheckerKt.class, "isClassResolvable", "isClassResolvable(Ljava/lang/String;)Z", 1);
        }

        @Override // defpackage.nm0
        public final Boolean invoke(String str) {
            str.getClass();
            return Boolean.valueOf(CapabilitiesCheckerKt.isClassResolvable(str));
        }
    }

    public WorkManagerCapabilitiesChecker(Context context, nm0 nm0Var) {
        context.getClass();
        nm0Var.getClass();
        this.context = context;
        this.isClassPresent = nm0Var;
    }

    private final boolean isStartupProviderRegistered() {
        Object objB;
        try {
            l32.a aVar = l32.b;
            objB = l32.b(this.context.getPackageManager().getProviderInfo(new ComponentName(this.context.getPackageName(), STARTUP_PROVIDER_CLASS), 0));
        } catch (Throwable th) {
            l32.a aVar2 = l32.b;
            objB = l32.b(n32.a(th));
        }
        return l32.h(objB);
    }

    @Override // com.unity3d.ads.core.domain.capability.CapabilitiesChecker
    public List<InitializationRequestOuterClass.QuickCapabilities.Android.Capability> invoke() {
        List listC = sv.c();
        if (((Boolean) this.isClassPresent.invoke(WORK_MANAGER)).booleanValue()) {
            listC.add(InitializationRequestOuterClass.QuickCapabilities.Android.Capability.CAPABILITY_WORK_MANAGER);
        }
        if (((Boolean) this.isClassPresent.invoke(WORK_DATABASE_IMPL)).booleanValue()) {
            listC.add(InitializationRequestOuterClass.QuickCapabilities.Android.Capability.CAPABILITY_WORK_MANAGER_DATABASE_IMPL);
        }
        if (isStartupProviderRegistered()) {
            listC.add(InitializationRequestOuterClass.QuickCapabilities.Android.Capability.CAPABILITY_ANDROIDX_STARTUP_PROVIDER);
        }
        return sv.a(listC);
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class Companion {
        public /* synthetic */ Companion(d50 d50Var) {
            this();
        }

        private Companion() {
        }
    }

    public /* synthetic */ WorkManagerCapabilitiesChecker(Context context, nm0 nm0Var, int i, d50 d50Var) {
        this(context, (i & 2) != 0 ? AnonymousClass1.INSTANCE : nm0Var);
    }
}
