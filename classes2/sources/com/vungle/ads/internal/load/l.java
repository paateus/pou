package com.vungle.ads.internal.load;

import android.content.Context;
import com.vungle.ads.AdRetryActiveError;
import com.vungle.ads.NetworkTimeoutError;
import com.vungle.ads.NetworkUnreachable;
import com.vungle.ads.VungleAdSize;
import com.vungle.ads.VungleError;
import com.vungle.ads.internal.model.j3;
import com.vungle.ads.internal.network.VungleApiClient;
import com.vungle.ads.internal.util.PathProvider;
import java.net.SocketTimeoutException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class l extends i {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(Context context, VungleApiClient vungleApiClient, com.vungle.ads.internal.executor.d dVar, com.vungle.ads.internal.omsdk.c cVar, com.vungle.ads.internal.downloader.n nVar, PathProvider pathProvider, b bVar) {
        super(context, vungleApiClient, dVar, cVar, nVar, pathProvider, bVar);
        context.getClass();
        vungleApiClient.getClass();
        dVar.getClass();
        cVar.getClass();
        nVar.getClass();
        pathProvider.getClass();
        bVar.getClass();
    }

    public static final VungleError a(l lVar, Throwable th) {
        lVar.getClass();
        if (th instanceof SocketTimeoutException) {
            return new NetworkTimeoutError();
        }
        StringBuilder sb = new StringBuilder();
        sb.append(lVar.l());
        sb.append(" request fail: ");
        sb.append(th != null ? th.getMessage() : null);
        return new NetworkUnreachable(sb.toString());
    }

    @Override // com.vungle.ads.internal.load.i
    public final void k() {
        b bVar = this.g;
        VungleAdSize vungleAdSize = bVar.c;
        j3 j3Var = bVar.a;
        j3Var.getClass();
        if (h().a(j3Var.b())) {
            a(new AdRetryActiveError().setLogEntry$vungle_ads_release(e()).logError$vungle_ads_release());
            return;
        }
        com.vungle.ads.internal.network.m mVarA = a(j3Var.b(), vungleAdSize);
        if (mVarA != null) {
            mVarA.a(new k(this, j3Var));
            return;
        }
        a(new NetworkUnreachable(l() + " is null").setLogEntry$vungle_ads_release(e()).logError$vungle_ads_release());
    }

    public String l() {
        return "ads";
    }

    @Override // com.vungle.ads.internal.load.i
    public final void i() {
    }

    public com.vungle.ads.internal.network.m a(String str, VungleAdSize vungleAdSize) {
        str.getClass();
        return h().a(str, vungleAdSize);
    }
}
