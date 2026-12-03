package defpackage;

import me.pou.app.App;
import org.chromium.net.NetworkException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class xk1 {
    public int a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;

    public xk1(int i, int i2, int i3, int i4, int i5, int i6, int i7) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = i5;
        this.f = i6;
        this.g = i7;
    }

    public void a(App app, zp2 zp2Var, g33 g33Var) {
        j2 j2VarI;
        int i = this.b;
        if (i == 22) {
            do0 do0Var = (do0) zp2Var.K.g(this.d);
            if (do0Var != null) {
                do0Var.j.e();
                do0Var.n.a(this.e);
                zp2Var.D.l.a(this.e);
                if (g33Var != null) {
                    g33Var.P();
                    return;
                }
                return;
            }
            return;
        }
        switch (i) {
            case 31:
            case 32:
                dl2 dl2VarJ = zp2Var.j(this.c);
                if (dl2VarJ != null) {
                    gl2 gl2VarF = dl2VarJ.f(this.d);
                    if (gl2VarF != null) {
                        for (int i2 = 0; i2 < this.e; i2++) {
                            gl2VarF.h(app, zp2Var, g33Var, false);
                        }
                        break;
                    }
                } else {
                    o2 o2VarG = zp2Var.g(this.c);
                    if (o2VarG != null && (j2VarI = o2VarG.i(this.d)) != null) {
                        for (int i3 = 0; i3 < this.e; i3++) {
                            j2VarI.o(app, zp2Var, g33Var, false);
                        }
                        break;
                    }
                }
                break;
            case 33:
                int i4 = this.e;
                if (i4 > 0) {
                    zp2Var.D.b.a(i4);
                    if (g33Var != null) {
                        g33Var.P();
                        break;
                    }
                }
                break;
            default:
                switch (i) {
                    case 41:
                        int i5 = this.e;
                        if (i5 > 0) {
                            zp2Var.I(i5);
                            zp2Var.E();
                            if (g33Var != null) {
                                g33Var.Q();
                                break;
                            }
                        }
                        break;
                    case 42:
                        do0 do0Var2 = (do0) zp2Var.K.g(this.d);
                        if (do0Var2 != null) {
                            do0Var2.l.g(this.e);
                            zp2Var.v0.a((g33) null);
                            g33Var.P();
                            break;
                        }
                        break;
                    case 43:
                        do0 do0Var3 = (do0) zp2Var.K.g(this.d);
                        if (do0Var3 != null) {
                            do0Var3.l.g(0);
                            break;
                        }
                        break;
                    case 44:
                        switch (this.d) {
                            case 1:
                                zp2Var.u0.b.g(this.e);
                                break;
                            case 2:
                                zp2Var.u0.c.g(this.e);
                                break;
                            case 3:
                                zp2Var.u0.d.g(this.e);
                                break;
                            case 4:
                                zp2Var.u0.e.g(this.e);
                                break;
                            case 5:
                                zp2Var.u0.f.g(this.e);
                                break;
                            case NetworkException.ERROR_CONNECTION_TIMED_OUT /* 6 */:
                                zp2Var.u0.g.g(this.e);
                                break;
                            case NetworkException.ERROR_CONNECTION_REFUSED /* 7 */:
                                zp2Var.u0.h.g(this.e);
                                break;
                            case NetworkException.ERROR_CONNECTION_RESET /* 8 */:
                                zp2Var.u0.i.g(this.e);
                                break;
                        }
                        zp2Var.v0.a((g33) null);
                        g33Var.P();
                        break;
                }
        }
    }

    public boolean b(zp2 zp2Var) {
        int i = this.b;
        if (i == 22) {
            return zp2Var.K.g(this.d) != null;
        }
        switch (i) {
            case 31:
            case 32:
                dl2 dl2VarJ = zp2Var.j(this.c);
                if (dl2VarJ != null && dl2VarJ.f(this.d) != null) {
                    return true;
                }
                o2 o2VarG = zp2Var.g(this.c);
                return (o2VarG == null || o2VarG.a.b(this.d) == null) ? false : true;
            case 33:
                return this.e > 0;
            default:
                switch (i) {
                    case 41:
                        if (this.e > 0) {
                        }
                        break;
                    case 42:
                        if (zp2Var.K.g(this.d) == null || this.e < 0) {
                        }
                        break;
                    case 43:
                        if (zp2Var.K.g(this.d) != null) {
                        }
                        break;
                    case 44:
                        if (this.e >= 0) {
                            switch (this.d) {
                            }
                        }
                        break;
                }
                return false;
        }
    }
}
