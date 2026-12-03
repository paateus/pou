package com.vungle.ads.internal;

import android.content.Context;
import com.vungle.ads.VungleAdSize;
import com.vungle.ads.internal.model.j3;
import com.vungle.ads.internal.protos.Sdk;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class j0 extends r {
    public final VungleAdSize q;
    public volatile VungleAdSize r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(Context context, VungleAdSize vungleAdSize) {
        super(context);
        context.getClass();
        vungleAdSize.getClass();
        this.q = vungleAdSize;
    }

    @Override // com.vungle.ads.internal.r
    public final void a(com.vungle.ads.internal.model.i0 i0Var) throws Throwable {
        i0Var.getClass();
        super.a(i0Var);
        StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("req=");
        sbA.append(this.q.getWidth());
        sbA.append('x');
        sbA.append(this.q.getHeight());
        sbA.append(" resp=");
        sbA.append(i0Var.d());
        sbA.append('x');
        sbA.append(i0Var.a());
        sbA.append(" adaptW=");
        sbA.append(this.q.isAdaptiveWidth$vungle_ads_release());
        sbA.append(" adaptH=");
        sbA.append(this.q.isAdaptiveHeight$vungle_ads_release());
        String string = sbA.toString();
        if (this.q.isAdaptiveWidth$vungle_ads_release() || this.q.isAdaptiveHeight$vungle_ads_release()) {
            lo1 lo1VarA = com.vungle.ads.internal.util.a0.a(d());
            int iIntValue = ((Number) lo1VarA.a()).intValue();
            int iIntValue2 = ((Number) lo1VarA.b()).intValue();
            string = string + " device=" + iIntValue + 'x' + iIntValue2;
            int iD = this.q.isAdaptiveWidth$vungle_ads_release() ? i0Var.d() : this.q.getWidth();
            int iA = this.q.isAdaptiveHeight$vungle_ads_release() ? i0Var.a() : this.q.getHeight();
            int iMin = Math.min(iIntValue, iD);
            int iMin2 = Math.min(iIntValue2, iA);
            if (this.q.isAdaptiveHeight$vungle_ads_release() && this.q.getHeight() > 0) {
                iMin2 = Math.min(this.q.getHeight(), iMin2);
            }
            this.r = new VungleAdSize(iMin, iMin2);
        }
        VungleAdSize vungleAdSizeK = k();
        AnalyticsClient.INSTANCE.a(new i2(Sdk.SDKMetric.SDKMetricType.BANNER_SIZE_NEGOTIATED), e(), string + " final=" + vungleAdSizeK.getWidth() + 'x' + vungleAdSizeK.getHeight());
    }

    @Override // com.vungle.ads.internal.r
    public final VungleAdSize b() {
        return this.q;
    }

    public final VungleAdSize k() {
        VungleAdSize vungleAdSize = this.r;
        return vungleAdSize == null ? this.q : vungleAdSize;
    }

    @Override // com.vungle.ads.internal.r
    public final boolean a(j3 j3Var) {
        j3Var.getClass();
        return j3Var.e() || j3Var.h() || j3Var.f();
    }

    @Override // com.vungle.ads.internal.r
    public final boolean a(VungleAdSize vungleAdSize) {
        if (vungleAdSize != null) {
            return vungleAdSize.isValidSize$vungle_ads_release();
        }
        return false;
    }

    public final i0 a(com.vungle.ads.internal.presenter.b bVar) {
        bVar.getClass();
        return new i0(bVar, this);
    }
}
