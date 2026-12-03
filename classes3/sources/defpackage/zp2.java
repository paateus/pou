package defpackage;

import java.io.Serializable;
import java.util.Calendar;
import java.util.Date;
import org.chromium.net.NetworkException;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class zp2 implements Serializable {
    private static final long serialVersionUID = -5580100793481018411L;
    public static c62 w0;
    public int A;
    public boolean B;
    public boolean C;
    public hv D;
    public x43 E;
    public ij0 F;
    public pt1 G;
    public zl2 H;
    public no2 I;
    public kk J;
    public xo0 K;
    public z71 L;
    public lr1 M;
    public tm N;
    public sd0 O;
    public hf0 P;
    public tf0 Q;
    public pe0 R;
    public ae0 S;
    public wf1 T;
    public sl U;
    public w91 V;
    public un1 W;
    public w73 X;
    public mu0 Y;
    public zt0 Z;
    public boolean a;
    public uq2 a0;
    public y13 b;
    public sj1 b0;
    public boolean c;
    public u62 c0;
    public boolean d;
    public e42 d0;
    public double e;
    public d80 e0;
    public int f;
    public j93 f0;
    public int g;
    public mi0 g0;
    public c62 h;
    public yp0 h0;
    public c62 i;
    public tu i0;
    public float j;
    public gt1 j0;
    public double k;
    public kh0 k0;
    public double l;
    public tq l0;
    public boolean m;
    public kq1 m0;
    public boolean n;
    public wk2 n0;
    public boolean o;
    public yr1 o0;
    public double p;
    public wm2 p0;
    public boolean q;
    public kn2 q0;
    public int r;
    public pc1 r0;
    public int s;
    public ql0 s0;
    public boolean t;
    public nk2 t0;
    public double u;
    public fq2 u0;
    public double v;
    public y1 v0;
    public boolean w;
    public double x;
    public boolean y;
    public boolean z;

    public zp2(boolean z) {
        this.a = z;
        if (w0 == null) {
            w0 = new c62(270);
        }
        this.h = new c62();
        this.i = new c62(55);
        if (z) {
            return;
        }
        this.D = new hv(this);
        this.E = new x43(this);
        this.F = new ij0();
        this.G = new pt1(this);
        this.H = new zl2(this);
        this.I = new no2(this);
        this.J = new kk();
        this.K = new xo0();
        this.L = new z71(this);
        this.M = new lr1(this);
        this.N = new tm();
        this.O = new sd0(null);
        this.R = new pe0(null);
        this.P = new hf0(null);
        this.Q = new tf0(null);
        this.S = new ae0(null);
        this.r0 = new pc1(null);
        this.T = new wf1(this);
        this.U = new sl();
        this.V = new w91(this);
        this.W = new un1();
        this.X = new w73();
        this.Y = new mu0();
        this.Z = new zt0();
        this.a0 = new uq2();
        this.b0 = new sj1();
        this.c0 = new u62(this);
        this.d0 = new e42(this);
        this.e0 = new d80();
        this.f0 = new j93();
        this.g0 = new mi0(this);
        this.h0 = new yp0(this);
        this.i0 = new tu(this);
        this.j0 = new gt1(this);
        this.k0 = new kh0(this);
        this.l0 = new tq();
        this.m0 = new kq1();
        this.n0 = new wk2();
        this.o0 = new yr1();
        this.p0 = new wm2();
        this.q0 = new kn2();
        this.s0 = new ql0(this.F);
        this.t0 = new nk2(this.G);
        this.u0 = new fq2(this);
        this.v0 = new y1(this);
    }

    public void A() {
        if (this.y) {
            this.y = false;
            if (this.x < 30.0d) {
                this.z = true;
            }
        }
    }

    public void B() {
        this.s--;
        this.D.k.a(5);
    }

    public void C() {
        double d = this.u + 2.5d;
        this.u = d;
        if (d >= 100.0d) {
            this.u = 100.0d;
        }
        double d2 = this.x - 0.2d;
        this.x = d2;
        if (d2 < 0.0d) {
            this.x = 0.0d;
        }
    }

    public void D(g33 g33Var, boolean z) {
        if (z) {
            this.C = false;
        } else {
            this.B = false;
        }
        a(15, g33Var);
        this.D.m.a(5);
        fq2 fq2Var = this.u0;
        if (z) {
            fq2Var.i.e();
        } else {
            fq2Var.h.e();
        }
        this.v0.c(800, g33Var);
    }

    public void E() {
        F(this.E);
        F(this.G);
        F(this.H);
        F(this.I);
        F(this.L);
        F(this.M);
        F(this.T);
        F(this.V);
        F(this.c0);
        F(this.d0);
        F(this.g0);
        F(this.h0);
        F(this.i0);
        F(this.j0);
        F(this.k0);
    }

    public final void F(dl2 dl2Var) {
        int iH = h();
        int size = dl2Var.size();
        int i = 0;
        while (i < size) {
            Object obj = dl2Var.get(i);
            i++;
            gl2 gl2Var = (gl2) obj;
            if (gl2Var.k && gl2Var.f.d() <= iH) {
                gl2Var.k = false;
            }
        }
    }

    public final void G(JSONObject jSONObject, o2 o2Var) throws JSONException {
        try {
            JSONObject jSONObjectP = o2Var.p();
            if (jSONObjectP != null) {
                jSONObject.put(o2Var.a.j(), jSONObjectP.toString());
            }
        } catch (Exception unused) {
        }
    }

    public final void H(JSONObject jSONObject, dl2 dl2Var, String str) throws JSONException {
        try {
            jSONObject.put(str, dl2Var.y());
        } catch (Exception unused) {
        }
    }

    public void I(int i) {
        this.h.g(Math.max(1, Math.min(i, w0.d())));
        int iK = k();
        if (this.g > iK) {
            this.g = iK;
        }
    }

    public void J(float f, ut1 ut1Var, g33 g33Var) {
        float fMax = Math.max(0.5f, Math.min(f, 1.0f));
        this.j = fMax;
        if (ut1Var != null) {
            ut1Var.i0(fMax);
        }
        if (g33Var != null) {
            g33Var.w(this.j);
        }
    }

    public zp2 K() {
        zp2 zp2Var = new zp2(true);
        zp2Var.e = this.e;
        zp2Var.j = this.j;
        zp2Var.k = this.k;
        zp2Var.l = this.l;
        zp2Var.m = this.m;
        zp2Var.w = this.w;
        zp2Var.x = this.x;
        zp2Var.y = this.y;
        zp2Var.p = this.p;
        zp2Var.r = this.r;
        zp2Var.t = this.t;
        zp2Var.u = this.u;
        zp2Var.N = this.N;
        zp2Var.O = this.O;
        zp2Var.R = this.R;
        zp2Var.P = this.P;
        zp2Var.Q = this.Q;
        zp2Var.S = this.S;
        zp2Var.r0 = this.r0;
        zp2Var.T = this.T;
        zp2Var.U = this.U;
        zp2Var.V = this.V;
        zp2Var.W = this.W;
        zp2Var.X = this.X;
        zp2Var.Y = this.Y;
        zp2Var.Z = this.Z;
        zp2Var.a0 = this.a0;
        zp2Var.b0 = this.b0;
        zp2Var.n0 = this.n0;
        return zp2Var;
    }

    public void L() {
        this.y = true;
        this.z = false;
    }

    public String M(boolean z) throws JSONException {
        this.e = System.currentTimeMillis() / 1000.0d;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("time", this.e);
            jSONObject.put("rC", this.f);
            jSONObject.put("size", this.j);
            jSONObject.put("fullness", this.k);
            jSONObject.put("obesity", this.l);
            jSONObject.put("light", this.w ? 1 : 0);
            jSONObject.put("energy", this.x);
            jSONObject.put("sleeping", this.y ? 1 : 0);
            jSONObject.put("health", this.p);
            jSONObject.put("nDM", this.r);
            jSONObject.put("dirty", this.t ? 1 : 0);
            jSONObject.put("fun", this.u);
            if (!z) {
                jSONObject.put("lvl", h());
                jSONObject.put("xp", this.g);
                jSONObject.put("poops", this.s);
                jSONObject.put("nWM", this.A);
                jSONObject.put("withered", this.B ? 1 : 0);
                jSONObject.put("witheredF", this.C ? 1 : 0);
                H(jSONObject, this.D, "coins");
                H(jSONObject, this.E, "wallpapers");
                G(jSONObject, this.F);
                H(jSONObject, this.G, "potions");
                H(jSONObject, this.H, "showers");
                H(jSONObject, this.I, "soaps");
                G(jSONObject, this.J);
                G(jSONObject, this.K);
                H(jSONObject, this.L, "lamps");
                H(jSONObject, this.M, "phones");
                G(jSONObject, this.N);
                G(jSONObject, this.O);
                G(jSONObject, this.R);
                G(jSONObject, this.P);
                G(jSONObject, this.Q);
                G(jSONObject, this.S);
                G(jSONObject, this.r0);
                H(jSONObject, this.T, "mustaches");
                G(jSONObject, this.U);
                H(jSONObject, this.V, "lipsticks");
                G(jSONObject, this.W);
                G(jSONObject, this.X);
                G(jSONObject, this.Y);
                G(jSONObject, this.Z);
                G(jSONObject, this.a0);
                G(jSONObject, this.b0);
                G(jSONObject, this.n0);
                H(jSONObject, this.c0, "scenes");
                H(jSONObject, this.d0, "roofs");
                G(jSONObject, this.e0);
                G(jSONObject, this.f0);
                H(jSONObject, this.g0, "flowers");
                H(jSONObject, this.h0, "goals");
                H(jSONObject, this.i0, "clouds");
                H(jSONObject, this.j0, "pools");
                H(jSONObject, this.k0, "floaters");
                G(jSONObject, this.l0);
                G(jSONObject, this.m0);
                G(jSONObject, this.o0);
                G(jSONObject, this.p0);
                G(jSONObject, this.q0);
                try {
                    jSONObject.put("stats", this.u0.d());
                    jSONObject.put("achievements", this.v0.h());
                } catch (Exception unused) {
                }
            }
            return jSONObject.toString();
        } catch (Exception unused2) {
            return "";
        }
    }

    public void N(double d, g33 g33Var) {
        ut1 ut1VarI = g33Var != null ? g33Var.i() : null;
        double d2 = this.k - (6.481E-5d * d);
        this.k = d2;
        if (d2 < 30.0d) {
            if (d2 < 0.0d) {
                this.k = 0.0d;
            }
            if (!this.m) {
                this.m = true;
                if (ut1VarI != null) {
                    ut1VarI.E();
                }
            }
        } else if (this.m) {
            this.m = false;
            if (ut1VarI != null) {
                ut1VarI.F();
            }
        }
        double d3 = this.l;
        if (d3 > 0.0d) {
            double d4 = d3 - (3.858E-5d * d);
            this.l = d4;
            if (d4 < 0.0d) {
                this.l = 0.0d;
            }
        }
        double d5 = 16.0d * d;
        int i = (int) (this.r - d5);
        this.r = i;
        if (i <= 0) {
            this.r = 21600000;
            this.t = true;
            if (ut1VarI != null) {
                ut1VarI.B();
            }
            if (Math.random() < 0.5d) {
                this.s++;
                if (g33Var != null && (g33Var instanceof m42)) {
                    ((m42) g33Var).U();
                }
            }
        }
        double d6 = this.p - ((this.t ? 1.286E-5d : 9.645E-6d) * d);
        this.p = d6;
        if (d6 < 50.0d) {
            if (d6 < 0.0d) {
                this.p = 0.0d;
            }
            if (!this.q) {
                this.q = true;
                if (ut1VarI != null) {
                    ut1VarI.I();
                }
            }
        }
        double d7 = this.u - (4.05E-5d * d);
        this.u = d7;
        if (d7 < 0.0d) {
            this.u = 0.0d;
        }
        double d8 = (this.u * 0.4d) + (this.k * 0.2d);
        double d9 = this.x;
        this.v = d8 + (d9 * 0.2d) + (this.p * 0.2d);
        if (this.y) {
            double d10 = d9 + (3.24E-4d * d);
            this.x = d10;
            if (d10 > 100.0d) {
                this.x = 100.0d;
                this.z = false;
                this.y = false;
                if (ut1VarI != null) {
                    ut1VarI.O();
                }
                if (!this.a) {
                    a(50, g33Var);
                    this.u0.f.e();
                    this.v0.c(400, g33Var);
                }
            }
        } else {
            double d11 = d9 - (5.4E-5d * d);
            this.x = d11;
            if (d11 < 30.0d) {
                if (d11 < 0.0d) {
                    this.x = 0.0d;
                }
                if (!this.w) {
                    L();
                    if (ut1VarI != null) {
                        ut1VarI.J();
                    }
                } else if (!this.z) {
                    this.z = true;
                    if (ut1VarI != null) {
                        ut1VarI.L();
                    }
                }
            }
        }
        int i2 = (int) (this.A - d5);
        this.A = i2;
        if (i2 <= 0) {
            this.A = 21600000;
            this.C = true;
            this.B = true;
            if (g33Var != null) {
                if (g33Var instanceof zn1) {
                    ((zn1) g33Var).o0();
                } else if (g33Var instanceof tl0) {
                    ((tl0) g33Var).k0();
                }
            }
        }
    }

    public boolean P(hj0 hj0Var) {
        int iD;
        if (!this.n) {
            this.n = true;
            this.o = false;
            if (this.k < 30.0d) {
                this.o = true;
            } else if (Math.random() > 0.1d && ((this.k < 90.0d || (this.l < 100.0d && Math.random() > this.l / 100.0d)) && ((iD = hj0Var.h.d()) < 3 || iD < this.u0.b.d() * 0.3f))) {
                this.o = true;
            }
        }
        return this.o;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0064  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void a(int i, g33 g33Var) {
        zp2 zp2Var;
        g33 g33Var2;
        if (h() >= w0.d()) {
            return;
        }
        while (true) {
            int iMin = Math.min(Math.abs(i), Math.abs(this.g));
            i -= iMin;
            int i2 = this.g - iMin;
            this.g = i2;
            if (i2 == 0) {
                this.I(this.h() + 1);
                int iH = this.h();
                this.g = this.k();
                if (g33Var != null) {
                    g33Var.Q();
                }
                this.E();
                int iMin2 = Math.min(iH * 10, 1000);
                this.D.g.a(iMin2);
                if (g33Var != null) {
                    g33Var.P();
                }
                this.c = true;
                if (g33Var != null) {
                    zp2Var = this;
                    g33Var2 = g33Var;
                    g33Var2.I(new x81(g33Var.a, zp2Var, g33Var2, g33Var.b0, iH, iMin2));
                } else {
                    zp2Var = this;
                    g33Var2 = g33Var;
                }
            }
            if (i <= 0 || zp2Var.h() >= w0.d()) {
                return;
            }
            this = zp2Var;
            g33Var = g33Var2;
        }
    }

    public boolean b() {
        return this.x < 90.0d;
    }

    public int c() {
        return this.B ? 3 : 1;
    }

    public int d() {
        return 0;
    }

    public int e() {
        if (this.y || !this.w) {
            return 5;
        }
        if (this.t) {
            return 2;
        }
        if (this.q) {
            return 3;
        }
        return this.m ? 1 : 4;
    }

    public boolean f(String str, int i, int i2) {
        try {
            if (!str.equals("") && !str.equals("reset")) {
                JSONObject jSONObject = new JSONObject(str);
                this.e = jSONObject.getDouble("time");
                this.f = jSONObject.optInt("rC");
                try {
                    this.j = (float) jSONObject.getDouble("size");
                } catch (Exception unused) {
                }
                this.j = Math.max(0.5f, Math.min(this.j, 1.0f));
                try {
                    this.k = jSONObject.getDouble("fullness");
                } catch (Exception unused2) {
                }
                this.k = Math.max(0.0d, Math.min(this.k, 100.0d));
                try {
                    this.l = jSONObject.getDouble("obesity");
                } catch (Exception unused3) {
                }
                this.l = Math.max(0.0d, Math.min(this.l, 100.0d));
                this.w = jSONObject.optInt("light") == 1;
                try {
                    this.x = jSONObject.getDouble("energy");
                } catch (Exception unused4) {
                }
                this.x = Math.max(0.0d, Math.min(this.x, 100.0d));
                this.y = jSONObject.optInt("sleeping") == 1;
                try {
                    this.p = jSONObject.getDouble("health");
                } catch (Exception unused5) {
                }
                this.p = Math.max(0.0d, Math.min(this.p, 100.0d));
                this.r = jSONObject.optInt("nDM");
                this.t = jSONObject.optInt("dirty") == 1;
                try {
                    this.u = jSONObject.getDouble("fun");
                } catch (Exception unused6) {
                }
                this.u = Math.max(0.0d, Math.min(this.u, 100.0d));
                this.s = jSONObject.optInt("poops");
                this.A = jSONObject.optInt("nWM");
                this.B = jSONObject.optInt("withered") == 1;
                this.C = jSONObject.optInt("witheredF") == 1;
                if (!this.a) {
                    n(jSONObject, this.D, "coins", i, i2);
                    n(jSONObject, this.E, "wallpapers", i, i2);
                    m(jSONObject, this.F, i, i2);
                    this.s0.w();
                    n(jSONObject, this.G, "potions", i, i2);
                    this.t0.x();
                    n(jSONObject, this.H, "showers", i, i2);
                    n(jSONObject, this.I, "soaps", i, i2);
                    m(jSONObject, this.J, i, i2);
                    m(jSONObject, this.K, i, i2);
                    if (i2 < 67) {
                        this.K.q(this.D, jSONObject.optString("coins"));
                    }
                    n(jSONObject, this.L, "lamps", i, i2);
                    n(jSONObject, this.M, "phones", i, i2);
                    m(jSONObject, this.N, i, i2);
                    m(jSONObject, this.O, i, i2);
                    m(jSONObject, this.R, i, i2);
                    m(jSONObject, this.P, i, i2);
                    m(jSONObject, this.Q, i, i2);
                    m(jSONObject, this.S, i, i2);
                    m(jSONObject, this.r0, i, i2);
                    n(jSONObject, this.T, "mustaches", i, i2);
                    m(jSONObject, this.U, i, i2);
                    n(jSONObject, this.V, "lipsticks", i, i2);
                    m(jSONObject, this.W, i, i2);
                    m(jSONObject, this.X, i, i2);
                    m(jSONObject, this.Y, i, i2);
                    m(jSONObject, this.Z, i, i2);
                    m(jSONObject, this.a0, i, i2);
                    m(jSONObject, this.b0, i, i2);
                    m(jSONObject, this.n0, i, i2);
                    n(jSONObject, this.c0, "scenes", i, i2);
                    n(jSONObject, this.d0, "roofs", i, i2);
                    m(jSONObject, this.e0, i, i2);
                    m(jSONObject, this.f0, i, i2);
                    n(jSONObject, this.g0, "flowers", i, i2);
                    n(jSONObject, this.h0, "goals", i, i2);
                    n(jSONObject, this.i0, "clouds", i, i2);
                    n(jSONObject, this.j0, "pools", i, i2);
                    n(jSONObject, this.k0, "floaters", i, i2);
                    m(jSONObject, this.l0, i, i2);
                    m(jSONObject, this.m0, i, i2);
                    m(jSONObject, this.o0, i, i2);
                    m(jSONObject, this.p0, i, i2);
                    m(jSONObject, this.q0, i, i2);
                    try {
                        this.u0.c(jSONObject.optString("stats"), i);
                    } catch (Exception unused7) {
                    }
                    try {
                        this.v0.g(jSONObject.optString("achievements"), i);
                    } catch (Exception unused8) {
                    }
                    try {
                        this.g = Math.max(1, jSONObject.optInt("xp"));
                        I(jSONObject.optInt("lvl"));
                        E();
                    } catch (Exception unused9) {
                    }
                }
                return true;
            }
        } catch (Exception unused10) {
        }
        return false;
    }

    public o2 g(int i) {
        if (i == 1) {
            return this.J;
        }
        if (i == 2) {
            return this.N;
        }
        if (i == 15) {
            return this.W;
        }
        if (i == 18) {
            return this.X;
        }
        if (i == 21) {
            return this.a0;
        }
        if (i == 27) {
            return this.Q;
        }
        if (i == 30) {
            return this.b0;
        }
        if (i == 33) {
            return this.l0;
        }
        switch (i) {
            case 4:
                return this.O;
            case 5:
                return this.S;
            case NetworkException.ERROR_CONNECTION_TIMED_OUT /* 6 */:
                return this.R;
            case NetworkException.ERROR_CONNECTION_REFUSED /* 7 */:
                return this.P;
            case NetworkException.ERROR_CONNECTION_RESET /* 8 */:
                return this.F;
            case NetworkException.ERROR_ADDRESS_UNREACHABLE /* 9 */:
                return this.K;
            case NetworkException.ERROR_QUIC_PROTOCOL_FAILED /* 10 */:
                return this.Y;
            case NetworkException.ERROR_OTHER /* 11 */:
                return this.Z;
            default:
                switch (i) {
                    case 36:
                        return this.U;
                    case 37:
                        return this.e0;
                    case 38:
                        return this.f0;
                    case 39:
                        return this.m0;
                    default:
                        switch (i) {
                            case 44:
                                return this.n0;
                            case 45:
                                return this.o0;
                            case 46:
                                return this.p0;
                            case 47:
                                return this.q0;
                            case 48:
                                return this.r0;
                            default:
                                return null;
                        }
                }
        }
    }

    public int h() {
        return this.h.d();
    }

    public int i() {
        float f = this.j;
        if (f == 1.0f) {
            return 3;
        }
        return f >= 0.75f ? 2 : 1;
    }

    public dl2 j(int i) {
        if (i == 3) {
            return this.D;
        }
        if (i == 31) {
            return this.H;
        }
        if (i == 16) {
            return this.G;
        }
        if (i == 17) {
            return this.E;
        }
        if (i == 19) {
            return this.I;
        }
        if (i == 20) {
            return this.M;
        }
        if (i == 28) {
            return this.j0;
        }
        if (i == 29) {
            return this.k0;
        }
        switch (i) {
            case 12:
                return this.L;
            case 13:
                return this.V;
            case 14:
                return this.T;
            default:
                switch (i) {
                    case 22:
                        return this.c0;
                    case 23:
                        return this.d0;
                    case 24:
                        return this.g0;
                    case 25:
                        return this.h0;
                    case 26:
                        return this.i0;
                    default:
                        return null;
                }
        }
    }

    public int k() {
        return (h() + 1) * this.i.d();
    }

    public void l(double d, g33 g33Var) {
        if (d > this.e) {
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(new Date((long) (this.e * 1000.0d)));
            Calendar calendar2 = Calendar.getInstance();
            calendar2.setTime(new Date((long) (1000.0d * d)));
            boolean z = true;
            if (calendar.get(5) == calendar2.get(5) && calendar.get(2) == calendar2.get(2) && (calendar.get(11) >= 3 || calendar2.get(11) < 6)) {
                z = false;
            }
            double d2 = (d - this.e) * 60.0d;
            if (z) {
                d2 /= 3.0d;
            }
            this.e = d;
            N(d2, g33Var);
        }
    }

    public final void m(JSONObject jSONObject, o2 o2Var, int i, int i2) {
        try {
            o2Var.n(jSONObject.optString(o2Var.a.g(i, i2)), i, i2);
        } catch (Exception unused) {
        }
    }

    public final void n(JSONObject jSONObject, dl2 dl2Var, String str, int i, int i2) {
        try {
            dl2Var.w(jSONObject.optString(str), i, i2);
        } catch (Exception unused) {
        }
    }

    public void o() {
        this.f = 285;
        this.e = System.currentTimeMillis() / 1000.0d;
        I(1);
        this.g = k();
        this.j = 0.5f;
        this.k = 30.0d;
        this.m = true;
        this.l = 0.0d;
        this.r = 1800000;
        this.t = false;
        this.p = 100.0d;
        this.q = false;
        this.w = true;
        this.x = 90.0d;
        this.y = false;
        this.z = false;
        this.u = 80.0d;
        this.A = 0;
        this.C = true;
        this.B = true;
        this.D.F();
        this.E.z();
        this.F.o();
        this.G.z();
        this.H.z();
        this.I.z();
        this.J.o();
        this.K.o();
        this.L.z();
        this.M.z();
        this.N.o();
        this.O.o();
        this.R.o();
        this.P.o();
        this.Q.o();
        this.S.o();
        this.r0.o();
        this.T.z();
        this.U.o();
        this.V.z();
        this.W.o();
        this.X.o();
        this.Y.o();
        this.Z.o();
        this.a0.o();
        this.b0.o();
        this.c0.z();
        this.d0.z();
        this.e0.o();
        this.f0.o();
        this.g0.B();
        this.h0.z();
        this.i0.z();
        this.j0.z();
        this.k0.z();
        this.l0.o();
        this.m0.o();
        this.n0.o();
        this.o0.o();
        this.p0.o();
        this.q0.o();
        this.s0.w();
        this.t0.x();
    }

    public void p() {
        double d = this.u + 0.07776d;
        this.u = d;
        if (d > 100.0d) {
            this.u = 100.0d;
        }
    }

    public boolean q() {
        this.n = false;
        return this.o;
    }

    public void r(g33 g33Var) {
        this.t = false;
        a(15, g33Var);
        this.D.j.a(5);
        this.u0.c.e();
        this.v0.c(200, g33Var);
    }

    public void s(g33 g33Var) {
        this.t = false;
        a(15, g33Var);
        this.D.j.a(5);
        this.u0.d.e();
        this.v0.c(200, g33Var);
    }

    public void t(int i, ut1 ut1Var, g33 g33Var) {
        double d = this.x;
        double d2 = i + d;
        this.x = d2;
        if (d2 > 30.0d) {
            if (this.z) {
                this.z = false;
                if (this.y && d2 == 100.0d) {
                    this.y = false;
                    if (ut1Var != null) {
                        ut1Var.O();
                    }
                } else if (ut1Var != null) {
                    ut1Var.H();
                }
            }
            double d3 = this.x;
            if (d3 > 99.0d) {
                if (d3 > 100.0d) {
                    this.x = 100.0d;
                }
                if (d < 90.0d) {
                    this.u0.g.e();
                    this.v0.c(400, g33Var);
                }
            }
        }
    }

    public void v(int i, ut1 ut1Var, g33 g33Var) {
        double d = this.k + i;
        this.k = d;
        if (d >= 100.0d) {
            this.k = 100.0d;
        }
    }

    public void w(int i, ut1 ut1Var, g33 g33Var) {
        double d = this.u + i;
        this.u = d;
        if (d >= 100.0d) {
            this.u = 100.0d;
        }
    }

    public void x() {
        double d = this.u + 0.03888d;
        this.u = d;
        if (d > 100.0d) {
            this.u = 100.0d;
        }
        double d2 = this.x - 1.6199999999999998E-4d;
        this.x = d2;
        if (d2 < 0.0d) {
            this.x = 0.0d;
        }
        double d3 = this.l - 1.1574E-4d;
        this.l = d3;
        if (d3 < 0.0d) {
            this.l = 0.0d;
        }
    }

    public boolean y(hj0 hj0Var, ut1 ut1Var, g33 g33Var) {
        this.n = false;
        if (!this.o) {
            return false;
        }
        this.o = false;
        dj0 dj0VarW = hj0Var.w();
        int iP = dj0VarW.p();
        double d = this.k + iP;
        this.k = d;
        if (d > 100.0d) {
            this.l = Math.min(this.l + (d - 100.0d), 100.0d);
            this.k = 100.0d;
        }
        int iR = dj0VarW.r();
        double d2 = this.p + iR;
        this.p = d2;
        if (iR > 0) {
            if (this.q && d2 > 50.0d) {
                this.q = false;
                if (ut1Var != null) {
                    ut1Var.G();
                }
            }
            if (this.p > 100.0d) {
                this.p = 100.0d;
            }
        } else if (iR < 0) {
            if (!this.q && d2 <= 50.0d) {
                this.q = true;
                if (ut1Var != null) {
                    ut1Var.I();
                }
            }
            if (this.p < 0.0d) {
                this.p = 0.0d;
            }
        }
        double dQ = this.u + dj0VarW.q();
        this.u = dQ;
        if (dQ > 100.0d) {
            this.u = 100.0d;
        }
        J(this.j + (iP * 2.976E-4f), ut1Var, g33Var);
        this.r -= 1800000;
        return true;
    }

    public void z(int i, ut1 ut1Var, g33 g33Var) {
        double d = this.p;
        double d2 = i + d;
        this.p = d2;
        if (d2 > 50.0d) {
            if (this.q) {
                this.q = false;
                if (ut1Var != null) {
                    ut1Var.G();
                }
            }
            double d3 = this.p;
            if (d3 > 99.0d) {
                if (d3 > 100.0d) {
                    this.p = 100.0d;
                }
                if (d < 90.0d) {
                    this.u0.e.e();
                    this.v0.c(300, g33Var);
                }
            }
        }
    }
}
