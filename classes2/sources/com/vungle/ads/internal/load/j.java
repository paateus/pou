package com.vungle.ads.internal.load;

import android.content.Context;
import com.vungle.ads.AdResponseEmptyError;
import com.vungle.ads.VungleAdSize;
import com.vungle.ads.VungleError;
import com.vungle.ads.internal.model.i0;
import com.vungle.ads.internal.network.VungleApiClient;
import com.vungle.ads.internal.util.PathProvider;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class j extends l {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(Context context, VungleApiClient vungleApiClient, com.vungle.ads.internal.executor.d dVar, com.vungle.ads.internal.omsdk.c cVar, com.vungle.ads.internal.downloader.n nVar, PathProvider pathProvider, b bVar) {
        super(context, vungleApiClient, dVar, cVar, nVar, pathProvider, bVar);
        context.getClass();
        vungleApiClient.getClass();
        dVar.getClass();
        cVar.getClass();
        nVar.getClass();
        pathProvider.getClass();
        bVar.getClass();
    }

    @Override // com.vungle.ads.internal.load.i
    public final VungleError a(i0 i0Var) {
        i0Var.getClass();
        VungleError vungleErrorA = super.a(i0Var);
        if (vungleErrorA != null) {
            return vungleErrorA;
        }
        if (i0Var.m() == null) {
            return new AdResponseEmptyError("CSB response is missing from ad payload");
        }
        return null;
    }

    @Override // com.vungle.ads.internal.load.l
    public final String l() {
        return "CSB";
    }

    @Override // com.vungle.ads.internal.load.l
    public final com.vungle.ads.internal.network.m a(String str, VungleAdSize vungleAdSize) {
        str.getClass();
        return h().a(str, vungleAdSize, b().b());
    }
}
