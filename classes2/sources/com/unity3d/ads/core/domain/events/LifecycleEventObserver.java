package com.unity3d.ads.core.domain.events;

import com.unity3d.ads.core.data.datasource.LifecycleDataSource;
import com.unity3d.ads.core.data.model.OperationType;
import com.unity3d.ads.core.data.model.exception.UnityAdsNetworkException;
import com.unity3d.ads.core.data.repository.DeviceInfoRepository;
import com.unity3d.ads.core.domain.GetByteStringId;
import com.unity3d.ads.core.domain.GetRequestPolicy;
import com.unity3d.ads.core.domain.GetUniversalRequestForPayLoad;
import com.unity3d.ads.core.domain.events.LifecycleEventObserver;
import com.unity3d.ads.core.log.Logger;
import com.unity3d.ads.gatewayclient.GatewayClient;
import com.unity3d.ads.gatewayclient.RequestPolicy;
import defpackage.bn0;
import defpackage.dq2;
import defpackage.j03;
import defpackage.lt2;
import defpackage.mg1;
import defpackage.n32;
import defpackage.nm0;
import defpackage.o20;
import defpackage.r10;
import defpackage.r40;
import defpackage.rh0;
import defpackage.xz0;
import gatewayprotocol.v1.LifecycleEventRequestKt;
import gatewayprotocol.v1.LifecycleEventRequestOuterClass;
import gatewayprotocol.v1.StaticDeviceInfoOuterClass;
import gatewayprotocol.v1.UniversalRequestKt;
import gatewayprotocol.v1.UniversalRequestOuterClass;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class LifecycleEventObserver {
    private final DeviceInfoRepository deviceInfoRepository;
    private final GatewayClient gatewayClient;
    private final GetByteStringId getByteStringId;
    private final GetRequestPolicy getRequestPolicy;
    private final GetUniversalRequestForPayLoad getUniversalRequestForPayLoad;
    private final mg1 isRunning;
    private final LifecycleDataSource lifecycleDataSource;
    private final Logger logger;
    private final o20 scope;

    public LifecycleEventObserver(GetUniversalRequestForPayLoad getUniversalRequestForPayLoad, o20 o20Var, LifecycleDataSource lifecycleDataSource, DeviceInfoRepository deviceInfoRepository, GatewayClient gatewayClient, GetRequestPolicy getRequestPolicy, GetByteStringId getByteStringId, Logger logger) {
        getUniversalRequestForPayLoad.getClass();
        o20Var.getClass();
        lifecycleDataSource.getClass();
        deviceInfoRepository.getClass();
        gatewayClient.getClass();
        getRequestPolicy.getClass();
        getByteStringId.getClass();
        logger.getClass();
        this.getUniversalRequestForPayLoad = getUniversalRequestForPayLoad;
        this.scope = o20Var;
        this.lifecycleDataSource = lifecycleDataSource;
        this.deviceInfoRepository = deviceInfoRepository;
        this.gatewayClient = gatewayClient;
        this.getRequestPolicy = getRequestPolicy;
        this.getByteStringId = getByteStringId;
        this.logger = logger;
        this.isRunning = dq2.a(Boolean.FALSE);
    }

    public static j03 a(LifecycleEventObserver lifecycleEventObserver, Throwable th) {
        lifecycleEventObserver.isRunning.setValue(Boolean.FALSE);
        return j03.a;
    }

    public final void invoke() {
        Object value;
        Boolean bool;
        mg1 mg1Var = this.isRunning;
        do {
            value = mg1Var.getValue();
            bool = (Boolean) value;
            bool.getClass();
        } while (!mg1Var.a(value, Boolean.TRUE));
        if (bool.booleanValue()) {
            return;
        }
        rh0.x(rh0.C(rh0.l(this.lifecycleDataSource.getAppActive(), 1), new AnonymousClass2(null)), this.scope).a0(new nm0() { // from class: b91
            @Override // defpackage.nm0
            public final Object invoke(Object obj) {
                return LifecycleEventObserver.a(this.a, (Throwable) obj);
            }
        });
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.core.domain.events.LifecycleEventObserver$invoke$2", f = "LifecycleEventObserver.kt", l = {46, 54, 55}, m = "invokeSuspend")
    /* renamed from: com.unity3d.ads.core.domain.events.LifecycleEventObserver$invoke$2, reason: invalid class name */
    public static final class AnonymousClass2 extends lt2 implements bn0 {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        /* synthetic */ boolean Z$0;
        int label;

        public AnonymousClass2(r10 r10Var) {
            super(2, r10Var);
        }

        @Override // defpackage.ok
        public final r10 create(Object obj, r10 r10Var) {
            AnonymousClass2 anonymousClass2 = LifecycleEventObserver.this.new AnonymousClass2(r10Var);
            anonymousClass2.Z$0 = ((Boolean) obj).booleanValue();
            return anonymousClass2;
        }

        public final Object invoke(boolean z, r10 r10Var) {
            return ((AnonymousClass2) create(Boolean.valueOf(z), r10Var)).invokeSuspend(j03.a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:32:0x00e4, code lost:
        
            if (com.unity3d.ads.gatewayclient.GatewayClient.DefaultImpls.request$default(r6, null, r8, r9, r10, r11, 1, null) != r0) goto L35;
         */
        @Override // defpackage.ok
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            AnonymousClass2 anonymousClass2;
            LifecycleEventRequestOuterClass.LifecycleEventType lifecycleEventType;
            LifecycleEventObserver lifecycleEventObserver;
            LifecycleEventRequestKt.Dsl dsl_create;
            LifecycleEventRequestKt.Dsl dsl;
            LifecycleEventRequestKt.Dsl dsl2;
            Object objF = xz0.f();
            int i = this.label;
            try {
            } catch (UnityAdsNetworkException unused) {
                anonymousClass2 = this;
            }
            if (i == 0) {
                n32.b(obj);
                lifecycleEventType = this.Z$0 ? LifecycleEventRequestOuterClass.LifecycleEventType.LIFECYCLE_EVENT_TYPE_FOREGROUND : LifecycleEventRequestOuterClass.LifecycleEventType.LIFECYCLE_EVENT_TYPE_BACKGROUND;
                lifecycleEventObserver = LifecycleEventObserver.this;
                LifecycleEventRequestKt.Dsl.Companion companion = LifecycleEventRequestKt.Dsl.Companion;
                LifecycleEventRequestOuterClass.LifecycleEventRequest.Builder builderNewBuilder = LifecycleEventRequestOuterClass.LifecycleEventRequest.newBuilder();
                builderNewBuilder.getClass();
                dsl_create = companion._create(builderNewBuilder);
                DeviceInfoRepository deviceInfoRepository = lifecycleEventObserver.deviceInfoRepository;
                this.L$0 = lifecycleEventType;
                this.L$1 = lifecycleEventObserver;
                this.L$2 = dsl_create;
                this.L$3 = dsl_create;
                this.L$4 = dsl_create;
                this.label = 1;
                obj = deviceInfoRepository.staticDeviceInfo(this);
                if (obj == objF) {
                    return objF;
                }
                dsl = dsl_create;
                dsl2 = dsl;
            } else if (i == 1) {
                dsl_create = (LifecycleEventRequestKt.Dsl) this.L$4;
                dsl = (LifecycleEventRequestKt.Dsl) this.L$3;
                dsl2 = (LifecycleEventRequestKt.Dsl) this.L$2;
                lifecycleEventObserver = (LifecycleEventObserver) this.L$1;
                lifecycleEventType = (LifecycleEventRequestOuterClass.LifecycleEventType) this.L$0;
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
                UniversalRequestOuterClass.UniversalRequest universalRequest = (UniversalRequestOuterClass.UniversalRequest) obj;
                GatewayClient gatewayClient = LifecycleEventObserver.this.gatewayClient;
                RequestPolicy requestPolicyInvoke = LifecycleEventObserver.this.getRequestPolicy.invoke();
                OperationType operationType = OperationType.LIFECYCLE_EVENT;
                this.label = 3;
                anonymousClass2 = this;
                try {
                } catch (UnityAdsNetworkException unused2) {
                    Logger.DefaultImpls.trace$default(LifecycleEventObserver.this.logger, "Failed to send lifecycle event, likely due to network issues. Event will be dropped.", null, 2, null);
                    return j03.a;
                }
            }
            dsl_create.setStaticDeviceInfo((StaticDeviceInfoOuterClass.StaticDeviceInfo) obj);
            dsl.setDynamicDeviceInfo(lifecycleEventObserver.deviceInfoRepository.getDynamicDeviceInfo());
            dsl.setLifecycleEventType(lifecycleEventType);
            dsl.setEventId(lifecycleEventObserver.getByteStringId.invoke());
            LifecycleEventRequestOuterClass.LifecycleEventRequest lifecycleEventRequest_build = dsl2._build();
            UniversalRequestKt universalRequestKt = UniversalRequestKt.INSTANCE;
            UniversalRequestKt.PayloadKt.Dsl.Companion companion2 = UniversalRequestKt.PayloadKt.Dsl.Companion;
            UniversalRequestOuterClass.UniversalRequest.Payload.Builder builderNewBuilder2 = UniversalRequestOuterClass.UniversalRequest.Payload.newBuilder();
            builderNewBuilder2.getClass();
            UniversalRequestKt.PayloadKt.Dsl dsl_create2 = companion2._create(builderNewBuilder2);
            dsl_create2.setLifecycleEventRequest(lifecycleEventRequest_build);
            UniversalRequestOuterClass.UniversalRequest.Payload payload_build = dsl_create2._build();
            GetUniversalRequestForPayLoad getUniversalRequestForPayLoad = LifecycleEventObserver.this.getUniversalRequestForPayLoad;
            this.L$0 = null;
            this.L$1 = null;
            this.L$2 = null;
            this.L$3 = null;
            this.L$4 = null;
            this.label = 2;
            obj = getUniversalRequestForPayLoad.invoke(payload_build, this);
            if (obj != objF) {
                UniversalRequestOuterClass.UniversalRequest universalRequest2 = (UniversalRequestOuterClass.UniversalRequest) obj;
                GatewayClient gatewayClient2 = LifecycleEventObserver.this.gatewayClient;
                RequestPolicy requestPolicyInvoke2 = LifecycleEventObserver.this.getRequestPolicy.invoke();
                OperationType operationType2 = OperationType.LIFECYCLE_EVENT;
                this.label = 3;
                anonymousClass2 = this;
            }
            return objF;
        }

        @Override // defpackage.bn0
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return invoke(((Boolean) obj).booleanValue(), (r10) obj2);
        }
    }
}
