package ads_mobile_sdk;

import android.content.Context;
import android.view.View;
import defpackage.z94;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class kd2 extends nc1 {
    public final Context c;
    public final a20 d;
    public final o20 e;
    public final z94 f;
    public final g83 g;
    public final String h;
    public final defpackage.dx i;
    public final bj2 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kd2(Context context, a20 a20Var, o20 o20Var, z94 z94Var, g83 g83Var, String str) {
        super((s11) null, 3);
        context.getClass();
        a20Var.getClass();
        o20Var.getClass();
        z94Var.getClass();
        g83Var.getClass();
        str.getClass();
        this.c = context;
        this.d = a20Var;
        this.e = o20Var;
        this.f = z94Var;
        this.g = g83Var;
        this.h = str;
        this.i = j21.b((b21) null, 1, (Object) null);
        this.j = bj2.a("Google", str);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object a(kd2 kd2Var, r31 r31Var, String str, String str2, l40 l40Var, x91 x91Var, xh2 xh2Var, xh2 xh2Var2, r10 r10Var) {
        xc2 xc2Var;
        xh2 xh2Var3;
        String str3;
        String str4;
        l40 l40Var2;
        x91 x91Var2;
        kd2 kd2Var2;
        xh2 xh2Var4;
        if (r10Var instanceof xc2) {
            xc2Var = (xc2) r10Var;
            int i = xc2Var.k;
            if ((i & Integer.MIN_VALUE) != 0) {
                xc2Var.k = i - Integer.MIN_VALUE;
            } else {
                xc2Var = new xc2(kd2Var, r10Var);
            }
        }
        Object obj = xc2Var.i;
        Object objF = xz0.f();
        int i2 = xc2Var.k;
        if (i2 == 0) {
            n32.b(obj);
            defpackage.dx dxVar = kd2Var.i;
            xc2Var.a = kd2Var;
            xc2Var.b = r31Var;
            xc2Var.c = str;
            xc2Var.d = str2;
            xc2Var.e = l40Var;
            xc2Var.f = x91Var;
            xh2Var3 = xh2Var;
            xc2Var.g = xh2Var3;
            xc2Var.h = xh2Var2;
            xc2Var.k = 1;
            if (dxVar.h0(xc2Var) == objF) {
                return objF;
            }
            str3 = str;
            str4 = str2;
            l40Var2 = l40Var;
            x91Var2 = x91Var;
            kd2Var2 = kd2Var;
            xh2Var4 = xh2Var2;
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            xh2Var4 = xc2Var.h;
            xh2 xh2Var5 = xc2Var.g;
            x91 x91Var3 = xc2Var.f;
            l40Var2 = xc2Var.e;
            str4 = xc2Var.d;
            str3 = xc2Var.c;
            r31 r31Var2 = xc2Var.b;
            kd2 kd2Var3 = xc2Var.a;
            n32.b(obj);
            xh2Var3 = xh2Var5;
            x91Var2 = x91Var3;
            kd2Var2 = kd2Var3;
            r31Var = r31Var2;
        }
        if (!defpackage.bu3.a.a) {
            return null;
        }
        r31 r31Var3 = r31Var;
        return kd2Var2.f.b("CreateJavascriptAdSession", new yc2(str3, kd2Var2, r31Var3, str4, l40Var2, x91Var2, xh2Var3, xh2Var4));
    }

    public final String g() {
        return (String) this.f.b("GetOmidVersion", bd2.a);
    }

    @Override // ads_mobile_sdk.nc1
    public final Object u(r10 r10Var) {
        o20 o20Var = this.e;
        hd2 hd2Var = new hd2(this, null);
        sb0 sb0Var = sb0.a;
        o20Var.getClass();
        sb0Var.getClass();
        zn.d(o20Var, sb0Var, (s20) null, new ws3(hd2Var, null), 2, (Object) null);
        return new q01(j03.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object a(kd2 kd2Var, r31 r31Var, xh2 xh2Var, x91 x91Var, l40 l40Var, xh2 xh2Var2, String str, r10 r10Var) {
        uc2 uc2Var;
        xh2 xh2Var3;
        l40 l40Var2;
        xh2 xh2Var4;
        r31 r31Var2;
        kd2 kd2Var2;
        String str2;
        if (r10Var instanceof uc2) {
            uc2Var = (uc2) r10Var;
            int i = uc2Var.j;
            if ((i & Integer.MIN_VALUE) != 0) {
                uc2Var.j = i - Integer.MIN_VALUE;
            } else {
                uc2Var = new uc2(kd2Var, r10Var);
            }
        }
        Object obj = uc2Var.h;
        Object objF = xz0.f();
        int i2 = uc2Var.j;
        if (i2 == 0) {
            n32.b(obj);
            defpackage.dx dxVar = kd2Var.i;
            uc2Var.a = kd2Var;
            uc2Var.b = r31Var;
            uc2Var.c = xh2Var;
            uc2Var.d = x91Var;
            uc2Var.e = l40Var;
            uc2Var.f = xh2Var2;
            uc2Var.g = str;
            uc2Var.j = 1;
            if (dxVar.h0(uc2Var) == objF) {
                return objF;
            }
            xh2Var3 = xh2Var;
            l40Var2 = l40Var;
            xh2Var4 = xh2Var2;
            r31Var2 = r31Var;
            kd2Var2 = kd2Var;
            str2 = str;
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            str2 = uc2Var.g;
            xh2 xh2Var5 = uc2Var.f;
            l40 l40Var3 = uc2Var.e;
            x91Var = uc2Var.d;
            xh2Var3 = uc2Var.c;
            r31 r31Var3 = uc2Var.b;
            kd2 kd2Var3 = uc2Var.a;
            n32.b(obj);
            l40Var2 = l40Var3;
            r31Var2 = r31Var3;
            xh2Var4 = xh2Var5;
            kd2Var2 = kd2Var3;
        }
        if (!defpackage.bu3.a.a) {
            return null;
        }
        return kd2Var2.f.b("CreateOmidSession", new vc2(kd2Var2, r31Var2, str2, l40Var2, x91Var, xh2Var3, xh2Var4));
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(kd2 kd2Var, r10 r10Var) {
        cd2 cd2Var;
        kd2Var.getClass();
        if (r10Var instanceof cd2) {
            cd2Var = (cd2) r10Var;
            int i = cd2Var.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cd2Var.c = i - Integer.MIN_VALUE;
            } else {
                cd2Var = new cd2(kd2Var, r10Var);
            }
        }
        Object obj = cd2Var.a;
        Object objF = xz0.f();
        int i2 = cd2Var.c;
        if (i2 == 0) {
            n32.b(obj);
            z94 z94Var = kd2Var.f;
            ed2 ed2Var = new ed2(kd2Var, null);
            cd2Var.c = 1;
            z94Var.getClass();
            if (z94.a(z94Var, "ActivateOmid", ed2Var, cd2Var) == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            n32.b(obj);
        }
        if (!defpackage.bu3.a.a) {
            xs3.a("OMSDK failed to activate.", null, 6);
        }
        return j03.a;
    }

    public final j03 a(defpackage.lv3 lv3Var, View view) {
        lv3Var.getClass();
        view.getClass();
        return (j03) this.f.b("RegisterOmidAdView", new gd2(lv3Var, view));
    }
}
