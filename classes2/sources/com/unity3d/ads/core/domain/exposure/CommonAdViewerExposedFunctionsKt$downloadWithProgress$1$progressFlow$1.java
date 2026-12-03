package com.unity3d.ads.core.domain.exposure;

import com.unity3d.ads.adplayer.model.OnDownloadProgressEvent;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.data.model.CacheResult;
import com.unity3d.ads.core.data.model.CacheSource;
import com.unity3d.ads.core.domain.CacheFile;
import com.unity3d.ads.gatewayclient.CommonGatewayClient;
import defpackage.bn0;
import defpackage.fn;
import defpackage.j03;
import defpackage.lt2;
import defpackage.n32;
import defpackage.r10;
import defpackage.r40;
import defpackage.tx1;
import defpackage.xz0;
import java.util.Locale;
import org.json.JSONArray;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@r40(c = "com.unity3d.ads.core.domain.exposure.CommonAdViewerExposedFunctionsKt$downloadWithProgress$1$progressFlow$1", f = "CommonAdViewerExposedFunctions.kt", l = {421, CommonGatewayClient.CODE_TOO_MANY_REQUESTS, 433}, m = "invokeSuspend")
/* loaded from: /content/classes2.dex */
public final class CommonAdViewerExposedFunctionsKt$downloadWithProgress$1$progressFlow$1 extends lt2 implements bn0 {
    final /* synthetic */ AdObject $adObject;
    final /* synthetic */ CacheFile $cacheFile;
    final /* synthetic */ String $downloadId;
    final /* synthetic */ JSONArray $headers;
    final /* synthetic */ int $intervalMs;
    final /* synthetic */ int $priority;
    final /* synthetic */ String $url;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommonAdViewerExposedFunctionsKt$downloadWithProgress$1$progressFlow$1(CacheFile cacheFile, String str, AdObject adObject, JSONArray jSONArray, int i, int i2, String str2, r10 r10Var) {
        super(2, r10Var);
        this.$cacheFile = cacheFile;
        this.$url = str;
        this.$adObject = adObject;
        this.$headers = jSONArray;
        this.$priority = i;
        this.$intervalMs = i2;
        this.$downloadId = str2;
    }

    @Override // defpackage.ok
    public final r10 create(Object obj, r10 r10Var) {
        CommonAdViewerExposedFunctionsKt$downloadWithProgress$1$progressFlow$1 commonAdViewerExposedFunctionsKt$downloadWithProgress$1$progressFlow$1 = new CommonAdViewerExposedFunctionsKt$downloadWithProgress$1$progressFlow$1(this.$cacheFile, this.$url, this.$adObject, this.$headers, this.$priority, this.$intervalMs, this.$downloadId, r10Var);
        commonAdViewerExposedFunctionsKt$downloadWithProgress$1$progressFlow$1.L$0 = obj;
        return commonAdViewerExposedFunctionsKt$downloadWithProgress$1$progressFlow$1;
    }

    @Override // defpackage.bn0
    public final Object invoke(tx1 tx1Var, r10 r10Var) {
        return ((CommonAdViewerExposedFunctionsKt$downloadWithProgress$1$progressFlow$1) create(tx1Var, r10Var)).invokeSuspend(j03.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x00af, code lost:
    
        if (r12.k(r13, r22) == r8) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00e7, code lost:
    
        if (r12.k(r13, r22) == r8) goto L29;
     */
    @Override // defpackage.ok
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        tx1 tx1Var;
        Object objInvoke;
        Object objF = xz0.f();
        int i = this.label;
        if (i == 0) {
            n32.b(obj);
            tx1Var = (tx1) this.L$0;
            CacheFile cacheFile = this.$cacheFile;
            String str = this.$url;
            str.getClass();
            AdObject adObject = this.$adObject;
            JSONArray jSONArray = this.$headers;
            int i2 = this.$priority;
            int i3 = this.$intervalMs;
            CommonAdViewerExposedFunctionsKt$downloadWithProgress$1$progressFlow$1$result$1 commonAdViewerExposedFunctionsKt$downloadWithProgress$1$progressFlow$1$result$1 = new CommonAdViewerExposedFunctionsKt$downloadWithProgress$1$progressFlow$1$result$1(tx1Var, this.$downloadId, null);
            this.L$0 = tx1Var;
            this.label = 1;
            objInvoke = cacheFile.invoke(str, adObject, jSONArray, i2, i3, commonAdViewerExposedFunctionsKt$downloadWithProgress$1$progressFlow$1$result$1, this);
            if (objInvoke != objF) {
            }
            return objF;
        }
        if (i != 1) {
            if (i == 2 || i == 3) {
                n32.b(obj);
                return j03.a;
            }
            t72.a("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        tx1 tx1Var2 = (tx1) this.L$0;
        n32.b(obj);
        tx1Var = tx1Var2;
        objInvoke = obj;
        CacheResult cacheResult = (CacheResult) objInvoke;
        if (cacheResult instanceof CacheResult.Success) {
            CacheResult.Success success = (CacheResult.Success) cacheResult;
            String lowerCase = success.getSource().name().toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            OnDownloadProgressEvent onDownloadProgressEvent = new OnDownloadProgressEvent(this.$downloadId, fn.c(100), success.getSource() == CacheSource.LOCAL ? 0L : success.getCachedFile().getContentLength(), fn.d(success.getCachedFile().getContentLength()), true, null, lowerCase);
            this.L$0 = null;
            this.label = 2;
        } else {
            if (!(cacheResult instanceof CacheResult.Failure)) {
                iq3.a();
                return null;
            }
            CacheResult.Failure failure = (CacheResult.Failure) cacheResult;
            String lowerCase2 = failure.getSource().name().toLowerCase(Locale.ROOT);
            lowerCase2.getClass();
            OnDownloadProgressEvent onDownloadProgressEvent2 = new OnDownloadProgressEvent(this.$downloadId, null, 0L, null, true, failure.getError().name(), lowerCase2);
            this.L$0 = null;
            this.label = 3;
        }
    }
}
