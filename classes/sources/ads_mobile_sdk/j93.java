package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.banner.AdSize;
import com.google.android.libraries.ads.mobile.sdk.banner.BannerRequest;
import com.google.android.libraries.ads.mobile.sdk.common.BaseRequest;
import com.google.android.libraries.ads.mobile.sdk.signal.SignalRequest;
import defpackage.cn1;
import defpackage.z54;
import java.util.List;
import java.util.Optional;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class j93 implements z54 {
    public final Optional a;
    public final Optional b;
    public final b93 c;
    public final j53 d;
    public final BaseRequest e;
    public final List f;

    public j93(ex0 ex0Var, Optional optional, Optional optional2, b93 b93Var, j53 j53Var, BaseRequest baseRequest) {
        ex0Var.getClass();
        optional.getClass();
        optional2.getClass();
        b93Var.getClass();
        j53Var.getClass();
        baseRequest.getClass();
        this.a = optional;
        this.b = optional2;
        this.c = b93Var;
        this.d = j53Var;
        this.e = baseRequest;
        this.f = ex0Var.G0();
    }

    @Override // defpackage.z54
    public final y11 f() {
        return y11.RTB_SIGNAL;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.z54
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object s(r10 r10Var) {
        i93 i93Var;
        if (r10Var instanceof i93) {
            i93Var = (i93) r10Var;
            int i = i93Var.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                i93Var.c = i - Integer.MIN_VALUE;
            } else {
                i93Var = new i93(this, r10Var);
            }
        }
        Object objA = i93Var.a;
        Object objF = xz0.f();
        int i2 = i93Var.c;
        if (i2 == 0) {
            n32.b(objA);
            SignalRequest signalRequest = (SignalRequest) cn1.b(this.b);
            if (signalRequest != null && !this.f.contains(String.valueOf(signalRequest.D().getNumber()))) {
                return new q01(new f93(tv.l()));
            }
            BannerRequest bannerRequest = (BannerRequest) cn1.b(this.a);
            AdSize adSize = bannerRequest != null ? bannerRequest.getAdSize() : null;
            b93 b93Var = this.c;
            j53 j53Var = this.d;
            BaseRequest baseRequest = this.e;
            i93Var.c = 1;
            objA = b93Var.a(adSize, j53Var, baseRequest, i93Var);
            if (objA == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            n32.b(objA);
        }
        return new q01(new f93((List) objA));
    }
}
