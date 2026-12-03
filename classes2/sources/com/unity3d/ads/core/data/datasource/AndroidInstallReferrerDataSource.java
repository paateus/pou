package com.unity3d.ads.core.data.datasource;

import android.content.Context;
import com.android.installreferrer.api.InstallReferrerClient;
import com.android.installreferrer.api.InstallReferrerStateListener;
import com.google.protobuf.ByteString;
import com.unity3d.ads.MediationInfo;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.domain.SendDiagnosticEvent;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.bn0;
import defpackage.bo;
import defpackage.d50;
import defpackage.dw2;
import defpackage.fw2;
import defpackage.j03;
import defpackage.l32;
import defpackage.lt2;
import defpackage.n32;
import defpackage.o20;
import defpackage.r10;
import defpackage.r40;
import defpackage.s10;
import defpackage.s80;
import defpackage.t40;
import defpackage.u80;
import defpackage.wz0;
import defpackage.xp;
import defpackage.xz0;
import defpackage.zp;
import gatewayprotocol.v1.InitializationRequestOuterClass;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class AndroidInstallReferrerDataSource implements InstallReferrerDataSource {
    public static final Companion Companion = new Companion(null);
    private static final long TIME_OUT_MS = 500;
    private final Context appContext;
    private final o20 scope;
    private final SendDiagnosticEvent sendDiagnosticEvent;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.core.data.datasource.AndroidInstallReferrerDataSource", f = "AndroidInstallReferrerDataSource.kt", l = {35}, m = "invoke")
    /* renamed from: com.unity3d.ads.core.data.datasource.AndroidInstallReferrerDataSource$invoke$1, reason: invalid class name */
    public static final class AnonymousClass1 extends s10 {
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(r10 r10Var) {
            super(r10Var);
        }

        @Override // defpackage.ok
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidInstallReferrerDataSource.this.invoke(this);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.core.data.datasource.AndroidInstallReferrerDataSource$invoke$2", f = "AndroidInstallReferrerDataSource.kt", l = {Sdk.SDKError.Reason.INVALID_ASSET_URL_VALUE}, m = "invokeSuspend")
    /* renamed from: com.unity3d.ads.core.data.datasource.AndroidInstallReferrerDataSource$invoke$2, reason: invalid class name */
    public static final class AnonymousClass2 extends lt2 implements bn0 {
        Object L$0;
        int label;

        public AnonymousClass2(r10 r10Var) {
            super(2, r10Var);
        }

        @Override // defpackage.ok
        public final r10 create(Object obj, r10 r10Var) {
            return AndroidInstallReferrerDataSource.this.new AnonymousClass2(r10Var);
        }

        @Override // defpackage.bn0
        public final Object invoke(o20 o20Var, r10 r10Var) {
            return ((AnonymousClass2) create(o20Var, r10Var)).invokeSuspend(j03.a);
        }

        @Override // defpackage.ok
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objF = xz0.f();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                n32.b(obj);
                return obj;
            }
            n32.b(obj);
            final AndroidInstallReferrerDataSource androidInstallReferrerDataSource = AndroidInstallReferrerDataSource.this;
            this.L$0 = androidInstallReferrerDataSource;
            this.label = 1;
            final zp zpVar = new zp(wz0.c(this), 1);
            zpVar.G();
            try {
                final InstallReferrerClient installReferrerClientBuild = InstallReferrerClient.newBuilder(androidInstallReferrerDataSource.appContext).build();
                installReferrerClientBuild.startConnection(new InstallReferrerStateListener() { // from class: com.unity3d.ads.core.data.datasource.AndroidInstallReferrerDataSource$invoke$2$1$1
                    public void onInstallReferrerServiceDisconnected() {
                        androidInstallReferrerDataSource.onError(zpVar);
                    }

                    public void onInstallReferrerSetupFinished(int i2) {
                        if (i2 != 0) {
                            try {
                                installReferrerClientBuild.endConnection();
                            } catch (Throwable unused) {
                            }
                            androidInstallReferrerDataSource.onError(zpVar);
                        } else {
                            if (bo.d(androidInstallReferrerDataSource.scope, null, null, new AndroidInstallReferrerDataSource$invoke$2$1$1$onInstallReferrerSetupFinished$job$1(installReferrerClientBuild, androidInstallReferrerDataSource, zpVar, null), 3, null).isActive()) {
                                return;
                            }
                            try {
                                installReferrerClientBuild.endConnection();
                            } catch (Throwable unused2) {
                            }
                            androidInstallReferrerDataSource.onError(zpVar);
                        }
                    }
                });
            } catch (Throwable unused) {
                androidInstallReferrerDataSource.onError(zpVar);
            }
            Object objA = zpVar.A();
            if (objA == xz0.f()) {
                t40.c(this);
            }
            return objA == objF ? objF : objA;
        }
    }

    public AndroidInstallReferrerDataSource(Context context, SendDiagnosticEvent sendDiagnosticEvent, o20 o20Var) {
        context.getClass();
        sendDiagnosticEvent.getClass();
        o20Var.getClass();
        this.appContext = context;
        this.sendDiagnosticEvent = sendDiagnosticEvent;
        this.scope = o20Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onError(xp xpVar) {
        Object objB;
        try {
            xpVar.resumeWith(l32.b(null));
            objB = l32.b(j03.a);
        } catch (Throwable th) {
            l32.a aVar = l32.b;
            objB = l32.b(n32.a(th));
        }
        if (l32.h(objB)) {
            SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, "install_referral_fetch_failed", (Double) null, (Map) null, (Map) null, (AdObject) null, (Integer) null, (ByteString) null, (MediationInfo) null, 254, (Object) null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    @Override // com.unity3d.ads.core.data.datasource.InstallReferrerDataSource
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object invoke(r10 r10Var) throws Throwable {
        AnonymousClass1 anonymousClass1;
        if (r10Var instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) r10Var;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(r10Var);
            }
        }
        Object objD = anonymousClass1.result;
        Object objF = xz0.f();
        int i2 = anonymousClass1.label;
        try {
            if (i2 == 0) {
                n32.b(objD);
                s80.a aVar = s80.b;
                long jT = u80.t(500L, w80.d);
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(null);
                anonymousClass1.label = 1;
                objD = fw2.d(jT, anonymousClass2, anonymousClass1);
                if (objD == objF) {
                    return objF;
                }
            } else {
                if (i2 != 1) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                n32.b(objD);
            }
            return (InitializationRequestOuterClass.InstallReferrer) objD;
        } catch (dw2 unused) {
            SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, "install_referral_fetch_timed_out", (Double) null, (Map) null, (Map) null, (AdObject) null, (Integer) null, (ByteString) null, (MediationInfo) null, 254, (Object) null);
            return null;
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
}
