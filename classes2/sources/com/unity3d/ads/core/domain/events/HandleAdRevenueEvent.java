package com.unity3d.ads.core.domain.events;

import com.unity3d.ads.core.data.model.AdRevenueData;
import com.unity3d.ads.core.data.model.AdRevenueOrigin;
import com.unity3d.ads.core.data.repository.AdRevenueRepository;
import com.unity3d.ads.core.data.repository.DeviceInfoRepository;
import defpackage.j03;
import defpackage.kg1;
import defpackage.n32;
import defpackage.r10;
import defpackage.r40;
import defpackage.s10;
import defpackage.xz0;
import gatewayprotocol.v1.AdRevenueEventRequestKt;
import gatewayprotocol.v1.AdRevenueEventRequestOuterClass;
import gatewayprotocol.v1.ClientInfoOuterClass;
import gatewayprotocol.v1.StaticDeviceInfoOuterClass;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class HandleAdRevenueEvent {
    private final AdRevenueRepository adRevenueRepository;
    private final DeviceInfoRepository deviceInfoRepository;
    private final GetAdRevenueEventData getAdRevenueEventData;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.core.domain.events.HandleAdRevenueEvent", f = "HandleAdRevenueEvent.kt", l = {26, 32}, m = "invoke")
    /* renamed from: com.unity3d.ads.core.domain.events.HandleAdRevenueEvent$invoke$1, reason: invalid class name */
    public static final class AnonymousClass1 extends s10 {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(r10 r10Var) {
            super(r10Var);
        }

        @Override // defpackage.ok
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HandleAdRevenueEvent.this.invoke(null, null, null, this);
        }
    }

    public HandleAdRevenueEvent(AdRevenueRepository adRevenueRepository, DeviceInfoRepository deviceInfoRepository, GetAdRevenueEventData getAdRevenueEventData) {
        adRevenueRepository.getClass();
        deviceInfoRepository.getClass();
        getAdRevenueEventData.getClass();
        this.adRevenueRepository = adRevenueRepository;
        this.deviceInfoRepository = deviceInfoRepository;
        this.getAdRevenueEventData = getAdRevenueEventData;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x00bc, code lost:
    
        if (r8.emit(r9, r0) == r1) goto L22;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invoke(AdRevenueData adRevenueData, ClientInfoOuterClass.MediationProvider mediationProvider, AdRevenueOrigin adRevenueOrigin, r10 r10Var) throws Throwable {
        AnonymousClass1 anonymousClass1;
        AdRevenueEventRequestKt.Dsl dsl_create;
        Object objStaticDeviceInfo;
        AdRevenueData adRevenueData2;
        ClientInfoOuterClass.MediationProvider mediationProvider2;
        AdRevenueEventRequestKt.Dsl dsl;
        AdRevenueEventRequestKt.Dsl dsl2;
        if (r10Var instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) r10Var;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(r10Var);
            }
        }
        Object obj = anonymousClass1.result;
        Object objF = xz0.f();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            n32.b(obj);
            AdRevenueEventRequestKt.Dsl.Companion companion = AdRevenueEventRequestKt.Dsl.Companion;
            AdRevenueEventRequestOuterClass.AdRevenueEventRequest.Builder builderNewBuilder = AdRevenueEventRequestOuterClass.AdRevenueEventRequest.newBuilder();
            builderNewBuilder.getClass();
            dsl_create = companion._create(builderNewBuilder);
            DeviceInfoRepository deviceInfoRepository = this.deviceInfoRepository;
            anonymousClass1.L$0 = adRevenueData;
            anonymousClass1.L$1 = mediationProvider;
            anonymousClass1.L$2 = adRevenueOrigin;
            anonymousClass1.L$3 = dsl_create;
            anonymousClass1.L$4 = dsl_create;
            anonymousClass1.L$5 = dsl_create;
            anonymousClass1.label = 1;
            objStaticDeviceInfo = deviceInfoRepository.staticDeviceInfo(anonymousClass1);
            if (objStaticDeviceInfo != objF) {
                adRevenueData2 = adRevenueData;
                mediationProvider2 = mediationProvider;
                dsl = dsl_create;
                dsl2 = dsl;
            }
            return objF;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                n32.b(obj);
                return j03.a;
            }
            t72.a("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        dsl = (AdRevenueEventRequestKt.Dsl) anonymousClass1.L$5;
        dsl2 = (AdRevenueEventRequestKt.Dsl) anonymousClass1.L$4;
        AdRevenueEventRequestKt.Dsl dsl3 = (AdRevenueEventRequestKt.Dsl) anonymousClass1.L$3;
        AdRevenueOrigin adRevenueOrigin2 = (AdRevenueOrigin) anonymousClass1.L$2;
        mediationProvider2 = (ClientInfoOuterClass.MediationProvider) anonymousClass1.L$1;
        adRevenueData2 = (AdRevenueData) anonymousClass1.L$0;
        n32.b(obj);
        dsl_create = dsl3;
        adRevenueOrigin = adRevenueOrigin2;
        objStaticDeviceInfo = obj;
        dsl.setStaticDeviceInfo((StaticDeviceInfoOuterClass.StaticDeviceInfo) objStaticDeviceInfo);
        dsl2.setDynamicDeviceInfo(this.deviceInfoRepository.getDynamicDeviceInfo());
        dsl2.setMediationProvider(mediationProvider2);
        dsl2.setAdRevenueOrigin(HandleAdRevenueEventKt.toProto(adRevenueOrigin));
        dsl2.setAdRevenueData(this.getAdRevenueEventData.invoke(adRevenueData2));
        AdRevenueEventRequestOuterClass.AdRevenueEventRequest adRevenueEventRequest_build = dsl_create._build();
        kg1 adRevenueEvents = this.adRevenueRepository.getAdRevenueEvents();
        anonymousClass1.L$0 = null;
        anonymousClass1.L$1 = null;
        anonymousClass1.L$2 = null;
        anonymousClass1.L$3 = null;
        anonymousClass1.L$4 = null;
        anonymousClass1.L$5 = null;
        anonymousClass1.label = 2;
    }
}
