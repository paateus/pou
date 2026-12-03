package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import me.pou.app.App;
import me.pou.app.view.AppView;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class hl extends uo0 {
    public float A1;
    public float B1;
    public float C1;
    public float D1;
    public float E1;
    public float F1;
    public float G1;
    public float H1;
    public float I1;
    public float J1;
    public float K1;
    public ua3 L1;
    public boolean M1;
    public dl N0;
    public Bitmap N1;
    public Paint O0;
    public ho0 O1;
    public Paint P0;
    public boolean P1;
    public ez2 Q0;
    public int Q1;
    public ez2 R0;
    public float R1;
    public ez2 S0;
    public km S1;
    public float T0;
    public km T1;
    public float U0;
    public km U1;
    public boolean V0;
    public km V1;
    public bl W0;
    public km W1;
    public bl X0;
    public Object X1;
    public fl Y0;
    public Object Y1;
    public fl Z0;
    public Object Z1;
    public fl a1;
    public ez2 a2;
    public fl b1;
    public float b2;
    public fl c1;
    public float c2;
    public dz2 d1;
    public ez2 d2;
    public dz2 e1;
    public ez2 e2;
    public boolean f1;
    public ez2 f2;
    public boolean g1;
    public ez2 g2;
    public boolean h1;
    public float h2;
    public double i1;
    public ez2 i2;
    public double j1;
    public ez2 j2;
    public int k1;
    public float k2;
    public float l1;
    public ez2 l2;
    public float m1;
    public float m2;
    public float n1;
    public float n2;
    public float o1;
    public dz2 o2;
    public boolean p1;
    public dz2 p2;
    public boolean q1;
    public dz2 q2;
    public boolean r1;
    public boolean r2;
    public boolean s1;
    public boolean s2;
    public double t1;
    public JSONObject t2;
    public double u1;
    public JSONObject u2;
    public double v1;
    public JSONObject v2;
    public double w1;
    public double w2;
    public boolean x1;
    public double y1;
    public float z1;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class b implements kf1 {
        public b() {
        }

        @Override // defpackage.kf1
        public void a(mf1 mf1Var, JSONObject jSONObject) {
            hl.this.W0(jSONObject);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class c implements kf1 {
        public c() {
        }

        @Override // defpackage.kf1
        public void a(mf1 mf1Var, JSONObject jSONObject) {
            hl.this.V0(jSONObject);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class d implements kf1 {
        public d() {
        }

        @Override // defpackage.kf1
        public void a(mf1 mf1Var, JSONObject jSONObject) {
            hl hlVar = hl.this;
            if (hlVar.b0 != null) {
                return;
            }
            hlVar.b1(jSONObject);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class e implements kf1 {
        public e() {
        }

        @Override // defpackage.kf1
        public void a(mf1 mf1Var, JSONObject jSONObject) {
            hl.this.W0(jSONObject);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class f implements kf1 {
        public f() {
        }

        @Override // defpackage.kf1
        public void a(mf1 mf1Var, JSONObject jSONObject) {
            hl.this.V0(jSONObject);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class g implements kf1 {
        public g() {
        }

        @Override // defpackage.kf1
        public void a(mf1 mf1Var, JSONObject jSONObject) {
            hl.this.X0(jSONObject);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class h implements kf1 {
        public h() {
        }

        @Override // defpackage.kf1
        public void a(mf1 mf1Var, JSONObject jSONObject) {
            hl.this.g1 = jSONObject.optInt("mSB") == 0;
            hl.this.j1 = -1.0d;
            hl.this.h1 = true;
        }
    }

    public hl(App app, zp2 zp2Var, do0 do0Var) {
        super(app, zp2Var, do0Var);
        this.N0 = (dl) do0Var;
    }

    @Override // defpackage.g33
    public void B(int i, float f2, float f3) throws JSONException {
        if (this.b0 == null && this.V0 && f3 > this.o) {
            if (f2 < this.U0) {
                bl blVar = this.W0;
                if (blVar.h) {
                    return;
                }
                blVar.h = true;
                blVar.i = false;
                if (this.C0) {
                    d1(1, false);
                    return;
                }
                return;
            }
            float f4 = this.d;
            bl blVar2 = this.W0;
            if (f2 >= f4) {
                Y0(blVar2);
                return;
            }
            if (blVar2.i) {
                return;
            }
            blVar2.i = true;
            blVar2.h = false;
            if (this.C0) {
                d1(2, false);
            }
        }
    }

    @Override // defpackage.g33
    public boolean C(int i, float f2, float f3) throws JSONException {
        if (!super.C(i, f2, f3) && this.b0 == null && this.V0 && f2 < this.d) {
            bl blVar = this.W0;
            blVar.j = true;
            blVar.i = false;
            blVar.h = false;
            if (this.C0) {
                d1(3, true);
            }
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.uo0
    public void D0(double d2) throws JSONException {
        float f2;
        if (this.M1) {
            this.M1 = false;
            km kmVar = this.S1;
            if (kmVar != null) {
                this.L1.e(kmVar);
                this.L1.e(this.W1);
                this.L1.e(this.T1);
                this.L1.e(this.U1);
                this.L1.e(this.V1);
            }
            um umVar = new um();
            umVar.a = vm.STATIC;
            float f3 = this.z1 / 2.0f;
            float f4 = this.f * 5.0f;
            q23 q23Var = umVar.c;
            float f5 = this.D1;
            q23Var.m(f3 / f5, (-f4) / f5);
            this.S1 = this.L1.c(umVar);
            us1 us1Var = new us1();
            float f6 = this.D1;
            us1Var.k(f3 / f6, f4 / f6);
            wg0 wg0Var = new wg0();
            wg0Var.a = us1Var;
            wg0Var.e = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
            wg0Var.c = 0.05f;
            wg0Var.d = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
            this.S1.c(wg0Var);
            this.S1.y = this.X1;
            umVar.c.b = (this.c * 5.0f) / this.D1;
            km kmVarC = this.L1.c(umVar);
            this.W1 = kmVarC;
            kmVarC.c(wg0Var);
            float f7 = this.c * 2.5f;
            q23 q23Var2 = umVar.c;
            float f8 = this.f * (-2.0f);
            float f9 = this.D1;
            q23Var2.m(f8 / f9, f7 / f9);
            this.T1 = this.L1.c(umVar);
            float f10 = this.f * 2.0f;
            float f11 = this.D1;
            us1Var.k(f10 / f11, f7 / f11);
            wg0Var.c = 0.5f;
            wg0Var.d = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
            this.T1.c(wg0Var);
            this.T1.y = this.Y1;
            umVar.c.a += (this.z1 + (this.f * 4.0f)) / this.D1;
            km kmVarC2 = this.L1.c(umVar);
            this.U1 = kmVarC2;
            kmVarC2.c(wg0Var);
            this.U1.y = this.Z1;
            float f12 = this.c2 / 2.0f;
            q23 q23Var3 = umVar.c;
            float f13 = this.D1;
            q23Var3.m(f3 / f13, f12 / f13);
            this.V1 = this.L1.c(umVar);
            float f14 = this.f * 5.0f;
            float f15 = this.D1;
            us1Var.k(f14 / f15, f12 / f15);
            wg0Var.c = 2.0f;
            this.V1.c(wg0Var);
            this.V1.y = this.a2;
        }
        if (!this.h1 || d2 < this.i1) {
            f2 = 0.5f;
        } else {
            this.h1 = false;
            bl blVar = this.W0;
            boolean z = this.f1;
            blVar.l = z;
            this.X0.l = !z;
            fl flVar = z ? this.Y0 : this.Z0;
            this.b1 = flVar;
            fl flVar2 = z ? this.Z0 : this.Y0;
            this.c1 = flVar2;
            flVar.p = true;
            flVar2.p = false;
            float f16 = this.f;
            float f17 = f16 * 40.0f;
            lt ltVar = new lt();
            ((ck2) ltVar).b = f17 / this.D1;
            wg0 wg0Var2 = new wg0();
            wg0Var2.a = ltVar;
            wg0Var2.d = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
            wg0Var2.e = 10.0f;
            wg0Var2.c = 0.05f;
            lt ltVar2 = new lt();
            f2 = 0.5f;
            float f18 = this.D1;
            ((ck2) ltVar2).b = (f16 * 40.0f) / f18;
            ltVar2.c.m(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f17 / f18);
            wg0 wg0Var3 = new wg0();
            wg0Var3.a = ltVar2;
            wg0Var3.d = 0.3f;
            wg0Var3.e = 10.0f;
            wg0Var3.c = 0.05f;
            this.K1 = f17 / this.D1;
            km kmVar2 = this.W0.c;
            if (kmVar2 != null) {
                this.L1.e(kmVar2);
            }
            um umVar2 = new um();
            umVar2.a = vm.DYNAMIC;
            umVar2.k = true;
            umVar2.c.m((((this.f1 ? 1 : 3) * this.z1) / 4.0f) / this.D1, this.K1);
            this.W0.c = this.L1.c(umVar2);
            this.W0.c.c(wg0Var2);
            this.W0.c.c(wg0Var3);
            bl blVar2 = this.W0;
            blVar2.c.y = blVar2;
            km kmVar3 = this.X0.c;
            if (kmVar3 != null) {
                this.L1.e(kmVar3);
            }
            q23 q23Var4 = umVar2.c;
            q23Var4.m((((this.f1 ? 3 : 1) * this.z1) / 4.0f) / this.D1, q23Var4.b);
            this.X0.c = this.L1.c(umVar2);
            this.X0.c.c(wg0Var2);
            this.X0.c.c(wg0Var3);
            bl blVar3 = this.X0;
            blVar3.c.y = blVar3;
            this.I1 = this.H1 * this.W0.c.q;
            boolean z2 = this.f1;
            float f19 = (((!(z2 && this.g1) && (z2 || this.g1)) ? 2.832f : 1.168f) * this.z1) / 4.0f;
            float f20 = this.f * (-185.0f);
            ho0 ho0Var = this.O1;
            if (ho0Var != null) {
                ho0Var.I();
            }
            ho0 ho0Var2 = new ho0(this.N1, this.L1, this.D1, 0.7f, f19, f20, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0.5769f, 0.1f, 0.6f);
            this.O1 = ho0Var2;
            ho0Var2.N.u(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            this.P1 = true;
            this.Y0.f();
            this.Z0.f();
            this.W0.c();
            this.X0.c();
            boolean z3 = this.C0;
            if (!z3) {
                this.q1 = this.g1;
                this.s1 = false;
                this.r1 = false;
                if (this.t1 == 0.0d) {
                    this.t1 = (-(this.I1 / this.X0.c.q)) / (-this.C1);
                }
            }
            this.s2 = false;
            this.r2 = false;
            if (z3 && this.D0) {
                this.Z0.a.i(441, "{\"mSB\":" + (this.g1 ? 1 : 0) + "}");
            }
        }
        if (this.C0) {
            if (!this.D0) {
                JSONObject jSONObject = this.t2;
                if (jSONObject != null && this.O1.N != null) {
                    this.t2 = null;
                    this.X0.c.w(new q23((float) jSONObject.optDouble("mX"), (float) jSONObject.optDouble("mY")), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                    this.X0.c.v(new q23((float) jSONObject.optDouble("mVX"), (float) jSONObject.optDouble("mVY")));
                    this.W0.c.w(new q23((float) jSONObject.optDouble("oX"), (float) jSONObject.optDouble("oY")), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                    this.W0.c.v(new q23((float) jSONObject.optDouble("oVX"), (float) jSONObject.optDouble("oVY")));
                    this.O1.N.w(new q23((float) jSONObject.optDouble("bX"), (float) jSONObject.optDouble("bY")), (float) jSONObject.optDouble("bA"));
                    this.O1.N.v(new q23((float) jSONObject.optDouble("bVX"), (float) jSONObject.optDouble("bVY")));
                    this.O1.N.s((float) jSONObject.optDouble("bAV"));
                    this.O1.N.u(jSONObject.optInt("bGS"));
                    double d3 = this.m0 - this.G0.i;
                    while (d3 <= this.m0) {
                        j1();
                        d3 += this.o0;
                    }
                }
            } else if (d2 - this.w2 > 1.0d) {
                f1();
            }
            JSONObject jSONObject2 = this.u2;
            if (jSONObject2 != null) {
                this.u2 = null;
                int iOptInt = jSONObject2.optInt("iT");
                if (iOptInt == 1) {
                    bl blVar4 = this.X0;
                    blVar4.h = true;
                    blVar4.i = false;
                    km kmVar4 = blVar4.c;
                    float f21 = (-this.J1) * this.Z0.i;
                    q23 q23Var5 = this.X0.c.d.a;
                    kmVar4.w(new q23(f21 + q23Var5.a, q23Var5.b), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                } else if (iOptInt == 2) {
                    bl blVar5 = this.X0;
                    blVar5.i = true;
                    blVar5.h = false;
                    km kmVar5 = blVar5.c;
                    float f22 = this.J1 * this.Z0.i;
                    q23 q23Var6 = this.X0.c.d.a;
                    kmVar5.w(new q23(f22 + q23Var6.a, q23Var6.b), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                } else if (iOptInt == 3) {
                    bl blVar6 = this.X0;
                    blVar6.i = false;
                    blVar6.h = false;
                    blVar6.j = true;
                    blVar6.c.w(new q23((float) jSONObject2.optDouble("x"), this.X0.c.d.a.b), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                }
            }
            if (this.v2 != null) {
                this.v2 = null;
                float f23 = this.C1;
                float f24 = this.Z0.i;
                float f25 = this.H1;
                this.X0.c.w(new q23(this.X0.c.d.a.a, ((-f23) * f2 * f24 * f24) + (f25 * f24) + this.K1), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                this.X0.c.v(new q23(this.X0.c.f.a, ((-f23) * f24) + f25));
                bl blVar7 = this.X0;
                if (blVar7.k) {
                    blVar7.e();
                }
            }
        } else if (this.p1) {
            if (d2 > this.u1) {
                this.p1 = false;
                Y0(this.X0);
            }
        } else if (this.q1) {
            if (!this.x1 && !this.h1) {
                boolean z4 = this.f1;
                ho0 ho0Var3 = this.O1;
                Object[] objArr = !z4 ? ho0Var3.N.d.a.a >= this.n1 : ho0Var3.N.d.a.a <= this.n1;
                if (objArr != true) {
                    float f26 = this.l1;
                    float f27 = this.m1;
                    if (f26 != f27) {
                        this.l1 = f27;
                    }
                } else if (!this.s1 && (this.k1 > 1 || this.O1.N.d.a.b > this.o1)) {
                    float f28 = this.O1.N.d.a.a;
                    this.l1 = f28 + (this.X0.c.d.a.a < f28 ? 0.3f : 0.2f);
                    if (this.r1) {
                        this.r1 = false;
                    }
                }
                if (objArr != false) {
                    km kmVar6 = this.O1.N;
                    if (kmVar6.d.a.b >= this.G1) {
                        float f29 = kmVar6.f.b;
                        if (f29 < 3.0f) {
                            double dSqrt = (f29 + Math.sqrt((f29 * f29) - ((this.C1 * 2.0f) * (r8 - r4)))) / this.C1;
                            if (dSqrt < this.t1) {
                                if (this.k1 <= 2) {
                                    Y0(this.X0);
                                } else {
                                    km kmVar7 = this.O1.N;
                                    float f30 = (kmVar7.f.a * ((float) dSqrt)) + kmVar7.d.a.a;
                                    if (f30 < this.E1) {
                                        Y0(this.X0);
                                    }
                                    float f31 = this.E1;
                                    if (f30 > f31) {
                                        f30 = f31 - (f30 - f31);
                                    }
                                    float f32 = f30 + (this.X0.c.d.a.a >= this.O1.N.d.a.a ? 0.2f : 0.3f);
                                    this.l1 = f32;
                                    if (!this.s1) {
                                        this.s1 = true;
                                    }
                                    if (this.k1 == 4 && this.s1 && (f32 < this.F1 + 40.0f || f32 > f31 - 40.0f)) {
                                        this.s1 = false;
                                    }
                                }
                            }
                        }
                    } else if (this.k1 > 1) {
                        Y0(this.X0);
                    }
                }
            }
            if (!this.r1) {
                float f33 = this.l1 - this.X0.c.d.a.a;
                if (Math.abs(f33) < 0.1d) {
                    bl blVar8 = this.X0;
                    blVar8.j = true;
                    blVar8.i = false;
                    blVar8.h = false;
                    this.r1 = true;
                    if (this.s1) {
                        this.s1 = false;
                    }
                } else {
                    bl blVar9 = this.X0;
                    if (f33 > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                        blVar9.i = true;
                        blVar9.h = false;
                    } else {
                        blVar9.h = true;
                        blVar9.i = false;
                    }
                }
            }
        }
        j1();
        this.W0.f();
        this.X0.f();
        this.O1.J();
        if (this.x1 && d2 > this.y1) {
            this.x1 = false;
            if (!this.C0) {
                int iD = this.w0.d();
                if (iD < 10) {
                    this.w0.a(10 - iD);
                }
                boolean z5 = this.v0.d() > this.Z0.j.d();
                b0(z5, App.X1(z5 ? xz1.d2 : xz1.c2), new gl(this.Z0.j.d()));
            } else if (this.D0) {
                w0();
            }
        }
        this.W0.b(this.O1.i(), this.O1.j());
        this.X0.b(this.O1.i(), this.O1.j());
        ho0 ho0Var4 = this.O1;
        if (ho0Var4.l < this.h2) {
            this.d2.v(ho0Var4.i());
        }
        this.i2.F();
        ez2 ez2Var = this.i2;
        if (ez2Var.k > this.b) {
            ez2Var.k = -ez2Var.e;
        }
        this.j2.F();
        ez2 ez2Var2 = this.j2;
        if (ez2Var2.k < this.k2) {
            ez2Var2.k = this.b;
        }
        ez2 ez2Var3 = this.l2;
        float f34 = ez2Var3.k - this.m2;
        ez2Var3.k = f34;
        if (f34 < this.n2) {
            ez2Var3.k = this.b;
        }
    }

    @Override // defpackage.uo0, defpackage.g33
    public void F() {
        super.F();
        this.U0 = this.d / 2.0f;
        float f2 = this.f;
        float f3 = 855.0f * f2;
        this.z1 = f3;
        float f4 = this.b;
        if (f4 >= f3) {
            this.A1 = (f4 - f3) / 2.0f;
            this.B1 = 1.0f;
        } else {
            this.A1 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
            this.B1 = f4 / f3;
        }
        this.M1 = true;
        float f5 = f3 / this.D1;
        this.E1 = f5;
        this.F1 = f5 / 2.0f;
        this.b2 = this.c - (f2 * 60.0f);
        ez2 ez2Var = this.a2;
        ez2Var.x((f3 / 2.0f) - ez2Var.g, -this.c2);
        ez2 ez2Var2 = this.Q0;
        float f6 = ez2Var2.e;
        float f7 = this.d;
        if (f6 >= f7 || this.S0 == null) {
            ez2Var2.x(f7 - f6, this.f * 150.0f);
            this.R0.x(this.d, this.Q0.l);
            this.S0 = null;
        } else {
            ez2Var2.x(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, this.f * 150.0f);
            ez2 ez2Var3 = this.R0;
            ez2 ez2Var4 = this.Q0;
            ez2Var3.x(ez2Var4.e, ez2Var4.l);
            ez2 ez2Var5 = this.S0;
            ez2 ez2Var6 = this.R0;
            ez2Var5.x(ez2Var6.k + ez2Var6.e, this.Q0.l);
        }
        ez2 ez2Var7 = this.i2;
        float f8 = this.f;
        ez2Var7.l = 160.0f * f8;
        ez2 ez2Var8 = this.j2;
        ez2Var8.l = 150.0f * f8;
        float f9 = AppView.q;
        ez2Var7.p = 0.3f * f9;
        ez2Var8.p = (-0.4f) * f9;
        this.m2 = f9 * 0.2f;
        float f10 = (-480.0f) * f8;
        this.h2 = f10;
        this.d2.l = f10 + (135.0f * f8);
        float f11 = this.c - (f8 * 30.0f);
        this.e2.s(this.b * 0.125f, f11);
        this.f2.s(this.b * 0.375f, f11);
        this.g2.s(this.b * 0.75f, f11);
        this.o2.l(this.d, this.f * 65.0f);
        this.p2.l(this.d, this.f * 100.0f);
        this.q2.l(this.d, this.p2.c);
    }

    @Override // defpackage.uo0, defpackage.g33
    public void K(double d2) {
        super.K(d2);
        this.W0.d.o0(d2);
        if (!this.C0) {
            this.X0.e.s(d2);
            return;
        }
        ArrayList arrayList = this.J0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((mf1) obj).f.o0(d2);
        }
    }

    public final void Q0(bl blVar) {
        if (blVar.h) {
            if (blVar.f) {
                R0(blVar.c, -this.J1);
                if (!blVar.g) {
                    blVar.g = true;
                }
                if (blVar.c.f.b == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                    if (!blVar.k) {
                        blVar.d(true);
                    }
                    if (!blVar.m) {
                        blVar.n = this.m0;
                    }
                }
            }
        } else if (blVar.i) {
            if (blVar.g) {
                R0(blVar.c, this.J1);
                if (!blVar.f) {
                    blVar.f = true;
                }
                if (blVar.c.f.b == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                    if (!blVar.k) {
                        blVar.d(true);
                    }
                    if (!blVar.m) {
                        blVar.n = this.m0;
                    }
                }
            }
        } else if (blVar.j) {
            blVar.j = false;
            R0(blVar.c, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            if (this.C0 || (blVar.m && blVar.k)) {
                blVar.e();
            }
        }
        if (this.C0 || blVar.m || !blVar.k || this.m0 <= blVar.n + 0.1d) {
            return;
        }
        blVar.e();
    }

    public final void R0(km kmVar, float f2) {
        kmVar.b(new q23(kmVar.q * (f2 - kmVar.f.a), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT), kmVar.n());
    }

    public final void S0(Object obj) throws JSONException {
        if (obj == this.W0) {
            Z0(this.Y0);
            return;
        }
        if (obj == this.X0) {
            Z0(this.Z0);
            return;
        }
        if (obj == this.a2) {
            if (this.C0 && this.D0) {
                f1();
                return;
            }
            return;
        }
        if (obj == this.Y1) {
            fl flVar = this.c1;
            if (flVar.q > 0) {
                flVar.q = 0;
            }
            if (!this.C0) {
                this.O1.N.v(new q23((Math.abs(this.O1.N.f.a) / 4.0f) + 2.0f, this.O1.N.f.b));
            }
            if (this.C0 && this.D0) {
                f1();
                return;
            }
            return;
        }
        if (obj == this.Z1) {
            fl flVar2 = this.b1;
            if (flVar2.q > 0) {
                flVar2.q = 0;
            }
            if (!this.C0) {
                this.O1.N.v(new q23((-5.0f) - (Math.abs(this.O1.N.f.a) / 4.0f), this.O1.N.f.b));
            }
            if (this.C0 && this.D0) {
                f1();
                return;
            }
            return;
        }
        if (obj == this.X1) {
            if ((this.C0 && !this.D0) || this.h1 || this.x1) {
                return;
            }
            boolean z = this.O1.N.d.a.a < this.E1 / 2.0f;
            boolean z2 = this.f1;
            fl flVar3 = ((!z2 || z) && (z2 || !z)) ? this.Z0 : this.Y0;
            a1(flVar3, false);
            this.p2.b = this.b * (flVar3.p ? 0.25f : 0.75f);
            this.r2 = true;
            this.a.m.d(ap2.U);
        }
    }

    public final void T0(bl blVar, Object obj) throws JSONException {
        if (obj == this.O1) {
            Z0(blVar == this.W0 ? this.Y0 : this.Z0);
            return;
        }
        if (obj == this.a2) {
            if (blVar.l) {
                i1(blVar);
                return;
            } else {
                h1(blVar);
                return;
            }
        }
        if (obj == this.Y1) {
            h1(blVar);
        } else if (obj == this.Z1) {
            i1(blVar);
        }
    }

    public final JSONObject U0() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("mX", this.W0.c.d.a.a);
            jSONObject.put("mY", this.W0.c.d.a.b);
            jSONObject.put("mVX", this.W0.c.f.a);
            jSONObject.put("mVY", this.W0.c.f.b);
            jSONObject.put("oX", this.X0.c.d.a.a);
            jSONObject.put("oY", this.X0.c.d.a.b);
            jSONObject.put("oVX", this.X0.c.f.a);
            jSONObject.put("oVY", this.X0.c.f.b);
            jSONObject.put("bX", this.O1.N.d.a.a);
            jSONObject.put("bY", this.O1.N.d.a.b);
            jSONObject.put("bVX", this.O1.N.f.a);
            jSONObject.put("bVY", this.O1.N.f.b);
            jSONObject.put("bA", this.O1.N.d.b.b());
            jSONObject.put("bAV", this.O1.N.g);
            jSONObject.put("bGS", !this.P1 ? 1 : 0);
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    public final void V0(JSONObject jSONObject) {
        this.v2 = jSONObject;
    }

    public final void W0(JSONObject jSONObject) {
        this.u2 = jSONObject;
    }

    public final void X0(JSONObject jSONObject) {
        boolean z = jSONObject.optInt("pI") == this.F0;
        fl flVar = z ? this.Y0 : this.Z0;
        if (z) {
            this.v0.e();
        } else {
            this.Z0.j.e();
        }
        int iD = this.v0.d();
        int iD2 = this.Z0.j.d();
        boolean z2 = this.f1;
        int i = z2 ? iD : iD2;
        if (z2) {
            iD = iD2;
        }
        this.o2.o(i + " - " + iD);
        if (z) {
            W(jSONObject.optInt("cC"));
            ut1 ut1Var = this.W0.d;
            d(ut1Var.d, ut1Var.e + this.b2);
            this.a.m.d(ap2.p);
        }
        if (jSONObject.optInt("iF") == 1) {
            this.s2 = true;
            this.q2.b = this.b * (flVar.p ? 0.75f : 0.25f);
            this.a.m.d(ap2.z);
        } else {
            this.p2.b = this.b * (flVar.p ? 0.25f : 0.75f);
            this.a.m.d(ap2.U);
        }
        this.r2 = true;
    }

    public final void Y0(bl blVar) {
        try {
            if (blVar.c.f.b == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                if (this.C0) {
                    c1();
                }
                blVar.c.b(new q23(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, this.I1), blVar.c.n());
                if (blVar.k) {
                    blVar.e();
                }
            }
        } catch (Exception unused) {
        }
    }

    @Override // defpackage.uo0
    public void Z(Canvas canvas) {
        if (this.C0) {
            this.d1.c(canvas);
            this.e1.c(canvas);
        }
    }

    public final void Z0(fl flVar) throws JSONException {
        boolean z = this.P1;
        if (z || this.m0 > flVar.r + 0.2d) {
            flVar.r = this.m0;
            if (z) {
                this.P1 = false;
                this.O1.N.u(1.0f);
                this.j1 = this.m0;
            }
            if ((this.C0 && !this.D0) || this.h1 || this.x1) {
                return;
            }
            flVar.q++;
            if (flVar.b) {
                fl flVar2 = this.Z0;
                if (flVar2.q > 0) {
                    flVar2.q = 0;
                }
            } else {
                fl flVar3 = this.Y0;
                if (flVar3.q > 0) {
                    flVar3.q = 0;
                }
            }
            if (flVar.q == 4) {
                fl flVar4 = this.Y0;
                if (flVar == flVar4) {
                    flVar4 = this.Z0;
                }
                a1(flVar4, true);
                this.q2.b = this.b * (flVar.p ? 0.25f : 0.75f);
                this.s2 = true;
                this.r2 = true;
                this.a.m.d(ap2.z);
            }
            this.a.m.f(this.Q1, this.R1);
            if (!this.q1 && flVar.b) {
                this.q1 = true;
            }
            if (!this.C0 || this.h1 || this.x1) {
                return;
            }
            f1();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00b5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a1(fl flVar, boolean z) throws JSONException {
        boolean z2;
        int iMax = (int) Math.max(0.0d, Math.min(((this.m0 - this.j1) - 1.0d) / 2.0d, 5.0d));
        boolean z3 = false;
        int iY = this.C0 ? iMax + 1 : flVar.b ? ((int) (iMax * this.N0.y())) + this.N0.z() : 0;
        if (flVar.b) {
            W(iY);
            ut1 ut1Var = this.W0.d;
            d(ut1Var.d, ut1Var.e + this.b2);
            this.a.m.d(ap2.p);
        } else if (this.C0) {
            this.Z0.k.e();
        }
        if (flVar.b) {
            this.v0.e();
        } else {
            flVar.j.e();
        }
        int iD = this.v0.d();
        int iD2 = this.Z0.j.d();
        boolean z4 = this.f1;
        int i = z4 ? iD : iD2;
        int i2 = z4 ? iD2 : iD;
        this.o2.o(i + " - " + i2);
        if (iD > iD2) {
            if (iD < 10 || iD - iD2 <= 1) {
                z2 = false;
            } else {
                z2 = false;
                z3 = true;
            }
        } else if (iD2 >= 10 && iD2 - iD > 1) {
            z2 = true;
        }
        if (z3 || z2) {
            this.y1 = this.m0 + 1.0d;
            this.x1 = true;
        } else {
            double d2 = this.m0;
            this.i1 = 1.0d + d2;
            this.h1 = true;
            boolean z5 = flVar.b;
            this.g1 = z5;
            if (!this.C0 && !z5) {
                this.u1 = d2 + 2.0d;
                this.p1 = true;
            }
        }
        if (this.C0) {
            e1(flVar.b, z, iY);
        }
    }

    @Override // defpackage.uo0, defpackage.g33
    public void b(Canvas canvas, float f2) {
        canvas.drawRect(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, this.b, this.c, this.O0);
        if (this.b0 == null) {
            canvas.drawRect(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, this.T0, this.b, this.c, this.P0);
            this.Q0.f(canvas);
            this.R0.f(canvas);
            ez2 ez2Var = this.S0;
            if (ez2Var != null) {
                ez2Var.f(canvas);
            }
            this.l2.f(canvas);
            this.i2.f(canvas);
            this.j2.f(canvas);
            this.e2.f(canvas);
            this.f2.f(canvas);
            this.g2.f(canvas);
            canvas.save();
            if (this.B1 != 1.0f) {
                canvas.translate(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, this.b2);
                float f3 = this.B1;
                canvas.scale(f3, f3);
            } else {
                canvas.translate(this.A1, this.b2);
            }
            this.W0.a(canvas, f2);
            this.X0.a(canvas, f2);
            this.O1.g(canvas, f2);
            this.a2.f(canvas);
            if (this.O1.l < this.h2) {
                canvas.save();
                canvas.translate(this.O1.N.f.a * f2, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                this.d2.f(canvas);
                canvas.restore();
            }
            canvas.restore();
            this.o2.c(canvas);
            if (this.r2) {
                if (this.s2) {
                    this.q2.c(canvas);
                } else {
                    this.p2.c(canvas);
                }
            }
        }
        super.b(canvas, f2);
    }

    public final void b1(JSONObject jSONObject) {
        this.t2 = jSONObject;
    }

    @Override // defpackage.uo0
    public JSONObject c0() {
        return new JSONObject();
    }

    public final void c1() {
        try {
            this.Z0.a.i(422, "{}");
        } catch (Exception unused) {
        }
    }

    @Override // defpackage.uo0
    public JSONObject d0() {
        return new JSONObject();
    }

    public final void d1(int i, boolean z) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("iT", i);
            if (z) {
                jSONObject.put("x", this.W0.c.d.a.a);
            }
            this.Z0.a.i(421, jSONObject.toString());
        } catch (Exception unused) {
        }
    }

    @Override // defpackage.uo0
    public JSONObject e0(JSONObject jSONObject) throws JSONException {
        JSONObject jSONObjectU0 = U0();
        try {
            jSONObjectU0.put("mSc", this.v0.d());
            jSONObjectU0.put("mCC", this.w0.d());
            jSONObjectU0.put("oSc", this.Z0.j.d());
            jSONObjectU0.put("oCC", this.Z0.k.d());
        } catch (Exception unused) {
        }
        return jSONObjectU0;
    }

    public final void e1(boolean z, boolean z2, int i) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("pI", z ? 0 : this.Z0.c);
            jSONObject.put("iF", z2 ? 1 : 0);
            if (!z) {
                jSONObject.put("cC", i);
            }
            x0(431, jSONObject.toString());
        } catch (Exception unused) {
        }
    }

    public final void f1() {
        this.Z0.a.i(411, U0().toString());
        this.w2 = this.m0;
    }

    public final void g1() {
        this.L1.m(new a());
    }

    @Override // defpackage.uo0
    public void h0(JSONObject jSONObject) {
        b1(jSONObject);
        this.Z0.j.g(jSONObject.optInt("mSc"));
        this.Z0.k.g(jSONObject.optInt("mCC"));
        this.v0.g(jSONObject.optInt("oSc"));
        this.w0.g(jSONObject.optInt("oCC"));
        int iD = this.v0.d();
        int iD2 = this.Z0.j.d();
        boolean z = this.f1;
        int i = z ? iD : iD2;
        if (z) {
            iD = iD2;
        }
        this.o2.o(i + " - " + iD);
    }

    public final void h1(bl blVar) {
        R0(blVar.c, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        blVar.f = false;
        if (blVar.k) {
            blVar.e();
        }
    }

    public final void i1(bl blVar) {
        R0(blVar.c, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        blVar.g = false;
        if (blVar.k) {
            blVar.e();
        }
    }

    public final void j1() {
        Q0(this.W0);
        Q0(this.X0);
        this.L1.t((float) this.o0, 4, 1);
    }

    @Override // defpackage.uo0
    public void k0() {
        ez2 ez2Var = this.e2;
        ez2Var.k = -ez2Var.k;
        ez2 ez2Var2 = this.f2;
        ez2Var2.k = -ez2Var2.k;
        ez2 ez2Var3 = this.g2;
        ez2Var3.k = -ez2Var3.k;
    }

    @Override // defpackage.uo0, defpackage.g33
    public void l() {
        super.l();
        Paint paint = new Paint();
        this.O0 = paint;
        paint.setColor(-12265473);
        Paint paint2 = new Paint();
        this.P0 = paint2;
        paint2.setColor(-16384);
        float f2 = this.f;
        this.T0 = f2 * 200.0f;
        this.C1 = 20.0f;
        this.G1 = 4.5f;
        this.o1 = 4.0f;
        this.H1 = 10.742958f;
        this.J1 = 6.0f;
        this.D1 = f2 * 60.0f;
        ua3 ua3Var = new ua3(new q23(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -this.C1));
        this.L1 = ua3Var;
        ua3Var.l(true);
        this.L1.q(true);
        this.L1.p(false);
        this.L1.n(true);
        zp2 zp2VarK = this.j.K();
        zp2VarK.v = 100.0d;
        zp2VarK.t = false;
        zp2VarK.q = false;
        zp2VarK.z = false;
        zp2VarK.y = false;
        zp2VarK.w = true;
        ut1 ut1Var = new ut1(this.a, zp2VarK);
        ut1Var.g0(0.4f);
        bl blVar = new bl(this.D1);
        this.W0 = blVar;
        blVar.d = ut1Var;
        blVar.m = true;
        this.Y0 = new fl(0, "", null, true);
        ep1 ep1Var = new ep1();
        ep1Var.l(this.j.m0.d);
        ep1Var.p(0.75f);
        ep1Var.j(1.0f);
        bl blVar2 = new bl(this.D1);
        this.X0 = blVar2;
        blVar2.e = ep1Var;
        this.a1 = new fl(0, "", null, false);
        this.X1 = new Object();
        this.Y1 = new Object();
        this.Z1 = new Object();
        this.a2 = new ez2(n23.t("games/beachvolley/net.png")).o();
        this.c2 = this.f * 200.0f;
        fk fkVarV = this.j.J.d.v();
        this.N1 = fkVarV.o();
        this.Q1 = fkVarV.r();
        this.R1 = fkVarV.s();
        this.d2 = new ez2(n23.t("games/hoops/arrow.png"));
        Bitmap bitmapT = n23.t("games/beachvolley/l.png");
        this.e2 = new ez2(bitmapT);
        ez2 ez2Var = new ez2(bitmapT);
        this.f2 = ez2Var;
        ez2Var.r = -1.0f;
        this.g2 = new ez2(n23.t("games/beachvolley/u.png"));
        Bitmap bitmapT2 = n23.t("games/beachvolley/beach.png");
        this.Q0 = new ez2(bitmapT2);
        this.R0 = new ez2(bitmapT2);
        this.S0 = new ez2(bitmapT2);
        this.i2 = new ez2(n23.t("games/beachvolley/b1.png"));
        ez2 ez2Var2 = new ez2(n23.t("games/beachvolley/b2.png"));
        this.j2 = ez2Var2;
        this.k2 = -ez2Var2.e;
        ez2 ez2Var3 = new ez2(n23.t("games/fall/cloud.png"));
        this.l2 = ez2Var3;
        this.n2 = -ez2Var3.e;
        dz2 dz2Var = new dz2("", 33.0f, -1, 6.0f, -16777216, this.a.z);
        this.o2 = dz2Var;
        Paint.Align align = Paint.Align.CENTER;
        dz2Var.h(align);
        dz2 dz2Var2 = new dz2(App.X1(xz1.k5) + "!", 30.0f, -16711936, 6.0f, -16777216, this.a.z);
        this.p2 = dz2Var2;
        dz2Var2.h(align);
        dz2 dz2Var3 = new dz2(App.X1(xz1.C1) + "!", 30.0f, -34953, 6.0f, -16777216, this.a.z);
        this.q2 = dz2Var3;
        dz2Var3.h(align);
    }

    @Override // defpackage.uo0
    public void l0() {
        ez2 ez2Var = this.e2;
        ez2Var.k = -ez2Var.k;
        ez2 ez2Var2 = this.f2;
        ez2Var2.k = -ez2Var2.k;
        ez2 ez2Var3 = this.g2;
        ez2Var3.k = -ez2Var3.k;
        if (this.C0) {
            if (this.d1 == null) {
                dz2 dz2Var = new dz2("", 30.0f, -1, 6.0f, -16777216, this.a.z);
                this.d1 = dz2Var;
                Paint.Align align = Paint.Align.CENTER;
                dz2Var.h(align);
                dz2 dz2Var2 = new dz2("", 30.0f, -1, 6.0f, -16777216, this.a.z);
                this.e1 = dz2Var2;
                dz2Var2.h(align);
            }
            this.d1.o(this.b1.d);
            this.e1.o(this.c1.d);
            this.d1.l(this.b * 0.25f, this.c - (this.f * 20.0f));
            this.e1.l(this.b * 0.75f, this.d1.c);
        }
    }

    @Override // defpackage.uo0
    public void m0() {
        super.m0();
        this.V0 = true;
    }

    @Override // defpackage.uo0
    public void p0() {
        A0(421, new b());
        A0(422, new c());
    }

    @Override // defpackage.uo0
    public void q0() {
        this.G0.a.j(411, new d());
        this.G0.a.j(421, new e());
        this.G0.a.j(422, new f());
        this.G0.a.j(431, new g());
        this.G0.a.j(441, new h());
    }

    @Override // defpackage.uo0
    public void v0() {
        super.v0();
        this.y0.o(this.C0 ? "PvP" : this.N0.A());
        this.o2.o("0 - 0");
        fl flVar = this.C0 ? (fl) this.J0.get(0) : this.a1;
        this.Z0 = flVar;
        flVar.d();
        bl blVar = this.X0;
        boolean z = this.C0;
        blVar.d = z ? this.Z0.f : null;
        this.V0 = !z;
        this.x1 = false;
        boolean z2 = !z || this.D0;
        this.g1 = z2;
        this.f1 = z2;
        this.h1 = true;
        this.i1 = 0.0d;
        if (!z) {
            this.k1 = this.N0.p.d();
            this.p1 = false;
            float f2 = this.E1;
            this.m1 = 0.75f * f2;
            this.n1 = f2 * 0.48f;
            this.w1 = 0.0d;
            this.v1 = 0.0d;
        }
        g1();
        ez2 ez2Var = this.i2;
        float f3 = AppView.q;
        ez2Var.k = 30.0f * f3;
        this.j2.k = this.b - (f3 * 60.0f);
        this.l2.s(this.d, this.e * 0.5f);
        if (this.C0) {
            this.t2 = null;
            boolean z3 = this.D0;
            if (z3) {
                this.w2 = 0.0d;
            }
            this.Y0.d = (z3 ? this.G0 : this.H0).d;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a implements q00 {
        public a() {
        }

        public void d(l00 l00Var) throws JSONException {
            Object obj = l00Var.f.c.y;
            if (obj != null) {
                if (obj == hl.this.O1) {
                    hl.this.S0(l00Var.g.c.y);
                } else if (l00Var.f.c.y == hl.this.W0) {
                    hl hlVar = hl.this;
                    hlVar.T0(hlVar.W0, l00Var.g.c.y);
                } else if (l00Var.f.c.y == hl.this.X0) {
                    hl hlVar2 = hl.this;
                    hlVar2.T0(hlVar2.X0, l00Var.g.c.y);
                }
            }
            Object obj2 = l00Var.g.c.y;
            if (obj2 != null) {
                if (obj2 == hl.this.O1) {
                    hl.this.S0(l00Var.f.c.y);
                    return;
                }
                if (l00Var.g.c.y == hl.this.W0) {
                    hl hlVar3 = hl.this;
                    hlVar3.T0(hlVar3.W0, l00Var.f.c.y);
                } else if (l00Var.g.c.y == hl.this.X0) {
                    hl hlVar4 = hl.this;
                    hlVar4.T0(hlVar4.X0, l00Var.f.c.y);
                }
            }
        }

        public void b(l00 l00Var) {
        }

        public void a(l00 l00Var, p00 p00Var) {
        }

        public void c(l00 l00Var, qb1 qb1Var) {
        }
    }

    @Override // defpackage.uo0
    public void o0(JSONObject jSONObject) {
    }
}
