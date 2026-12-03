package com.unity3d.ads.core.domain;

import android.content.Context;
import android.content.Intent;
import com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer;
import com.unity3d.ads.adplayer.DisplayMessage;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.extensions.ProtobufExtensionsKt;
import defpackage.fk2;
import defpackage.fn;
import defpackage.j03;
import defpackage.l32;
import defpackage.mh0;
import defpackage.n32;
import defpackage.nh0;
import defpackage.r10;
import defpackage.r40;
import defpackage.rh0;
import defpackage.s10;
import defpackage.vz0;
import defpackage.xz0;
import gatewayprotocol.v1.DiagnosticEventRequestOuterClass;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class AndroidHandleOpenUrl implements HandleOpenUrl {
    private final Context context;
    private final IntentCreation intentCreation;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.core.domain.AndroidHandleOpenUrl", f = "AndroidHandleOpenUrl.kt", l = {52}, m = "invoke")
    /* renamed from: com.unity3d.ads.core.domain.AndroidHandleOpenUrl$invoke$1, reason: invalid class name */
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
            return AndroidHandleOpenUrl.this.invoke(null, null, null, null, null, false, this);
        }
    }

    public AndroidHandleOpenUrl(Context context, IntentCreation intentCreation) {
        context.getClass();
        intentCreation.getClass();
        this.context = context;
        this.intentCreation = intentCreation;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.unity3d.ads.core.domain.HandleOpenUrl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object invoke(final AdObject adObject, String str, String str2, String str3, Map<String, ? extends Object> map, boolean z, r10 r10Var) throws Throwable {
        AnonymousClass1 anonymousClass1;
        Object objB;
        boolean zH;
        if (r10Var instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) r10Var;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(r10Var);
            }
        }
        Object objR = anonymousClass1.result;
        Object objF = xz0.f();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            n32.b(objR);
            Intent intentInvoke = this.intentCreation.invoke(str, str2, str3, map);
            if (adObject.getAdType() == DiagnosticEventRequestOuterClass.DiagnosticAdType.DIAGNOSTIC_AD_TYPE_BANNER) {
                intentInvoke.setFlags(268435456);
                try {
                    l32.a aVar = l32.b;
                    this.context.startActivity(intentInvoke);
                    objB = l32.b(j03.a);
                } catch (Throwable th) {
                    l32.a aVar2 = l32.b;
                    objB = l32.b(n32.a(th));
                }
                zH = l32.h(objB);
                return fn.a(zH);
            }
            final fk2 fk2VarE = rh0.E(AndroidFullscreenWebViewAdPlayer.Companion.getDisplayMessages(), new AndroidHandleOpenUrl$invoke$result$1(adObject, intentInvoke, z, null));
            mh0 mh0Var = new mh0() { // from class: com.unity3d.ads.core.domain.AndroidHandleOpenUrl$invoke$$inlined$filter$1

                /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
                /* renamed from: com.unity3d.ads.core.domain.AndroidHandleOpenUrl$invoke$$inlined$filter$1$2, reason: invalid class name */
                public static final class AnonymousClass2<T> implements nh0 {
                    final /* synthetic */ AdObject $adObject$inlined;
                    final /* synthetic */ nh0 $this_unsafeFlow;

                    @r40(c = "com.unity3d.ads.core.domain.AndroidHandleOpenUrl$invoke$$inlined$filter$1$2", f = "AndroidHandleOpenUrl.kt", l = {50}, m = "emit")
                    /* renamed from: com.unity3d.ads.core.domain.AndroidHandleOpenUrl$invoke$$inlined$filter$1$2$1, reason: invalid class name */
                    public static final class AnonymousClass1 extends s10 {
                        Object L$0;
                        Object L$1;
                        int label;
                        /* synthetic */ Object result;

                        public AnonymousClass1(r10 r10Var) {
                            super(r10Var);
                        }

                        @Override // defpackage.ok
                        public final Object invokeSuspend(Object obj) {
                            this.result = obj;
                            this.label |= Integer.MIN_VALUE;
                            return AnonymousClass2.this.emit(null, this);
                        }
                    }

                    public AnonymousClass2(nh0 nh0Var, AdObject adObject) {
                        this.$this_unsafeFlow = nh0Var;
                        this.$adObject$inlined = adObject;
                    }

                    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                    @Override // defpackage.nh0
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final Object emit(Object obj, r10 r10Var) throws Throwable {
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
                        Object obj2 = anonymousClass1.result;
                        Object objF = xz0.f();
                        int i2 = anonymousClass1.label;
                        if (i2 == 0) {
                            n32.b(obj2);
                            nh0 nh0Var = this.$this_unsafeFlow;
                            DisplayMessage displayMessage = (DisplayMessage) obj;
                            if ((displayMessage instanceof DisplayMessage.OpenUrlResult) && vz0.a(displayMessage.getOpportunityId(), ProtobufExtensionsKt.toUUID(this.$adObject$inlined.getOpportunityId()).toString())) {
                                anonymousClass1.label = 1;
                                if (nh0Var.emit(obj, anonymousClass1) == objF) {
                                    return objF;
                                }
                            }
                        } else {
                            if (i2 != 1) {
                                t72.a("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            n32.b(obj2);
                        }
                        return j03.a;
                    }
                }

                @Override // defpackage.mh0
                public Object collect(nh0 nh0Var, r10 r10Var2) {
                    Object objCollect = fk2VarE.collect(new AnonymousClass2(nh0Var, adObject), r10Var2);
                    return objCollect == xz0.f() ? objCollect : j03.a;
                }
            };
            anonymousClass1.label = 1;
            objR = rh0.r(mh0Var, anonymousClass1);
            if (objR == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            n32.b(objR);
        }
        objR.getClass();
        zH = ((DisplayMessage.OpenUrlResult) objR).getSuccess();
        return fn.a(zH);
    }
}
