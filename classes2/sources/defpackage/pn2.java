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
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class pn2 extends uo0 {
    public int A1;
    public int B1;
    public boolean C1;
    public float D1;
    public float E1;
    public Bitmap[] F1;
    public Bitmap G1;
    public int H1;
    public float I1;
    public float J1;
    public int K1;
    public int L1;
    public on2[] M1;
    public Paint N0;
    public on2 N1;
    public Paint O0;
    public int O1;
    public Paint P0;
    public int P1;
    public dz2 Q0;
    public ez2[] Q1;
    public float R0;
    public boolean R1;
    public float S0;
    public rn2 S1;
    public float T0;
    public mf1 T1;
    public float U0;
    public dz2 U1;
    public float V0;
    public boolean V1;
    public float W0;
    public boolean X0;
    public float Y0;
    public float Z0;
    public float a1;
    public float b1;
    public float c1;
    public float d1;
    public ut1 e1;
    public float f1;
    public float g1;
    public c62 h1;
    public c62 i1;
    public c62 j1;
    public c62 k1;
    public boolean l1;
    public boolean m1;
    public boolean n1;
    public boolean o1;
    public double p1;
    public ez2 q1;
    public int r1;
    public int s1;
    public int t1;
    public SparseBooleanArray u1;
    public SparseBooleanArray v1;
    public SparseBooleanArray w1;
    public SparseBooleanArray x1;
    public c62 y1;
    public c62 z1;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a implements kf1 {
        public a() {
        }

        @Override // defpackage.kf1
        public void a(mf1 mf1Var, JSONObject jSONObject) throws JSONException {
            pn2 pn2Var = pn2.this;
            if (pn2Var.b0 != null) {
                return;
            }
            pn2Var.e1((sn2) mf1Var, jSONObject);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class b implements kf1 {
        public b() {
        }

        @Override // defpackage.kf1
        public void a(mf1 mf1Var, JSONObject jSONObject) {
            pn2.this.l1(jSONObject);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class c implements kf1 {
        public c() {
        }

        @Override // defpackage.kf1
        public void a(mf1 mf1Var, JSONObject jSONObject) {
            pn2.this.f1(jSONObject);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class d implements kf1 {
        public d() {
        }

        @Override // defpackage.kf1
        public void a(mf1 mf1Var, JSONObject jSONObject) {
            int iOptInt = jSONObject.optInt("pI");
            int i = pn2.this.F0;
            pn2 pn2Var = pn2.this;
            if (iOptInt == i) {
                pn2Var.p1 = pn2Var.m0 + 0.5d;
                pn2 pn2Var2 = pn2.this;
                pn2Var2.o1 = true;
                pn2Var2.n1 = true;
                return;
            }
            sn2 sn2Var = (sn2) pn2Var.f0(iOptInt);
            if (sn2Var != null) {
                sn2Var.o = pn2.this.m0 + 0.5d;
                sn2Var.n = true;
                sn2Var.m = true;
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
            int i = pn2.this.F0;
            pn2 pn2Var = pn2.this;
            if (iOptInt == i) {
                pn2Var.p1 = pn2Var.m0 + 0.5d;
                pn2 pn2Var2 = pn2.this;
                pn2Var2.o1 = true;
                pn2Var2.n1 = true;
                return;
            }
            sn2 sn2Var = (sn2) pn2Var.f0(iOptInt);
            if (sn2Var != null) {
                sn2Var.o = pn2.this.m0 + 0.5d;
                sn2Var.n = true;
                sn2Var.m = true;
            }
        }
    }

    public pn2(App app, zp2 zp2Var, do0 do0Var) {
        super(app, zp2Var, do0Var);
    }

    private void U0() throws JSONException {
        sn2 sn2Var;
        int i;
        int i2 = 0;
        if (this.n1) {
            sn2Var = null;
            i = 0;
        } else {
            sn2Var = (sn2) this.G0;
            i = 1;
        }
        ArrayList arrayList = this.J0;
        int size = arrayList.size();
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            sn2 sn2Var2 = (sn2) ((mf1) obj);
            if (!sn2Var2.m) {
                i++;
                sn2Var = sn2Var2;
            }
        }
        if (i != 1) {
            if (i == 0) {
                w0();
                return;
            }
            return;
        }
        if ((sn2Var == this.G0 ? this.i1 : sn2Var.u).d() < this.r1) {
            this.V1 = true;
            return;
        }
        ff1 ff1Var = this.G0;
        double d2 = this.m0;
        if (sn2Var == ff1Var) {
            this.p1 = d2 + 0.5d;
            this.o1 = true;
            this.n1 = true;
            this.e1.a();
            return;
        }
        sn2Var.o = d2 + 0.5d;
        sn2Var.n = true;
        sn2Var.m = true;
        sn2Var.f.a();
    }

    private void W0() {
        ArrayList arrayList = this.J0;
        int size = arrayList.size();
        int i = 0;
        sn2 sn2Var = null;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            sn2 sn2Var2 = (sn2) ((mf1) obj);
            if (!sn2Var2.m && (sn2Var == null || sn2Var2.u.d() > sn2Var.u.d())) {
                sn2Var = sn2Var2;
            }
        }
        if (sn2Var == null) {
            ArrayList arrayList2 = this.J0;
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                sn2 sn2Var3 = (sn2) ((mf1) obj2);
                if (sn2Var == null || sn2Var3.u.d() > sn2Var.u.d()) {
                    sn2Var = sn2Var3;
                }
            }
            if (this.i1.d() > sn2Var.u.d()) {
                this.T1 = null;
                this.U1.a = "";
                this.b1 = -c1(this.i1.d());
                this.c1 = this.c * 0.6f;
                this.y0.o(this.x0 + ": " + this.v0.d());
                C0(this.w0.d());
                this.e1.a();
                return;
            }
            sn2Var.f.a();
        }
        this.T1 = sn2Var;
        this.U1.o(sn2Var.d);
        this.b1 = -c1(sn2Var.u.d());
        this.c1 = this.c * 0.6f;
        this.y0.o(this.x0 + ": " + sn2Var.j.d());
        C0(sn2Var.k.d());
    }

    private void p1(int i) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("pI", i);
            x0(432, jSONObject.toString());
        } catch (Exception unused) {
        }
    }

    @Override // defpackage.g33
    public void B(int i, float f, float f2) throws JSONException {
        if (this.b0 == null && f2 > this.d1 && this.l1) {
            boolean z = f < this.d;
            if (!this.C0) {
                i1(z, this.h1.d());
                if (this.X0) {
                    return;
                }
                this.X0 = true;
                return;
            }
            if (this.D0) {
                i1(z, this.h1.d());
            } else {
                if (this.R1) {
                    return;
                }
                this.R1 = true;
                n1(z);
                i1(z, this.h1.d());
            }
        }
    }

    @Override // defpackage.uo0
    public void D0(double d2) throws JSONException {
        int i;
        rn2 rn2Var;
        on2 on2Var;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        int i2;
        boolean z5 = this.C0;
        if (!z5 || this.D0) {
            V0(z5);
        }
        float f = this.a1;
        float f2 = 5.0f;
        float f3 = f + ((this.b1 - f) / 5.0f);
        this.a1 = f3;
        int i3 = 0;
        int iMax = Math.max(0, (int) (f3 / this.E1));
        int i4 = iMax + 4;
        int i5 = iMax;
        while (true) {
            if (i5 >= i4) {
                break;
            }
            if (i5 < this.A1 || i5 >= this.B1) {
                int i6 = i5 % 2 == 0 ? 1 : i3;
                boolean z6 = this.C1;
                int i7 = ((!z6 || i6 == 0) && (z6 || i6 != 0)) ? i3 : 1;
                int iA1 = a1(i5);
                int i8 = i7 == 0 ? 4 : 3;
                int i9 = i3;
                while (i9 < i8) {
                    int i10 = iA1 + i9;
                    float f4 = f2;
                    boolean z7 = this.u1.get(i10);
                    if ((z7 || i5 != 0) && !this.x1.get(i10)) {
                        int i11 = i3;
                        while (true) {
                            on2[] on2VarArr = this.M1;
                            int i12 = this.L1;
                            int i13 = i12 + 1;
                            this.L1 = i13;
                            on2Var = on2VarArr[i12];
                            int i14 = this.K1;
                            if (i13 == i14) {
                                this.L1 = i3;
                            }
                            int i15 = i11 + 1;
                            if (i11 >= i14 + 1 || (i2 = on2Var.O) == i5 || i2 < iMax || i2 >= i4) {
                                break;
                            } else {
                                i11 = i15;
                            }
                        }
                        on2Var.O = i5;
                        on2Var.P = i10;
                        if (z7) {
                            z = z7;
                            on2Var.q(this.F1[(int) (Math.random() * this.H1)]);
                        } else {
                            on2Var.q(this.G1);
                            z = z7;
                        }
                        float fZ0 = Z0(i5, i9) - on2Var.g;
                        float fC1 = c1(i5) - (!z ? this.J1 : this.I1);
                        on2Var.l = fC1;
                        on2Var.x(fZ0, fC1);
                        if (Math.random() < 0.5d) {
                            on2Var.r = -on2Var.r;
                        }
                        if (on2Var == this.N1) {
                            this.N1 = null;
                        }
                        synchronized (this.v1) {
                            z2 = this.v1.get(i10);
                            z3 = this.w1.get(i10);
                        }
                        if (z2) {
                            z4 = true;
                            on2Var.J(true);
                            if (this.N1 == null) {
                                this.N1 = on2Var;
                            }
                        } else {
                            z4 = true;
                            on2Var.J(false);
                        }
                        if (z2 || !z3) {
                            on2Var.I(false);
                        } else {
                            on2Var.I(z4);
                            if (this.N1 == null) {
                                this.N1 = on2Var;
                            }
                        }
                    }
                    i9++;
                    f2 = f4;
                    i3 = 0;
                }
            }
            i5++;
            f2 = f2;
            i3 = 0;
        }
        float f5 = f2;
        this.A1 = iMax;
        this.B1 = i4;
        if (this.C0 && !this.D0) {
            synchronized (this.H0) {
                try {
                    rn2Var = this.S1;
                    if (rn2Var != null) {
                        this.S1 = null;
                    } else {
                        rn2Var = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (rn2Var != null) {
                boolean z8 = rn2Var.b;
                int iD = this.h1.d();
                int i16 = rn2Var.a;
                int i17 = (z8 ? 3 : 4) + i16;
                boolean z9 = rn2Var.c;
                boolean z10 = rn2Var.d;
                if (iD != i17) {
                    ez2 ez2Var = this.q1;
                    if (ez2Var != null) {
                        ez2Var.x(-this.b, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                        this.q1 = null;
                    }
                    i1(z8, i16);
                }
                int iB1 = b1(i16) + 1;
                int iX0 = X0(i17, iB1);
                if (iB1 > this.r1) {
                    this.r1 = iB1;
                }
                if (k1(iB1, iX0) || !this.u1.get(i17)) {
                    this.p1 = this.m0 + 0.6d;
                    this.o1 = true;
                    this.n1 = true;
                } else {
                    this.v0.g(iB1);
                    if (this.T1 == null) {
                        this.y0.o(this.x0 + ": " + iB1);
                    }
                    if (z9 || z10) {
                        if (z9) {
                            W(1);
                        }
                        if (z10) {
                            float f6 = this.U0 + this.W0;
                            this.U0 = f6;
                            float f7 = this.b;
                            if (f6 > f7) {
                                this.U0 = f7;
                            }
                        }
                        on2 on2VarD1 = d1(i17);
                        if (on2VarD1 != null) {
                            boolean z11 = (iD == i17 && !this.m1) || iD > i17;
                            if (z9) {
                                if (z11) {
                                    this.a.m.d(ap2.p);
                                    d(on2VarD1.k + on2VarD1.K.i(), this.c1 + this.a1 + on2VarD1.l + on2VarD1.K.j());
                                    on2VarD1.J(false);
                                    if (on2VarD1 == this.N1) {
                                        this.N1 = null;
                                    }
                                } else {
                                    on2VarD1.Q = this.F0;
                                }
                            } else if (z10) {
                                if (z11) {
                                    this.a.m.d(ap2.A);
                                    on2VarD1.I(false);
                                    if (on2VarD1 == this.N1) {
                                        this.N1 = null;
                                    }
                                } else {
                                    on2VarD1.R = this.F0;
                                }
                            }
                        }
                    }
                }
                this.R1 = false;
                this.S1 = null;
            }
        }
        this.e1.t0();
        this.e1.u0();
        ez2 ez2Var2 = this.q1;
        if (ez2Var2 != null) {
            ut1 ut1Var = this.e1;
            ez2Var2.x(ut1Var.d - ez2Var2.g, (ut1Var.e - (this.f1 * 0.8f)) - ez2Var2.f);
        }
        if (this.m1) {
            ut1 ut1Var2 = this.e1;
            float f8 = ut1Var2.i;
            if (f8 < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT || ut1Var2.e < this.g1) {
                ut1Var2.i = f8 + this.Y0;
            } else {
                this.m1 = false;
                int iD2 = this.h1.d();
                int iD3 = this.i1.d();
                boolean zK1 = k1(iD3, X0(iD2, iD3));
                if (zK1 || !this.u1.get(iD2)) {
                    if (!zK1) {
                        g1(iD2);
                    }
                    if (this.C0) {
                        S0();
                        this.e1.i = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                    }
                } else {
                    ut1 ut1Var3 = this.e1;
                    ut1Var3.e = this.g1;
                    ut1Var3.i = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                    if (!this.n1) {
                        this.l1 = true;
                    }
                    on2 on2VarD12 = d1(iD2);
                    if (on2VarD12 != null) {
                        if (on2VarD12.M && (!this.C0 || on2VarD12.Q == this.F0)) {
                            this.a.m.d(ap2.p);
                            d(on2VarD12.k + on2VarD12.K.i(), this.c1 + this.a1 + on2VarD12.l + on2VarD12.K.j());
                            on2VarD12.J(false);
                            if (on2VarD12 == this.N1) {
                                this.N1 = null;
                            }
                        } else if (on2VarD12.N && (!this.C0 || on2VarD12.R == this.F0)) {
                            this.a.m.d(ap2.A);
                            on2VarD12.I(false);
                            if (on2VarD12 == this.N1) {
                                this.N1 = null;
                            }
                        }
                    }
                }
            }
        }
        if (!this.n1 && this.X0) {
            float f9 = this.U0 - this.V0;
            this.U0 = f9;
            float f10 = this.T0;
            float f11 = f10 + ((f9 - f10) / f5);
            this.T0 = f11;
            float f12 = f11 / this.b;
            double d3 = f12;
            this.O0.setColor(Color.rgb(d3 < 0.5d ? 255 : (int) ((1.0d - ((d3 - 0.5d) * 2.0d)) * 255.0d), d3 <= 0.5d ? (int) (f12 * 510.0f) : 255, 0));
            boolean z12 = this.C0;
            if ((!z12 || this.D0) && this.T0 < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                if (z12) {
                    p1(0);
                    this.p1 = d2 + 0.5d;
                    this.o1 = true;
                    this.n1 = true;
                } else {
                    a0(false, this.a.getResources().getString(xz1.W1));
                }
            }
        }
        if (this.n1 && this.o1 && d2 > this.p1) {
            i = 0;
            this.o1 = false;
            if (this.C0) {
                W0();
                if (this.D0) {
                    U0();
                }
            } else {
                a0(false, this.a.getResources().getString(xz1.B1));
            }
        } else {
            i = 0;
        }
        if (this.C0) {
            ArrayList arrayList = this.J0;
            int size = arrayList.size();
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                q1((sn2) ((mf1) obj), d2);
            }
        }
        on2 on2Var2 = this.N1;
        ut1 ut1Var4 = this.e1;
        if (on2Var2 == null) {
            ut1Var4.z(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, (-this.c1) - this.a1);
            return;
        }
        float fI = on2Var2.k + on2Var2.K.i();
        on2 on2Var3 = this.N1;
        ut1Var4.z(fI, on2Var3.l + on2Var3.K.j());
    }

    @Override // defpackage.uo0, defpackage.g33
    public void F() {
        super.F();
        ez2 ez2Var = this.u0;
        dz2 dz2Var = this.y0;
        ez2Var.x(dz2Var.b, dz2Var.c + (this.f * 10.0f));
        ez2 ez2Var2 = this.u0;
        ez2Var2.x((this.b - (this.f * 15.0f)) - ez2Var2.e, this.o);
        ez2 ez2Var3 = this.u0;
        float f = ez2Var3.l + ez2Var3.f;
        float f2 = this.f;
        this.d1 = f + (f2 * 10.0f);
        this.D1 = this.b / 10.0f;
        float f3 = this.c;
        this.E1 = f3 / 3.0f;
        float f4 = 45.0f * f2;
        this.S0 = f3;
        float f5 = f3 - f4;
        this.R0 = f5;
        this.Q0.l(15.0f * f2, f5 + (f4 / 2.0f) + (f2 * 11.0f));
        this.U1.l(this.d, this.c - (this.f * 10.0f));
    }

    @Override // defpackage.uo0, defpackage.g33
    public void K(double d2) {
        super.K(d2);
        this.e1.o0(d2);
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

    public final void S0() {
        if (this.q1 != null) {
            return;
        }
        ez2[] ez2VarArr = this.Q1;
        int i = this.P1;
        int i2 = i + 1;
        this.P1 = i2;
        ez2 ez2Var = ez2VarArr[i];
        if (i2 == this.O1) {
            this.P1 = 0;
        }
        this.q1 = ez2Var;
    }

    public final void T0(sn2 sn2Var) {
        if (sn2Var.A != null) {
            return;
        }
        ez2[] ez2VarArr = this.Q1;
        int i = this.P1;
        int i2 = i + 1;
        this.P1 = i2;
        ez2 ez2Var = ez2VarArr[i];
        if (i2 == this.O1) {
            this.P1 = 0;
        }
        sn2Var.A = ez2Var;
    }

    public final void V0(boolean z) {
        while (true) {
            int i = this.r1;
            int i2 = this.t1;
            int i3 = i + i2;
            int i4 = this.s1;
            if (i3 <= i4) {
                return;
            }
            int i5 = i2 + i4;
            while (i4 < i5) {
                boolean z2 = i4 % 2 == 0;
                boolean z3 = (z2 && this.C1) || !(z2 || this.C1);
                int iA1 = a1(i4);
                int i6 = z3 ? 3 : 4;
                int i7 = 0;
                while (i7 < i6) {
                    int i8 = iA1 + i7;
                    boolean z4 = (z3 || i7 > 0) && this.u1.get(i8 + (-4));
                    boolean z5 = z4 && i7 > 0 && this.u1.get(i8 + (-1));
                    if ((z4 && (!z5 || Math.random() < 0.1d)) || ((z3 || i7 < 3) && this.u1.get(i8 - 3) && (Math.random() < 0.5d || (z3 && i7 == 2)))) {
                        this.u1.put(i8, true);
                        this.y1.b();
                        this.z1.b();
                        if (this.y1.d() <= 0) {
                            this.y1.g(5);
                            this.v1.put(i8, true);
                        } else if (this.z1.d() <= 0) {
                            this.z1.g(20);
                            this.w1.put(i8, true);
                        }
                    }
                    i7++;
                }
                i4++;
            }
            this.s1 = i5;
            if (z) {
                x0(411, Y0(i5 - this.t1).toString());
            }
        }
    }

    public final int X0(int i, int i2) {
        double dCeil = i2 * 3.5d;
        if (!this.C1) {
            dCeil = Math.ceil(dCeil);
        }
        return i - ((int) dCeil);
    }

    public final JSONObject Y0(int i) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONArray jSONArray = new JSONArray();
            JSONArray jSONArray2 = new JSONArray();
            JSONArray jSONArray3 = new JSONArray();
            int iA1 = a1(this.s1);
            for (int iA12 = a1(i); iA12 < iA1; iA12++) {
                if (this.u1.get(iA12)) {
                    jSONArray.put(iA12);
                }
                if (this.v1.get(iA12)) {
                    jSONArray2.put(iA12);
                }
                if (this.w1.get(iA12)) {
                    jSONArray3.put(iA12);
                }
            }
            jSONObject.put("gr", jSONArray);
            jSONObject.put("co", jSONArray2);
            jSONObject.put("cl", jSONArray3);
            jSONObject.put("nDR", this.s1);
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    public final float Z0(int i, int i2) {
        int i3 = m1(i) ? 3 : 2;
        float f = this.D1;
        return (i3 * f) + (i2 * 2 * f);
    }

    public final int a1(int i) {
        int i2;
        int i3;
        if (this.C1) {
            i2 = ((i + 1) / 2) * 3;
            i3 = (i / 2) * 4;
        } else {
            i2 = ((i + 1) / 2) * 4;
            i3 = (i / 2) * 3;
        }
        return i2 + i3;
    }

    @Override // defpackage.uo0, defpackage.g33
    public void b(Canvas canvas, float f) {
        canvas.drawRect(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, this.b, this.c, this.N0);
        if (this.b0 == null) {
            canvas.save();
            canvas.translate(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, this.c1 + this.a1);
            int i = 0;
            for (on2 on2Var : this.M1) {
                on2Var.f(canvas);
            }
            for (ez2 ez2Var : this.Q1) {
                ez2Var.f(canvas);
            }
            if (this.C0) {
                ArrayList arrayList = this.J0;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((mf1) obj).f.d(canvas);
                }
            }
            this.e1.e(canvas, f);
            canvas.restore();
            if (this.T1 != null) {
                this.U1.c(canvas);
            }
            canvas.drawRect(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, this.R0, this.T0, this.S0, this.O0);
            canvas.drawRect(this.T0, this.R0, this.b, this.S0, this.P0);
            this.Q0.c(canvas);
        }
        super.b(canvas, f);
    }

    public final int b1(int i) {
        return (int) ((i + (this.C1 ? 0.5d : 0.0d)) / 3.5d);
    }

    @Override // defpackage.uo0
    public JSONObject c0() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(0);
            ArrayList arrayList = this.J0;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                jSONArray.put(((ff1) obj).c);
            }
            jSONObject.put("pO", jSONArray);
            r1(jSONArray);
            V0(false);
            jSONObject.put("fR", Y0(0));
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    public final float c1(int i) {
        return (-i) * this.E1;
    }

    @Override // defpackage.uo0
    public JSONObject d0() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("sRI", this.s1);
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    public final on2 d1(int i) {
        for (on2 on2Var : this.M1) {
            if (on2Var.P == i) {
                return on2Var;
            }
        }
        return null;
    }

    @Override // defpackage.uo0
    public JSONObject e0(JSONObject jSONObject) throws JSONException {
        String str = "cC";
        String str2 = "sc";
        int i = 0;
        JSONObject jSONObjectY0 = Y0(jSONObject == null ? 0 : jSONObject.optInt("sRI"));
        try {
            JSONArray jSONArray = new JSONArray();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("pI", 0);
            jSONObject2.put("sc", this.v0.d());
            jSONObject2.put("cC", this.w0.d());
            if (this.j1.d() == 0) {
                jSONObject2.put("pPI", this.h1.d());
            } else {
                jSONObject2.put("fR", this.j1.d());
                jSONObject2.put("fC", this.k1.d());
            }
            jSONObject2.put("tR", this.T0 / this.b);
            jSONArray.put(jSONObject2);
            ArrayList arrayList = this.J0;
            int size = arrayList.size();
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                sn2 sn2Var = (sn2) ((mf1) obj);
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("pI", sn2Var.c);
                jSONObject3.put(str2, sn2Var.j.d());
                jSONObject3.put(str, sn2Var.k.d());
                if (sn2Var.v.d() == 0) {
                    jSONObject3.put("pPI", sn2Var.t.d());
                } else {
                    jSONObject3.put("fR", sn2Var.v.d());
                    jSONObject3.put("fC", sn2Var.w.d());
                }
                jSONObject3.put("tR", sn2Var.p / this.b);
                jSONArray.put(jSONObject3);
                str = str;
                str2 = str2;
            }
            jSONObjectY0.put("pS", jSONArray);
        } catch (Exception unused) {
        }
        return jSONObjectY0;
    }

    public final void e1(sn2 sn2Var, JSONObject jSONObject) throws JSONException {
        boolean z;
        boolean z2;
        boolean zOptBoolean = jSONObject.optBoolean("tL");
        if (sn2Var.m) {
            return;
        }
        int iD = sn2Var.t.d();
        int i = (zOptBoolean ? 3 : 4) + iD;
        synchronized (this.v1) {
            try {
                z = this.v1.get(i);
                z2 = this.w1.get(i);
                if (z) {
                    this.v1.put(i, false);
                }
                if (z2) {
                    this.w1.put(i, false);
                }
            } finally {
            }
        }
        o1(sn2Var.c, iD, zOptBoolean, z, z2);
        synchronized (sn2Var) {
            try {
                if (sn2Var.z == null) {
                    sn2Var.z = new rn2(iD, zOptBoolean, z, z2);
                }
            } finally {
            }
        }
    }

    public final void f1(JSONObject jSONObject) {
        int iOptInt = jSONObject.optInt("pI");
        boolean zOptBoolean = jSONObject.optBoolean("tL");
        int iOptInt2 = jSONObject.optInt("fPPI");
        int i = (zOptBoolean ? 3 : 4) + iOptInt2;
        boolean zOptBoolean2 = jSONObject.optBoolean("cCo");
        boolean zOptBoolean3 = jSONObject.optBoolean("cCl");
        if (iOptInt == this.F0) {
            synchronized (this.H0) {
                this.S1 = new rn2(iOptInt2, zOptBoolean, zOptBoolean2, zOptBoolean3);
            }
        } else {
            sn2 sn2Var = (sn2) f0(iOptInt);
            if (sn2Var != null) {
                synchronized (sn2Var) {
                    sn2Var.z = new rn2(iOptInt2, zOptBoolean, zOptBoolean2, zOptBoolean3);
                }
            }
        }
        if (zOptBoolean2) {
            this.v1.put(i, false);
        }
        if (zOptBoolean3) {
            this.w1.put(i, false);
        }
    }

    public final void g1(int i) {
        on2 on2VarD1 = d1(i);
        if (on2VarD1 != null) {
            on2VarD1.k = -this.b;
        }
        this.x1.put(i, true);
    }

    @Override // defpackage.uo0
    public void h0(JSONObject jSONObject) {
        l1(jSONObject);
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("pS");
        if (jSONArrayOptJSONArray != null) {
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                int iOptInt = jSONObjectOptJSONObject.optInt("pI");
                if (iOptInt == this.F0) {
                    this.v0.g(jSONObjectOptJSONObject.optInt("sc"));
                    this.w0.g(jSONObjectOptJSONObject.optInt("cC"));
                    float fOptDouble = (float) (jSONObjectOptJSONObject.optDouble("tR") * this.b);
                    this.U0 = fOptDouble;
                    this.T0 = fOptDouble;
                    this.m1 = false;
                    int iOptInt2 = jSONObjectOptJSONObject.optInt("fR");
                    int iOptInt3 = jSONObjectOptJSONObject.optInt("fC");
                    if (iOptInt2 > 0) {
                        h1(iOptInt2, iOptInt3);
                        ut1 ut1Var = this.e1;
                        ut1Var.i = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                        ut1Var.b(Z0(iOptInt2, iOptInt3), c1(iOptInt2) - this.f1);
                        S0();
                        this.l1 = false;
                        if (this.T1 == null) {
                            this.b1 = -c1(iOptInt2);
                        }
                    } else {
                        int iOptInt4 = jSONObjectOptJSONObject.optInt("pPI");
                        this.h1.g(iOptInt4);
                        int iB1 = b1(iOptInt4);
                        int iX0 = X0(iOptInt4, iB1);
                        ut1 ut1Var2 = this.e1;
                        ut1Var2.i = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                        ut1Var2.b(Z0(iB1, iX0), c1(iB1) - this.f1);
                        this.l1 = true;
                        if (this.T1 == null) {
                            this.b1 = -c1(iB1);
                        }
                        ez2 ez2Var = this.q1;
                        if (ez2Var != null) {
                            ez2Var.x(-this.b, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                            this.q1 = null;
                        }
                    }
                    this.R1 = false;
                } else {
                    sn2 sn2Var = (sn2) f0(iOptInt);
                    if (sn2Var != null) {
                        sn2Var.j.g(jSONObjectOptJSONObject.optInt("sc"));
                        if (this.T1 == sn2Var) {
                            this.y0.o(this.x0 + ": " + sn2Var.j.d());
                        }
                        sn2Var.k.g(jSONObjectOptJSONObject.optInt("cC"));
                        if (this.T1 == sn2Var) {
                            C0(sn2Var.k.d());
                        }
                        float fOptDouble2 = (float) (jSONObjectOptJSONObject.optDouble("tR") * this.b);
                        sn2Var.q = fOptDouble2;
                        sn2Var.p = fOptDouble2;
                        sn2Var.y = false;
                        int iOptInt5 = jSONObjectOptJSONObject.optInt("fR");
                        int iOptInt6 = jSONObjectOptJSONObject.optInt("fC");
                        if (iOptInt5 > 0) {
                            h1(iOptInt5, iOptInt6);
                            ut1 ut1Var3 = sn2Var.f;
                            ut1Var3.i = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                            ut1Var3.b(Z0(iOptInt5, iOptInt6), c1(iOptInt5) - sn2Var.r);
                            T0(sn2Var);
                            sn2Var.x = false;
                            if (this.T1 == sn2Var) {
                                this.b1 = -c1(iOptInt5);
                            }
                        } else {
                            int iOptInt7 = jSONObjectOptJSONObject.optInt("pPI");
                            sn2Var.t.g(iOptInt7);
                            int iB12 = b1(iOptInt7);
                            int iX02 = X0(iOptInt7, iB12);
                            ut1 ut1Var4 = sn2Var.f;
                            ut1Var4.i = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                            ut1Var4.b(Z0(iB12, iX02), c1(iB12) - sn2Var.r);
                            sn2Var.x = true;
                            if (this.T1 == sn2Var) {
                                this.b1 = -c1(iB12);
                            }
                        }
                    }
                }
            }
        }
    }

    public final void h1(int i, int i2) {
        if (k1(i, i2)) {
            return;
        }
        g1(a1(i) + i2);
    }

    public final void i1(boolean z, int i) throws JSONException {
        boolean z2;
        boolean z3;
        this.l1 = false;
        int i2 = i + (z ? 3 : 4);
        this.h1.g(i2);
        int iB1 = b1(i) + 1;
        int iX0 = X0(i2, iB1);
        this.i1.g(iB1);
        this.e1.f = Z0(iB1, iX0);
        this.g1 = c1(iB1) - this.f1;
        this.b1 = -c1(iB1);
        this.e1.i = -this.Z0;
        if (k1(iB1, iX0) || !this.u1.get(i2)) {
            boolean z4 = this.C0;
            if (!z4 || this.D0) {
                if (z4) {
                    o1(0, i, z, false, false);
                }
                if (this.C0) {
                    this.j1.g(iB1);
                    this.k1.g(iX0);
                }
                this.p1 = this.m0 + 0.6d;
                this.o1 = true;
                this.n1 = true;
            }
        } else {
            if (!this.C0 || this.D0) {
                this.v0.g(iB1);
                this.y0.o(this.x0 + ": " + iB1);
            }
            if (iB1 > this.r1 && this.V1) {
                this.p1 = this.m0 + 0.5d;
                this.o1 = true;
                this.n1 = true;
                this.e1.a();
            }
            if (!this.C0 || this.D0) {
                synchronized (this.v1) {
                    z2 = this.v1.get(i2);
                    z3 = this.w1.get(i2);
                    this.v1.put(i2, false);
                    this.w1.put(i2, false);
                }
                if (this.C0) {
                    o1(0, i, z, z2, z3);
                }
                on2 on2VarD1 = d1(i2);
                if (z2) {
                    W(1);
                    if (this.C0 && on2VarD1 != null) {
                        on2VarD1.Q = this.F0;
                    }
                } else if (z3) {
                    float f = this.U0 + this.W0;
                    this.U0 = f;
                    float f2 = this.b;
                    if (f > f2) {
                        this.U0 = f2;
                    }
                    if (this.C0 && on2VarD1 != null) {
                        on2VarD1.R = this.F0;
                    }
                }
            }
        }
        if (iB1 > this.r1) {
            this.r1 = iB1;
        }
        this.m1 = true;
        this.a.m.d(Math.random() > 0.5d ? ap2.r : ap2.s);
    }

    public final void j1(sn2 sn2Var, rn2 rn2Var) {
        ut1 ut1Var = sn2Var.f;
        sn2Var.x = false;
        int i = rn2Var.a + (rn2Var.b ? 3 : 4);
        sn2Var.t.g(i);
        int iB1 = b1(rn2Var.a) + 1;
        int iX0 = X0(i, iB1);
        sn2Var.u.g(iB1);
        ut1Var.f = Z0(iB1, iX0);
        sn2Var.s = c1(iB1) - sn2Var.r;
        if (this.T1 == sn2Var) {
            this.b1 = -c1(iB1);
        }
        ut1Var.i = -this.Z0;
        if (k1(iB1, iX0) || !this.u1.get(i)) {
            if (this.D0) {
                sn2Var.v.g(iB1);
                sn2Var.w.g(iX0);
            }
            sn2Var.o = this.m0 + 0.6d;
            sn2Var.n = true;
            sn2Var.m = true;
        } else {
            sn2Var.j.g(iB1);
            if (this.T1 == sn2Var) {
                this.y0.o(this.x0 + ": " + iB1);
            }
            if (iB1 > this.r1 && this.V1) {
                sn2Var.o = this.m0 + 0.5d;
                sn2Var.n = true;
                sn2Var.m = true;
                ut1Var.a();
            }
            on2 on2VarD1 = d1(i);
            if (rn2Var.c) {
                sn2Var.k.a(1);
                if (this.T1 == sn2Var) {
                    C0(sn2Var.k.d());
                }
                if (on2VarD1 != null) {
                    this.a.m.e(ap2.p, 0.1f);
                    on2VarD1.J(false);
                    if (on2VarD1 == this.N1) {
                        this.N1 = null;
                    }
                }
            } else if (rn2Var.d) {
                float f = sn2Var.q + this.W0;
                sn2Var.q = f;
                float f2 = this.b;
                if (f > f2) {
                    sn2Var.q = f2;
                }
                if (on2VarD1 != null) {
                    this.a.m.e(ap2.A, 0.1f);
                    on2VarD1.I(false);
                    if (on2VarD1 == this.N1) {
                        this.N1 = null;
                    }
                }
            }
        }
        if (iB1 > this.r1) {
            this.r1 = iB1;
        }
        sn2Var.y = true;
        this.a.m.e(Math.random() > 0.5d ? ap2.r : ap2.s, 0.1f);
    }

    public final boolean k1(int i, int i2) {
        if (i2 != -1) {
            return m1(i) && i2 == 3;
        }
        return true;
    }

    @Override // defpackage.uo0, defpackage.g33
    public void l() {
        super.l();
        Paint paint = new Paint();
        this.N0 = paint;
        paint.setColor(-8791298);
        zp2 zp2VarK = this.j.K();
        zp2VarK.v = 100.0d;
        zp2VarK.t = false;
        zp2VarK.q = false;
        zp2VarK.z = false;
        zp2VarK.y = false;
        zp2VarK.w = true;
        ut1 ut1Var = new ut1(this.a, zp2VarK);
        this.e1 = ut1Var;
        ut1Var.g0(0.27f);
        ut1 ut1Var2 = this.e1;
        this.f1 = ut1Var2.o(ut1Var2.q());
        this.e1.j = 10;
        this.H1 = 3;
        this.F1 = new Bitmap[3];
        int i = 0;
        while (i < this.H1) {
            Bitmap[] bitmapArr = this.F1;
            StringBuilder sb = new StringBuilder("games/jump/ground");
            int i2 = i + 1;
            sb.append(i2);
            sb.append(".png");
            bitmapArr[i] = n23.t(sb.toString());
            i = i2;
        }
        this.G1 = n23.t("games/jump/cloud.png");
        float f = this.f;
        this.I1 = 6.0f * f;
        this.J1 = f * 1.0f;
        Bitmap bitmapT = n23.t("coin/coin_sm.png");
        Bitmap bitmapT2 = n23.t("games/fall/clock.png");
        this.K1 = 14;
        this.M1 = new on2[14];
        for (int i3 = 0; i3 < this.K1; i3++) {
            this.M1[i3] = new on2(bitmapT, bitmapT2);
        }
        this.t1 = 14;
        this.u1 = new SparseBooleanArray();
        this.v1 = new SparseBooleanArray();
        this.w1 = new SparseBooleanArray();
        this.x1 = new SparseBooleanArray();
        this.z1 = new c62();
        this.y1 = new c62();
        this.i1 = new c62();
        this.h1 = new c62();
        Bitmap bitmapT3 = n23.t("games/jump/umbrella.png");
        this.O1 = 4;
        this.Q1 = new ez2[4];
        for (int i4 = 0; i4 < this.O1; i4++) {
            this.Q1[i4] = new ez2(bitmapT3);
        }
        float f2 = this.f;
        this.Y0 = 1.8f * f2;
        this.Z0 = f2 * 25.0f;
        Paint paint2 = new Paint();
        this.O0 = paint2;
        paint2.setColor(-16711936);
        Paint paint3 = new Paint();
        this.P0 = paint3;
        paint3.setColor(-12303292);
        this.Q0 = new dz2(App.X1(xz1.d6), 30.0f, -1, 6.0f, -16777216, this.a.z);
        float f3 = this.g;
        this.V0 = 0.2f * f3;
        this.W0 = f3 * 50.0f;
        dz2 dz2Var = new dz2("", 30.0f, -1, 6.0f, -16777216, this.a.z);
        this.U1 = dz2Var;
        dz2Var.h(Paint.Align.CENTER);
    }

    public final void l1(JSONObject jSONObject) {
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("gr");
        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("co");
        JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray("cl");
        if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray2 == null || jSONArrayOptJSONArray3 == null) {
            this.G0.a.i(Sdk.SDKError.Reason.BLACK_SCREEN_DETECTION_ERROR_VALUE, "{}");
        } else {
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                this.u1.put(jSONArrayOptJSONArray.optInt(i), true);
            }
            int length2 = jSONArrayOptJSONArray2.length();
            for (int i2 = 0; i2 < length2; i2++) {
                this.v1.put(jSONArrayOptJSONArray2.optInt(i2), true);
            }
            int length3 = jSONArrayOptJSONArray3.length();
            for (int i3 = 0; i3 < length3; i3++) {
                this.w1.put(jSONArrayOptJSONArray3.optInt(i3), true);
            }
        }
        this.s1 = jSONObject.optInt("nDR");
    }

    @Override // defpackage.uo0
    public void m0() {
        super.m0();
        this.l1 = true;
        ArrayList arrayList = this.J0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((sn2) ((mf1) obj)).x = true;
        }
        this.X0 = true;
    }

    public final boolean m1(int i) {
        boolean z = i % 2 == 0;
        boolean z2 = this.C1;
        return (z2 && z) || !(z2 || z);
    }

    @Override // defpackage.uo0
    public void n0(mf1 mf1Var) {
        sn2 sn2Var = (sn2) mf1Var;
        sn2Var.o = this.m0 + 0.5d;
        sn2Var.n = true;
        sn2Var.m = true;
    }

    public final void n1(boolean z) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("tL", z);
            this.G0.a.i(421, jSONObject.toString());
        } catch (Exception unused) {
        }
    }

    @Override // defpackage.uo0
    public void o0(JSONObject jSONObject) {
        r1(jSONObject.optJSONArray("pO"));
        l1(jSONObject.optJSONObject("fR"));
    }

    public final void o1(int i, int i2, boolean z, boolean z2, boolean z3) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("pI", i);
            jSONObject.put("fPPI", i2);
            jSONObject.put("tL", z);
            jSONObject.put("cCo", z2);
            jSONObject.put("cCl", z3);
            x0(422, jSONObject.toString());
        } catch (Exception unused) {
        }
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

    public final void q1(sn2 sn2Var, double d2) throws JSONException {
        synchronized (sn2Var) {
            try {
                rn2 rn2Var = sn2Var.z;
                if (rn2Var != null) {
                    j1(sn2Var, rn2Var);
                    sn2Var.z = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        ut1 ut1Var = sn2Var.f;
        ut1Var.t0();
        ut1Var.u0();
        ez2 ez2Var = sn2Var.A;
        if (ez2Var != null) {
            ez2Var.x(ut1Var.d - ez2Var.g, (ut1Var.e - (sn2Var.r * 0.8f)) - ez2Var.f);
        }
        if (sn2Var.y) {
            float f = ut1Var.i;
            if (f < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT || ut1Var.e < sn2Var.s) {
                ut1Var.i = f + this.Y0;
            } else {
                sn2Var.y = false;
                int iD = sn2Var.t.d();
                int iD2 = sn2Var.u.d();
                boolean zK1 = k1(iD2, X0(iD, iD2));
                if (zK1 || !this.u1.get(iD)) {
                    if (!zK1) {
                        g1(iD);
                    }
                    T0(sn2Var);
                    ut1Var.i = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                } else {
                    ut1Var.e = sn2Var.s;
                    ut1Var.i = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                    if (!sn2Var.m) {
                        sn2Var.x = true;
                    }
                }
            }
        }
        if (!sn2Var.m && this.X0) {
            float f2 = sn2Var.q - this.V0;
            sn2Var.q = f2;
            float f3 = sn2Var.p;
            float f4 = f3 + ((f2 - f3) / 5.0f);
            sn2Var.p = f4;
            if (this.T1 == sn2Var) {
                this.T0 = f4;
                float f5 = f4 / this.b;
                double d3 = f5;
                this.O0.setColor(Color.rgb(d3 < 0.5d ? 255 : (int) ((1.0d - ((d3 - 0.5d) * 2.0d)) * 255.0d), d3 <= 0.5d ? (int) (f5 * 510.0f) : 255, 0));
            }
            if (this.D0 && sn2Var.p < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                p1(sn2Var.c);
                sn2Var.o = d2 + 0.5d;
                sn2Var.n = true;
                sn2Var.m = true;
            }
        }
        if (sn2Var.m && sn2Var.n && d2 > sn2Var.o) {
            sn2Var.n = false;
            if (this.T1 == sn2Var) {
                W0();
            }
            if (this.D0) {
                U0();
            }
        }
        ut1Var.z(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, (-this.c1) - this.a1);
    }

    public final void r1(JSONArray jSONArray) {
        int length = jSONArray.length();
        this.C1 = length == 3;
        int i = length == 2 ? 1 : 0;
        int i2 = length + i;
        int i3 = 0;
        while (i < i2) {
            this.u1.put(i, true);
            int i4 = i3 + 1;
            int iOptInt = jSONArray.optInt(i3);
            if (iOptInt == this.F0) {
                this.e1.b(Z0(0, i), this.g1);
                this.h1.g(i);
            } else {
                sn2 sn2Var = (sn2) f0(iOptInt);
                if (sn2Var != null) {
                    sn2Var.f.b(Z0(0, i), sn2Var.s);
                    sn2Var.t.g(i);
                }
            }
            i++;
            i3 = i4;
        }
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
        this.b1 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.a1 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.c1 = this.c - (this.E1 * 0.5f);
        this.n1 = false;
        this.i1.g(0);
        this.g1 = -this.f1;
        this.e1.i = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        if (this.C0) {
            ArrayList arrayList = this.J0;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                sn2 sn2Var = (sn2) ((mf1) obj);
                sn2Var.d();
                float f2 = this.b;
                sn2Var.q = f2;
                sn2Var.p = f2;
            }
        }
        this.T1 = null;
        for (on2 on2Var : this.M1) {
            on2Var.x(-this.b, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            on2Var.O = -1;
        }
        this.u1.clear();
        this.v1.clear();
        this.w1.clear();
        this.x1.clear();
        this.y1.g(5);
        this.z1.g(20);
        this.r1 = 1;
        this.s1 = 1;
        if (!this.C0) {
            this.C1 = true;
            this.u1.put(1, true);
            this.e1.b(this.d, this.g1);
            this.h1.g(1);
        }
        if (this.C0 && this.D0) {
            this.j1 = new c62();
            this.k1 = new c62();
        }
        this.B1 = -1;
        this.A1 = -1;
        this.l1 = true ^ this.C0;
        this.m1 = false;
        this.R1 = false;
        this.S1 = null;
        this.V1 = false;
        this.N1 = null;
        for (ez2 ez2Var : this.Q1) {
            ez2Var.x(-this.b, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        }
        this.q1 = null;
    }
}
