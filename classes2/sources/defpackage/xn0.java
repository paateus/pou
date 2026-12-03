package defpackage;

import android.graphics.Bitmap;
import com.unity3d.services.UnityAdsConstants;
import com.vungle.ads.internal.protos.Sdk;
import me.pou.app.App;
import me.pou.app.view.AppView;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class xn0 extends jl2 {
    public xn0(int i) {
        super((il2) null, i);
    }

    public uo0 A(App app, zp2 zp2Var, do0 do0Var) {
        switch (f()) {
            case 1:
                return new fj0(app, zp2Var, do0Var);
            case 2:
                return new wn2(app, zp2Var, do0Var);
            case 3:
                return new nl0(app, zp2Var, do0Var);
            case 4:
                return new hw(app, zp2Var, do0Var);
            case 5:
                return new s52(app, zp2Var, do0Var);
            case 6:
                return new du1(app, zp2Var, do0Var);
            case 7:
                return new zt1(app, zp2Var, do0Var);
            case 8:
            case 9:
            case 15:
            case 18:
            default:
                return null;
            case 10:
                return new tg0(app, zp2Var, do0Var);
            case 11:
                return new zc1(app, zp2Var, do0Var);
            case 12:
                return new kw(app, zp2Var, do0Var);
            case 13:
                return new qd1(app, zp2Var, do0Var);
            case 14:
                return new wy(app, zp2Var, do0Var);
            case 16:
                return new ru(app, zp2Var, do0Var);
            case 17:
                return new du(app, zp2Var, do0Var);
            case 19:
                return new c53(app, zp2Var, do0Var);
            case 20:
                return new pn2(app, zp2Var, do0Var);
            case 21:
                return new bv0(app, zp2Var, do0Var);
            case 22:
                return new yt(app, zp2Var, do0Var);
            case 23:
                return new n93(app, zp2Var, do0Var);
            case 24:
                return new br1(app, zp2Var, do0Var);
            case 25:
                return new a21(app, zp2Var, do0Var);
            case 26:
                return new zv0(app, zp2Var, do0Var);
            case 27:
                return new vx2(app, zp2Var, do0Var);
            case 28:
                return new ts2(app, zp2Var, do0Var);
            case 29:
                return new tp2(app, zp2Var, do0Var);
            case 30:
                return new uj0(app, zp2Var, do0Var);
            case 31:
                return new hl(app, zp2Var, do0Var);
            case 32:
                return new sy(app, zp2Var, do0Var);
        }
    }

    public boolean B() {
        switch (f()) {
            case 16:
            case 17:
            case 19:
            case 20:
            case 21:
            case 22:
            case 24:
            case 25:
            case 26:
            case 31:
                return true;
            case 18:
            case 23:
            case 27:
            case 28:
            case 29:
            case 30:
            default:
                return false;
        }
    }

    public boolean C() {
        return false;
    }

    public boolean D() {
        int iF = f();
        return iF == 8 || iF == 9;
    }

    public boolean E() {
        int iF = f();
        return (iF == 8 || iF == 9 || iF == 28 || iF == 31) ? false : true;
    }

    public boolean F() {
        int iF = f();
        return (iF == 8 || iF == 9 || iF == 15 || iF == 18) ? false : true;
    }

    public final /* synthetic */ void G(App app, zp2 zp2Var, do0 do0Var, g33 g33Var) {
        g33Var.I(s(app, zp2Var, g33Var, do0Var, null));
    }

    public final /* synthetic */ void H(App app, zp2 zp2Var, do0 do0Var, g33 g33Var) {
        g33Var.I(s(app, zp2Var, g33Var, do0Var, null));
    }

    public void I(final App app, final zp2 zp2Var, final do0 do0Var) {
        int iF = f();
        if (iF == 15) {
            g33 g33Var = AppView.s;
            if (!(g33Var instanceof zn1)) {
                AppView.o(4, 1, zp2Var, new h33() { // from class: vn0
                    @Override // defpackage.h33
                    public final void a(g33 g33Var2) {
                        this.a.G(app, zp2Var, do0Var, g33Var2);
                    }
                });
                return;
            }
            ((zn1) g33Var).I0(4, 1);
            g33 g33Var2 = AppView.s;
            g33Var2.I(s(app, zp2Var, g33Var2, do0Var, null));
            return;
        }
        if (iF != 18) {
            return;
        }
        g33 g33Var3 = AppView.s;
        if (!(g33Var3 instanceof zn1)) {
            AppView.o(4, 2, zp2Var, new h33() { // from class: wn0
                @Override // defpackage.h33
                public final void a(g33 g33Var4) {
                    this.a.H(app, zp2Var, do0Var, g33Var4);
                }
            });
            return;
        }
        ((zn1) g33Var3).I0(4, 2);
        g33 g33Var4 = AppView.s;
        g33Var4.I(s(app, zp2Var, g33Var4, do0Var, null));
    }

    public boolean J() {
        int iF = f();
        if (iF == 19 || iF == 20 || iF == 24 || iF == 31) {
            return !App.E0;
        }
        return false;
    }

    public boolean K() {
        int iF = f();
        return iF == 2 || iF == 3 || iF == 27;
    }

    public int j() {
        return 9;
    }

    public int k(j2 j2Var) {
        return 0;
    }

    public int l(j2 j2Var) {
        return 1;
    }

    public boolean p() {
        int iF = f();
        if (iF == 4 || iF == 5 || iF == 23 || iF == 30 || iF == 32) {
            return false;
        }
        switch (iF) {
            case 11:
            case 12:
            case 13:
            case 14:
                return false;
            default:
                return true;
        }
    }

    public do0 q(xo0 xo0Var) {
        int iF = f();
        return iF != 28 ? iF != 31 ? new do0(this, xo0Var) : new dl(this, xo0Var) : new qs2(this, xo0Var);
    }

    public int r() {
        switch (f()) {
            case 1:
                return 510;
            case 2:
                return 520;
            case 3:
                return 540;
            case 4:
                return 530;
            case 5:
                return 550;
            case 6:
                return 560;
            case 7:
                return 570;
            case 8:
            case 9:
            case 28:
            case 31:
            default:
                return 0;
            case 10:
                return 580;
            case 11:
                return 590;
            case 12:
                return Sdk.SDKError.Reason.NATIVE_ASSET_ERROR_VALUE;
            case 13:
                return 610;
            case 14:
                return 620;
            case 15:
                return 630;
            case 16:
                return 640;
            case 17:
                return 650;
            case 18:
                return 660;
            case 19:
                return 670;
            case 20:
                return 680;
            case 21:
                return 690;
            case 22:
                return Sdk.SDKError.Reason.DNS_OVER_HTTP_FAILED_VALUE;
            case 23:
                return 710;
            case 24:
                return 720;
            case 25:
                return 730;
            case 26:
                return 740;
            case 27:
                return UnityAdsConstants.AdOperations.GET_TOKEN_TIMEOUT_MS;
            case 29:
                return 760;
            case 30:
                return 770;
            case 32:
                return 780;
        }
    }

    public j60 s(App app, zp2 zp2Var, g33 g33Var, do0 do0Var, go0 go0Var) {
        int iF = f();
        if (iF != 17) {
            if (iF == 28) {
                return new ps2(app, zp2Var, g33Var, do0Var, go0Var);
            }
            if (iF == 31) {
                return new cl(app, zp2Var, g33Var, do0Var, go0Var);
            }
            if (iF == 21) {
                return new yu0(app, zp2Var, g33Var, do0Var, go0Var);
            }
            if (iF != 22) {
                return new ao0(app, zp2Var, g33Var, do0Var, go0Var);
            }
        }
        return new bu(app, zp2Var, g33Var, do0Var, go0Var);
    }

    public int t() {
        switch (f()) {
            case 1:
            case 2:
            case 3:
                return 50;
            case 4:
                return 150;
            case 5:
                return 25;
            case 6:
                return 10;
            case 7:
                return 500;
            case 8:
            case 9:
            case 28:
            case 31:
            default:
                return 0;
            case 10:
                return 10;
            case 11:
                return 500;
            case 12:
                return 75;
            case 13:
                return 1500;
            case 14:
                return 20;
            case 15:
                return 10;
            case 16:
                return 100;
            case 17:
                return 200;
            case 18:
                return 10;
            case 19:
            case 20:
                return 100;
            case 21:
                return 75;
            case 22:
                return 200;
            case 23:
                return 20;
            case 24:
                return 100;
            case 25:
                return 30;
            case 26:
                return 40;
            case 27:
                return 50;
            case 29:
                return Sdk.SDKError.Reason.NATIVE_ASSET_ERROR_VALUE;
            case 30:
                return 25;
            case 32:
                return 200;
        }
    }

    public df1 u(App app, zp2 zp2Var, do0 do0Var) {
        int iF = f();
        if (iF == 19) {
            return new d53(app, zp2Var, do0Var);
        }
        if (iF == 20) {
            return new qn2(app, zp2Var, do0Var);
        }
        if (iF == 24) {
            return new xq1(app, zp2Var, do0Var);
        }
        if (iF != 31) {
            return null;
        }
        return new el(app, zp2Var, do0Var);
    }

    public int v() {
        switch (f()) {
            case 1:
                return vz1.D;
            case 2:
                return vz1.I;
            case 3:
            case 16:
            case 27:
                return vz1.C;
            case 4:
            case 11:
                return vz1.H;
            case 5:
            case 12:
                return vz1.J;
            case 6:
            case 8:
            case 9:
            case 15:
            case 18:
            default:
                return 0;
            case 7:
            case 26:
            case 29:
                return vz1.L;
            case 10:
            case 13:
                return vz1.E;
            case 14:
            case 17:
            case 22:
            case 25:
                return vz1.K;
            case 19:
            case 20:
                return vz1.G;
            case 21:
            case 24:
                return vz1.F;
            case 23:
            case 28:
            case 32:
                return vz1.M;
            case 30:
                return vz1.N;
            case 31:
                return vz1.B;
        }
    }

    public String w() {
        switch (f()) {
            case 1:
                return "Food Drop";
            case 2:
                return "Sky Jump";
            case 3:
                return "Free Fall";
            case 4:
                return "Color Match";
            case 5:
                return "Sad Tap";
            case 6:
                return "Pou Sounds";
            case 7:
                return "Pou Popper";
            case 8:
                return "Tic Tac Pou";
            case 9:
                return "Four Pous";
            case 10:
                return "Find Pou";
            case 11:
                return "Match Tap";
            case 12:
                return "Color Tap";
            case 13:
                return "Memory";
            case 14:
                return "Connect";
            case 15:
                return "Goal";
            case 16:
                return "Cloud Pass";
            case 17:
                return "Cliff Jump";
            case 18:
                return "Pool";
            case 19:
                return "Water Hop";
            case 20:
                return "Sky Hop";
            case 21:
                return "Hill Drive";
            case 22:
                return "Cliff Dash";
            case 23:
                return "Word Find";
            case 24:
                return "Pet Walk";
            case 25:
                return "Jet Pou";
            case 26:
                return "Hoops";
            case 27:
                return "Tumble";
            case 28:
                return "Sudoku";
            case 29:
                return "Star Popper";
            case 30:
                return "Food Swap";
            case 31:
                return "Beach Volley";
            case 32:
                return "Connect 2";
            default:
                return "";
        }
    }

    public int x() {
        return 1;
    }

    public Bitmap y() {
        return n23.t("icons/games/" + w() + ".png");
    }

    public j60 z(App app, zp2 zp2Var, g33 g33Var, j60 j60Var, io0 io0Var) {
        int iF = f();
        if (iF == 8) {
            return new tv2(app, zp2Var, g33Var, j60Var, "Tic Tac Pou", 3, 3, 3, 20, io0Var);
        }
        if (iF != 9) {
            return null;
        }
        return new ck0(app, zp2Var, g33Var, j60Var, io0Var);
    }
}
