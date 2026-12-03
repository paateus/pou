package com.unity3d.ads.core.domain.exposure;

import com.unity3d.ads.adplayer.model.OnDownloadProgressEvent;
import defpackage.cn0;
import defpackage.fn;
import defpackage.h02;
import defpackage.j03;
import defpackage.lt2;
import defpackage.n32;
import defpackage.r10;
import defpackage.r40;
import defpackage.tx1;
import defpackage.xz0;
import java.util.Locale;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@r40(c = "com.unity3d.ads.core.domain.exposure.CommonAdViewerExposedFunctionsKt$downloadWithProgress$1$progressFlow$1$result$1", f = "CommonAdViewerExposedFunctions.kt", l = {}, m = "invokeSuspend")
/* loaded from: /content/classes2.dex */
public final class CommonAdViewerExposedFunctionsKt$downloadWithProgress$1$progressFlow$1$result$1 extends lt2 implements cn0 {
    final /* synthetic */ tx1 $$this$channelFlow;
    final /* synthetic */ String $downloadId;
    /* synthetic */ long J$0;
    /* synthetic */ long J$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommonAdViewerExposedFunctionsKt$downloadWithProgress$1$progressFlow$1$result$1(tx1 tx1Var, String str, r10 r10Var) {
        super(3, r10Var);
        this.$$this$channelFlow = tx1Var;
        this.$downloadId = str;
    }

    @Override // defpackage.cn0
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return invoke(((Number) obj).longValue(), ((Number) obj2).longValue(), (r10) obj3);
    }

    @Override // defpackage.ok
    public final Object invokeSuspend(Object obj) throws Throwable {
        xz0.f();
        if (this.label != 0) {
            t72.a("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        n32.b(obj);
        long j = this.J$0;
        long j2 = this.J$1;
        Integer numC = j2 > 0 ? fn.c(h02.i((int) ((100 * j) / j2), 0, 100)) : null;
        tx1 tx1Var = this.$$this$channelFlow;
        String str = this.$downloadId;
        Long lD = fn.d(j2);
        String lowerCase = "REMOTE".toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        tx1Var.u(new OnDownloadProgressEvent(str, numC, j, lD, false, null, lowerCase));
        return j03.a;
    }

    public final Object invoke(long j, long j2, r10 r10Var) {
        CommonAdViewerExposedFunctionsKt$downloadWithProgress$1$progressFlow$1$result$1 commonAdViewerExposedFunctionsKt$downloadWithProgress$1$progressFlow$1$result$1 = new CommonAdViewerExposedFunctionsKt$downloadWithProgress$1$progressFlow$1$result$1(this.$$this$channelFlow, this.$downloadId, r10Var);
        commonAdViewerExposedFunctionsKt$downloadWithProgress$1$progressFlow$1$result$1.J$0 = j;
        commonAdViewerExposedFunctionsKt$downloadWithProgress$1$progressFlow$1$result$1.J$1 = j2;
        return commonAdViewerExposedFunctionsKt$downloadWithProgress$1$progressFlow$1$result$1.invokeSuspend(j03.a);
    }
}
