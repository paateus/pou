package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.util.SparseBooleanArray;
import com.unity3d.services.UnityAdsConstants;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import me.pou.app.App;
import me.pou.app.view.AppView;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class c53 extends uo0 {
    public int A1;
    public b53[] B1;
    public float C1;
    public float D1;
    public b53 E1;
    public ez2[] F1;
    public int G1;
    public int H1;
    public float I1;
    public float J1;
    public float K1;
    public Bitmap L1;
    public ez2[] M1;
    public Paint N0;
    public int N1;
    public Paint O0;
    public int O1;
    public Paint P0;
    public float P1;
    public dz2 Q0;
    public float Q1;
    public float R0;
    public float R1;
    public float S0;
    public float S1;
    public float T0;
    public float T1;
    public float U0;
    public boolean U1;
    public float V0;
    public e53 V1;
    public float W0;
    public mf1 W1;
    public boolean X0;
    public dz2 X1;
    public ut1 Y0;
    public boolean Y1;
    public float Z0;
    public c62 a1;
    public boolean b1;
    public boolean c1;
    public boolean d1;
    public boolean e1;
    public boolean f1;
    public double g1;
    public float h1;
    public float i1;
    public float j1;
    public float k1;
    public float l1;
    public int m1;
    public int n1;
    public int o1;
    public SparseBooleanArray p1;
    public SparseBooleanArray q1;
    public SparseBooleanArray r1;
    public c62 s1;
    public c62 t1;
    public int u1;
    public int v1;
    public boolean w1;
    public float x1;
    public Bitmap y1;
    public int z1;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a implements kf1 {
        public a() {
        }

        @Override // defpackage.kf1
        public void a(mf1 mf1Var, JSONObject jSONObject) throws JSONException {
            c53 c53Var = c53.this;
            if (c53Var.b0 != null) {
                return;
            }
            c53Var.X0((f53) mf1Var, jSONObject);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class b implements kf1 {
        public b() {
        }

        @Override // defpackage.kf1
        public void a(mf1 mf1Var, JSONObject jSONObject) {
            c53.this.b1(jSONObject);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class c implements kf1 {
        public c() {
        }

        @Override // defpackage.kf1
        public void a(mf1 mf1Var, JSONObject jSONObject) {
            c53.this.Y0(jSONObject);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class d implements kf1 {
        public d() {
        }

        @Override // defpackage.kf1
        public void a(mf1 mf1Var, JSONObject jSONObject) {
            int iOptInt = jSONObject.optInt("pI");
            int i = c53.this.F0;
            c53 c53Var = c53.this;
            if (iOptInt == i) {
                c53Var.g1 = c53Var.m0 + 0.5d;
                c53 c53Var2 = c53.this;
                c53Var2.f1 = true;
                c53Var2.e1 = true;
                return;
            }
            f53 f53Var = (f53) c53Var.f0(iOptInt);
            if (f53Var != null) {
                f53Var.o = c53.this.m0 + 0.5d;
                f53Var.n = true;
                f53Var.m = true;
            }
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class e implements kf1 {
        public e() {
        }

        @Override // defpackage.kf1
        public void a(mf1 mf1Var, JSONObject jSONObject) {
            int iOptInt = jSONObject.optInt("pI");
            int i = c53.this.F0;
            c53 c53Var = c53.this;
            if (iOptInt == i) {
                c53Var.g1 = c53Var.m0 + 0.5d;
                c53 c53Var2 = c53.this;
                c53Var2.f1 = true;
                c53Var2.e1 = true;
                return;
            }
            f53 f53Var = (f53) c53Var.f0(iOptInt);
            if (f53Var != null) {
                f53Var.o = c53.this.m0 + 0.5d;
                f53Var.n = true;
                f53Var.m = true;
            }
        }
    }

    public c53(App app, zp2 zp2Var, do0 do0Var) {
        super(app, zp2Var, do0Var);
    }

    private void S0() throws JSONException {
        f53 f53Var;
        int i;
        int i2 = 0;
        if (this.e1) {
            f53Var = null;
            i = 0;
        } else {
            f53Var = (f53) this.G0;
            i = 1;
        }
        ArrayList arrayList = this.J0;
        int size = arrayList.size();
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            f53 f53Var2 = (f53) ((mf1) obj);
            if (!f53Var2.m) {
                i++;
                f53Var = f53Var2;
            }
        }
        if (i != 1) {
            if (i == 0) {
                w0();
                return;
            }
            return;
        }
        if ((f53Var == this.G0 ? this.a1 : f53Var.s).d() < this.m1) {
            this.Y1 = true;
            return;
        }
        ff1 ff1Var = this.G0;
        double d2 = this.m0;
        if (f53Var == ff1Var) {
            this.g1 = d2 + 0.5d;
            this.f1 = true;
            this.e1 = true;
            this.Y0.a();
            return;
        }
        f53Var.o = d2 + 0.5d;
        f53Var.n = true;
        f53Var.m = true;
        f53Var.f.a();
    }

    private void U0() {
        ArrayList arrayList = this.J0;
        int size = arrayList.size();
        int i = 0;
        f53 f53Var = null;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            f53 f53Var2 = (f53) ((mf1) obj);
            if (!f53Var2.m && (f53Var == null || f53Var2.s.d() > f53Var.s.d())) {
                f53Var = f53Var2;
            }
        }
        if (f53Var == null) {
            ArrayList arrayList2 = this.J0;
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                f53 f53Var3 = (f53) ((mf1) obj2);
                if (f53Var == null || f53Var3.s.d() > f53Var.s.d()) {
                    f53Var = f53Var3;
                }
            }
            if (this.a1.d() > f53Var.s.d()) {
                this.W1 = null;
                this.X1.a = "";
                this.k1 = (-this.a1.d()) * this.x1;
                this.l1 = this.b * 0.5f;
                this.y0.o(this.x0 + ": " + this.v0.d());
                C0(this.w0.d());
                this.Y0.a();
                return;
            }
            f53Var.f.a();
        }
        this.W1 = f53Var;
        this.X1.o(f53Var.d);
        this.k1 = (-f53Var.s.d()) * this.x1;
        this.l1 = this.b * 0.5f;
        this.y0.o(this.x0 + ": " + f53Var.j.d());
        C0(f53Var.k.d());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Y0(JSONObject jSONObject) {
        int iOptInt = jSONObject.optInt("pI");
        boolean zOptBoolean = jSONObject.optBoolean("sH");
        int iOptInt2 = jSONObject.optInt("fHI");
        int i = (zOptBoolean ? 1 : 2) + iOptInt2;
        boolean zOptBoolean2 = jSONObject.optBoolean("cCo");
        boolean zOptBoolean3 = jSONObject.optBoolean("cCl");
        if (iOptInt == this.F0) {
            synchronized (this.H0) {
                this.V1 = new e53(iOptInt2, zOptBoolean, zOptBoolean2, zOptBoolean3);
            }
        } else {
            f53 f53Var = (f53) f0(iOptInt);
            if (f53Var != null) {
                synchronized (f53Var) {
                    f53Var.w = new e53(iOptInt2, zOptBoolean, zOptBoolean2, zOptBoolean3);
                }
            }
        }
        if (zOptBoolean2) {
            this.q1.put(i, false);
        }
        if (zOptBoolean3) {
            this.r1.put(i, false);
        }
    }

    private void Z0(boolean z, int i) throws JSONException {
        boolean z2;
        boolean z3;
        this.b1 = false;
        int i2 = i + (z ? 1 : 2);
        this.a1.g(i2);
        ut1 ut1Var = this.Y0;
        float f = i2 * this.x1;
        ut1Var.f = f;
        this.k1 = -f;
        ut1Var.e = this.Z0;
        ut1Var.i = -this.i1;
        if (!this.C0 || this.D0) {
            this.v0.g(i2);
            this.y0.o(this.x0 + ": " + i2);
        }
        if (this.p1.get(i2)) {
            boolean z4 = this.C0;
            if (!z4 || this.D0) {
                if (z4) {
                    f1(0, i, z, false, false);
                }
                this.g1 = this.m0 + 0.8d;
                this.f1 = true;
                this.e1 = true;
            }
            h1(i2);
        } else {
            if (i2 > this.m1 && this.Y1) {
                this.g1 = this.m0 + 0.5d;
                this.f1 = true;
                this.e1 = true;
                this.Y0.a();
            }
            if (!this.C0 || this.D0) {
                synchronized (this.q1) {
                    z2 = this.q1.get(i2);
                    z3 = this.r1.get(i2);
                    this.q1.put(i2, false);
                    this.r1.put(i2, false);
                }
                if (this.C0) {
                    f1(0, i, z, z2, z3);
                }
                b53 b53VarW0 = W0(i2);
                if (z2) {
                    W(1);
                    if (this.C0 && b53VarW0 != null) {
                        b53VarW0.P = this.F0;
                    }
                } else if (z3) {
                    float f2 = this.U0 + this.W0;
                    this.U0 = f2;
                    float f3 = this.b;
                    if (f2 > f3) {
                        this.U0 = f3;
                    }
                    if (this.C0 && b53VarW0 != null) {
                        b53VarW0.Q = this.F0;
                    }
                }
            }
        }
        if (i2 > this.m1) {
            this.m1 = i2;
        }
        this.c1 = true;
        this.a.m.d(Math.random() > 0.5d ? ap2.r : ap2.s);
    }

    private void e1(boolean z) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("sH", z);
            this.G0.a.i(421, jSONObject.toString());
        } catch (Exception unused) {
        }
    }

    private void f1(int i, int i2, boolean z, boolean z2, boolean z3) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("pI", i);
            jSONObject.put("fHI", i2);
            jSONObject.put("sH", z);
            jSONObject.put("cCo", z2);
            jSONObject.put("cCl", z3);
            x0(422, jSONObject.toString());
        } catch (Exception unused) {
        }
    }

    private void g1(int i) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("pI", i);
            x0(432, jSONObject.toString());
        } catch (Exception unused) {
        }
    }

    @Override // defpackage.g33
    public void B(int i, float f, float f2) throws JSONException {
        if (this.b0 == null && f2 > this.o && this.b1) {
            boolean z = f < this.d;
            if (!this.C0) {
                Z0(z, this.a1.d());
                if (this.X0) {
                    return;
                }
                this.X0 = true;
                return;
            }
            if (this.D0) {
                Z0(z, this.a1.d());
            } else {
                if (this.U1) {
                    return;
                }
                this.U1 = true;
                e1(z);
                Z0(z, this.a1.d());
            }
        }
    }

    @Override // defpackage.uo0
    public void D0(double d2) throws JSONException {
        float f;
        e53 e53Var;
        b53 b53Var;
        boolean z;
        boolean z2;
        int i;
        boolean z3 = this.C0;
        if (!z3 || this.D0) {
            T0(z3);
        }
        float f2 = this.j1;
        float f3 = f2 + ((this.k1 - f2) / 5.0f);
        this.j1 = f3;
        int iMax = Math.max(0, (int) (((-f3) - this.l1) / this.x1));
        int i2 = this.z1 + iMax;
        for (int i3 = iMax; i3 < i2; i3++) {
            if ((i3 < this.u1 || i3 >= this.v1) && !this.p1.get(i3)) {
                int i4 = 0;
                while (true) {
                    b53[] b53VarArr = this.B1;
                    int i5 = this.A1;
                    int i6 = i5 + 1;
                    this.A1 = i6;
                    b53Var = b53VarArr[i5];
                    int i7 = this.z1;
                    if (i6 == i7) {
                        this.A1 = 0;
                    }
                    int i8 = i4 + 1;
                    if (i4 >= i7 + 1 || (i = b53Var.O) == i3 || i < iMax || i >= i2) {
                        break;
                    } else {
                        i4 = i8;
                    }
                }
                b53Var.O = i3;
                b53Var.x((i3 * this.x1) - b53Var.g, this.D1);
                b53Var.q = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                if (b53Var == this.E1) {
                    this.E1 = null;
                }
                synchronized (this.q1) {
                    z = this.q1.get(i3);
                    z2 = this.r1.get(i3);
                }
                if (z) {
                    b53Var.M = true;
                    if (this.E1 == null) {
                        this.E1 = b53Var;
                    }
                } else {
                    b53Var.M = false;
                }
                if (z || !z2) {
                    b53Var.N = false;
                } else {
                    b53Var.N = true;
                    if (this.E1 == null) {
                        this.E1 = b53Var;
                    }
                }
            }
        }
        this.u1 = iMax;
        this.v1 = i2;
        for (b53 b53Var2 : this.B1) {
            if (b53Var2.q != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                b53Var2.C();
                float f4 = b53Var2.l;
                float f5 = this.D1;
                float f6 = b53Var2.q;
                if (f4 < f5) {
                    b53Var2.q = f6 + this.J1;
                } else {
                    b53Var2.q = f6 - this.J1;
                }
            }
        }
        if (this.C0 && !this.D0) {
            synchronized (this.H0) {
                try {
                    e53Var = this.V1;
                    if (e53Var != null) {
                        this.V1 = null;
                    } else {
                        e53Var = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (e53Var != null) {
                boolean z4 = e53Var.b;
                int iD = this.a1.d();
                int i9 = e53Var.a;
                int i10 = (z4 ? 1 : 2) + i9;
                boolean z5 = e53Var.c;
                boolean z6 = e53Var.d;
                if (iD != i10) {
                    Z0(z4, i9);
                }
                this.v0.g(i10);
                if (this.W1 == null) {
                    this.y0.o(this.x0 + ": " + i10);
                }
                if (i10 > this.m1) {
                    this.m1 = i10;
                }
                if (this.p1.get(i10)) {
                    this.g1 = this.m0 + 0.8d;
                    this.f1 = true;
                    this.e1 = true;
                } else if (z5 || z6) {
                    if (z5) {
                        W(1);
                    }
                    if (z6) {
                        float f7 = this.U0 + this.W0;
                        this.U0 = f7;
                        float f8 = this.b;
                        if (f7 > f8) {
                            this.U0 = f8;
                        }
                    }
                    b53 b53VarW0 = W0(i10);
                    if (b53VarW0 != null) {
                        boolean z7 = (iD == i10 && !this.c1) || iD > i10;
                        if (z5) {
                            if (z7) {
                                this.a.m.d(ap2.p);
                                d(this.l1 + this.j1 + b53VarW0.k + b53VarW0.K.i(), b53VarW0.l + b53VarW0.K.j());
                                b53VarW0.M = false;
                                if (b53VarW0 == this.E1) {
                                    this.E1 = null;
                                }
                            } else {
                                b53VarW0.P = this.F0;
                            }
                        } else if (z6) {
                            if (z7) {
                                this.a.m.d(ap2.A);
                                b53VarW0.N = false;
                                if (b53VarW0 == this.E1) {
                                    this.E1 = null;
                                }
                            } else {
                                b53VarW0.Q = this.F0;
                            }
                        }
                    }
                }
                this.U1 = false;
                this.V1 = null;
            }
        }
        this.Y0.t0();
        ut1 ut1Var = this.Y0;
        if (ut1Var.i != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            ut1Var.u0();
            if (!this.c1) {
                boolean z8 = this.d1;
                ut1 ut1Var2 = this.Y0;
                if (z8) {
                    if (ut1Var2.e < this.I1) {
                        ut1Var2.i += this.J1;
                    } else {
                        ut1Var2.i -= this.J1;
                    }
                } else if (ut1Var2.e < this.Z0) {
                    ut1Var2.i += this.J1;
                } else {
                    ut1Var2.i -= this.J1;
                }
            }
        }
        if (this.c1) {
            int iD2 = this.a1.d();
            boolean z9 = this.p1.get(iD2);
            ut1 ut1Var3 = this.Y0;
            if (z9) {
                float f9 = ut1Var3.e;
                float f10 = this.I1;
                if (f9 < f10) {
                    ut1Var3.i += this.h1;
                } else {
                    this.c1 = false;
                    this.d1 = true;
                    ut1Var3.e = f10 + this.K1;
                    ut1Var3.i = -this.J1;
                    this.a.m.d(Math.random() < 0.5d ? ap2.M : ap2.N);
                }
            } else if (ut1Var3.e < this.Z0) {
                ut1Var3.i += this.h1;
            } else {
                this.c1 = false;
                if (!this.e1) {
                    this.b1 = true;
                }
                b53 b53VarW02 = W0(iD2);
                if (b53VarW02 != null) {
                    d1(b53VarW02);
                    if (b53VarW02.M && (!this.C0 || b53VarW02.P == this.F0)) {
                        this.a.m.d(ap2.p);
                        d(this.l1 + this.j1 + b53VarW02.k + b53VarW02.K.i(), b53VarW02.l + b53VarW02.K.j());
                        b53VarW02.M = false;
                        if (b53VarW02 == this.E1) {
                            this.E1 = null;
                        }
                    } else if (b53VarW02.N && (!this.C0 || b53VarW02.Q == this.F0)) {
                        this.a.m.d(ap2.A);
                        b53VarW02.N = false;
                        if (b53VarW02 == this.E1) {
                            this.E1 = null;
                        }
                    }
                } else {
                    ut1 ut1Var4 = this.Y0;
                    ut1Var4.e = this.Z0;
                    ut1Var4.i = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                }
            }
        }
        if (!this.e1 && this.X0) {
            float f11 = this.U0 - this.V0;
            this.U0 = f11;
            float f12 = this.T0;
            float f13 = f12 + ((f11 - f12) / 5.0f);
            this.T0 = f13;
            float f14 = f13 / this.b;
            double d3 = f14;
            this.O0.setColor(Color.rgb(d3 < 0.5d ? 255 : (int) ((1.0d - ((d3 - 0.5d) * 2.0d)) * 255.0d), d3 <= 0.5d ? (int) (f14 * 510.0f) : 255, 0));
            boolean z10 = this.C0;
            if ((!z10 || this.D0) && this.T0 < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                if (z10) {
                    g1(0);
                    this.g1 = d2 + 0.5d;
                    this.f1 = true;
                    this.e1 = true;
                } else {
                    a0(false, this.a.getResources().getString(xz1.W1));
                }
            }
        }
        if (this.e1 && this.f1 && d2 > this.g1) {
            this.f1 = false;
            if (this.C0) {
                U0();
                if (this.D0) {
                    S0();
                }
            } else {
                a0(false, this.a.getResources().getString(xz1.B1));
            }
        }
        if (this.C0) {
            ArrayList arrayList = this.J0;
            int size = arrayList.size();
            int i11 = 0;
            while (i11 < size) {
                Object obj = arrayList.get(i11);
                i11++;
                i1((f53) ((mf1) obj), d2);
            }
        }
        while (true) {
            float f15 = this.S1;
            f = this.j1;
            if (f15 >= (-f) + this.R1) {
                break;
            }
            int i12 = this.O1;
            int i13 = i12 + 1;
            this.O1 = i13;
            if (i13 == this.N1) {
                this.O1 = 0;
            }
            ez2 ez2Var = this.M1[i12];
            ez2Var.x(f15 - ez2Var.g, this.P1 + (((float) Math.random()) * (this.Q1 - this.P1)));
            this.S1 += this.T1;
        }
        b53 b53Var3 = this.E1;
        ut1 ut1Var5 = this.Y0;
        if (b53Var3 == null) {
            ut1Var5.z((-f) + this.b, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            return;
        }
        float fI = b53Var3.k + b53Var3.K.i();
        b53 b53Var4 = this.E1;
        ut1Var5.z(fI, b53Var4.l + b53Var4.K.j());
    }

    @Override // defpackage.uo0, defpackage.g33
    public void F() {
        super.F();
        boolean z = AppView.p < 1.3f;
        StringBuilder sb = new StringBuilder("games/hop/water");
        sb.append(z ? "_r" : "");
        sb.append(".png");
        Bitmap bitmapT = n23.t(sb.toString());
        for (int i = 0; i < this.G1; i++) {
            this.F1[i].q(bitmapT);
        }
        float f = this.c * 0.85f;
        this.I1 = f;
        this.D1 = f - (this.y1.getHeight() - this.C1);
        float f2 = this.f;
        float f3 = 45.0f * f2;
        float f4 = this.o;
        this.R0 = f4;
        this.S0 = f4 + f3;
        this.Q0.l(15.0f * f2, f4 + (f3 / 2.0f) + (f2 * 11.0f));
        float f5 = this.S0;
        float f6 = this.f;
        this.P1 = f5 + (f6 * 10.0f);
        this.Q1 = this.I1 - (f6 * 20.0f);
        this.R1 = this.b + (this.L1.getWidth() / 2);
        this.T1 = this.b / (this.N1 - 1);
        this.X1.l(this.d, this.c - (this.f * 10.0f));
    }

    @Override // defpackage.uo0, defpackage.g33
    public void K(double d2) {
        super.K(d2);
        this.Y0.o0(d2);
        if (this.C0) {
            ArrayList arrayList = this.J0;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((mf1) obj).f.o0(d2);
            }
        }
    }

    public final void T0(boolean z) {
        while (true) {
            int i = this.m1;
            int i2 = this.o1;
            int i3 = i + i2;
            int i4 = this.n1;
            if (i3 <= i4) {
                return;
            }
            int i5 = i2 + i4;
            while (i4 < i5) {
                boolean z2 = i4 > 5 && !this.w1 && Math.random() < 0.30000001192092896d;
                if (z2) {
                    this.p1.put(i4, true);
                } else {
                    this.s1.b();
                    this.t1.b();
                    if (this.s1.d() <= 0) {
                        this.s1.g(5);
                        this.q1.put(i4, true);
                    } else if (this.t1.d() <= 0) {
                        this.t1.g(20);
                        this.r1.put(i4, true);
                    }
                }
                this.w1 = z2;
                i4++;
            }
            this.n1 = i5;
            if (z) {
                x0(411, V0(i5 - this.o1).toString());
            }
        }
    }

    public final JSONObject V0(int i) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONArray jSONArray = new JSONArray();
            JSONArray jSONArray2 = new JSONArray();
            JSONArray jSONArray3 = new JSONArray();
            while (i < this.n1) {
                if (this.p1.get(i)) {
                    jSONArray.put(i);
                }
                if (this.q1.get(i)) {
                    jSONArray2.put(i);
                }
                if (this.r1.get(i)) {
                    jSONArray3.put(i);
                }
                i++;
            }
            jSONObject.put("ga", jSONArray);
            jSONObject.put("co", jSONArray2);
            jSONObject.put("cl", jSONArray3);
            jSONObject.put("nDH", this.n1);
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    public final b53 W0(int i) {
        for (b53 b53Var : this.B1) {
            if (b53Var.O == i) {
                return b53Var;
            }
        }
        return null;
    }

    public final void X0(f53 f53Var, JSONObject jSONObject) throws JSONException {
        boolean z;
        boolean z2;
        boolean zOptBoolean = jSONObject.optBoolean("sH");
        if (f53Var.m) {
            return;
        }
        int iD = f53Var.s.d();
        int i = (zOptBoolean ? 1 : 2) + iD;
        synchronized (this.q1) {
            try {
                z = this.q1.get(i);
                z2 = this.r1.get(i);
                if (z) {
                    this.q1.put(i, false);
                }
                if (z2) {
                    this.r1.put(i, false);
                }
            } finally {
            }
        }
        f1(f53Var.c, iD, zOptBoolean, z, z2);
        synchronized (f53Var) {
            try {
                if (f53Var.w == null) {
                    f53Var.w = new e53(iD, zOptBoolean, z, z2);
                }
            } finally {
            }
        }
    }

    public final void a1(f53 f53Var, e53 e53Var) {
        ut1 ut1Var = f53Var.f;
        f53Var.t = false;
        int i = e53Var.a + (e53Var.b ? 1 : 2);
        f53Var.s.g(i);
        float f = i * this.x1;
        ut1Var.f = f;
        if (this.W1 == f53Var) {
            this.k1 = -f;
        }
        ut1Var.e = f53Var.r;
        ut1Var.i = -this.i1;
        f53Var.j.g(i);
        if (this.W1 == f53Var) {
            this.y0.o(this.x0 + ": " + i);
        }
        if (this.p1.get(i)) {
            h1(i);
            f53Var.o = this.m0 + 0.8d;
            f53Var.n = true;
            f53Var.m = true;
        } else {
            if (i > this.m1 && this.Y1) {
                f53Var.o = this.m0 + 0.5d;
                f53Var.n = true;
                f53Var.m = true;
                f53Var.f.a();
            }
            b53 b53VarW0 = W0(i);
            if (e53Var.c) {
                f53Var.k.a(1);
                if (this.W1 == f53Var) {
                    C0(f53Var.k.d());
                }
                if (b53VarW0 != null) {
                    this.a.m.e(ap2.p, 0.1f);
                    b53VarW0.M = false;
                    if (b53VarW0 == this.E1) {
                        this.E1 = null;
                    }
                }
            } else if (e53Var.d) {
                float f2 = f53Var.q + this.W0;
                f53Var.q = f2;
                float f3 = this.b;
                if (f2 > f3) {
                    f53Var.q = f3;
                }
                if (b53VarW0 != null) {
                    this.a.m.e(ap2.A, 0.1f);
                    b53VarW0.N = false;
                    if (b53VarW0 == this.E1) {
                        this.E1 = null;
                    }
                }
            }
        }
        if (i > this.m1) {
            this.m1 = i;
        }
        f53Var.u = true;
        this.a.m.e(Math.random() > 0.5d ? ap2.r : ap2.s, 0.1f);
    }

    @Override // defpackage.uo0, defpackage.g33
    public void b(Canvas canvas, float f) {
        canvas.drawRect(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, this.b, this.c, this.N0);
        if (this.b0 == null) {
            canvas.drawRect(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, this.R0, this.T0, this.S0, this.O0);
            canvas.drawRect(this.T0, this.R0, this.b, this.S0, this.P0);
            this.Q0.c(canvas);
            canvas.save();
            canvas.translate(this.l1 + this.j1, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            for (ez2 ez2Var : this.M1) {
                ez2Var.f(canvas);
            }
            for (b53 b53Var : this.B1) {
                b53Var.f(canvas);
            }
            if (this.C0) {
                ArrayList arrayList = this.J0;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((mf1) obj).f.d(canvas);
                }
            }
            this.Y0.e(canvas, f);
            for (ez2 ez2Var2 : this.F1) {
                ez2Var2.f(canvas);
            }
            canvas.restore();
            if (this.W1 != null) {
                this.X1.c(canvas);
            }
        }
        super.b(canvas, f);
    }

    public final void b1(JSONObject jSONObject) {
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("ga");
        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("co");
        JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray("cl");
        if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray2 == null || jSONArrayOptJSONArray3 == null) {
            this.G0.a.i(Sdk.SDKError.Reason.BLACK_SCREEN_DETECTION_ERROR_VALUE, "{}");
        } else {
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                this.p1.put(jSONArrayOptJSONArray.optInt(i), true);
            }
            int length2 = jSONArrayOptJSONArray2.length();
            for (int i2 = 0; i2 < length2; i2++) {
                this.q1.put(jSONArrayOptJSONArray2.optInt(i2), true);
            }
            int length3 = jSONArrayOptJSONArray3.length();
            for (int i3 = 0; i3 < length3; i3++) {
                this.r1.put(jSONArrayOptJSONArray3.optInt(i3), true);
            }
        }
        this.n1 = jSONObject.optInt("nDH");
    }

    @Override // defpackage.uo0
    public JSONObject c0() {
        T0(false);
        return V0(0);
    }

    public final void c1(ut1 ut1Var, int i) {
        h1(i);
        ut1Var.b(i * this.x1, this.I1 + this.K1);
        ut1Var.i = -this.J1;
    }

    @Override // defpackage.uo0
    public JSONObject d0() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("sHI", this.n1);
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    public final void d1(b53 b53Var) {
        if (b53Var == null) {
            return;
        }
        synchronized (b53Var) {
            try {
                b53Var.l = this.D1 + this.K1;
                b53Var.q = -this.J1;
                if (!this.c1 && this.a1.d() == b53Var.O) {
                    ut1 ut1Var = this.Y0;
                    ut1Var.e = this.Z0 + this.K1;
                    ut1Var.i = -this.J1;
                }
                if (this.C0) {
                    ArrayList arrayList = this.J0;
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        f53 f53Var = (f53) ((mf1) obj);
                        if (f53Var.s.d() == b53Var.O && !f53Var.u) {
                            ut1 ut1Var2 = f53Var.f;
                            ut1Var2.e = f53Var.r + this.K1;
                            ut1Var2.i = -this.J1;
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.uo0
    public JSONObject e0(JSONObject jSONObject) throws JSONException {
        int i = 0;
        JSONObject jSONObjectV0 = V0(jSONObject == null ? 0 : jSONObject.optInt("sHI"));
        try {
            JSONArray jSONArray = new JSONArray();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("pI", 0);
            jSONObject2.put("sc", this.v0.d());
            jSONObject2.put("cC", this.w0.d());
            jSONObject2.put("hI", this.a1.d());
            jSONObject2.put("tR", this.T0 / this.b);
            jSONArray.put(jSONObject2);
            ArrayList arrayList = this.J0;
            int size = arrayList.size();
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                f53 f53Var = (f53) ((mf1) obj);
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("pI", f53Var.c);
                jSONObject3.put("sc", f53Var.j.d());
                jSONObject3.put("cC", f53Var.k.d());
                jSONObject3.put("hI", f53Var.s.d());
                jSONObject3.put("tR", f53Var.p / this.b);
                jSONArray.put(jSONObject3);
            }
            jSONObjectV0.put("pS", jSONArray);
        } catch (Exception unused) {
        }
        return jSONObjectV0;
    }

    @Override // defpackage.uo0
    public void h0(JSONObject jSONObject) {
        b1(jSONObject);
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("pS");
        if (jSONArrayOptJSONArray != null) {
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                int iOptInt = jSONObjectOptJSONObject.optInt("pI");
                if (iOptInt == this.F0) {
                    this.v0.g(jSONObjectOptJSONObject.optInt("sc"));
                    this.w0.g(jSONObjectOptJSONObject.optInt("cC"));
                    int iOptInt2 = jSONObjectOptJSONObject.optInt("hI");
                    this.a1.g(iOptInt2);
                    float fOptDouble = (float) (jSONObjectOptJSONObject.optDouble("tR") * this.b);
                    this.U0 = fOptDouble;
                    this.T0 = fOptDouble;
                    this.c1 = false;
                    if (this.p1.get(iOptInt2)) {
                        this.d1 = true;
                        c1(this.Y0, iOptInt2);
                        this.b1 = false;
                    } else {
                        this.d1 = false;
                        this.Y0.b(iOptInt2 * this.x1, this.Z0);
                        d1(W0(iOptInt2));
                        this.b1 = true;
                    }
                    if (this.W1 == null) {
                        this.k1 = (-iOptInt2) * this.x1;
                    }
                    this.U1 = false;
                } else {
                    f53 f53Var = (f53) f0(iOptInt);
                    if (f53Var != null) {
                        f53Var.j.g(jSONObjectOptJSONObject.optInt("sc"));
                        if (this.W1 == f53Var) {
                            this.y0.o(this.x0 + ": " + f53Var.j.d());
                        }
                        f53Var.k.g(jSONObjectOptJSONObject.optInt("cC"));
                        if (this.W1 == f53Var) {
                            C0(f53Var.k.d());
                        }
                        int iOptInt3 = jSONObjectOptJSONObject.optInt("hI");
                        f53Var.s.g(iOptInt3);
                        float fOptDouble2 = (float) (jSONObjectOptJSONObject.optDouble("tR") * this.b);
                        f53Var.q = fOptDouble2;
                        f53Var.p = fOptDouble2;
                        f53Var.u = false;
                        if (this.p1.get(iOptInt3)) {
                            f53Var.v = true;
                            c1(f53Var.f, iOptInt3);
                        } else {
                            f53Var.v = false;
                            f53Var.f.b(iOptInt3 * this.x1, f53Var.r);
                            d1(W0(iOptInt3));
                        }
                        if (this.W1 == f53Var) {
                            this.k1 = (-iOptInt3) * this.x1;
                        }
                    }
                }
            }
        }
    }

    public final void h1(int i) {
        ez2[] ez2VarArr = this.F1;
        int i2 = this.H1;
        int i3 = i2 + 1;
        this.H1 = i3;
        ez2 ez2Var = ez2VarArr[i2];
        if (i3 == this.G1) {
            this.H1 = 0;
        }
        ez2Var.x((i * this.x1) - ez2Var.g, this.I1);
    }

    public final void i1(f53 f53Var, double d2) throws JSONException {
        synchronized (f53Var) {
            try {
                e53 e53Var = f53Var.w;
                if (e53Var != null) {
                    a1(f53Var, e53Var);
                    f53Var.w = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        ut1 ut1Var = f53Var.f;
        ut1Var.t0();
        if (ut1Var.i != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            ut1Var.u0();
            if (!f53Var.u) {
                boolean z = f53Var.v;
                float f = ut1Var.e;
                if (z) {
                    float f2 = this.I1;
                    float f3 = ut1Var.i;
                    if (f < f2) {
                        ut1Var.i = f3 + this.J1;
                    } else {
                        ut1Var.i = f3 - this.J1;
                    }
                } else {
                    float f4 = f53Var.r;
                    float f5 = ut1Var.i;
                    if (f < f4) {
                        ut1Var.i = f5 + this.J1;
                    } else {
                        ut1Var.i = f5 - this.J1;
                    }
                }
            }
        }
        if (f53Var.u) {
            int iD = f53Var.s.d();
            boolean z2 = this.p1.get(iD);
            float f6 = ut1Var.e;
            if (z2) {
                float f7 = this.I1;
                if (f6 < f7) {
                    ut1Var.i += this.h1;
                } else {
                    f53Var.u = false;
                    f53Var.v = true;
                    ut1Var.e = f7 + this.K1;
                    ut1Var.i = -this.J1;
                    this.a.m.e(Math.random() < 0.5d ? ap2.M : ap2.N, 0.1f);
                }
            } else if (f6 < f53Var.r) {
                ut1Var.i += this.h1;
            } else {
                f53Var.u = false;
                if (!f53Var.m) {
                    f53Var.t = true;
                }
                b53 b53VarW0 = W0(iD);
                if (b53VarW0 != null) {
                    d1(b53VarW0);
                } else {
                    ut1 ut1Var2 = f53Var.f;
                    ut1Var2.e = f53Var.r;
                    ut1Var2.i = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                }
            }
        }
        if (!f53Var.m && this.X0) {
            float f8 = f53Var.q - this.V0;
            f53Var.q = f8;
            float f9 = f53Var.p;
            float f10 = f9 + ((f8 - f9) / 5.0f);
            f53Var.p = f10;
            if (this.W1 == f53Var) {
                this.T0 = f10;
                float f11 = f10 / this.b;
                double d3 = f11;
                this.O0.setColor(Color.rgb(d3 < 0.5d ? 255 : (int) ((1.0d - ((d3 - 0.5d) * 2.0d)) * 255.0d), d3 <= 0.5d ? (int) (f11 * 510.0f) : 255, 0));
            }
            if (this.D0 && f53Var.p < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                g1(f53Var.c);
                f53Var.o = d2 + 0.5d;
                f53Var.n = true;
                f53Var.m = true;
            }
        }
        if (f53Var.m && f53Var.n && d2 > f53Var.o) {
            f53Var.n = false;
            if (this.W1 == f53Var) {
                U0();
            }
            if (this.D0) {
                S0();
            }
        }
        ut1Var.z((-this.j1) + this.b, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
    }

    @Override // defpackage.uo0, defpackage.g33
    public void l() {
        super.l();
        Paint paint = new Paint();
        this.N0 = paint;
        paint.setColor(-12265473);
        zp2 zp2VarK = this.j.K();
        zp2VarK.v = 100.0d;
        zp2VarK.t = false;
        zp2VarK.q = false;
        zp2VarK.z = false;
        zp2VarK.y = false;
        zp2VarK.w = true;
        ut1 ut1Var = new ut1(this.a, zp2VarK);
        this.Y0 = ut1Var;
        ut1Var.g0(0.3f);
        gh0 gh0Var = this.j.k0.b;
        this.y1 = gh0Var.k(this.a);
        Bitmap bitmapT = n23.t("coin/coin_sm.png");
        Bitmap bitmapT2 = n23.t("games/fall/clock.png");
        this.z1 = 7;
        this.B1 = new b53[7];
        for (int i = 0; i < this.z1; i++) {
            this.B1[i] = new b53(gh0Var, this.y1, bitmapT, bitmapT2);
        }
        this.C1 = gh0Var.o() * this.f;
        this.o1 = 25;
        this.p1 = new SparseBooleanArray();
        this.q1 = new SparseBooleanArray();
        this.r1 = new SparseBooleanArray();
        this.t1 = new c62();
        this.s1 = new c62();
        this.x1 = this.g * 150.0f;
        this.G1 = 4;
        this.F1 = new ez2[4];
        for (int i2 = 0; i2 < this.G1; i2++) {
            this.F1[i2] = new ez2(null);
        }
        float f = this.f;
        this.J1 = 0.1f * f;
        this.K1 = 4.0f * f;
        this.h1 = 1.5f * f;
        this.i1 = f * 10.0f;
        Paint paint2 = new Paint();
        this.O0 = paint2;
        paint2.setColor(-16711936);
        Paint paint3 = new Paint();
        this.P0 = paint3;
        paint3.setColor(-12303292);
        this.Q0 = new dz2(App.X1(xz1.d6), 30.0f, -1, 6.0f, -16777216, this.a.z);
        float f2 = this.g;
        this.V0 = 0.25f * f2;
        this.W0 = f2 * 30.0f;
        this.L1 = n23.t("games/hop/wave.png");
        this.N1 = 4;
        this.M1 = new ez2[4];
        for (int i3 = 0; i3 < this.N1; i3++) {
            this.M1[i3] = new ez2(this.L1);
        }
        dz2 dz2Var = new dz2("", 30.0f, -1, 6.0f, -16777216, this.a.z);
        this.X1 = dz2Var;
        dz2Var.h(Paint.Align.CENTER);
    }

    @Override // defpackage.uo0
    public void m0() {
        super.m0();
        this.b1 = true;
        ArrayList arrayList = this.J0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((f53) ((mf1) obj)).t = true;
        }
        this.X0 = true;
    }

    @Override // defpackage.uo0
    public void n0(mf1 mf1Var) {
        f53 f53Var = (f53) mf1Var;
        f53Var.o = this.m0 + 0.5d;
        f53Var.n = true;
        f53Var.m = true;
    }

    @Override // defpackage.uo0
    public void o0(JSONObject jSONObject) {
        b1(jSONObject);
    }

    @Override // defpackage.uo0
    public void p0() {
        A0(421, new a());
    }

    @Override // defpackage.uo0
    public void q0() {
        this.G0.a.j(411, new b());
        this.G0.a.j(422, new c());
        this.G0.a.j(431, new d());
        this.G0.a.j(432, new e());
    }

    @Override // defpackage.uo0
    public void v0() {
        super.v0();
        this.y0.o(this.x0 + ": 0");
        this.X0 = false;
        float f = this.b;
        this.U0 = f;
        this.T0 = f;
        this.O0.setColor(-16711936);
        this.a1 = new c62();
        this.e1 = false;
        float f2 = this.I1;
        ut1 ut1Var = this.Y0;
        float fO = f2 - ut1Var.o(ut1Var.q());
        this.Z0 = fO;
        this.Y0.b(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, fO + this.K1);
        this.Y0.i = -this.J1;
        if (this.C0) {
            ArrayList arrayList = this.J0;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                f53 f53Var = (f53) ((mf1) obj);
                float f3 = this.b;
                f53Var.q = f3;
                f53Var.p = f3;
                float f4 = this.I1;
                ut1 ut1Var2 = f53Var.f;
                float fO2 = f4 - ut1Var2.o(ut1Var2.q());
                f53Var.r = fO2;
                f53Var.f.b(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, fO2 + this.K1);
                f53Var.f.i = -this.J1;
            }
        }
        this.W1 = null;
        this.k1 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.j1 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.l1 = this.b * 0.2f;
        this.m1 = 0;
        this.n1 = 0;
        this.p1.clear();
        this.q1.clear();
        this.r1.clear();
        this.s1.g(5);
        this.t1.g(20);
        this.w1 = false;
        for (b53 b53Var : this.B1) {
            b53Var.x(-this.b, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            b53Var.N = false;
            b53Var.M = false;
            b53Var.O = -1;
        }
        b53 b53Var2 = this.B1[0];
        b53Var2.x(-b53Var2.g, this.D1);
        b53Var2.l += this.K1;
        b53Var2.q = -this.J1;
        b53Var2.O = 0;
        this.u1 = 0;
        this.v1 = 1;
        this.A1 = 1;
        this.b1 = true ^ this.C0;
        this.d1 = false;
        this.c1 = false;
        this.U1 = false;
        this.V1 = null;
        this.Y1 = false;
        for (ez2 ez2Var : this.F1) {
            ez2Var.x(-this.b, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        }
        for (ez2 ez2Var2 : this.M1) {
            ez2Var2.x(-this.b, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        }
        this.S1 = ((float) Math.random()) * this.T1;
        this.E1 = null;
    }
}
