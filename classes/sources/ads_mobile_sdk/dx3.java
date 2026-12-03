package ads_mobile_sdk;

import android.content.Context;
import android.os.Build;
import defpackage.ng1;
import defpackage.vg4;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class dx3 implements vg4 {
    public static final /* synthetic */ int k = 0;
    public final Context a;
    public final String b;
    public final jw0 c;
    public o20 d;
    public o20 e;
    public g83 f;
    public ex0 g;
    public final ng1 h;
    public final defpackage.dx i;
    public String j;

    public dx3(Context context, String str, jw0 jw0Var) {
        context.getClass();
        str.getClass();
        jw0Var.getClass();
        this.a = context;
        this.b = str;
        this.c = jw0Var;
        this.h = tg1.b(false, 1, (Object) null);
        this.i = j21.b((b21) null, 1, (Object) null);
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00ac A[Catch: all -> 0x00b7, TryCatch #2 {all -> 0x00b7, blocks: (B:39:0x00a8, B:41:0x00ac, B:43:0x00b0, B:46:0x00bb, B:48:0x00d0, B:50:0x00d4, B:56:0x00e6, B:52:0x00dc, B:54:0x00e0), top: B:83:0x00a8 }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0127 A[Catch: all -> 0x0149, TryCatch #3 {all -> 0x0149, blocks: (B:60:0x0118, B:62:0x0127, B:63:0x012d), top: B:85:0x0118 }] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x012d A[Catch: all -> 0x0149, TRY_LEAVE, TryCatch #3 {all -> 0x0149, blocks: (B:60:0x0118, B:62:0x0127, B:63:0x012d), top: B:85:0x0118 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object a(dx3 dx3Var, r10 r10Var) throws Throwable {
        ax3 ax3Var;
        ng1 ng1Var;
        ng1 ng1Var2;
        dx3 dx3Var2;
        ng1 ng1Var3;
        String strA;
        o20 o20Var;
        o20 o20Var2;
        o50 o50VarB;
        ng1 ng1Var4;
        String strV;
        dx3 dx3Var3;
        dx3 dx3Var4 = dx3Var;
        if (r10Var instanceof ax3) {
            ax3Var = (ax3) r10Var;
            int i = ax3Var.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                ax3Var.f = i - Integer.MIN_VALUE;
            } else {
                ax3Var = new ax3(dx3Var4, r10Var);
            }
        }
        Object objG = ax3Var.d;
        Object objF = xz0.f();
        int i2 = ax3Var.f;
        try {
            if (i2 == 0) {
                n32.b(objG);
                ng1Var = dx3Var4.h;
                ax3Var.a = dx3Var4;
                ax3Var.b = ng1Var;
                ax3Var.f = 1;
                if (ng1Var.c(null, ax3Var) != objF) {
                }
                return objF;
            }
            if (i2 != 1) {
                if (i2 == 2) {
                    ng1 ng1Var5 = (ng1) ax3Var.b;
                    dx3Var2 = (dx3) ax3Var.a;
                    n32.b(objG);
                    ng1Var2 = ng1Var5;
                    try {
                        strA = dx3Var2.j;
                        if (strA == null) {
                            ex0 ex0Var = dx3Var2.g;
                            if (ex0Var == null) {
                                vz0.l("flags");
                                ex0Var = null;
                            }
                            ex0Var.getClass();
                            if (((Boolean) ex0Var.a("gads:webview_initialization_executor:enabled", Boolean.FALSE, yr.b)).booleanValue()) {
                                o20Var = dx3Var2.e;
                                if (o20Var == null) {
                                    vz0.l("webViewInitializationScope");
                                    o20Var2 = null;
                                }
                                o20Var2 = o20Var;
                            } else {
                                o20Var = dx3Var2.d;
                                if (o20Var == null) {
                                    vz0.l("backgroundScope");
                                    o20Var2 = null;
                                }
                                o20Var2 = o20Var;
                            }
                            cx3 cx3Var = new cx3(dx3Var2, o20Var2, null);
                            sb0 sb0Var = sb0.a;
                            o20Var2.getClass();
                            sb0Var.getClass();
                            o50VarB = zn.b(o20Var2, sb0Var, (s20) null, new vs3(cx3Var, null), 2, (Object) null);
                            jw0 jw0Var = dx3Var2.c;
                            ax3Var.a = dx3Var2;
                            ax3Var.b = ng1Var2;
                            ax3Var.c = o50VarB;
                            ax3Var.f = 3;
                            jw0Var.getClass();
                            Object objB = jw0.b(jw0Var, ax3Var);
                            if (objB != objF) {
                                ng1Var4 = ng1Var2;
                                objG = objB;
                                strV = ((vv0) objG).v();
                                strV.getClass();
                                if (strV.length() <= 0) {
                                }
                            }
                            return objF;
                        }
                        ng1Var2.b(null);
                        return strA;
                    } catch (Throwable th) {
                        th = th;
                        ng1Var3 = ng1Var2;
                        ng1Var4 = ng1Var3;
                        throw th;
                    }
                }
                if (i2 != 3) {
                    if (i2 != 4) {
                        t72.a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    dx3Var3 = (dx3) ax3Var.b;
                    ng1Var3 = (ng1) ax3Var.a;
                    try {
                        n32.b(objG);
                        objG.getClass();
                        strA = dx3Var3.a((String) objG);
                        ng1Var2 = ng1Var3;
                        ng1Var2.b(null);
                        return strA;
                    } catch (Throwable th2) {
                        th = th2;
                        ng1Var4 = ng1Var3;
                        throw th;
                    }
                }
                o50VarB = ax3Var.c;
                ng1 ng1Var6 = (ng1) ax3Var.b;
                dx3 dx3Var5 = (dx3) ax3Var.a;
                try {
                    n32.b(objG);
                    ng1Var4 = ng1Var6;
                    dx3Var2 = dx3Var5;
                    try {
                        strV = ((vv0) objG).v();
                        strV.getClass();
                        if (strV.length() <= 0) {
                            strA = dx3Var2.a(strV);
                            ng1Var2 = ng1Var4;
                            ng1Var2.b(null);
                            return strA;
                        }
                        ax3Var.a = ng1Var4;
                        ax3Var.b = dx3Var2;
                        ax3Var.c = null;
                        ax3Var.f = 4;
                        objG = o50VarB.G(ax3Var);
                        if (objG != objF) {
                            dx3Var3 = dx3Var2;
                            ng1Var3 = ng1Var4;
                            objG.getClass();
                            strA = dx3Var3.a((String) objG);
                            ng1Var2 = ng1Var3;
                            ng1Var2.b(null);
                            return strA;
                        }
                        return objF;
                    } catch (Throwable th3) {
                        th = th3;
                        throw th;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    ng1Var3 = ng1Var6;
                    ng1Var4 = ng1Var3;
                    throw th;
                }
            }
            ng1 ng1Var7 = (ng1) ax3Var.b;
            dx3 dx3Var6 = (dx3) ax3Var.a;
            n32.b(objG);
            ng1Var = ng1Var7;
            dx3Var4 = dx3Var6;
            String str = dx3Var4.j;
            if (str != null) {
                return str;
            }
            ng1Var2 = dx3Var4.h;
            ax3Var.a = dx3Var4;
            ax3Var.b = ng1Var2;
            ax3Var.f = 2;
            if (ng1Var2.c(null, ax3Var) != objF) {
                dx3Var2 = dx3Var4;
                strA = dx3Var2.j;
                if (strA == null) {
                }
                ng1Var2.b(null);
                return strA;
            }
            return objF;
        } finally {
            ng1Var.b(null);
        }
    }

    @Override // defpackage.vg4
    public final Object b(s10 s10Var) {
        Object objH0 = this.i.h0(s10Var);
        return objH0 == xz0.f() ? objH0 : j03.a;
    }

    @Override // defpackage.vg4
    public final Object a(s10 s10Var) {
        return a(this, (r10) s10Var);
    }

    @Override // defpackage.vg4
    public final Object a() {
        if (!ng1.a.b(this.h, null, 1, null)) {
            return null;
        }
        try {
            return this.j;
        } finally {
            ng1.a.c(this.h, null, 1, null);
        }
    }

    public final String a(String str) {
        ex0 ex0Var = this.g;
        if (ex0Var == null) {
            vz0.l("flags");
            ex0Var = null;
        }
        if (ex0Var.A0()) {
            str = as2.H(str, "Android 10; K", "Android " + Build.VERSION.RELEASE + "; " + Build.MODEL + " Build/" + Build.ID, false, 4, (Object) null);
        }
        String str2 = str + " (Mobile; " + this.b + ")";
        this.j = str2;
        return str2;
    }
}
