package com.unity3d.ads.core.domain.events;

import com.unity3d.ads.core.data.model.OperationType;
import com.unity3d.ads.core.data.repository.AdRevenueRepository;
import com.unity3d.ads.core.domain.GetRequestPolicy;
import com.unity3d.ads.core.domain.GetUniversalRequestForPayLoad;
import com.unity3d.ads.core.domain.events.AdRevenueObserver;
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
import gatewayprotocol.v1.AdRevenueEventRequestOuterClass;
import gatewayprotocol.v1.UniversalRequestKt;
import gatewayprotocol.v1.UniversalRequestOuterClass;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class AdRevenueObserver {
    private final AdRevenueRepository adRevenueRepository;
    private final GatewayClient gatewayClient;
    private final GetRequestPolicy getRequestPolicy;
    private final GetUniversalRequestForPayLoad getUniversalRequestForPayLoad;
    private final mg1 isRunning;
    private final Logger logger;
    private final o20 scope;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.core.domain.events.AdRevenueObserver$invoke$2", f = "AdRevenueObserver.kt", l = {36, 37}, m = "invokeSuspend")
    /* renamed from: com.unity3d.ads.core.domain.events.AdRevenueObserver$invoke$2, reason: invalid class name */
    public static final class AnonymousClass2 extends lt2 implements bn0 {
        /* synthetic */ Object L$0;
        int label;

        public AnonymousClass2(r10 r10Var) {
            super(2, r10Var);
        }

        @Override // defpackage.ok
        public final r10 create(Object obj, r10 r10Var) {
            AnonymousClass2 anonymousClass2 = AdRevenueObserver.this.new AnonymousClass2(r10Var);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // defpackage.bn0
        public final Object invoke(AdRevenueEventRequestOuterClass.AdRevenueEventRequest adRevenueEventRequest, r10 r10Var) {
            return ((AnonymousClass2) create(adRevenueEventRequest, r10Var)).invokeSuspend(j03.a);
        }

        /* JADX WARN: Can't wrap try/catch for region: R(9:0|2|(1:33)|(2:36|(1:(3:6|28|29)(2:10|11))(1:12))(5:14|34|15|(1:17)|22)|18|19|31|20|(1:(0))) */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x006d, code lost:
        
            if (com.unity3d.ads.gatewayclient.GatewayClient.DefaultImpls.request$default(r3, null, r5, r6, r7, r8, 1, null) == r0) goto L22;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x0070, code lost:
        
            r0 = e;
         */
        @Override // defpackage.ok
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            Exception exc;
            AnonymousClass2 anonymousClass2;
            Object objF = xz0.f();
            int i = this.label;
            if (i == 0) {
                n32.b(obj);
                AdRevenueEventRequestOuterClass.AdRevenueEventRequest adRevenueEventRequest = (AdRevenueEventRequestOuterClass.AdRevenueEventRequest) this.L$0;
                try {
                    UniversalRequestKt universalRequestKt = UniversalRequestKt.INSTANCE;
                    UniversalRequestKt.PayloadKt.Dsl.Companion companion = UniversalRequestKt.PayloadKt.Dsl.Companion;
                    UniversalRequestOuterClass.UniversalRequest.Payload.Builder builderNewBuilder = UniversalRequestOuterClass.UniversalRequest.Payload.newBuilder();
                    builderNewBuilder.getClass();
                    UniversalRequestKt.PayloadKt.Dsl dsl_create = companion._create(builderNewBuilder);
                    dsl_create.setAdRevenueEventRequest(adRevenueEventRequest);
                    UniversalRequestOuterClass.UniversalRequest.Payload payload_build = dsl_create._build();
                    GetUniversalRequestForPayLoad getUniversalRequestForPayLoad = AdRevenueObserver.this.getUniversalRequestForPayLoad;
                    this.label = 1;
                    obj = getUniversalRequestForPayLoad.invoke(payload_build, this);
                    if (obj == objF) {
                    }
                    return objF;
                } catch (Exception e) {
                    e = e;
                    anonymousClass2 = this;
                    exc = e;
                    AdRevenueObserver.this.logger.trace("Unexpected error processing ad revenue event", exc);
                    return j03.a;
                }
            }
            try {
            } catch (Exception e2) {
                exc = e2;
                anonymousClass2 = this;
                AdRevenueObserver.this.logger.trace("Unexpected error processing ad revenue event", exc);
                return j03.a;
            }
            if (i != 1) {
                if (i == 2) {
                    n32.b(obj);
                    return j03.a;
                }
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            n32.b(obj);
            UniversalRequestOuterClass.UniversalRequest universalRequest = (UniversalRequestOuterClass.UniversalRequest) obj;
            GatewayClient gatewayClient = AdRevenueObserver.this.gatewayClient;
            RequestPolicy requestPolicyInvoke = AdRevenueObserver.this.getRequestPolicy.invoke();
            OperationType operationType = OperationType.AD_REVENUE_EVENT;
            this.label = 2;
            anonymousClass2 = this;
        }
    }

    public AdRevenueObserver(GetUniversalRequestForPayLoad getUniversalRequestForPayLoad, o20 o20Var, AdRevenueRepository adRevenueRepository, GatewayClient gatewayClient, GetRequestPolicy getRequestPolicy, Logger logger) {
        getUniversalRequestForPayLoad.getClass();
        o20Var.getClass();
        adRevenueRepository.getClass();
        gatewayClient.getClass();
        getRequestPolicy.getClass();
        logger.getClass();
        this.getUniversalRequestForPayLoad = getUniversalRequestForPayLoad;
        this.scope = o20Var;
        this.adRevenueRepository = adRevenueRepository;
        this.gatewayClient = gatewayClient;
        this.getRequestPolicy = getRequestPolicy;
        this.logger = logger;
        this.isRunning = dq2.a(Boolean.FALSE);
    }

    public static j03 a(AdRevenueObserver adRevenueObserver, Throwable th) {
        adRevenueObserver.isRunning.setValue(Boolean.FALSE);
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
        rh0.x(rh0.C(this.adRevenueRepository.getAdRevenueEvents(), new AnonymousClass2(null)), this.scope).a0(new nm0() { // from class: i3
            @Override // defpackage.nm0
            public final Object invoke(Object obj) {
                return AdRevenueObserver.a(this.a, (Throwable) obj);
            }
        });
    }
}
