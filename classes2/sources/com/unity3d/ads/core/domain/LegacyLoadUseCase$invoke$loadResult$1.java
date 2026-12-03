package com.unity3d.ads.core.domain;

import android.content.Context;
import com.google.protobuf.ByteString;
import com.unity3d.ads.UnityAdsErrorKt;
import com.unity3d.ads.UnityAdsLoadOptions;
import com.unity3d.ads.core.data.model.InitializationState;
import com.unity3d.ads.core.data.model.LoadResult;
import com.unity3d.ads.core.data.model.exception.InitializationException;
import com.unity3d.ads.core.domain.AwaitInitialization;
import com.unity3d.ads.core.domain.GetInitializationState;
import com.unity3d.ads.core.extensions.ProtobufExtensionsKt;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.bn0;
import defpackage.j03;
import defpackage.lt2;
import defpackage.n32;
import defpackage.o20;
import defpackage.r10;
import defpackage.r40;
import defpackage.xz0;
import gatewayprotocol.v1.AdRequestOuterClass;
import gatewayprotocol.v1.ErrorOuterClass;
import gatewayprotocol.v1.HeaderBiddingAdMarkupOuterClass;
import java.util.UUID;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@r40(c = "com.unity3d.ads.core.domain.LegacyLoadUseCase$invoke$loadResult$1", f = "LegacyLoadUseCase.kt", l = {Sdk.SDKError.Reason.INVALID_LOG_ERROR_ENDPOINT_VALUE, 142, 143}, m = "invokeSuspend")
/* loaded from: /content/classes2.dex */
public final class LegacyLoadUseCase$invoke$loadResult$1 extends lt2 implements bn0 {
    final /* synthetic */ Context $context;
    final /* synthetic */ AdRequestOuterClass.BannerSize $gatewayBannerSize;
    final /* synthetic */ UnityAdsLoadOptions $loadOptions;
    final /* synthetic */ String $opportunityId;
    final /* synthetic */ String $placement;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ LegacyLoadUseCase this$0;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[InitializationState.values().length];
            try {
                iArr[InitializationState.INITIALIZED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[InitializationState.FAILED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[InitializationState.NOT_INITIALIZED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[InitializationState.INITIALIZING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LegacyLoadUseCase$invoke$loadResult$1(String str, LegacyLoadUseCase legacyLoadUseCase, Context context, String str2, AdRequestOuterClass.BannerSize bannerSize, UnityAdsLoadOptions unityAdsLoadOptions, r10 r10Var) {
        super(2, r10Var);
        this.$opportunityId = str;
        this.this$0 = legacyLoadUseCase;
        this.$context = context;
        this.$placement = str2;
        this.$gatewayBannerSize = bannerSize;
        this.$loadOptions = unityAdsLoadOptions;
    }

    @Override // defpackage.ok
    public final r10 create(Object obj, r10 r10Var) {
        return new LegacyLoadUseCase$invoke$loadResult$1(this.$opportunityId, this.this$0, this.$context, this.$placement, this.$gatewayBannerSize, this.$loadOptions, r10Var);
    }

    @Override // defpackage.bn0
    public final Object invoke(o20 o20Var, r10 r10Var) {
        return ((LegacyLoadUseCase$invoke$loadResult$1) create(o20Var, r10Var)).invokeSuspend(j03.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x0149, code lost:
    
        if (r0 == r8) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x01b8, code lost:
    
        if (r0 == r8) goto L72;
     */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x012e  */
    @Override // defpackage.ok
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objInvoke;
        Object objInvoke$default;
        ByteString byteString;
        HeaderBiddingAdMarkupOuterClass.HeaderBiddingAdMarkup headerBiddingAdMarkup;
        int i;
        Object objInvoke2;
        Object objF = xz0.f();
        int i2 = this.label;
        if (i2 == 0) {
            n32.b(obj);
            UUID uuidFromString = UUID.fromString(this.$opportunityId);
            uuidFromString.getClass();
            ByteString byteString2 = ProtobufExtensionsKt.toByteString(uuidFromString);
            this.this$0.opportunity = byteString2;
            if (this.this$0.adRepository.hasOpportunityId(byteString2)) {
                new LoadResult.Failure(ErrorOuterClass.PublicErrorCode.PUBLIC_ERROR_CODE_UNSPECIFIED, LoadResult.MSG_OPPORTUNITY_ID_USED, null, "opportunity_id_used", null, null, 52, null);
            }
            LegacyLoadUseCase legacyLoadUseCase = this.this$0;
            HeaderBiddingAdMarkupOuterClass.HeaderBiddingAdMarkup headerBiddingAdMarkup2 = legacyLoadUseCase.getHeaderBiddingAdMarkup(legacyLoadUseCase.adMarkup);
            if (headerBiddingAdMarkup2 == null) {
                ErrorOuterClass.PublicErrorCode publicErrorCode = ErrorOuterClass.PublicErrorCode.PUBLIC_ERROR_CODE_LOAD_ADVIEWER;
                return new LoadResult.Failure(publicErrorCode, UnityAdsErrorKt.getLoadErrorMsg(publicErrorCode), null, "invalid_admarkup", null, null, 52, null);
            }
            int i3 = WhenMappings.$EnumSwitchMapping$0[GetInitializationState.DefaultImpls.invoke$default(this.this$0.getInitializationState, false, 1, null).ordinal()];
            if (i3 == 1) {
                Load load = this.this$0.load;
                Context context = this.$context;
                String str = this.$placement;
                if (str == null) {
                    str = "";
                }
                AdRequestOuterClass.BannerSize bannerSize = this.$gatewayBannerSize;
                UnityAdsLoadOptions unityAdsLoadOptions = this.$loadOptions;
                this.label = 1;
                objInvoke = load.invoke(context, str, byteString2, headerBiddingAdMarkup2, bannerSize, unityAdsLoadOptions, this);
            } else {
                if (i3 == 2) {
                    InitializationException initializationError = this.this$0.sessionRepository.getInitializationError();
                    if (initializationError == null) {
                        return new LoadResult.Failure(ErrorOuterClass.PublicErrorCode.PUBLIC_ERROR_CODE_LOAD_NOT_INITIALIZED, UnityAdsErrorKt.MSG_BOLD_LOAD_FAIL_SDK_NOT_INITIALIZED, null, "not_initialized", null, null, 52, null);
                    }
                    ErrorOuterClass.PublicErrorCode errorCode = initializationError.getErrorCode();
                    if (errorCode == null) {
                        errorCode = ErrorOuterClass.PublicErrorCode.PUBLIC_ERROR_CODE_UNSPECIFIED;
                    }
                    return new LoadResult.Failure(errorCode, initializationError.getMessage(), null, initializationError.getReason(), null, null, 52, null);
                }
                if (i3 == 3) {
                    return new LoadResult.Failure(ErrorOuterClass.PublicErrorCode.PUBLIC_ERROR_CODE_LOAD_NOT_INITIALIZED, UnityAdsErrorKt.MSG_BOLD_LOAD_FAIL_SDK_NOT_INITIALIZED, null, "not_initialized", null, null, 52, null);
                }
                if (i3 != 4) {
                    iq3.a();
                    return null;
                }
                AwaitInitialization awaitInitialization = this.this$0.awaitInitialization;
                this.L$0 = byteString2;
                this.L$1 = headerBiddingAdMarkup2;
                this.label = 2;
                objInvoke$default = AwaitInitialization.DefaultImpls.invoke$default(awaitInitialization, 0L, this, 1, null);
                if (objInvoke$default != objF) {
                    byteString = byteString2;
                    headerBiddingAdMarkup = headerBiddingAdMarkup2;
                    InitializationState initializationState = (InitializationState) objInvoke$default;
                    if (initializationState != null) {
                    }
                    if (i == 1) {
                    }
                }
            }
            return objF;
        }
        if (i2 == 1) {
            n32.b(obj);
            objInvoke = obj;
            return (LoadResult) objInvoke;
        }
        if (i2 != 2) {
            if (i2 != 3) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            n32.b(obj);
            objInvoke2 = obj;
            return (LoadResult) objInvoke2;
        }
        HeaderBiddingAdMarkupOuterClass.HeaderBiddingAdMarkup headerBiddingAdMarkup3 = (HeaderBiddingAdMarkupOuterClass.HeaderBiddingAdMarkup) this.L$1;
        ByteString byteString3 = (ByteString) this.L$0;
        n32.b(obj);
        headerBiddingAdMarkup = headerBiddingAdMarkup3;
        byteString = byteString3;
        objInvoke$default = obj;
        InitializationState initializationState2 = (InitializationState) objInvoke$default;
        i = initializationState2 != null ? -1 : WhenMappings.$EnumSwitchMapping$0[initializationState2.ordinal()];
        if (i == 1) {
            if (i != 2) {
                return new LoadResult.Failure(ErrorOuterClass.PublicErrorCode.PUBLIC_ERROR_CODE_TIMEOUT, UnityAdsErrorKt.MSG_BOLD_LOAD_FAIL_TIME_OUT, null, "timeout_initialization", null, null, 52, null);
            }
            InitializationException initializationError2 = this.this$0.sessionRepository.getInitializationError();
            if (initializationError2 == null) {
                return new LoadResult.Failure(ErrorOuterClass.PublicErrorCode.PUBLIC_ERROR_CODE_LOAD_NOT_INITIALIZED, UnityAdsErrorKt.MSG_BOLD_LOAD_FAIL_SDK_NOT_INITIALIZED, null, "not_initialized", null, null, 52, null);
            }
            ErrorOuterClass.PublicErrorCode errorCode2 = initializationError2.getErrorCode();
            if (errorCode2 == null) {
                errorCode2 = ErrorOuterClass.PublicErrorCode.PUBLIC_ERROR_CODE_UNSPECIFIED;
            }
            return new LoadResult.Failure(errorCode2, initializationError2.getMessage(), null, initializationError2.getReason(), null, null, 52, null);
        }
        Load load2 = this.this$0.load;
        Context context2 = this.$context;
        String str2 = this.$placement;
        if (str2 == null) {
            str2 = "";
        }
        AdRequestOuterClass.BannerSize bannerSize2 = this.$gatewayBannerSize;
        UnityAdsLoadOptions unityAdsLoadOptions2 = this.$loadOptions;
        this.L$0 = null;
        this.L$1 = null;
        this.label = 3;
        objInvoke2 = load2.invoke(context2, str2, byteString, headerBiddingAdMarkup, bannerSize2, unityAdsLoadOptions2, this);
    }
}
