package com.unity3d.services.ads.offerwall;

import com.unity3d.ads.core.domain.offerwall.OfferwallEventData;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.bn0;
import defpackage.j03;
import defpackage.kg1;
import defpackage.lt2;
import defpackage.n32;
import defpackage.o20;
import defpackage.r10;
import defpackage.r40;
import defpackage.xz0;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@r40(c = "com.unity3d.services.ads.offerwall.OfferwallAdapterBridge$tapjoyPlacementListener$1$3", f = "OfferwallAdapterBridge.kt", l = {Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE}, m = "invokeSuspend")
/* loaded from: /content/classes2.dex */
public final class OfferwallAdapterBridge$tapjoyPlacementListener$1$3 extends lt2 implements bn0 {
    final /* synthetic */ String $placementName;
    int label;
    final /* synthetic */ OfferwallAdapterBridge this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OfferwallAdapterBridge$tapjoyPlacementListener$1$3(OfferwallAdapterBridge offerwallAdapterBridge, String str, r10 r10Var) {
        super(2, r10Var);
        this.this$0 = offerwallAdapterBridge;
        this.$placementName = str;
    }

    @Override // defpackage.ok
    public final r10 create(Object obj, r10 r10Var) {
        return new OfferwallAdapterBridge$tapjoyPlacementListener$1$3(this.this$0, this.$placementName, r10Var);
    }

    @Override // defpackage.bn0
    public final Object invoke(o20 o20Var, r10 r10Var) {
        return ((OfferwallAdapterBridge$tapjoyPlacementListener$1$3) create(o20Var, r10Var)).invokeSuspend(j03.a);
    }

    @Override // defpackage.ok
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objF = xz0.f();
        int i = this.label;
        if (i == 0) {
            n32.b(obj);
            kg1 kg1Var = this.this$0._offerwallEventFlow;
            OfferwallEvent offerwallEvent = OfferwallEvent.ON_CONTENT_READY;
            String str = this.$placementName;
            if (str == null) {
                str = "";
            }
            OfferwallEventData offerwallEventData = new OfferwallEventData(offerwallEvent, str, null, null, 12, null);
            this.label = 1;
            if (kg1Var.emit(offerwallEventData, this) == objF) {
                return objF;
            }
        } else {
            if (i != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            n32.b(obj);
        }
        return j03.a;
    }
}
