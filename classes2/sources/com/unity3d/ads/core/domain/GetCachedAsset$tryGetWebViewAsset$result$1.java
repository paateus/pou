package com.unity3d.ads.core.domain;

import com.unity3d.ads.core.data.repository.CacheRepository;
import defpackage.bn0;
import defpackage.j03;
import defpackage.lt2;
import defpackage.n32;
import defpackage.o20;
import defpackage.r10;
import defpackage.r40;
import defpackage.xz0;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@r40(c = "com.unity3d.ads.core.domain.GetCachedAsset$tryGetWebViewAsset$result$1", f = "GetCachedAsset.kt", l = {85}, m = "invokeSuspend")
/* loaded from: /content/classes2.dex */
public final class GetCachedAsset$tryGetWebViewAsset$result$1 extends lt2 implements bn0 {
    final /* synthetic */ String $campaignAssetFileName;
    int label;
    final /* synthetic */ GetCachedAsset this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetCachedAsset$tryGetWebViewAsset$result$1(GetCachedAsset getCachedAsset, String str, r10 r10Var) {
        super(2, r10Var);
        this.this$0 = getCachedAsset;
        this.$campaignAssetFileName = str;
    }

    @Override // defpackage.ok
    public final r10 create(Object obj, r10 r10Var) {
        return new GetCachedAsset$tryGetWebViewAsset$result$1(this.this$0, this.$campaignAssetFileName, r10Var);
    }

    @Override // defpackage.bn0
    public final Object invoke(o20 o20Var, r10 r10Var) {
        return ((GetCachedAsset$tryGetWebViewAsset$result$1) create(o20Var, r10Var)).invokeSuspend(j03.a);
    }

    @Override // defpackage.ok
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objF = xz0.f();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                n32.b(obj);
                return obj;
            }
            t72.a("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        n32.b(obj);
        CacheRepository cacheRepository = this.this$0.cacheRepository;
        String str = this.$campaignAssetFileName;
        this.label = 1;
        Object objRetrieveFile = cacheRepository.retrieveFile(str, this);
        return objRetrieveFile == objF ? objF : objRetrieveFile;
    }
}
