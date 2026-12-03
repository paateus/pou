package com.unity3d.ads.core.data.datasource;

import com.google.protobuf.ByteString;
import com.google.protobuf.kotlin.ByteStringsKt;
import com.unity3d.ads.MediationInfo;
import com.unity3d.ads.UnityAdsInitModuleListener;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.domain.GetInitModuleListeners;
import com.unity3d.ads.core.domain.GetIsModulesInitEnabled;
import com.unity3d.ads.core.domain.SendDiagnosticEvent;
import com.unity3d.ads.core.extensions.ExceptionExtensionsKt;
import com.unity3d.ads.core.extensions.TimeExtensionsKt;
import defpackage.bn0;
import defpackage.cc1;
import defpackage.dc1;
import defpackage.h20;
import defpackage.j03;
import defpackage.l32;
import defpackage.lt2;
import defpackage.n32;
import defpackage.o20;
import defpackage.r10;
import defpackage.r40;
import defpackage.sv;
import defpackage.tv;
import defpackage.xx2;
import defpackage.xz0;
import defpackage.yv2;
import defpackage.zn;
import gatewayprotocol.v1.DiagnosticEventRequestOuterClass;
import gatewayprotocol.v1.ModuleInitParamsKt;
import gatewayprotocol.v1.ModuleInitParamsOuterClass;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class AndroidModuleInitParamsDataSource implements ModuleInitParamsDataSource {
    private final GetInitModuleListeners getInitModuleListeners;
    private final GetIsModulesInitEnabled getIsModulesInitEnabled;
    private final h20 ioDispatcher;
    private final SendDiagnosticEvent sendDiagnosticEvent;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.core.data.datasource.AndroidModuleInitParamsDataSource$invoke$2", f = "AndroidModuleInitParamsDataSource.kt", l = {}, m = "invokeSuspend")
    /* renamed from: com.unity3d.ads.core.data.datasource.AndroidModuleInitParamsDataSource$invoke$2, reason: invalid class name */
    public static final class AnonymousClass2 extends lt2 implements bn0 {
        int label;

        public AnonymousClass2(r10 r10Var) {
            super(2, r10Var);
        }

        @Override // defpackage.ok
        public final r10 create(Object obj, r10 r10Var) {
            return AndroidModuleInitParamsDataSource.this.new AnonymousClass2(r10Var);
        }

        @Override // defpackage.bn0
        public final Object invoke(o20 o20Var, r10 r10Var) {
            return ((AnonymousClass2) create(o20Var, r10Var)).invokeSuspend(j03.a);
        }

        @Override // defpackage.ok
        public final Object invokeSuspend(Object obj) throws Throwable {
            xz0.f();
            if (this.label == 0) {
                n32.b(obj);
                return AndroidModuleInitParamsDataSource.this.collectInitParams();
            }
            t72.a("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    public AndroidModuleInitParamsDataSource(GetInitModuleListeners getInitModuleListeners, SendDiagnosticEvent sendDiagnosticEvent, h20 h20Var, GetIsModulesInitEnabled getIsModulesInitEnabled) {
        getInitModuleListeners.getClass();
        sendDiagnosticEvent.getClass();
        h20Var.getClass();
        getIsModulesInitEnabled.getClass();
        this.getInitModuleListeners = getInitModuleListeners;
        this.sendDiagnosticEvent = sendDiagnosticEvent;
        this.ioDispatcher = h20Var;
        this.getIsModulesInitEnabled = getIsModulesInitEnabled;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<ModuleInitParamsOuterClass.ModuleInitParams> collectInitParams() {
        Object objB;
        Object objB2;
        List listC = sv.c();
        Map<String, ? extends Object> mapI = dc1.i();
        for (UnityAdsInitModuleListener unityAdsInitModuleListener : this.getInitModuleListeners.invoke()) {
            long jB = yv2.a.b();
            try {
                l32.a aVar = l32.b;
                String strModuleName = unityAdsInitModuleListener.moduleName();
                SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_MODULE_INIT_PARAMS_STARTED, (Double) null, cc1.f(xx2.a("module_name", strModuleName)), (Map) null, (AdObject) null, (Integer) null, (ByteString) null, (MediationInfo) null, 250, (Object) null);
                byte[] bArrInitParams = unityAdsInitModuleListener.initParams(mapI);
                if (bArrInitParams != null) {
                    ModuleInitParamsKt.Dsl.Companion companion = ModuleInitParamsKt.Dsl.Companion;
                    ModuleInitParamsOuterClass.ModuleInitParams.Builder builderNewBuilder = ModuleInitParamsOuterClass.ModuleInitParams.newBuilder();
                    builderNewBuilder.getClass();
                    ModuleInitParamsKt.Dsl dsl_create = companion._create(builderNewBuilder);
                    dsl_create.setName(strModuleName);
                    dsl_create.setParams(ByteStringsKt.toByteString(bArrInitParams));
                    dsl_create.setClassName(unityAdsInitModuleListener.getClass().getName());
                    listC.add(dsl_create._build());
                }
                SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_MODULE_INIT_PARAMS_SUCCESS_TIME, Double.valueOf(TimeExtensionsKt.elapsedMillis(yv2.a.a(jB))), cc1.f(xx2.a("module_name", strModuleName)), (Map) null, (AdObject) null, (Integer) null, (ByteString) null, (MediationInfo) null, 248, (Object) null);
                objB = l32.b(j03.a);
            } catch (Throwable th) {
                l32.a aVar2 = l32.b;
                objB = l32.b(n32.a(th));
            }
            Throwable thE = l32.e(objB);
            if (thE != null) {
                try {
                    objB2 = l32.b(unityAdsInitModuleListener.moduleName());
                } catch (Throwable th2) {
                    l32.a aVar3 = l32.b;
                    objB2 = l32.b(n32.a(th2));
                }
                if (l32.g(objB2)) {
                    objB2 = "";
                }
                SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_MODULE_INIT_PARAMS_FAILURE_TIME, Double.valueOf(TimeExtensionsKt.elapsedMillis(yv2.a.a(jB))), dc1.l(xx2.a("module_name", (String) objB2), xx2.a("reason", "uncaught_exception"), xx2.a("reason_debug", ExceptionExtensionsKt.getShortenedStackTrace$default(thE, 0, 1, null))), (Map) null, (AdObject) null, (Integer) null, (ByteString) null, (MediationInfo) null, 248, (Object) null);
            }
        }
        return sv.a(listC);
    }

    @Override // com.unity3d.ads.core.data.datasource.ModuleInitParamsDataSource
    public Object invoke(r10 r10Var) {
        return !this.getIsModulesInitEnabled.invoke() ? tv.l() : zn.g(this.ioDispatcher, new AnonymousClass2(null), r10Var);
    }
}
