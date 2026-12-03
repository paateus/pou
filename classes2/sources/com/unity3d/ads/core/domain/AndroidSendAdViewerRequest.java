package com.unity3d.ads.core.domain;

import com.google.protobuf.ByteString;
import com.unity3d.ads.core.data.model.OperationType;
import com.unity3d.ads.gatewayclient.GatewayClient;
import com.unity3d.ads.gatewayclient.RequestPolicy;
import defpackage.bn0;
import defpackage.h20;
import defpackage.j03;
import defpackage.lt2;
import defpackage.n32;
import defpackage.o20;
import defpackage.r10;
import defpackage.r40;
import defpackage.s10;
import defpackage.xz0;
import defpackage.zn;
import gatewayprotocol.v1.UniversalRequestOuterClass;
import gatewayprotocol.v1.UniversalResponseOuterClass;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class AndroidSendAdViewerRequest implements SendAdViewerRequest {
    private final h20 defaultDispatcher;
    private final GatewayClient gatewayClient;
    private final GetAdViewerRequest getAdViewerRequest;
    private final GetRequestPolicy getRequestPolicy;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.core.domain.AndroidSendAdViewerRequest", f = "AndroidSendAdViewerRequest.kt", l = {20}, m = "invoke")
    /* renamed from: com.unity3d.ads.core.domain.AndroidSendAdViewerRequest$invoke$1, reason: invalid class name */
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
            return AndroidSendAdViewerRequest.this.invoke(null, null, this);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.core.domain.AndroidSendAdViewerRequest$invoke$2", f = "AndroidSendAdViewerRequest.kt", l = {21, 23}, m = "invokeSuspend")
    /* renamed from: com.unity3d.ads.core.domain.AndroidSendAdViewerRequest$invoke$2, reason: invalid class name */
    public static final class AnonymousClass2 extends lt2 implements bn0 {
        final /* synthetic */ ByteString $opportunityId;
        final /* synthetic */ ByteString $payload;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(ByteString byteString, ByteString byteString2, r10 r10Var) {
            super(2, r10Var);
            this.$opportunityId = byteString;
            this.$payload = byteString2;
        }

        @Override // defpackage.ok
        public final r10 create(Object obj, r10 r10Var) {
            return AndroidSendAdViewerRequest.this.new AnonymousClass2(this.$opportunityId, this.$payload, r10Var);
        }

        @Override // defpackage.bn0
        public final Object invoke(o20 o20Var, r10 r10Var) {
            return ((AnonymousClass2) create(o20Var, r10Var)).invokeSuspend(j03.a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0052, code lost:
        
            if (r12 == r0) goto L15;
         */
        @Override // defpackage.ok
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objF = xz0.f();
            int i = this.label;
            if (i == 0) {
                n32.b(obj);
                GetAdViewerRequest getAdViewerRequest = AndroidSendAdViewerRequest.this.getAdViewerRequest;
                ByteString byteString = this.$opportunityId;
                ByteString byteString2 = this.$payload;
                this.label = 1;
                obj = getAdViewerRequest.invoke(byteString, byteString2, this);
                if (obj != objF) {
                }
                return objF;
            }
            if (i != 1) {
                if (i == 2) {
                    n32.b(obj);
                    return ((UniversalResponseOuterClass.UniversalResponse) obj).getPayload().getAdViewerResponse();
                }
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            n32.b(obj);
            RequestPolicy requestPolicyInvoke = AndroidSendAdViewerRequest.this.getRequestPolicy.invoke();
            GatewayClient gatewayClient = AndroidSendAdViewerRequest.this.gatewayClient;
            OperationType operationType = OperationType.AD_VIEWER_REQUEST;
            this.label = 2;
            obj = GatewayClient.DefaultImpls.request$default(gatewayClient, null, (UniversalRequestOuterClass.UniversalRequest) obj, requestPolicyInvoke, operationType, this, 1, null);
        }
    }

    public AndroidSendAdViewerRequest(h20 h20Var, GetAdViewerRequest getAdViewerRequest, GetRequestPolicy getRequestPolicy, GatewayClient gatewayClient) {
        h20Var.getClass();
        getAdViewerRequest.getClass();
        getRequestPolicy.getClass();
        gatewayClient.getClass();
        this.defaultDispatcher = h20Var;
        this.getAdViewerRequest = getAdViewerRequest;
        this.getRequestPolicy = getRequestPolicy;
        this.gatewayClient = gatewayClient;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.unity3d.ads.core.domain.SendAdViewerRequest
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object invoke(ByteString byteString, ByteString byteString2, r10 r10Var) throws Throwable {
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
        Object objG = anonymousClass1.result;
        Object objF = xz0.f();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            n32.b(objG);
            h20 h20Var = this.defaultDispatcher;
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(byteString, byteString2, null);
            anonymousClass1.label = 1;
            objG = zn.g(h20Var, anonymousClass2, anonymousClass1);
            if (objG == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            n32.b(objG);
        }
        objG.getClass();
        return objG;
    }
}
