package com.unity3d.ads.core.domain;

import android.content.Context;
import com.google.protobuf.ByteString;
import com.google.protobuf.kotlin.ByteStringsKt;
import com.unity3d.ads.MediationInfo;
import com.unity3d.ads.UnityAdsErrorKt;
import com.unity3d.ads.UnityAdsLoadOptions;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.data.model.LoadAdType;
import com.unity3d.ads.core.data.model.LoadConfigurationInternal;
import com.unity3d.ads.core.data.model.LoadResult;
import com.unity3d.ads.core.data.model.OperationType;
import com.unity3d.ads.core.data.model.exception.GatewayException;
import com.unity3d.ads.core.data.model.exception.NetworkTimeoutException;
import com.unity3d.ads.core.data.model.exception.UnityAdsNetworkException;
import com.unity3d.ads.core.data.repository.AdRepository;
import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.ads.core.domain.SendDiagnosticEvent;
import com.unity3d.ads.core.extensions.ErrorExtensionsKt;
import com.unity3d.ads.core.extensions.TimeExtensionsKt;
import com.unity3d.ads.gatewayclient.GatewayClient;
import com.unity3d.ads.gatewayclient.RequestPolicy;
import com.unity3d.services.UnityAdsConstants;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.bn0;
import defpackage.bw2;
import defpackage.fn;
import defpackage.h20;
import defpackage.j03;
import defpackage.l32;
import defpackage.lt2;
import defpackage.n32;
import defpackage.o20;
import defpackage.ok1;
import defpackage.r10;
import defpackage.r40;
import defpackage.s80;
import defpackage.xz0;
import defpackage.yv2;
import defpackage.zn;
import gatewayprotocol.v1.AdFormatOuterClass;
import gatewayprotocol.v1.AdPlayerConfigResponseOuterClass;
import gatewayprotocol.v1.AdRequestOuterClass;
import gatewayprotocol.v1.AdResponseKt;
import gatewayprotocol.v1.AdResponseOuterClass;
import gatewayprotocol.v1.CampaignMetadataOuterClass;
import gatewayprotocol.v1.DiagnosticEventRequestOuterClass;
import gatewayprotocol.v1.ErrorOuterClass;
import gatewayprotocol.v1.HeaderBiddingAdMarkupOuterClass;
import gatewayprotocol.v1.UniversalRequestOuterClass;
import gatewayprotocol.v1.UniversalResponseOuterClass;
import gatewayprotocol.v1.WebviewConfiguration;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class AndroidLoad implements Load {
    private final AdRepository adRepository;
    private final h20 defaultDispatcher;
    private final GatewayClient gatewayClient;
    private final GetAdPlayerConfigRequest getAdPlayerConfigRequest;
    private final GetAdRequest getAdRequest;
    private final GetRequestPolicy getRequestPolicy;
    private final HandleGatewayAdResponse handleGatewayAdResponse;
    private final SendDiagnosticEvent sendDiagnosticEvent;
    private final SessionRepository sessionRepository;
    private final ValidateExtrasSize validateExtrasSize;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.core.domain.AndroidLoad$invoke$2", f = "AndroidLoad.kt", l = {101, Sdk.SDKError.Reason.INVALID_TEMPLATE_URL_VALUE, Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE, Sdk.SDKError.Reason.ASSET_FAILED_MAX_SPACE_EXCEEDED_VALUE, 170}, m = "invokeSuspend")
    /* renamed from: com.unity3d.ads.core.domain.AndroidLoad$invoke$2, reason: invalid class name */
    public static final class AnonymousClass2 extends lt2 implements bn0 {
        final /* synthetic */ AdRequestOuterClass.BannerSize $bannerSize;
        final /* synthetic */ Context $context;
        final /* synthetic */ HeaderBiddingAdMarkupOuterClass.HeaderBiddingAdMarkup $headerBiddingAdMarkup;
        final /* synthetic */ UnityAdsLoadOptions $loadOptions;
        final /* synthetic */ ByteString $opportunityId;
        final /* synthetic */ String $placement;
        int I$0;
        int I$1;
        int I$2;
        long J$0;
        long J$1;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        int label;
        final /* synthetic */ AndroidLoad this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(AdRequestOuterClass.BannerSize bannerSize, UnityAdsLoadOptions unityAdsLoadOptions, AndroidLoad androidLoad, HeaderBiddingAdMarkupOuterClass.HeaderBiddingAdMarkup headerBiddingAdMarkup, ByteString byteString, String str, Context context, r10 r10Var) {
            super(2, r10Var);
            this.$bannerSize = bannerSize;
            this.$loadOptions = unityAdsLoadOptions;
            this.this$0 = androidLoad;
            this.$headerBiddingAdMarkup = headerBiddingAdMarkup;
            this.$opportunityId = byteString;
            this.$placement = str;
            this.$context = context;
        }

        @Override // defpackage.ok
        public final r10 create(Object obj, r10 r10Var) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$bannerSize, this.$loadOptions, this.this$0, this.$headerBiddingAdMarkup, this.$opportunityId, this.$placement, this.$context, r10Var);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // defpackage.bn0
        public final Object invoke(o20 o20Var, r10 r10Var) {
            return ((AnonymousClass2) create(o20Var, r10Var)).invokeSuspend(j03.a);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:107:0x039a  */
        /* JADX WARN: Removed duplicated region for block: B:108:0x039d  */
        /* JADX WARN: Removed duplicated region for block: B:111:0x03af A[Catch: UnityAdsNetworkException -> 0x03b6, TryCatch #6 {UnityAdsNetworkException -> 0x03b6, blocks: (B:169:0x054c, B:173:0x0577, B:175:0x0587, B:177:0x0590, B:179:0x05b4, B:181:0x05cb, B:186:0x05d8, B:187:0x05fd, B:189:0x0662, B:190:0x066c, B:192:0x0679, B:193:0x068a, B:105:0x0374, B:109:0x039f, B:111:0x03af, B:115:0x03bd), top: B:270:0x0012 }] */
        /* JADX WARN: Removed duplicated region for block: B:114:0x03bb  */
        /* JADX WARN: Removed duplicated region for block: B:153:0x04d1  */
        /* JADX WARN: Removed duplicated region for block: B:171:0x0572  */
        /* JADX WARN: Removed duplicated region for block: B:172:0x0575  */
        /* JADX WARN: Removed duplicated region for block: B:175:0x0587 A[Catch: UnityAdsNetworkException -> 0x03b6, TryCatch #6 {UnityAdsNetworkException -> 0x03b6, blocks: (B:169:0x054c, B:173:0x0577, B:175:0x0587, B:177:0x0590, B:179:0x05b4, B:181:0x05cb, B:186:0x05d8, B:187:0x05fd, B:189:0x0662, B:190:0x066c, B:192:0x0679, B:193:0x068a, B:105:0x0374, B:109:0x039f, B:111:0x03af, B:115:0x03bd), top: B:270:0x0012 }] */
        /* JADX WARN: Removed duplicated region for block: B:176:0x058e  */
        /* JADX WARN: Removed duplicated region for block: B:179:0x05b4 A[Catch: UnityAdsNetworkException -> 0x03b6, TryCatch #6 {UnityAdsNetworkException -> 0x03b6, blocks: (B:169:0x054c, B:173:0x0577, B:175:0x0587, B:177:0x0590, B:179:0x05b4, B:181:0x05cb, B:186:0x05d8, B:187:0x05fd, B:189:0x0662, B:190:0x066c, B:192:0x0679, B:193:0x068a, B:105:0x0374, B:109:0x039f, B:111:0x03af, B:115:0x03bd), top: B:270:0x0012 }] */
        /* JADX WARN: Removed duplicated region for block: B:187:0x05fd A[Catch: UnityAdsNetworkException -> 0x03b6, TryCatch #6 {UnityAdsNetworkException -> 0x03b6, blocks: (B:169:0x054c, B:173:0x0577, B:175:0x0587, B:177:0x0590, B:179:0x05b4, B:181:0x05cb, B:186:0x05d8, B:187:0x05fd, B:189:0x0662, B:190:0x066c, B:192:0x0679, B:193:0x068a, B:105:0x0374, B:109:0x039f, B:111:0x03af, B:115:0x03bd), top: B:270:0x0012 }] */
        /* JADX WARN: Removed duplicated region for block: B:197:0x0699  */
        /* JADX WARN: Removed duplicated region for block: B:198:0x069c  */
        /* JADX WARN: Removed duplicated region for block: B:205:0x06c5  */
        /* JADX WARN: Removed duplicated region for block: B:208:0x06ce A[Catch: UnityAdsNetworkException -> 0x06f0, TryCatch #16 {UnityAdsNetworkException -> 0x06f0, blocks: (B:206:0x06c8, B:208:0x06ce, B:210:0x06d8, B:213:0x06f4, B:214:0x06fb, B:217:0x0706, B:218:0x070b), top: B:286:0x06c8 }] */
        /* JADX WARN: Removed duplicated region for block: B:214:0x06fb A[Catch: UnityAdsNetworkException -> 0x06f0, TryCatch #16 {UnityAdsNetworkException -> 0x06f0, blocks: (B:206:0x06c8, B:208:0x06ce, B:210:0x06d8, B:213:0x06f4, B:214:0x06fb, B:217:0x0706, B:218:0x070b), top: B:286:0x06c8 }] */
        /* JADX WARN: Removed duplicated region for block: B:246:0x074c A[ADDED_TO_REGION] */
        /* JADX WARN: Removed duplicated region for block: B:249:0x0764  */
        /* JADX WARN: Removed duplicated region for block: B:250:0x076e  */
        /* JADX WARN: Removed duplicated region for block: B:319:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:320:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:322:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:90:0x02fe  */
        /* JADX WARN: Type inference failed for: r11v19 */
        /* JADX WARN: Type inference failed for: r11v21 */
        /* JADX WARN: Type inference failed for: r11v7, types: [int] */
        /* JADX WARN: Type inference failed for: r13v12, types: [int] */
        /* JADX WARN: Type inference failed for: r15v14 */
        /* JADX WARN: Type inference failed for: r15v18 */
        /* JADX WARN: Type inference failed for: r15v9, types: [int] */
        /* JADX WARN: Type inference failed for: r1v0 */
        /* JADX WARN: Type inference failed for: r1v1 */
        /* JADX WARN: Type inference failed for: r1v18, types: [long] */
        /* JADX WARN: Type inference failed for: r1v2 */
        /* JADX WARN: Type inference failed for: r1v22 */
        /* JADX WARN: Type inference failed for: r1v47 */
        /* JADX WARN: Type inference failed for: r1v49 */
        /* JADX WARN: Type inference failed for: r1v54 */
        /* JADX WARN: Type inference failed for: r1v66 */
        /* JADX WARN: Type inference failed for: r4v5, types: [int] */
        /* JADX WARN: Type inference failed for: r4v9, types: [int] */
        /* JADX WARN: Type inference failed for: r6v0 */
        /* JADX WARN: Type inference failed for: r6v1 */
        /* JADX WARN: Type inference failed for: r6v10 */
        /* JADX WARN: Type inference failed for: r6v13 */
        /* JADX WARN: Type inference failed for: r6v16 */
        /* JADX WARN: Type inference failed for: r6v17 */
        /* JADX WARN: Type inference failed for: r6v2, types: [com.unity3d.ads.core.domain.AndroidLoad] */
        /* JADX WARN: Type inference failed for: r6v21 */
        /* JADX WARN: Type inference failed for: r6v23 */
        /* JADX WARN: Type inference failed for: r6v24 */
        /* JADX WARN: Type inference failed for: r6v27 */
        /* JADX WARN: Type inference failed for: r6v28 */
        /* JADX WARN: Type inference failed for: r6v29 */
        /* JADX WARN: Type inference failed for: r6v30 */
        /* JADX WARN: Type inference failed for: r6v32, types: [com.unity3d.ads.core.domain.AndroidLoad] */
        /* JADX WARN: Type inference failed for: r6v35 */
        /* JADX WARN: Type inference failed for: r6v36 */
        /* JADX WARN: Type inference failed for: r6v39 */
        /* JADX WARN: Type inference failed for: r6v41 */
        /* JADX WARN: Type inference failed for: r6v46 */
        /* JADX WARN: Type inference failed for: r6v52 */
        /* JADX WARN: Type inference failed for: r6v53 */
        /* JADX WARN: Type inference failed for: r6v7 */
        /* JADX WARN: Type inference failed for: r8v1 */
        /* JADX WARN: Type inference failed for: r8v14, types: [int] */
        /* JADX WARN: Type inference failed for: r8v17 */
        /* JADX WARN: Type inference failed for: r9v21 */
        /* JADX WARN: Type inference failed for: r9v3 */
        /* JADX WARN: Type inference failed for: r9v9, types: [int] */
        @Override // defpackage.ok
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            boolean z;
            int i;
            long jB;
            Object objHandleGatewayException;
            int i2;
            boolean z2;
            Object failure;
            String str;
            String str2;
            ?? r8;
            AdObject adObject;
            String str3;
            ByteString byteString;
            int i3;
            DiagnosticEventRequestOuterClass.DiagnosticAdType diagnosticAdType;
            Object objInvoke;
            Object obj2;
            AndroidLoad androidLoad;
            Context context;
            UnityAdsLoadOptions unityAdsLoadOptions;
            long j;
            int i4;
            long j2;
            int i5;
            ?? r11;
            AdObject adObject2;
            DiagnosticEventRequestOuterClass.DiagnosticAdType diagnosticAdType2;
            UnityAdsLoadOptions unityAdsLoadOptions2;
            String str4;
            ByteString byteString2;
            Context context2;
            UnityAdsLoadOptions unityAdsLoadOptions3;
            ByteString byteString3;
            boolean z3;
            int i6;
            Object obj3;
            boolean z4;
            Object objRequest$default;
            AndroidLoad androidLoad2;
            UnityAdsLoadOptions unityAdsLoadOptions4;
            Object objInvoke2;
            ?? r9;
            String str5;
            HeaderBiddingAdMarkupOuterClass.HeaderBiddingAdMarkup headerBiddingAdMarkup;
            AdObject adObject3;
            ByteString byteString4;
            AndroidLoad androidLoad3;
            int i7;
            Context context3;
            DiagnosticEventRequestOuterClass.DiagnosticAdType diagnosticAdType3;
            long j3;
            int i8;
            int i9;
            ?? r15;
            Context context4;
            String str6;
            ByteString byteString5;
            long j4;
            DiagnosticEventRequestOuterClass.DiagnosticAdType diagnosticAdType4;
            UnityAdsLoadOptions unityAdsLoadOptions5;
            HeaderBiddingAdMarkupOuterClass.HeaderBiddingAdMarkup headerBiddingAdMarkup2;
            boolean z5;
            Object objRequest$default2;
            AndroidLoad androidLoad4;
            AdObject adObject4;
            long j5;
            ByteString byteString6;
            Object objInvoke3;
            Object objB;
            AndroidLoad androidLoad5;
            AdObject adObject5;
            boolean z6;
            UniversalResponseOuterClass.UniversalResponse universalResponse;
            AdResponseOuterClass.AdResponse adResponse_build;
            String loadErrorMsg;
            long j6;
            long jB2;
            Context context5;
            String str7;
            ByteString byteString7;
            HeaderBiddingAdMarkupOuterClass.HeaderBiddingAdMarkup headerBiddingAdMarkup3;
            Object obj4;
            boolean z7;
            Object objB2;
            AndroidLoad androidLoad6;
            AdObject adObject6;
            boolean z8;
            Object obj5;
            Object failure2;
            AndroidLoad androidLoad7;
            boolean z9;
            int i10;
            AndroidLoad androidLoad8;
            ?? r13;
            boolean z10;
            AnonymousClass2 anonymousClass2;
            boolean z11;
            long jB3;
            long j7;
            Object obj6;
            Context context6;
            AndroidLoad androidLoad9;
            Object obj7;
            int i11;
            Object obj8;
            GetAdPlayerConfigRequest getAdPlayerConfigRequest;
            ByteString configurationToken;
            AdFormatOuterClass.AdFormat adFormat;
            LoadConfigurationInternal loadConfigurationInternal;
            AnonymousClass2 anonymousClass22 = this;
            Object objF = xz0.f();
            int i12 = anonymousClass22.label;
            ?? r1 = 3;
            ?? r6 = 2;
            try {
            } catch (UnityAdsNetworkException e) {
                e = e;
                r1 = 2;
                r6 = objF;
            }
            if (i12 != 0) {
                try {
                } catch (UnityAdsNetworkException e2) {
                    e = e2;
                }
                if (i12 == 1) {
                    int i13 = anonymousClass22.I$2;
                    long j8 = anonymousClass22.J$0;
                    int i14 = anonymousClass22.I$1;
                    int i15 = anonymousClass22.I$0;
                    AdObject adObject7 = (AdObject) anonymousClass22.L$7;
                    DiagnosticEventRequestOuterClass.DiagnosticAdType diagnosticAdType5 = (DiagnosticEventRequestOuterClass.DiagnosticAdType) anonymousClass22.L$6;
                    Context context7 = (Context) anonymousClass22.L$4;
                    UnityAdsLoadOptions unityAdsLoadOptions6 = (UnityAdsLoadOptions) anonymousClass22.L$3;
                    String str8 = (String) anonymousClass22.L$2;
                    ByteString byteString8 = (ByteString) anonymousClass22.L$1;
                    AndroidLoad androidLoad10 = (AndroidLoad) anonymousClass22.L$0;
                    n32.b(obj);
                    str = "native_load_config_failure_time";
                    str2 = "native_load_config_success_time";
                    r8 = i15;
                    adObject = adObject7;
                    str3 = str8;
                    byteString = byteString8;
                    i3 = i13;
                    diagnosticAdType = diagnosticAdType5;
                    objInvoke = obj;
                    i2 = i14;
                    obj2 = objF;
                    androidLoad = androidLoad10;
                    context = context7;
                    unityAdsLoadOptions = unityAdsLoadOptions6;
                    jB = j8;
                    try {
                        UniversalRequestOuterClass.UniversalRequest universalRequest = (UniversalRequestOuterClass.UniversalRequest) objInvoke;
                        RequestPolicy requestPolicyInvoke = androidLoad.getRequestPolicy.invoke();
                        byteString3 = byteString;
                        jB3 = yv2.a.b();
                        try {
                            l32.a aVar = l32.b;
                            GatewayClient gatewayClient = androidLoad.gatewayClient;
                            OperationType operationType = OperationType.LOAD;
                            anonymousClass22.L$0 = androidLoad;
                            obj6 = obj2;
                            try {
                                anonymousClass22.L$1 = byteString3;
                                anonymousClass22.L$2 = str3;
                                anonymousClass22.L$3 = unityAdsLoadOptions;
                                anonymousClass22.L$4 = context;
                                anonymousClass22.L$5 = diagnosticAdType;
                                anonymousClass22.L$6 = adObject;
                                context6 = context;
                                try {
                                    anonymousClass22.L$7 = null;
                                    anonymousClass22.I$0 = r8;
                                    anonymousClass22.I$1 = i2;
                                    anonymousClass22.J$0 = jB;
                                    anonymousClass22.I$2 = i3;
                                    anonymousClass22.J$1 = jB3;
                                    anonymousClass22.label = 2;
                                    j7 = jB3;
                                    unityAdsLoadOptions3 = unityAdsLoadOptions;
                                    i6 = i3;
                                    context2 = context6;
                                    obj3 = obj6;
                                    z3 = true;
                                    byteString3 = byteString3;
                                    str4 = str3;
                                    try {
                                        objRequest$default = GatewayClient.DefaultImpls.request$default(gatewayClient, null, universalRequest, requestPolicyInvoke, operationType, anonymousClass22, 1, null);
                                    } catch (Throwable th) {
                                        th = th;
                                        z4 = r8;
                                        r6 = androidLoad;
                                        i = i2;
                                        j = j7;
                                        l32.a aVar2 = l32.b;
                                        objB2 = l32.b(n32.a(th));
                                        androidLoad6 = r6;
                                        adObject6 = adObject;
                                        j2 = jB;
                                        diagnosticAdType2 = diagnosticAdType;
                                        unityAdsLoadOptions2 = unityAdsLoadOptions3;
                                        z11 = z4;
                                        bw2 bw2Var = new bw2(l32.a(objB2), yv2.a.f(j), null);
                                        Object objJ = ((l32) bw2Var.a()).j();
                                        long jB4 = bw2Var.b();
                                        SendDiagnosticEvent sendDiagnosticEvent = androidLoad6.sendDiagnosticEvent;
                                        if (l32.h(objJ)) {
                                        }
                                        Double dB = fn.b(s80.R(jB4, w80.d));
                                        Throwable thE = l32.e(objJ);
                                        SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent, str, dB, (Map) null, (Map) null, adObject6, (Integer) null, thE != null ? ErrorExtensionsKt.getErrorTokenOrNull(thE) : null, (MediationInfo) null, 172, (Object) null);
                                        Object objJ2 = ((l32) bw2Var.d()).j();
                                        n32.b(objJ2);
                                        adResponse_build = ((UniversalResponseOuterClass.UniversalResponse) objJ2).getPayload().getAdResponse();
                                        z9 = z11;
                                        androidLoad7 = androidLoad6;
                                        i10 = i;
                                        UnityAdsLoadOptions unityAdsLoadOptions7 = unityAdsLoadOptions2;
                                        byteString6 = byteString3;
                                        AdResponseOuterClass.AdResponse adResponse = adResponse_build;
                                        androidLoad8 = androidLoad7;
                                        j5 = j2;
                                        DiagnosticEventRequestOuterClass.DiagnosticAdType diagnosticAdType6 = diagnosticAdType2;
                                        r13 = z9;
                                        Context context8 = context2;
                                        HandleGatewayAdResponse handleGatewayAdResponse = androidLoad8.handleGatewayAdResponse;
                                        adResponse.getClass();
                                        if (i6 == 0) {
                                        }
                                        anonymousClass22.L$0 = androidLoad8;
                                        anonymousClass22.L$1 = byteString6;
                                        anonymousClass22.L$2 = null;
                                        anonymousClass22.L$3 = null;
                                        anonymousClass22.L$4 = null;
                                        anonymousClass22.L$5 = null;
                                        anonymousClass22.L$6 = null;
                                        anonymousClass22.L$7 = null;
                                        anonymousClass22.L$8 = null;
                                        anonymousClass22.I$0 = r13;
                                        anonymousClass22.I$1 = i10;
                                        anonymousClass22.J$0 = j5;
                                        anonymousClass22.label = 5;
                                        anonymousClass2 = anonymousClass22;
                                        objInvoke3 = handleGatewayAdResponse.invoke(unityAdsLoadOptions7, byteString6, adResponse, context8, str4, diagnosticAdType6, z10, false, anonymousClass2);
                                        anonymousClass22 = anonymousClass2;
                                        if (objInvoke3 != obj3) {
                                        }
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    unityAdsLoadOptions3 = unityAdsLoadOptions;
                                    str4 = str3;
                                    j7 = jB3;
                                    i6 = i3;
                                    context2 = context6;
                                    obj3 = obj6;
                                    z3 = true;
                                    byteString3 = byteString3;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                context2 = context;
                                unityAdsLoadOptions3 = unityAdsLoadOptions;
                                byteString3 = byteString3;
                                str4 = str3;
                                j7 = jB3;
                                i6 = i3;
                                obj3 = obj6;
                                z3 = true;
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            context2 = context;
                            unityAdsLoadOptions3 = unityAdsLoadOptions;
                            str4 = str3;
                            j7 = jB3;
                            i6 = i3;
                            z3 = true;
                            obj3 = obj2;
                        }
                        if (objRequest$default != obj3) {
                            return obj3;
                        }
                        i5 = i2;
                        j2 = jB;
                        diagnosticAdType2 = diagnosticAdType;
                        unityAdsLoadOptions2 = unityAdsLoadOptions3;
                        i4 = i6;
                        byteString2 = byteString3;
                        j = j7;
                        r11 = r8;
                        adObject2 = adObject;
                        androidLoad2 = androidLoad;
                        objB2 = l32.b((UniversalResponseOuterClass.UniversalResponse) objRequest$default);
                        adObject6 = adObject2;
                        byteString3 = byteString2;
                        i6 = i4;
                        i = i5;
                        z11 = r11;
                        androidLoad6 = androidLoad2;
                        bw2 bw2Var2 = new bw2(l32.a(objB2), yv2.a.f(j), null);
                        Object objJ3 = ((l32) bw2Var2.a()).j();
                        long jB42 = bw2Var2.b();
                        SendDiagnosticEvent sendDiagnosticEvent2 = androidLoad6.sendDiagnosticEvent;
                        if (l32.h(objJ3)) {
                        }
                        Double dB2 = fn.b(s80.R(jB42, w80.d));
                        Throwable thE2 = l32.e(objJ3);
                        SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent2, str, dB2, (Map) null, (Map) null, adObject6, (Integer) null, thE2 != null ? ErrorExtensionsKt.getErrorTokenOrNull(thE2) : null, (MediationInfo) null, 172, (Object) null);
                        Object objJ22 = ((l32) bw2Var2.d()).j();
                        n32.b(objJ22);
                        adResponse_build = ((UniversalResponseOuterClass.UniversalResponse) objJ22).getPayload().getAdResponse();
                        z9 = z11;
                        androidLoad7 = androidLoad6;
                        i10 = i;
                        UnityAdsLoadOptions unityAdsLoadOptions72 = unityAdsLoadOptions2;
                        byteString6 = byteString3;
                        AdResponseOuterClass.AdResponse adResponse2 = adResponse_build;
                        androidLoad8 = androidLoad7;
                        j5 = j2;
                        DiagnosticEventRequestOuterClass.DiagnosticAdType diagnosticAdType62 = diagnosticAdType2;
                        r13 = z9;
                        Context context82 = context2;
                        HandleGatewayAdResponse handleGatewayAdResponse2 = androidLoad8.handleGatewayAdResponse;
                        adResponse2.getClass();
                        if (i6 == 0) {
                        }
                        anonymousClass22.L$0 = androidLoad8;
                        anonymousClass22.L$1 = byteString6;
                        anonymousClass22.L$2 = null;
                        anonymousClass22.L$3 = null;
                        anonymousClass22.L$4 = null;
                        anonymousClass22.L$5 = null;
                        anonymousClass22.L$6 = null;
                        anonymousClass22.L$7 = null;
                        anonymousClass22.L$8 = null;
                        anonymousClass22.I$0 = r13;
                        anonymousClass22.I$1 = i10;
                        anonymousClass22.J$0 = j5;
                        anonymousClass22.label = 5;
                        anonymousClass2 = anonymousClass22;
                        objInvoke3 = handleGatewayAdResponse2.invoke(unityAdsLoadOptions72, byteString6, adResponse2, context82, str4, diagnosticAdType62, z10, false, anonymousClass2);
                        anonymousClass22 = anonymousClass2;
                        if (objInvoke3 != obj3) {
                        }
                    } catch (UnityAdsNetworkException e3) {
                        e = e3;
                        z7 = r8;
                        obj4 = androidLoad;
                        r6 = obj4;
                        z4 = z7;
                        i = i2;
                        r1 = jB;
                        z = z4;
                        jB = r1;
                        objHandleGatewayException = r6.handleGatewayException(e);
                        i2 = i;
                        z2 = z;
                        failure = objHandleGatewayException;
                        if (!z2) {
                        }
                        return failure;
                    }
                } else if (i12 == 2) {
                    j = anonymousClass22.J$1;
                    i4 = anonymousClass22.I$2;
                    j2 = anonymousClass22.J$0;
                    i5 = anonymousClass22.I$1;
                    r11 = anonymousClass22.I$0;
                    adObject2 = (AdObject) anonymousClass22.L$6;
                    diagnosticAdType2 = (DiagnosticEventRequestOuterClass.DiagnosticAdType) anonymousClass22.L$5;
                    Context context9 = (Context) anonymousClass22.L$4;
                    unityAdsLoadOptions2 = (UnityAdsLoadOptions) anonymousClass22.L$3;
                    str4 = (String) anonymousClass22.L$2;
                    byteString2 = (ByteString) anonymousClass22.L$1;
                    AndroidLoad androidLoad11 = (AndroidLoad) anonymousClass22.L$0;
                    try {
                        n32.b(obj);
                        objRequest$default = obj;
                        str2 = "native_load_config_success_time";
                        context2 = context9;
                        z3 = true;
                        obj3 = objF;
                        androidLoad2 = androidLoad11;
                        str = "native_load_config_failure_time";
                    } catch (Throwable th5) {
                        th = th5;
                        str2 = "native_load_config_success_time";
                        adObject = adObject2;
                        context2 = context9;
                        unityAdsLoadOptions3 = unityAdsLoadOptions2;
                        byteString3 = byteString2;
                        z3 = true;
                        i6 = i4;
                        i = i5;
                        obj3 = objF;
                        z4 = r11;
                        diagnosticAdType = diagnosticAdType2;
                        jB = j2;
                        r6 = androidLoad11;
                        str = "native_load_config_failure_time";
                        try {
                            l32.a aVar22 = l32.b;
                            objB2 = l32.b(n32.a(th));
                            androidLoad6 = r6;
                            adObject6 = adObject;
                            j2 = jB;
                            diagnosticAdType2 = diagnosticAdType;
                            unityAdsLoadOptions2 = unityAdsLoadOptions3;
                            z11 = z4;
                            bw2 bw2Var22 = new bw2(l32.a(objB2), yv2.a.f(j), null);
                            Object objJ32 = ((l32) bw2Var22.a()).j();
                            long jB422 = bw2Var22.b();
                            SendDiagnosticEvent sendDiagnosticEvent22 = androidLoad6.sendDiagnosticEvent;
                            if (l32.h(objJ32)) {
                            }
                            Double dB22 = fn.b(s80.R(jB422, w80.d));
                            Throwable thE22 = l32.e(objJ32);
                            SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent22, str, dB22, (Map) null, (Map) null, adObject6, (Integer) null, thE22 != null ? ErrorExtensionsKt.getErrorTokenOrNull(thE22) : null, (MediationInfo) null, 172, (Object) null);
                            Object objJ222 = ((l32) bw2Var22.d()).j();
                            n32.b(objJ222);
                            adResponse_build = ((UniversalResponseOuterClass.UniversalResponse) objJ222).getPayload().getAdResponse();
                            z9 = z11;
                            androidLoad7 = androidLoad6;
                            i10 = i;
                            UnityAdsLoadOptions unityAdsLoadOptions722 = unityAdsLoadOptions2;
                            byteString6 = byteString3;
                            AdResponseOuterClass.AdResponse adResponse22 = adResponse_build;
                            androidLoad8 = androidLoad7;
                            j5 = j2;
                            DiagnosticEventRequestOuterClass.DiagnosticAdType diagnosticAdType622 = diagnosticAdType2;
                            r13 = z9;
                            Context context822 = context2;
                            HandleGatewayAdResponse handleGatewayAdResponse22 = androidLoad8.handleGatewayAdResponse;
                            adResponse22.getClass();
                            if (i6 == 0) {
                            }
                            anonymousClass22.L$0 = androidLoad8;
                            anonymousClass22.L$1 = byteString6;
                            anonymousClass22.L$2 = null;
                            anonymousClass22.L$3 = null;
                            anonymousClass22.L$4 = null;
                            anonymousClass22.L$5 = null;
                            anonymousClass22.L$6 = null;
                            anonymousClass22.L$7 = null;
                            anonymousClass22.L$8 = null;
                            anonymousClass22.I$0 = r13;
                            anonymousClass22.I$1 = i10;
                            anonymousClass22.J$0 = j5;
                            anonymousClass22.label = 5;
                            anonymousClass2 = anonymousClass22;
                            objInvoke3 = handleGatewayAdResponse22.invoke(unityAdsLoadOptions722, byteString6, adResponse22, context822, str4, diagnosticAdType622, z10, false, anonymousClass2);
                            anonymousClass22 = anonymousClass2;
                            if (objInvoke3 != obj3) {
                            }
                        } catch (UnityAdsNetworkException e4) {
                            e = e4;
                            r1 = jB;
                            z = z4;
                            jB = r1;
                            objHandleGatewayException = r6.handleGatewayException(e);
                            i2 = i;
                            z2 = z;
                            failure = objHandleGatewayException;
                            if (!z2) {
                            }
                            return failure;
                        }
                    }
                    try {
                        objB2 = l32.b((UniversalResponseOuterClass.UniversalResponse) objRequest$default);
                        adObject6 = adObject2;
                        byteString3 = byteString2;
                        i6 = i4;
                        i = i5;
                        z11 = r11;
                        androidLoad6 = androidLoad2;
                    } catch (Throwable th6) {
                        th = th6;
                        adObject = adObject2;
                        unityAdsLoadOptions3 = unityAdsLoadOptions2;
                        byteString3 = byteString2;
                        i6 = i4;
                        i = i5;
                        z4 = r11;
                        diagnosticAdType = diagnosticAdType2;
                        jB = j2;
                        r6 = androidLoad2;
                        l32.a aVar222 = l32.b;
                        objB2 = l32.b(n32.a(th));
                        androidLoad6 = r6;
                        adObject6 = adObject;
                        j2 = jB;
                        diagnosticAdType2 = diagnosticAdType;
                        unityAdsLoadOptions2 = unityAdsLoadOptions3;
                        z11 = z4;
                        bw2 bw2Var222 = new bw2(l32.a(objB2), yv2.a.f(j), null);
                        Object objJ322 = ((l32) bw2Var222.a()).j();
                        long jB4222 = bw2Var222.b();
                        SendDiagnosticEvent sendDiagnosticEvent222 = androidLoad6.sendDiagnosticEvent;
                        if (l32.h(objJ322)) {
                        }
                        Double dB222 = fn.b(s80.R(jB4222, w80.d));
                        Throwable thE222 = l32.e(objJ322);
                        SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent222, str, dB222, (Map) null, (Map) null, adObject6, (Integer) null, thE222 != null ? ErrorExtensionsKt.getErrorTokenOrNull(thE222) : null, (MediationInfo) null, 172, (Object) null);
                        Object objJ2222 = ((l32) bw2Var222.d()).j();
                        n32.b(objJ2222);
                        adResponse_build = ((UniversalResponseOuterClass.UniversalResponse) objJ2222).getPayload().getAdResponse();
                        z9 = z11;
                        androidLoad7 = androidLoad6;
                        i10 = i;
                        UnityAdsLoadOptions unityAdsLoadOptions7222 = unityAdsLoadOptions2;
                        byteString6 = byteString3;
                        AdResponseOuterClass.AdResponse adResponse222 = adResponse_build;
                        androidLoad8 = androidLoad7;
                        j5 = j2;
                        DiagnosticEventRequestOuterClass.DiagnosticAdType diagnosticAdType6222 = diagnosticAdType2;
                        r13 = z9;
                        Context context8222 = context2;
                        HandleGatewayAdResponse handleGatewayAdResponse222 = androidLoad8.handleGatewayAdResponse;
                        adResponse222.getClass();
                        if (i6 == 0) {
                        }
                        anonymousClass22.L$0 = androidLoad8;
                        anonymousClass22.L$1 = byteString6;
                        anonymousClass22.L$2 = null;
                        anonymousClass22.L$3 = null;
                        anonymousClass22.L$4 = null;
                        anonymousClass22.L$5 = null;
                        anonymousClass22.L$6 = null;
                        anonymousClass22.L$7 = null;
                        anonymousClass22.L$8 = null;
                        anonymousClass22.I$0 = r13;
                        anonymousClass22.I$1 = i10;
                        anonymousClass22.J$0 = j5;
                        anonymousClass22.label = 5;
                        anonymousClass2 = anonymousClass22;
                        objInvoke3 = handleGatewayAdResponse222.invoke(unityAdsLoadOptions7222, byteString6, adResponse222, context8222, str4, diagnosticAdType6222, z10, false, anonymousClass2);
                        anonymousClass22 = anonymousClass2;
                        if (objInvoke3 != obj3) {
                        }
                    }
                    bw2 bw2Var2222 = new bw2(l32.a(objB2), yv2.a.f(j), null);
                    Object objJ3222 = ((l32) bw2Var2222.a()).j();
                    long jB42222 = bw2Var2222.b();
                    SendDiagnosticEvent sendDiagnosticEvent2222 = androidLoad6.sendDiagnosticEvent;
                    String str9 = l32.h(objJ3222) ? str2 : str;
                    Double dB2222 = fn.b(s80.R(jB42222, w80.d));
                    Throwable thE2222 = l32.e(objJ3222);
                    SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent2222, str9, dB2222, (Map) null, (Map) null, adObject6, (Integer) null, thE2222 != null ? ErrorExtensionsKt.getErrorTokenOrNull(thE2222) : null, (MediationInfo) null, 172, (Object) null);
                    Object objJ22222 = ((l32) bw2Var2222.d()).j();
                    n32.b(objJ22222);
                    adResponse_build = ((UniversalResponseOuterClass.UniversalResponse) objJ22222).getPayload().getAdResponse();
                    z9 = z11;
                    androidLoad7 = androidLoad6;
                    i10 = i;
                    UnityAdsLoadOptions unityAdsLoadOptions72222 = unityAdsLoadOptions2;
                    byteString6 = byteString3;
                    AdResponseOuterClass.AdResponse adResponse2222 = adResponse_build;
                    androidLoad8 = androidLoad7;
                    j5 = j2;
                    DiagnosticEventRequestOuterClass.DiagnosticAdType diagnosticAdType62222 = diagnosticAdType2;
                    r13 = z9;
                    Context context82222 = context2;
                    HandleGatewayAdResponse handleGatewayAdResponse2222 = androidLoad8.handleGatewayAdResponse;
                    adResponse2222.getClass();
                    if (i6 == 0) {
                    }
                    anonymousClass22.L$0 = androidLoad8;
                    anonymousClass22.L$1 = byteString6;
                    anonymousClass22.L$2 = null;
                    anonymousClass22.L$3 = null;
                    anonymousClass22.L$4 = null;
                    anonymousClass22.L$5 = null;
                    anonymousClass22.L$6 = null;
                    anonymousClass22.L$7 = null;
                    anonymousClass22.L$8 = null;
                    anonymousClass22.I$0 = r13;
                    anonymousClass22.I$1 = i10;
                    anonymousClass22.J$0 = j5;
                    anonymousClass22.label = 5;
                    anonymousClass2 = anonymousClass22;
                    objInvoke3 = handleGatewayAdResponse2222.invoke(unityAdsLoadOptions72222, byteString6, adResponse2222, context82222, str4, diagnosticAdType62222, z10, false, anonymousClass2);
                    anonymousClass22 = anonymousClass2;
                    if (objInvoke3 != obj3) {
                    }
                } else if (i12 == 3) {
                    int i16 = anonymousClass22.I$2;
                    r1 = anonymousClass22.J$0;
                    i = anonymousClass22.I$1;
                    ?? r4 = anonymousClass22.I$0;
                    AdObject adObject8 = (AdObject) anonymousClass22.L$8;
                    DiagnosticEventRequestOuterClass.DiagnosticAdType diagnosticAdType7 = (DiagnosticEventRequestOuterClass.DiagnosticAdType) anonymousClass22.L$7;
                    Context context10 = (Context) anonymousClass22.L$5;
                    UnityAdsLoadOptions unityAdsLoadOptions8 = (UnityAdsLoadOptions) anonymousClass22.L$4;
                    String str10 = (String) anonymousClass22.L$3;
                    ByteString byteString9 = (ByteString) anonymousClass22.L$2;
                    HeaderBiddingAdMarkupOuterClass.HeaderBiddingAdMarkup headerBiddingAdMarkup4 = (HeaderBiddingAdMarkupOuterClass.HeaderBiddingAdMarkup) anonymousClass22.L$1;
                    AndroidLoad androidLoad12 = (AndroidLoad) anonymousClass22.L$0;
                    try {
                        n32.b(obj);
                        i2 = i;
                        unityAdsLoadOptions4 = unityAdsLoadOptions8;
                        objInvoke2 = obj;
                        str2 = "native_load_config_success_time";
                        z3 = true;
                        r9 = r4;
                        str5 = str10;
                        headerBiddingAdMarkup = headerBiddingAdMarkup4;
                        adObject3 = adObject8;
                        byteString4 = byteString9;
                        obj3 = objF;
                        androidLoad3 = androidLoad12;
                        str = "native_load_config_failure_time";
                        i7 = i16;
                        context3 = context10;
                        jB = r1;
                        diagnosticAdType3 = diagnosticAdType7;
                        try {
                            UniversalRequestOuterClass.UniversalRequest universalRequest2 = (UniversalRequestOuterClass.UniversalRequest) objInvoke2;
                            RequestPolicy requestPolicyInvoke2 = androidLoad3.getRequestPolicy.invoke();
                            j6 = jB;
                        } catch (UnityAdsNetworkException e5) {
                            e = e5;
                            j4 = jB;
                        }
                    } catch (UnityAdsNetworkException e6) {
                        e = e6;
                        r6 = androidLoad12;
                        z = r4;
                        jB = r1;
                        objHandleGatewayException = r6.handleGatewayException(e);
                        i2 = i;
                        z2 = z;
                        failure = objHandleGatewayException;
                        if (!z2) {
                        }
                        return failure;
                    }
                    try {
                        jB2 = yv2.a.b();
                        try {
                            l32.a aVar3 = l32.b;
                            GatewayClient gatewayClient2 = androidLoad3.gatewayClient;
                            OperationType operationType2 = OperationType.LOAD_HEADER_BIDDING;
                            anonymousClass22.L$0 = androidLoad3;
                            anonymousClass22.L$1 = headerBiddingAdMarkup;
                            anonymousClass22.L$2 = byteString4;
                            anonymousClass22.L$3 = str5;
                            anonymousClass22.L$4 = unityAdsLoadOptions4;
                            anonymousClass22.L$5 = context3;
                            anonymousClass22.L$6 = diagnosticAdType3;
                            anonymousClass22.L$7 = adObject3;
                            diagnosticAdType4 = diagnosticAdType3;
                            try {
                                anonymousClass22.L$8 = null;
                                anonymousClass22.I$0 = r9;
                                anonymousClass22.I$1 = i2;
                                context5 = context3;
                                try {
                                    anonymousClass22.J$0 = j6;
                                    anonymousClass22.I$2 = i7;
                                    anonymousClass22.J$1 = jB2;
                                    anonymousClass22.label = 4;
                                    headerBiddingAdMarkup3 = headerBiddingAdMarkup;
                                    byteString7 = byteString4;
                                    str7 = str5;
                                    j4 = j6;
                                    unityAdsLoadOptions5 = unityAdsLoadOptions4;
                                    try {
                                        objRequest$default2 = GatewayClient.DefaultImpls.request$default(gatewayClient2, null, universalRequest2, requestPolicyInvoke2, operationType2, anonymousClass22, 1, null);
                                    } catch (Throwable th7) {
                                        th = th7;
                                        String str11 = str7;
                                        byteString5 = byteString7;
                                        str6 = str11;
                                        z5 = r9;
                                        r6 = androidLoad3;
                                        i = i2;
                                        j3 = jB2;
                                        headerBiddingAdMarkup2 = headerBiddingAdMarkup3;
                                        context4 = context5;
                                        l32.a aVar4 = l32.b;
                                        objB = l32.b(n32.a(th));
                                        androidLoad5 = r6;
                                        adObject5 = adObject3;
                                        j2 = j4;
                                        byteString3 = byteString5;
                                        i6 = i7;
                                        unityAdsLoadOptions2 = unityAdsLoadOptions5;
                                        diagnosticAdType2 = diagnosticAdType4;
                                        z6 = z5;
                                        context2 = context4;
                                        str4 = str6;
                                        bw2 bw2Var3 = new bw2(l32.a(objB), yv2.a.f(j3), null);
                                        Object objJ4 = ((l32) bw2Var3.a()).j();
                                        long jB5 = bw2Var3.b();
                                        SendDiagnosticEvent sendDiagnosticEvent3 = androidLoad5.sendDiagnosticEvent;
                                        if (!l32.h(objJ4)) {
                                        }
                                        Double dB3 = fn.b(s80.R(jB5, w80.d));
                                        Throwable thE3 = l32.e(objJ4);
                                        SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent3, str, dB3, (Map) null, (Map) null, adObject5, (Integer) null, thE3 == null ? ErrorExtensionsKt.getErrorTokenOrNull(thE3) : null, (MediationInfo) null, 172, (Object) null);
                                        Object objJ5 = ((l32) bw2Var3.d()).j();
                                        n32.b(objJ5);
                                        universalResponse = (UniversalResponseOuterClass.UniversalResponse) objJ5;
                                        if (universalResponse.hasError()) {
                                        }
                                    }
                                } catch (Throwable th8) {
                                    th = th8;
                                    j4 = j6;
                                    unityAdsLoadOptions5 = unityAdsLoadOptions4;
                                    str7 = str5;
                                    byteString7 = byteString4;
                                    headerBiddingAdMarkup3 = headerBiddingAdMarkup;
                                }
                            } catch (Throwable th9) {
                                th = th9;
                                context5 = context3;
                                str7 = str5;
                                byteString7 = byteString4;
                                headerBiddingAdMarkup3 = headerBiddingAdMarkup;
                                j4 = j6;
                                unityAdsLoadOptions5 = unityAdsLoadOptions4;
                                String str112 = str7;
                                byteString5 = byteString7;
                                str6 = str112;
                                z5 = r9;
                                r6 = androidLoad3;
                                i = i2;
                                j3 = jB2;
                                headerBiddingAdMarkup2 = headerBiddingAdMarkup3;
                                context4 = context5;
                                l32.a aVar42 = l32.b;
                                objB = l32.b(n32.a(th));
                                androidLoad5 = r6;
                                adObject5 = adObject3;
                                j2 = j4;
                                byteString3 = byteString5;
                                i6 = i7;
                                unityAdsLoadOptions2 = unityAdsLoadOptions5;
                                diagnosticAdType2 = diagnosticAdType4;
                                z6 = z5;
                                context2 = context4;
                                str4 = str6;
                                bw2 bw2Var32 = new bw2(l32.a(objB), yv2.a.f(j3), null);
                                Object objJ42 = ((l32) bw2Var32.a()).j();
                                long jB52 = bw2Var32.b();
                                SendDiagnosticEvent sendDiagnosticEvent32 = androidLoad5.sendDiagnosticEvent;
                                if (!l32.h(objJ42)) {
                                }
                                Double dB32 = fn.b(s80.R(jB52, w80.d));
                                Throwable thE32 = l32.e(objJ42);
                                SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent32, str, dB32, (Map) null, (Map) null, adObject5, (Integer) null, thE32 == null ? ErrorExtensionsKt.getErrorTokenOrNull(thE32) : null, (MediationInfo) null, 172, (Object) null);
                                Object objJ52 = ((l32) bw2Var32.d()).j();
                                n32.b(objJ52);
                                universalResponse = (UniversalResponseOuterClass.UniversalResponse) objJ52;
                                if (universalResponse.hasError()) {
                                }
                            }
                        } catch (Throwable th10) {
                            th = th10;
                            diagnosticAdType4 = diagnosticAdType3;
                        }
                        if (objRequest$default2 != obj3) {
                            return obj3;
                        }
                        byteString5 = byteString7;
                        str6 = str7;
                        i8 = i7;
                        i9 = i2;
                        j3 = jB2;
                        adObject4 = adObject3;
                        j2 = j4;
                        r15 = r9;
                        headerBiddingAdMarkup2 = headerBiddingAdMarkup3;
                        context4 = context5;
                        androidLoad4 = androidLoad3;
                        objB = l32.b((UniversalResponseOuterClass.UniversalResponse) objRequest$default2);
                        adObject5 = adObject4;
                        byteString3 = byteString5;
                        i6 = i8;
                        i = i9;
                        z6 = r15;
                        diagnosticAdType2 = diagnosticAdType4;
                        unityAdsLoadOptions2 = unityAdsLoadOptions5;
                        androidLoad5 = androidLoad4;
                        context2 = context4;
                        str4 = str6;
                        bw2 bw2Var322 = new bw2(l32.a(objB), yv2.a.f(j3), null);
                        Object objJ422 = ((l32) bw2Var322.a()).j();
                        long jB522 = bw2Var322.b();
                        SendDiagnosticEvent sendDiagnosticEvent322 = androidLoad5.sendDiagnosticEvent;
                        if (!l32.h(objJ422)) {
                        }
                        Double dB322 = fn.b(s80.R(jB522, w80.d));
                        Throwable thE322 = l32.e(objJ422);
                        SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent322, str, dB322, (Map) null, (Map) null, adObject5, (Integer) null, thE322 == null ? ErrorExtensionsKt.getErrorTokenOrNull(thE322) : null, (MediationInfo) null, 172, (Object) null);
                        Object objJ522 = ((l32) bw2Var322.d()).j();
                        n32.b(objJ522);
                        universalResponse = (UniversalResponseOuterClass.UniversalResponse) objJ522;
                        if (universalResponse.hasError()) {
                        }
                    } catch (UnityAdsNetworkException e7) {
                        e = e7;
                        j4 = j6;
                        z5 = r9;
                        r6 = androidLoad3;
                        i = i2;
                        r1 = j4;
                        z = z5;
                        jB = r1;
                        objHandleGatewayException = r6.handleGatewayException(e);
                        i2 = i;
                        z2 = z;
                        failure = objHandleGatewayException;
                        if (!z2) {
                        }
                        return failure;
                    }
                } else if (i12 == 4) {
                    j3 = anonymousClass22.J$1;
                    i8 = anonymousClass22.I$2;
                    j2 = anonymousClass22.J$0;
                    i9 = anonymousClass22.I$1;
                    r15 = anonymousClass22.I$0;
                    AdObject adObject9 = (AdObject) anonymousClass22.L$7;
                    DiagnosticEventRequestOuterClass.DiagnosticAdType diagnosticAdType8 = (DiagnosticEventRequestOuterClass.DiagnosticAdType) anonymousClass22.L$6;
                    context4 = (Context) anonymousClass22.L$5;
                    UnityAdsLoadOptions unityAdsLoadOptions9 = (UnityAdsLoadOptions) anonymousClass22.L$4;
                    str6 = (String) anonymousClass22.L$3;
                    byteString5 = (ByteString) anonymousClass22.L$2;
                    HeaderBiddingAdMarkupOuterClass.HeaderBiddingAdMarkup headerBiddingAdMarkup5 = (HeaderBiddingAdMarkupOuterClass.HeaderBiddingAdMarkup) anonymousClass22.L$1;
                    AndroidLoad androidLoad13 = (AndroidLoad) anonymousClass22.L$0;
                    try {
                        n32.b(obj);
                        objRequest$default2 = obj;
                        obj3 = objF;
                        z3 = true;
                        diagnosticAdType4 = diagnosticAdType8;
                        unityAdsLoadOptions5 = unityAdsLoadOptions9;
                        androidLoad4 = androidLoad13;
                        str2 = "native_load_config_success_time";
                        headerBiddingAdMarkup2 = headerBiddingAdMarkup5;
                        str = "native_load_config_failure_time";
                        adObject4 = adObject9;
                        try {
                            objB = l32.b((UniversalResponseOuterClass.UniversalResponse) objRequest$default2);
                            adObject5 = adObject4;
                            byteString3 = byteString5;
                            i6 = i8;
                            i = i9;
                            z6 = r15;
                            diagnosticAdType2 = diagnosticAdType4;
                            unityAdsLoadOptions2 = unityAdsLoadOptions5;
                            androidLoad5 = androidLoad4;
                        } catch (Throwable th11) {
                            th = th11;
                            AdObject adObject10 = adObject4;
                            i7 = i8;
                            i = i9;
                            z5 = r15;
                            adObject3 = adObject10;
                            j4 = j2;
                            r6 = androidLoad4;
                            try {
                                l32.a aVar422 = l32.b;
                                objB = l32.b(n32.a(th));
                                androidLoad5 = r6;
                                adObject5 = adObject3;
                                j2 = j4;
                                byteString3 = byteString5;
                                i6 = i7;
                                unityAdsLoadOptions2 = unityAdsLoadOptions5;
                                diagnosticAdType2 = diagnosticAdType4;
                                z6 = z5;
                                context2 = context4;
                                str4 = str6;
                                bw2 bw2Var3222 = new bw2(l32.a(objB), yv2.a.f(j3), null);
                                Object objJ4222 = ((l32) bw2Var3222.a()).j();
                                long jB5222 = bw2Var3222.b();
                                SendDiagnosticEvent sendDiagnosticEvent3222 = androidLoad5.sendDiagnosticEvent;
                                if (!l32.h(objJ4222)) {
                                }
                                Double dB3222 = fn.b(s80.R(jB5222, w80.d));
                                Throwable thE3222 = l32.e(objJ4222);
                                SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent3222, str, dB3222, (Map) null, (Map) null, adObject5, (Integer) null, thE3222 == null ? ErrorExtensionsKt.getErrorTokenOrNull(thE3222) : null, (MediationInfo) null, 172, (Object) null);
                                Object objJ5222 = ((l32) bw2Var3222.d()).j();
                                n32.b(objJ5222);
                                universalResponse = (UniversalResponseOuterClass.UniversalResponse) objJ5222;
                                if (universalResponse.hasError()) {
                                }
                            } catch (UnityAdsNetworkException e8) {
                                e = e8;
                                r1 = j4;
                                z = z5;
                                jB = r1;
                                objHandleGatewayException = r6.handleGatewayException(e);
                                i2 = i;
                                z2 = z;
                                failure = objHandleGatewayException;
                                if (!z2) {
                                }
                                return failure;
                            }
                        }
                    } catch (Throwable th12) {
                        th = th12;
                        j4 = j2;
                        obj3 = objF;
                        z3 = true;
                        diagnosticAdType4 = diagnosticAdType8;
                        unityAdsLoadOptions5 = unityAdsLoadOptions9;
                        r6 = androidLoad13;
                        str2 = "native_load_config_success_time";
                        headerBiddingAdMarkup2 = headerBiddingAdMarkup5;
                        str = "native_load_config_failure_time";
                        i7 = i8;
                        i = i9;
                        z5 = r15;
                        adObject3 = adObject9;
                        l32.a aVar4222 = l32.b;
                        objB = l32.b(n32.a(th));
                        androidLoad5 = r6;
                        adObject5 = adObject3;
                        j2 = j4;
                        byteString3 = byteString5;
                        i6 = i7;
                        unityAdsLoadOptions2 = unityAdsLoadOptions5;
                        diagnosticAdType2 = diagnosticAdType4;
                        z6 = z5;
                        context2 = context4;
                        str4 = str6;
                        bw2 bw2Var32222 = new bw2(l32.a(objB), yv2.a.f(j3), null);
                        Object objJ42222 = ((l32) bw2Var32222.a()).j();
                        long jB52222 = bw2Var32222.b();
                        SendDiagnosticEvent sendDiagnosticEvent32222 = androidLoad5.sendDiagnosticEvent;
                        if (!l32.h(objJ42222)) {
                        }
                        Double dB32222 = fn.b(s80.R(jB52222, w80.d));
                        Throwable thE32222 = l32.e(objJ42222);
                        SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent32222, str, dB32222, (Map) null, (Map) null, adObject5, (Integer) null, thE32222 == null ? ErrorExtensionsKt.getErrorTokenOrNull(thE32222) : null, (MediationInfo) null, 172, (Object) null);
                        Object objJ52222 = ((l32) bw2Var32222.d()).j();
                        n32.b(objJ52222);
                        universalResponse = (UniversalResponseOuterClass.UniversalResponse) objJ52222;
                        if (universalResponse.hasError()) {
                        }
                    }
                    context2 = context4;
                    str4 = str6;
                    bw2 bw2Var322222 = new bw2(l32.a(objB), yv2.a.f(j3), null);
                    Object objJ422222 = ((l32) bw2Var322222.a()).j();
                    long jB522222 = bw2Var322222.b();
                    SendDiagnosticEvent sendDiagnosticEvent322222 = androidLoad5.sendDiagnosticEvent;
                    String str12 = !l32.h(objJ422222) ? str2 : str;
                    Double dB322222 = fn.b(s80.R(jB522222, w80.d));
                    Throwable thE322222 = l32.e(objJ422222);
                    SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent322222, str12, dB322222, (Map) null, (Map) null, adObject5, (Integer) null, thE322222 == null ? ErrorExtensionsKt.getErrorTokenOrNull(thE322222) : null, (MediationInfo) null, 172, (Object) null);
                    Object objJ522222 = ((l32) bw2Var322222.d()).j();
                    n32.b(objJ522222);
                    universalResponse = (UniversalResponseOuterClass.UniversalResponse) objJ522222;
                    if (universalResponse.hasError()) {
                        AdPlayerConfigResponseOuterClass.AdPlayerConfigResponse adPlayerConfigResponse = universalResponse.getPayload().getAdPlayerConfigResponse();
                        AdResponseKt.Dsl.Companion companion = AdResponseKt.Dsl.Companion;
                        AdResponseOuterClass.AdResponse.Builder builderNewBuilder = AdResponseOuterClass.AdResponse.newBuilder();
                        builderNewBuilder.getClass();
                        AdResponseKt.Dsl dsl_create = companion._create(builderNewBuilder);
                        ByteString adData = headerBiddingAdMarkup2.getAdData();
                        adData.getClass();
                        dsl_create.setAdData(adData);
                        dsl_create.setAdDataVersion(headerBiddingAdMarkup2.getAdDataVersion());
                        ByteString trackingToken = adPlayerConfigResponse.getTrackingToken();
                        trackingToken.getClass();
                        dsl_create.setTrackingToken(trackingToken);
                        ByteString impressionConfiguration = adPlayerConfigResponse.getImpressionConfiguration();
                        impressionConfiguration.getClass();
                        dsl_create.setImpressionConfiguration(impressionConfiguration);
                        dsl_create.setImpressionConfigurationVersion(adPlayerConfigResponse.getImpressionConfigurationVersion());
                        WebviewConfiguration.WebViewConfiguration webviewConfiguration = adPlayerConfigResponse.getWebviewConfiguration();
                        webviewConfiguration.getClass();
                        dsl_create.setWebviewConfiguration(webviewConfiguration);
                        ByteString adDataRefreshToken = adPlayerConfigResponse.getAdDataRefreshToken();
                        adDataRefreshToken.getClass();
                        dsl_create.setAdDataRefreshToken(adDataRefreshToken);
                        CampaignMetadataOuterClass.CampaignMetadata campaignMetadata = adPlayerConfigResponse.getCampaignMetadata();
                        campaignMetadata.getClass();
                        dsl_create.setCampaignMetadata(campaignMetadata);
                        if (adPlayerConfigResponse.hasError()) {
                            ErrorOuterClass.Error error = adPlayerConfigResponse.getError();
                            error.getClass();
                            dsl_create.setError(error);
                        }
                        ByteString adData2 = adPlayerConfigResponse.getAdData();
                        adData2.getClass();
                        if (ByteStringsKt.isNotEmpty(adData2)) {
                            ByteString adData3 = adPlayerConfigResponse.getAdData();
                            adData3.getClass();
                            dsl_create.setAdData(adData3);
                            dsl_create.setAdDataVersion(adPlayerConfigResponse.getAdDataVersion());
                        }
                        adResponse_build = dsl_create._build();
                        z9 = z6;
                        androidLoad7 = androidLoad5;
                        i10 = i;
                        UnityAdsLoadOptions unityAdsLoadOptions722222 = unityAdsLoadOptions2;
                        byteString6 = byteString3;
                        AdResponseOuterClass.AdResponse adResponse22222 = adResponse_build;
                        androidLoad8 = androidLoad7;
                        j5 = j2;
                        DiagnosticEventRequestOuterClass.DiagnosticAdType diagnosticAdType622222 = diagnosticAdType2;
                        r13 = z9;
                        Context context822222 = context2;
                        try {
                            HandleGatewayAdResponse handleGatewayAdResponse22222 = androidLoad8.handleGatewayAdResponse;
                            adResponse22222.getClass();
                            z10 = i6 == 0 ? z3 : false;
                            anonymousClass22.L$0 = androidLoad8;
                            anonymousClass22.L$1 = byteString6;
                            anonymousClass22.L$2 = null;
                            anonymousClass22.L$3 = null;
                            anonymousClass22.L$4 = null;
                            anonymousClass22.L$5 = null;
                            anonymousClass22.L$6 = null;
                            anonymousClass22.L$7 = null;
                            anonymousClass22.L$8 = null;
                            anonymousClass22.I$0 = r13;
                            anonymousClass22.I$1 = i10;
                            anonymousClass22.J$0 = j5;
                            anonymousClass22.label = 5;
                            anonymousClass2 = anonymousClass22;
                        } catch (UnityAdsNetworkException e9) {
                            e = e9;
                        }
                        try {
                            objInvoke3 = handleGatewayAdResponse22222.invoke(unityAdsLoadOptions722222, byteString6, adResponse22222, context822222, str4, diagnosticAdType622222, z10, false, anonymousClass2);
                            anonymousClass22 = anonymousClass2;
                        } catch (UnityAdsNetworkException e10) {
                            e = e10;
                            anonymousClass22 = anonymousClass2;
                            r1 = j5;
                            i = i10;
                            z = r13;
                            r6 = androidLoad8;
                            jB = r1;
                            objHandleGatewayException = r6.handleGatewayException(e);
                            i2 = i;
                            z2 = z;
                            failure = objHandleGatewayException;
                            if (!z2) {
                            }
                            return failure;
                        }
                        if (objInvoke3 != obj3) {
                            return obj3;
                        }
                        i = i10;
                        z8 = r13;
                        r6 = androidLoad8;
                        obj5 = (LoadResult) objInvoke3;
                        if (obj5 instanceof LoadResult.Success) {
                        }
                        jB = j5;
                        objHandleGatewayException = failure2;
                        z2 = z8;
                        i2 = i;
                        failure = objHandleGatewayException;
                    } else {
                        ErrorOuterClass.PublicErrorCode errorCode = universalResponse.getError().getErrorCode();
                        errorCode.getClass();
                        ErrorOuterClass.PublicErrorCode errorCode2 = universalResponse.getError().getErrorCode();
                        if (errorCode2 == null || (loadErrorMsg = UnityAdsErrorKt.getLoadErrorMsg(errorCode2)) == null) {
                            loadErrorMsg = UnityAdsConstants.Messages.MSG_INTERNAL_ERROR;
                        }
                        String str13 = loadErrorMsg;
                        String errorText = universalResponse.getError().getErrorText();
                        ErrorOuterClass.Error error2 = universalResponse.getError();
                        error2.getClass();
                        i2 = i;
                        jB = j2;
                        failure = new LoadResult.Failure(errorCode, str13, null, "gateway", errorText, ErrorExtensionsKt.getErrorTokenOrNull(error2), 4, null);
                        z2 = z6;
                    }
                } else {
                    if (i12 != 5) {
                        t72.a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    long j9 = anonymousClass22.J$0;
                    i = anonymousClass22.I$1;
                    ?? r42 = anonymousClass22.I$0;
                    ByteString byteString10 = (ByteString) anonymousClass22.L$1;
                    AndroidLoad androidLoad14 = (AndroidLoad) anonymousClass22.L$0;
                    n32.b(obj);
                    j5 = j9;
                    byteString6 = byteString10;
                    objInvoke3 = obj;
                    z8 = r42;
                    r6 = androidLoad14;
                    try {
                        obj5 = (LoadResult) objInvoke3;
                        if (obj5 instanceof LoadResult.Success) {
                            boolean z12 = obj5 instanceof LoadResult.Failure;
                            failure2 = obj5;
                            if (!z12) {
                                throw new ok1();
                            }
                        } else {
                            AdObject ad = ((AndroidLoad) r6).adRepository.getAd(byteString6);
                            failure2 = ad == null ? new LoadResult.Failure(ErrorOuterClass.PublicErrorCode.PUBLIC_ERROR_CODE_UNSPECIFIED, LoadResult.MSG_AD_OBJECT, null, "ad_object_not_found", null, null, 52, null) : new LoadResult.Success(ad);
                        }
                        jB = j5;
                        objHandleGatewayException = failure2;
                        z2 = z8;
                        i2 = i;
                    } catch (UnityAdsNetworkException e11) {
                        e = e11;
                        r1 = j5;
                        z = z8;
                        jB = r1;
                        objHandleGatewayException = r6.handleGatewayException(e);
                        i2 = i;
                        z2 = z;
                        failure = objHandleGatewayException;
                        if (!z2) {
                        }
                        return failure;
                    }
                    failure = objHandleGatewayException;
                }
            } else {
                n32.b(obj);
                o20 o20Var = (o20) anonymousClass22.L$0;
                z2 = anonymousClass22.$bannerSize != null;
                LoadConfigurationInternal loadConfigurationInternal2 = anonymousClass22.$loadOptions.loadConfiguration;
                i2 = (loadConfigurationInternal2 != null ? loadConfigurationInternal2.getAdType() : null) == LoadAdType.REWARDED_OFFERS ? 1 : 0;
                jB = yv2.a.b();
                AndroidLoad androidLoad15 = anonymousClass22.this$0;
                HeaderBiddingAdMarkupOuterClass.HeaderBiddingAdMarkup headerBiddingAdMarkup6 = anonymousClass22.$headerBiddingAdMarkup;
                ByteString byteString11 = anonymousClass22.$opportunityId;
                String str14 = anonymousClass22.$placement;
                UnityAdsLoadOptions unityAdsLoadOptions10 = anonymousClass22.$loadOptions;
                AdRequestOuterClass.BannerSize bannerSize = anonymousClass22.$bannerSize;
                Context context11 = anonymousClass22.$context;
                try {
                    try {
                    } catch (UnityAdsNetworkException e12) {
                        e = e12;
                    }
                } catch (UnityAdsNetworkException e13) {
                    e = e13;
                }
                if (androidLoad15.sessionRepository.isSdkInitialized()) {
                    DiagnosticEventRequestOuterClass.DiagnosticAdType diagnosticAdType9 = z2 ? DiagnosticEventRequestOuterClass.DiagnosticAdType.DIAGNOSTIC_AD_TYPE_BANNER : DiagnosticEventRequestOuterClass.DiagnosticAdType.DIAGNOSTIC_AD_TYPE_FULLSCREEN;
                    boolean zIsEmpty = headerBiddingAdMarkup6.getAdData().isEmpty();
                    boolean z13 = !zIsEmpty;
                    try {
                        AdObject tmpAdObject = androidLoad15.getTmpAdObject(byteString11, str14, z13, diagnosticAdType9, unityAdsLoadOptions10);
                        str = "native_load_config_failure_time";
                        str2 = "native_load_config_success_time";
                        try {
                            LoadConfigurationInternal loadConfigurationInternal3 = unityAdsLoadOptions10.loadConfiguration;
                            if (loadConfigurationInternal3 != null) {
                                try {
                                    ValidateExtrasSize validateExtrasSize = androidLoad15.validateExtrasSize;
                                    obj7 = objF;
                                    Map<String, String> extras = loadConfigurationInternal3.getExtras();
                                    i11 = z13 ? 1 : 0;
                                    validateExtrasSize.invoke(extras, "load", tmpAdObject);
                                    j03 j03Var = j03.a;
                                    obj8 = extras;
                                } catch (UnityAdsNetworkException e14) {
                                    e = e14;
                                    androidLoad15 = androidLoad15;
                                    z4 = z2 ? 1 : 0;
                                    r6 = androidLoad15;
                                    i = i2;
                                    r1 = jB;
                                    z = z4;
                                    jB = r1;
                                    objHandleGatewayException = r6.handleGatewayException(e);
                                    i2 = i;
                                    z2 = z;
                                    failure = objHandleGatewayException;
                                    if (!z2) {
                                    }
                                    return failure;
                                }
                            } else {
                                obj7 = objF;
                                i11 = z13 ? 1 : 0;
                                obj8 = objF;
                            }
                            try {
                                if (zIsEmpty) {
                                    if (i2 == 0) {
                                        androidLoad15.incrementLoadRequestCount(z2);
                                    }
                                    try {
                                        GetAdRequest getAdRequest = androidLoad15.getAdRequest;
                                        LoadConfigurationInternal loadConfigurationInternal4 = unityAdsLoadOptions10.loadConfiguration;
                                        anonymousClass22.L$0 = androidLoad15;
                                        anonymousClass22.L$1 = byteString11;
                                        anonymousClass22.L$2 = str14;
                                        anonymousClass22.L$3 = unityAdsLoadOptions10;
                                        anonymousClass22.L$4 = context11;
                                        anonymousClass22.L$5 = o20Var;
                                        anonymousClass22.L$6 = diagnosticAdType9;
                                        anonymousClass22.L$7 = tmpAdObject;
                                        anonymousClass22.I$0 = z2 ? 1 : 0;
                                        anonymousClass22.I$1 = i2;
                                        anonymousClass22.J$0 = jB;
                                        i3 = i11;
                                        anonymousClass22.I$2 = i3;
                                        anonymousClass22.label = 1;
                                        androidLoad = androidLoad15;
                                        objInvoke = getAdRequest.invoke(str14, byteString11, bannerSize, loadConfigurationInternal4, anonymousClass22);
                                        obj2 = obj7;
                                        if (objInvoke == obj2) {
                                            return obj2;
                                        }
                                        boolean z14 = z2 ? 1 : 0;
                                        byteString = byteString11;
                                        unityAdsLoadOptions = unityAdsLoadOptions10;
                                        r8 = z14;
                                        str3 = str14;
                                        context = context11;
                                        diagnosticAdType = diagnosticAdType9;
                                        adObject = tmpAdObject;
                                        UniversalRequestOuterClass.UniversalRequest universalRequest3 = (UniversalRequestOuterClass.UniversalRequest) objInvoke;
                                        RequestPolicy requestPolicyInvoke3 = androidLoad.getRequestPolicy.invoke();
                                        byteString3 = byteString;
                                        jB3 = yv2.a.b();
                                        l32.a aVar5 = l32.b;
                                        GatewayClient gatewayClient3 = androidLoad.gatewayClient;
                                        OperationType operationType3 = OperationType.LOAD;
                                        anonymousClass22.L$0 = androidLoad;
                                        obj6 = obj2;
                                        anonymousClass22.L$1 = byteString3;
                                        anonymousClass22.L$2 = str3;
                                        anonymousClass22.L$3 = unityAdsLoadOptions;
                                        anonymousClass22.L$4 = context;
                                        anonymousClass22.L$5 = diagnosticAdType;
                                        anonymousClass22.L$6 = adObject;
                                        context6 = context;
                                        anonymousClass22.L$7 = null;
                                        anonymousClass22.I$0 = r8;
                                        anonymousClass22.I$1 = i2;
                                        anonymousClass22.J$0 = jB;
                                        anonymousClass22.I$2 = i3;
                                        anonymousClass22.J$1 = jB3;
                                        anonymousClass22.label = 2;
                                        j7 = jB3;
                                        unityAdsLoadOptions3 = unityAdsLoadOptions;
                                        i6 = i3;
                                        context2 = context6;
                                        obj3 = obj6;
                                        z3 = true;
                                        byteString3 = byteString3;
                                        str4 = str3;
                                        objRequest$default = GatewayClient.DefaultImpls.request$default(gatewayClient3, null, universalRequest3, requestPolicyInvoke3, operationType3, anonymousClass22, 1, null);
                                        if (objRequest$default != obj3) {
                                        }
                                    } catch (UnityAdsNetworkException e15) {
                                        e = e15;
                                        obj8 = androidLoad15;
                                        z7 = z2 ? 1 : 0;
                                        obj4 = obj8;
                                        r6 = obj4;
                                        z4 = z7;
                                        i = i2;
                                        r1 = jB;
                                        z = z4;
                                        jB = r1;
                                        objHandleGatewayException = r6.handleGatewayException(e);
                                        i2 = i;
                                        z2 = z;
                                        failure = objHandleGatewayException;
                                        if (!z2) {
                                            anonymousClass22.this$0.sessionRepository.setLastLoadLatency((int) TimeExtensionsKt.elapsedMillis(yv2.a.a(jB)));
                                            if (!(failure instanceof LoadResult.Success)) {
                                            }
                                        }
                                        return failure;
                                    }
                                } else {
                                    int i17 = i11;
                                    obj3 = obj7;
                                    z3 = true;
                                    try {
                                        androidLoad15.incrementLoadRequestAdmCount(z2);
                                        getAdPlayerConfigRequest = androidLoad15.getAdPlayerConfigRequest;
                                        configurationToken = headerBiddingAdMarkup6.getConfigurationToken();
                                        configurationToken.getClass();
                                        adFormat = bannerSize != null ? AdFormatOuterClass.AdFormat.AD_FORMAT_BANNER : null;
                                        loadConfigurationInternal = unityAdsLoadOptions10.loadConfiguration;
                                        anonymousClass22.L$0 = androidLoad15;
                                        androidLoad9 = androidLoad15;
                                        try {
                                            anonymousClass22.L$1 = headerBiddingAdMarkup6;
                                            anonymousClass22.L$2 = byteString11;
                                            anonymousClass22.L$3 = str14;
                                            anonymousClass22.L$4 = unityAdsLoadOptions10;
                                            anonymousClass22.L$5 = context11;
                                            anonymousClass22.L$6 = o20Var;
                                            anonymousClass22.L$7 = diagnosticAdType9;
                                            anonymousClass22.L$8 = tmpAdObject;
                                            anonymousClass22.I$0 = z2 ? 1 : 0;
                                            anonymousClass22.I$1 = i2;
                                            anonymousClass22.J$0 = jB;
                                            anonymousClass22.I$2 = i17;
                                            anonymousClass22.label = 3;
                                        } catch (UnityAdsNetworkException e16) {
                                            e = e16;
                                        }
                                    } catch (UnityAdsNetworkException e17) {
                                        e = e17;
                                        androidLoad9 = androidLoad15;
                                    }
                                    try {
                                        objInvoke2 = getAdPlayerConfigRequest.invoke(str14, byteString11, configurationToken, adFormat, loadConfigurationInternal, anonymousClass22);
                                        anonymousClass22 = anonymousClass22;
                                        if (objInvoke2 == obj3) {
                                            return obj3;
                                        }
                                        str5 = str14;
                                        byteString4 = byteString11;
                                        unityAdsLoadOptions4 = unityAdsLoadOptions10;
                                        diagnosticAdType3 = diagnosticAdType9;
                                        context3 = context11;
                                        adObject3 = tmpAdObject;
                                        i7 = i17;
                                        r9 = z2 ? 1 : 0;
                                        headerBiddingAdMarkup = headerBiddingAdMarkup6;
                                        androidLoad3 = androidLoad9;
                                        UniversalRequestOuterClass.UniversalRequest universalRequest22 = (UniversalRequestOuterClass.UniversalRequest) objInvoke2;
                                        RequestPolicy requestPolicyInvoke22 = androidLoad3.getRequestPolicy.invoke();
                                        j6 = jB;
                                        jB2 = yv2.a.b();
                                        l32.a aVar32 = l32.b;
                                        GatewayClient gatewayClient22 = androidLoad3.gatewayClient;
                                        OperationType operationType22 = OperationType.LOAD_HEADER_BIDDING;
                                        anonymousClass22.L$0 = androidLoad3;
                                        anonymousClass22.L$1 = headerBiddingAdMarkup;
                                        anonymousClass22.L$2 = byteString4;
                                        anonymousClass22.L$3 = str5;
                                        anonymousClass22.L$4 = unityAdsLoadOptions4;
                                        anonymousClass22.L$5 = context3;
                                        anonymousClass22.L$6 = diagnosticAdType3;
                                        anonymousClass22.L$7 = adObject3;
                                        diagnosticAdType4 = diagnosticAdType3;
                                        anonymousClass22.L$8 = null;
                                        anonymousClass22.I$0 = r9;
                                        anonymousClass22.I$1 = i2;
                                        context5 = context3;
                                        anonymousClass22.J$0 = j6;
                                        anonymousClass22.I$2 = i7;
                                        anonymousClass22.J$1 = jB2;
                                        anonymousClass22.label = 4;
                                        headerBiddingAdMarkup3 = headerBiddingAdMarkup;
                                        byteString7 = byteString4;
                                        str7 = str5;
                                        j4 = j6;
                                        unityAdsLoadOptions5 = unityAdsLoadOptions4;
                                        objRequest$default2 = GatewayClient.DefaultImpls.request$default(gatewayClient22, null, universalRequest22, requestPolicyInvoke22, operationType22, anonymousClass22, 1, null);
                                        if (objRequest$default2 != obj3) {
                                        }
                                    } catch (UnityAdsNetworkException e18) {
                                        e = e18;
                                        anonymousClass22 = anonymousClass22;
                                        z = z2 ? 1 : 0;
                                        i = i2;
                                        r1 = jB;
                                        r6 = androidLoad9;
                                        jB = r1;
                                        objHandleGatewayException = r6.handleGatewayException(e);
                                        i2 = i;
                                        z2 = z;
                                        failure = objHandleGatewayException;
                                        if (!z2) {
                                        }
                                        return failure;
                                    }
                                }
                            } catch (UnityAdsNetworkException e19) {
                                e = e19;
                            }
                        } catch (UnityAdsNetworkException e20) {
                            e = e20;
                            androidLoad9 = androidLoad15;
                        }
                    } catch (UnityAdsNetworkException e21) {
                        e = e21;
                        androidLoad9 = androidLoad15;
                    }
                } else {
                    objHandleGatewayException = new LoadResult.Failure(ErrorOuterClass.PublicErrorCode.PUBLIC_ERROR_CODE_LOAD_NOT_INITIALIZED, UnityAdsErrorKt.MSG_BOLD_LOAD_FAIL_SDK_NOT_INITIALIZED, null, "not_initialized", null, null, 52, null);
                    failure = objHandleGatewayException;
                }
            }
            if (!z2 && i2 == 0) {
                anonymousClass22.this$0.sessionRepository.setLastLoadLatency((int) TimeExtensionsKt.elapsedMillis(yv2.a.a(jB)));
                if (!(failure instanceof LoadResult.Success)) {
                    anonymousClass22.this$0.sessionRepository.incrementSuccessCount();
                } else {
                    if (!(failure instanceof LoadResult.Failure)) {
                        iq3.a();
                        return null;
                    }
                    anonymousClass22.this$0.sessionRepository.incrementAllErrorsCount();
                    if (anonymousClass22.this$0.isCachePhaseFailure((LoadResult.Failure) failure)) {
                        anonymousClass22.this$0.sessionRepository.incrementCacheTimeoutErrorsCount();
                    }
                }
            }
            return failure;
        }
    }

    public AndroidLoad(h20 h20Var, GetAdRequest getAdRequest, GetAdPlayerConfigRequest getAdPlayerConfigRequest, GetRequestPolicy getRequestPolicy, HandleGatewayAdResponse handleGatewayAdResponse, SessionRepository sessionRepository, GatewayClient gatewayClient, AdRepository adRepository, SendDiagnosticEvent sendDiagnosticEvent, ValidateExtrasSize validateExtrasSize) {
        h20Var.getClass();
        getAdRequest.getClass();
        getAdPlayerConfigRequest.getClass();
        getRequestPolicy.getClass();
        handleGatewayAdResponse.getClass();
        sessionRepository.getClass();
        gatewayClient.getClass();
        adRepository.getClass();
        sendDiagnosticEvent.getClass();
        validateExtrasSize.getClass();
        this.defaultDispatcher = h20Var;
        this.getAdRequest = getAdRequest;
        this.getAdPlayerConfigRequest = getAdPlayerConfigRequest;
        this.getRequestPolicy = getRequestPolicy;
        this.handleGatewayAdResponse = handleGatewayAdResponse;
        this.sessionRepository = sessionRepository;
        this.gatewayClient = gatewayClient;
        this.adRepository = adRepository;
        this.sendDiagnosticEvent = sendDiagnosticEvent;
        this.validateExtrasSize = validateExtrasSize;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AdObject getTmpAdObject(ByteString byteString, String str, boolean z, DiagnosticEventRequestOuterClass.DiagnosticAdType diagnosticAdType, UnityAdsLoadOptions unityAdsLoadOptions) {
        return SendDiagnosticEvent.Companion.getTmpAdObjectForEventSending(byteString, str, z, unityAdsLoadOptions, diagnosticAdType);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LoadResult.Failure handleGatewayException(UnityAdsNetworkException unityAdsNetworkException) {
        ErrorOuterClass.PublicErrorCode errorCode;
        String loadErrorMsg;
        ErrorOuterClass.PublicErrorCode errorCode2;
        boolean z = unityAdsNetworkException instanceof NetworkTimeoutException;
        if (z) {
            errorCode = ErrorOuterClass.PublicErrorCode.PUBLIC_ERROR_CODE_TIMEOUT;
        } else if (!(unityAdsNetworkException instanceof GatewayException) || (errorCode = ((GatewayException) unityAdsNetworkException).getErrorCode()) == null) {
            errorCode = ErrorOuterClass.PublicErrorCode.PUBLIC_ERROR_CODE_LOAD_NETWORK;
        }
        ErrorOuterClass.PublicErrorCode publicErrorCode = errorCode;
        if (z) {
            loadErrorMsg = UnityAdsErrorKt.MSG_BOLD_LOAD_FAIL_TIME_OUT;
        } else if (!(unityAdsNetworkException instanceof GatewayException) || (errorCode2 = ((GatewayException) unityAdsNetworkException).getErrorCode()) == null || (loadErrorMsg = UnityAdsErrorKt.getLoadErrorMsg(errorCode2)) == null) {
            loadErrorMsg = UnityAdsErrorKt.getLoadErrorMsg(ErrorOuterClass.PublicErrorCode.PUBLIC_ERROR_CODE_LOAD_NETWORK);
        }
        return new LoadResult.Failure(publicErrorCode, loadErrorMsg, unityAdsNetworkException, z ? "timeout" : "gateway", unityAdsNetworkException.getMessage(), unityAdsNetworkException instanceof GatewayException ? ((GatewayException) unityAdsNetworkException).getErrorToken() : null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void incrementLoadRequestAdmCount(boolean z) {
        SessionRepository sessionRepository = this.sessionRepository;
        if (z) {
            sessionRepository.incrementBannerLoadRequestAdmCount();
        } else {
            sessionRepository.incrementLoadRequestAdmCount();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void incrementLoadRequestCount(boolean z) {
        SessionRepository sessionRepository = this.sessionRepository;
        if (z) {
            sessionRepository.incrementBannerLoadRequestCount();
        } else {
            sessionRepository.incrementLoadRequestCount();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isCachePhaseFailure(LoadResult.Failure failure) {
        String reason = failure.getReason();
        int iHashCode = reason.hashCode();
        return iHashCode != -1131560769 ? iHashCode != -952823001 ? iHashCode == -711698443 && reason.equals("adviewer") : reason.equals("invalid_url") : reason.equals("no_webview_entry_point");
    }

    @Override // com.unity3d.ads.core.domain.Load
    public Object invoke(Context context, String str, ByteString byteString, HeaderBiddingAdMarkupOuterClass.HeaderBiddingAdMarkup headerBiddingAdMarkup, AdRequestOuterClass.BannerSize bannerSize, UnityAdsLoadOptions unityAdsLoadOptions, r10 r10Var) {
        return zn.g(this.defaultDispatcher, new AnonymousClass2(bannerSize, unityAdsLoadOptions, this, headerBiddingAdMarkup, byteString, str, context, null), r10Var);
    }
}
