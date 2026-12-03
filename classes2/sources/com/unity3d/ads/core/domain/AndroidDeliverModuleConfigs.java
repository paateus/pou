package com.unity3d.ads.core.domain;

import com.google.protobuf.ByteString;
import com.unity3d.ads.MediationInfo;
import com.unity3d.ads.UnityAdsInitModuleListener;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.ads.core.domain.SendDiagnosticEvent;
import com.unity3d.ads.core.extensions.ExceptionExtensionsKt;
import com.unity3d.ads.core.extensions.ProtobufExtensionsKt;
import com.unity3d.ads.core.extensions.TimeExtensionsKt;
import defpackage.as2;
import defpackage.bo;
import defpackage.cc1;
import defpackage.dc1;
import defpackage.h20;
import defpackage.j03;
import defpackage.l32;
import defpackage.n32;
import defpackage.o20;
import defpackage.tg1;
import defpackage.xx2;
import defpackage.yv2;
import gatewayprotocol.v1.DiagnosticEventRequestOuterClass;
import gatewayprotocol.v1.InitializationResponseOuterClass;
import gatewayprotocol.v1.ModuleOuterClass;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class AndroidDeliverModuleConfigs implements DeliverModuleConfigs {
    private final GetInitModuleListeners getInitModuleListeners;
    private final GetIsModulesInitEnabled getIsModulesInitEnabled;
    private final h20 ioDispatcher;
    private final ConcurrentHashMap<UnityAdsInitModuleListener, ng1> listenerLocks;
    private final o20 scope;
    private final SendDiagnosticEvent sendDiagnosticEvent;
    private final SessionRepository sessionRepository;

    public AndroidDeliverModuleConfigs(GetInitModuleListeners getInitModuleListeners, SessionRepository sessionRepository, SendDiagnosticEvent sendDiagnosticEvent, o20 o20Var, h20 h20Var, GetIsModulesInitEnabled getIsModulesInitEnabled) {
        getInitModuleListeners.getClass();
        sessionRepository.getClass();
        sendDiagnosticEvent.getClass();
        o20Var.getClass();
        h20Var.getClass();
        getIsModulesInitEnabled.getClass();
        this.getInitModuleListeners = getInitModuleListeners;
        this.sessionRepository = sessionRepository;
        this.sendDiagnosticEvent = sendDiagnosticEvent;
        this.scope = o20Var;
        this.ioDispatcher = h20Var;
        this.getIsModulesInitEnabled = getIsModulesInitEnabled;
        this.listenerLocks = new ConcurrentHashMap<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00bd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void deliver(UnityAdsInitModuleListener unityAdsInitModuleListener, InitializationResponseOuterClass.InitializationResponse initializationResponse, Map<String, ? extends Object> map) {
        String strModuleName;
        Throwable th;
        boolean z;
        String message;
        Object next;
        long jB = yv2.a.b();
        try {
            strModuleName = unityAdsInitModuleListener.moduleName();
            try {
                sendModuleDiagnostic$default(this, DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_MODULE_INIT_STARTED, strModuleName, null, null, null, 28, null);
                List<ModuleOuterClass.Module> modulesList = initializationResponse.getModulesList();
                modulesList.getClass();
                Iterator<T> it = modulesList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    } else {
                        next = it.next();
                        if (as2.z(((ModuleOuterClass.Module) next).getName(), strModuleName, true)) {
                            break;
                        }
                    }
                }
                ModuleOuterClass.Module module = (ModuleOuterClass.Module) next;
                ByteString config = module != null ? module.getConfig() : null;
                try {
                    if (config != null && !config.isEmpty()) {
                        byte[] byteArray = config.toByteArray();
                        byteArray.getClass();
                        unityAdsInitModuleListener.onSuccess(byteArray, map);
                        sendModuleDiagnostic$default(this, DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_MODULE_INIT_SUCCESS, strModuleName, Double.valueOf(TimeExtensionsKt.elapsedMillis(yv2.a.a(jB))), null, null, 24, null);
                        return;
                    }
                    String str = "no config for " + strModuleName;
                    unityAdsInitModuleListener.onFailure(str, 2);
                    sendModuleDiagnostic(DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_MODULE_INIT_FAILURE, strModuleName, Double.valueOf(TimeExtensionsKt.elapsedMillis(yv2.a.a(jB))), "no_config", str);
                } catch (Throwable th2) {
                    th = th2;
                    z = true;
                    String str2 = strModuleName;
                    message = th.getMessage();
                    if (message == null) {
                        message = "module init failed";
                    }
                    if (!z) {
                        try {
                            l32.a aVar = l32.b;
                            unityAdsInitModuleListener.onFailure(message, 3);
                            l32.b(j03.a);
                        } catch (Throwable th3) {
                            l32.a aVar2 = l32.b;
                            l32.b(n32.a(th3));
                        }
                    }
                    sendModuleDiagnostic(DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_MODULE_INIT_FAILURE, str2, Double.valueOf(TimeExtensionsKt.elapsedMillis(yv2.a.a(jB))), "uncaught_exception", ExceptionExtensionsKt.getShortenedStackTrace$default(th, 0, 1, null));
                }
            } catch (Throwable th4) {
                th = th4;
                th = th;
                z = false;
                String str22 = strModuleName;
                message = th.getMessage();
                if (message == null) {
                }
                if (!z) {
                }
                sendModuleDiagnostic(DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_MODULE_INIT_FAILURE, str22, Double.valueOf(TimeExtensionsKt.elapsedMillis(yv2.a.a(jB))), "uncaught_exception", ExceptionExtensionsKt.getShortenedStackTrace$default(th, 0, 1, null));
            }
        } catch (Throwable th5) {
            th = th5;
            strModuleName = "";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fail(UnityAdsInitModuleListener unityAdsInitModuleListener, String str) {
        Object objB;
        try {
            l32.a aVar = l32.b;
            unityAdsInitModuleListener.onFailure(str, 1);
            l32.b(j03.a);
        } catch (Throwable th) {
            l32.a aVar2 = l32.b;
            l32.b(n32.a(th));
        }
        try {
            objB = l32.b(unityAdsInitModuleListener.moduleName());
        } catch (Throwable th2) {
            l32.a aVar3 = l32.b;
            objB = l32.b(n32.a(th2));
        }
        if (l32.g(objB)) {
            objB = "unknown";
        }
        sendModuleDiagnostic$default(this, DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_MODULE_INIT_FAILURE, (String) objB, null, "failed", str, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ng1 lockFor(UnityAdsInitModuleListener unityAdsInitModuleListener) {
        ng1 ng1VarPutIfAbsent;
        ConcurrentHashMap<UnityAdsInitModuleListener, ng1> concurrentHashMap = this.listenerLocks;
        ng1 ng1VarB = concurrentHashMap.get(unityAdsInitModuleListener);
        if (ng1VarB == null && (ng1VarPutIfAbsent = concurrentHashMap.putIfAbsent(unityAdsInitModuleListener, (ng1VarB = tg1.b(false, 1, null)))) != null) {
            ng1VarB = ng1VarPutIfAbsent;
        }
        ng1VarB.getClass();
        return ng1VarB;
    }

    private final void sendModuleDiagnostic(DiagnosticEventRequestOuterClass.DiagnosticEventType diagnosticEventType, String str, Double d, String str2, String str3) {
        SendDiagnosticEvent sendDiagnosticEvent = this.sendDiagnosticEvent;
        Map mapC = cc1.c();
        mapC.put("module_name", str);
        if (str2 != null) {
        }
        if (str3 != null) {
            mapC.put("reason_debug", str3);
        }
        j03 j03Var = j03.a;
        SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent, diagnosticEventType, d, cc1.b(mapC), (Map) null, (AdObject) null, (Integer) null, (ByteString) null, (MediationInfo) null, 248, (Object) null);
    }

    public static /* synthetic */ void sendModuleDiagnostic$default(AndroidDeliverModuleConfigs androidDeliverModuleConfigs, DiagnosticEventRequestOuterClass.DiagnosticEventType diagnosticEventType, String str, Double d, String str2, String str3, int i, Object obj) {
        if ((i & 4) != 0) {
            d = null;
        }
        if ((i & 8) != 0) {
            str2 = null;
        }
        if ((i & 16) != 0) {
            str3 = null;
        }
        androidDeliverModuleConfigs.sendModuleDiagnostic(diagnosticEventType, str, d, str2, str3);
    }

    private final Map<String, Object> sessionExtras() {
        Object objB;
        try {
            l32.a aVar = l32.b;
            objB = l32.b(dc1.l(xx2.a("sessionId", ProtobufExtensionsKt.toUUID(this.sessionRepository.getSessionId()).toString()), xx2.a("sessionToken", this.sessionRepository.getSessionToken().toByteArray())));
        } catch (Throwable th) {
            l32.a aVar2 = l32.b;
            objB = l32.b(n32.a(th));
        }
        Map mapI = dc1.i();
        if (l32.g(objB)) {
            objB = mapI;
        }
        return (Map) objB;
    }

    @Override // com.unity3d.ads.core.domain.DeliverModuleConfigs
    public void invoke(InitializationResponseOuterClass.InitializationResponse initializationResponse) {
        initializationResponse.getClass();
        if (this.getIsModulesInitEnabled.invoke()) {
            List<UnityAdsInitModuleListener> listInvoke = this.getInitModuleListeners.invoke();
            if (listInvoke.isEmpty()) {
                return;
            }
            Map<String, Object> mapSessionExtras = sessionExtras();
            Iterator<T> it = listInvoke.iterator();
            while (it.hasNext()) {
                bo.d(this.scope, this.ioDispatcher, null, new AndroidDeliverModuleConfigs$invoke$1$1(this, (UnityAdsInitModuleListener) it.next(), initializationResponse, mapSessionExtras, null), 2, null);
            }
        }
    }

    @Override // com.unity3d.ads.core.domain.DeliverModuleConfigs
    public void notifyFailure(String str) {
        str.getClass();
        if (this.getIsModulesInitEnabled.invoke()) {
            List<UnityAdsInitModuleListener> listInvoke = this.getInitModuleListeners.invoke();
            if (listInvoke.isEmpty()) {
                return;
            }
            Iterator<T> it = listInvoke.iterator();
            while (it.hasNext()) {
                bo.d(this.scope, this.ioDispatcher, null, new AndroidDeliverModuleConfigs$notifyFailure$1$1(this, (UnityAdsInitModuleListener) it.next(), str, null), 2, null);
            }
        }
    }
}
