package ads_mobile_sdk;

import android.content.Context;
import com.google.android.libraries.ads.mobile.sdk.banner.AdSize;
import com.google.android.libraries.ads.mobile.sdk.banner.BannerAdRequest;
import com.google.android.libraries.ads.mobile.sdk.common.BaseRequest;
import com.google.android.libraries.ads.mobile.sdk.pip.PictureInPictureAdEventCallback;
import com.google.android.libraries.ads.mobile.sdk.pip.PictureInPictureAdRequest;
import defpackage.bg4;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zz2 extends wy2 {
    public final PictureInPictureAdRequest D;
    public final defpackage.kj3 E;
    public final qn2 F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zz2(Context context, a20 a20Var, a20 a20Var2, o20 o20Var, o20 o20Var2, defpackage.vl3 vl3Var, e33 e33Var, ao0 ao0Var, BannerAdRequest bannerAdRequest, ks3 ks3Var, ex0 ex0Var, g83 g83Var, String str, j53 j53Var, ja1 ja1Var, boolean z, md1 md1Var, fk2 fk2Var, qn qnVar, f0 f0Var, PictureInPictureAdRequest pictureInPictureAdRequest, defpackage.vl3 vl3Var2, o20 o20Var3, qn2 qn2Var) {
        super(context, a20Var, a20Var2, o20Var, o20Var2, vl3Var, e33Var, ao0Var, bannerAdRequest, ks3Var, ex0Var, g83Var, str, j53Var, ja1Var, z, md1Var, fk2Var, qnVar);
        context.getClass();
        a20Var.getClass();
        a20Var2.getClass();
        o20Var.getClass();
        o20Var2.getClass();
        vl3Var.getClass();
        e33Var.getClass();
        ao0Var.getClass();
        bannerAdRequest.getClass();
        ks3Var.getClass();
        ex0Var.getClass();
        g83Var.getClass();
        str.getClass();
        j53Var.getClass();
        ja1Var.getClass();
        md1Var.getClass();
        fk2Var.getClass();
        qnVar.getClass();
        f0Var.getClass();
        pictureInPictureAdRequest.getClass();
        vl3Var2.getClass();
        o20Var3.getClass();
        qn2Var.getClass();
        this.D = pictureInPictureAdRequest;
        this.E = vl3Var2;
        this.F = qn2Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // ads_mobile_sdk.wy2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(ck1 ck1Var, r10 r10Var) {
        yz2 yz2Var;
        ao2 ao2Var;
        if (r10Var instanceof yz2) {
            yz2Var = (yz2) r10Var;
            int i = yz2Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                yz2Var.e = i - Integer.MIN_VALUE;
            } else {
                yz2Var = new yz2(this, r10Var);
            }
        }
        Object obj = yz2Var.c;
        Object objF = xz0.f();
        int i2 = yz2Var.e;
        if (i2 == 0) {
            n32.b(obj);
            yz2Var.a = this;
            yz2Var.b = ck1Var;
            yz2Var.e = 1;
            if (wy2.a((wy2) this, ck1Var, (r10) yz2Var) != objF) {
            }
            return objF;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ao2Var = (ao2) yz2Var.b;
            ck1Var = (ck1) yz2Var.a;
            n32.b(obj);
            do2 do2Var = (do2) obj;
            fm0 fm0VarJ = ck1Var.j();
            ao2Var.getClass();
            do2Var.getClass();
            fm0VarJ.getClass();
            ao2Var.i = do2Var;
            ao2Var.j.set(fm0VarJ);
            ao2Var.k.compareAndSet(false, true);
            return j03.a;
        }
        ck1Var = (ck1) yz2Var.b;
        this = (zz2) yz2Var.a;
        n32.b(obj);
        if (this.f().k.get()) {
            ao2 ao2VarF = this.f();
            fm0 fm0VarJ2 = ck1Var.j();
            ao2VarF.getClass();
            fm0VarJ2.getClass();
            ao2VarF.j.set(fm0VarJ2);
            return j03.a;
        }
        ao2 ao2VarF2 = this.f();
        yz2Var.a = ck1Var;
        yz2Var.b = ao2VarF2;
        yz2Var.e = 2;
        Object objD = this.d(yz2Var);
        if (objD != objF) {
            obj = objD;
            ao2Var = ao2VarF2;
            do2 do2Var2 = (do2) obj;
            fm0 fm0VarJ3 = ck1Var.j();
            ao2Var.getClass();
            do2Var2.getClass();
            fm0VarJ3.getClass();
            ao2Var.i = do2Var2;
            ao2Var.j.set(fm0VarJ3);
            ao2Var.k.compareAndSet(false, true);
            return j03.a;
        }
        return objF;
    }

    @Override // ads_mobile_sdk.wy2
    public final void b() {
        ao2 ao2VarF = f();
        b21 b21Var = ao2VarF.m;
        if (b21Var != null) {
            a.a(b21Var, (CancellationException) null, 1, (Object) null);
        }
        ao2VarF.p.set(false);
        ao2VarF.q.set(false);
        if (ao2VarF.l.compareAndSet(true, false)) {
            ao2VarF.a.b(ao2VarF);
        }
        o20 o20Var = ao2VarF.c;
        vn2 vn2Var = new vn2(ao2VarF, null);
        sb0 sb0Var = sb0.a;
        o20Var.getClass();
        sb0Var.getClass();
        zn.d(o20Var, sb0Var, (s20) null, new ws3(vn2Var, null), 2, (Object) null);
        ao2VarF.j.set(null);
        ao2VarF.k.set(false);
        super.b();
    }

    @Override // ads_mobile_sdk.wy2
    public final BaseRequest d() {
        return this.D;
    }

    public final ao2 f() {
        Object obj = this.E.get();
        obj.getClass();
        return (ao2) obj;
    }

    @Override // ads_mobile_sdk.wy2, ads_mobile_sdk.px2
    public final /* bridge */ /* synthetic */ Object a(bg4 bg4Var, yw2 yw2Var) {
        return a((ck1) bg4Var, (r10) yw2Var);
    }

    @Override // ads_mobile_sdk.wy2
    public final o53 a(Context context, AdSize adSize) {
        adSize.getClass();
        context.getClass();
        return new do2(adSize, context, this.F, new xz2(this));
    }

    @Override // ads_mobile_sdk.wy2
    public final void a(ck1 ck1Var) {
        PictureInPictureAdEventCallback pictureInPictureAdEventCallback;
        ck1Var.getClass();
        fm0 fm0VarJ = ck1Var.j();
        synchronized (fm0VarJ) {
            pictureInPictureAdEventCallback = fm0VarJ.m;
        }
        ck1Var.j().a((PictureInPictureAdEventCallback) null);
        ((ck1) this.u.a("The backing field has not yet been initialized.")).j().a(pictureInPictureAdEventCallback);
        ao2 ao2VarF = f();
        fm0 fm0VarJ2 = ((ck1) this.u.a("The backing field has not yet been initialized.")).j();
        ao2VarF.getClass();
        fm0VarJ2.getClass();
        ao2VarF.j.set(fm0VarJ2);
    }
}
