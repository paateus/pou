package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.util.SparseIntArray;
import com.unity3d.services.UnityAdsConstants;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import me.pou.app.App;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class br1 extends uo0 {
    public int A1;
    public Bitmap B1;
    public Bitmap C1;
    public Bitmap D1;
    public int E1;
    public int F1;
    public ar1[] G1;
    public boolean H1;
    public yq1 I1;
    public mf1 J1;
    public dz2 K1;
    public boolean L1;
    public Paint N0;
    public Paint O0;
    public Paint P0;
    public dz2 Q0;
    public float R0;
    public float S0;
    public float T0;
    public float U0;
    public float V0;
    public float W0;
    public float X0;
    public float Y0;
    public boolean Z0;
    public float a1;
    public float b1;
    public float c1;
    public float d1;
    public ut1 e1;
    public ep1 f1;
    public float g1;
    public c62 h1;
    public boolean i1;
    public boolean j1;
    public double k1;
    public boolean l1;
    public boolean m1;
    public float n1;
    public float o1;
    public float p1;
    public float q1;
    public Bitmap r1;
    public bo0 s1;
    public bo0 t1;
    public int u1;
    public int v1;
    public int w1;
    public SparseIntArray x1;
    public float y1;
    public int z1;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a implements kf1 {
        public a() {
        }

        @Override // defpackage.kf1
        public void a(mf1 mf1Var, JSONObject jSONObject) throws JSONException {
            br1 br1Var = br1.this;
            if (br1Var.b0 != null) {
                return;
            }
            br1Var.a1((zq1) mf1Var, jSONObject);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class b implements kf1 {
        public b() {
        }

        @Override // defpackage.kf1
        public void a(mf1 mf1Var, JSONObject jSONObject) throws JSONException {
            br1 br1Var = br1.this;
            if (br1Var.b0 != null) {
                return;
            }
            br1Var.d1((zq1) mf1Var, jSONObject);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class c implements kf1 {
        public c() {
        }

        @Override // defpackage.kf1
        public void a(mf1 mf1Var, JSONObject jSONObject) {
            br1.this.f1(jSONObject);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class d implements kf1 {
        public d() {
        }

        @Override // defpackage.kf1
        public void a(mf1 mf1Var, JSONObject jSONObject) {
            br1.this.b1(jSONObject);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class e implements kf1 {
        public e() {
        }

        @Override // defpackage.kf1
        public void a(mf1 mf1Var, JSONObject jSONObject) {
            br1.this.c1(jSONObject);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class f implements kf1 {
        public f() {
        }

        @Override // defpackage.kf1
        public void a(mf1 mf1Var, JSONObject jSONObject) {
            int iOptInt = jSONObject.optInt("pI");
            int i = br1.this.F0;
            br1 br1Var = br1.this;
            if (iOptInt == i) {
                br1Var.k1 = br1Var.m0 + 0.5d;
                br1 br1Var2 = br1.this;
                br1Var2.j1 = true;
                br1Var2.i1 = true;
                br1.this.l1 = false;
                return;
            }
            zq1 zq1Var = (zq1) br1Var.f0(iOptInt);
            if (zq1Var != null) {
                zq1Var.o = br1.this.m0 + 0.5d;
                zq1Var.n = true;
                zq1Var.m = true;
            }
        }
    }

    public br1(App app, zp2 zp2Var, do0 do0Var) {
        super(app, zp2Var, do0Var);
    }

    @Override // defpackage.uo0
    public void D0(double d2) throws JSONException {
        yq1 yq1Var;
        float f2;
        ar1 ar1Var;
        int i;
        boolean z = this.C0;
        if (!z || this.D0) {
            W0(z);
        }
        float f3 = this.o1;
        float f4 = 5.0f;
        float f5 = f3 + ((this.p1 - f3) / 5.0f);
        this.o1 = f5;
        bo0 bo0Var = this.t1;
        float f6 = bo0Var.e;
        float f7 = this.q1;
        float f8 = (-f5) - f7;
        bo0 bo0Var2 = this.s1;
        if (f6 < f8) {
            bo0Var2.d(f6);
            this.t1.d(this.s1.e + this.b);
        } else {
            float f9 = bo0Var2.e;
            if (f9 > (-f5) - f7) {
                bo0Var.d(f9);
                this.s1.d(this.t1.e - this.b);
            }
        }
        int i2 = 0;
        int iMax = Math.max(0, (int) ((((-this.o1) - this.q1) + this.d) / this.y1));
        int i3 = this.E1 + iMax;
        int i4 = iMax;
        while (true) {
            if (i4 >= i3) {
                break;
            }
            if (i4 < this.z1 || i4 >= this.A1) {
                int i5 = 0;
                while (true) {
                    ar1[] ar1VarArr = this.G1;
                    f2 = f4;
                    int i6 = this.F1;
                    int i7 = i6 + 1;
                    this.F1 = i7;
                    ar1Var = ar1VarArr[i6];
                    int i8 = this.E1;
                    if (i7 == i8) {
                        this.F1 = 0;
                    }
                    int i9 = i5 + 1;
                    if (i5 >= i8 + 1 || (i = ar1Var.K) == i4 || i < iMax || i >= i3) {
                        break;
                    }
                    i5 = i9;
                    f4 = f2;
                }
                ar1Var.K = i4;
                ar1Var.y(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                ar1Var.z(Math.random() < 0.5d ? 1.0f : -1.0f, 1.0f);
                ar1Var.n(255);
                ar1Var.E = 0;
                int i10 = this.x1.get(i4);
                if (i10 == 1) {
                    ar1Var.q(this.B1);
                    ar1Var.j = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                } else if (i10 == 2) {
                    ar1Var.q(this.C1);
                    ar1Var.j = ar1Var.f;
                } else if (i10 == 3) {
                    ar1Var.q(this.D1);
                    ar1Var.j = ar1Var.f;
                }
                ar1Var.x((i4 * this.y1) - ar1Var.g, this.g1 - ar1Var.f);
                if (i10 == 1) {
                    float f10 = ar1Var.n - (this.f * 30.0f);
                    ar1Var.n = f10;
                    ar1Var.l = f10;
                }
            } else {
                f2 = f4;
            }
            i4++;
            f4 = f2;
        }
        float f11 = f4;
        this.z1 = iMax;
        this.A1 = i3;
        if (this.C0 && !this.D0) {
            synchronized (this.H0) {
                try {
                    yq1Var = this.I1;
                    if (yq1Var != null) {
                        this.I1 = null;
                    } else {
                        yq1Var = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (yq1Var != null) {
                int iD = this.h1.d();
                int i11 = yq1Var.a;
                int i12 = i11 + 1;
                if (iD != i12) {
                    g1(i11);
                }
                this.v0.g(i12);
                if (this.J1 == null) {
                    this.y0.o(this.x0 + ": " + i12);
                }
                if (i12 > this.u1) {
                    this.u1 = i12;
                }
                float f12 = this.U0 + this.Y0;
                this.U0 = f12;
                float f13 = this.b;
                if (f12 > f13) {
                    this.U0 = f13;
                }
                boolean z2 = i12 % 6 == 0;
                if (z2) {
                    W(1);
                }
                ar1 ar1VarZ0 = Z0(i12);
                if (ar1VarZ0 != null && z2) {
                    this.a.m.d(ap2.p);
                    d(this.q1 + this.o1 + ar1VarZ0.i(), ar1VarZ0.j());
                }
                this.H1 = false;
                this.I1 = null;
            }
        }
        ut1 ut1Var = this.e1;
        float f14 = ut1Var.d;
        float f15 = ut1Var.f;
        if (f14 < f15) {
            if (f15 - f14 > this.d1) {
                float f16 = ut1Var.h;
                float f17 = this.c1;
                if (f16 != f17) {
                    this.f1.i = f17;
                    ut1Var.h = f17;
                }
            } else {
                float f18 = ut1Var.h;
                float f19 = this.b1;
                if (f18 != f19) {
                    this.f1.i = f19;
                    ut1Var.h = f19;
                }
            }
            ut1Var.s0();
            this.f1.t();
            ut1 ut1Var2 = this.e1;
            if (ut1Var2.d >= ut1Var2.f) {
                ut1Var2.n0();
                this.f1.r();
            }
        }
        for (ar1 ar1Var2 : this.G1) {
            if (ar1Var2.n != ar1Var2.l) {
                ar1Var2.H();
            } else if (ar1Var2.z != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                ar1Var2.D();
            } else if (ar1Var2.u != 1.0f) {
                ar1Var2.E();
            }
            if (ar1Var2.E != 0) {
                ar1Var2.A();
            }
        }
        if (!this.i1 && this.Z0) {
            float f20 = this.U0 - (this.e1.f0 ? this.W0 : this.V0);
            this.U0 = f20;
            float f21 = this.T0;
            float f22 = f21 + ((f20 - f21) / f11);
            this.T0 = f22;
            float f23 = f22 / this.b;
            double d3 = f23;
            this.O0.setColor(Color.rgb(d3 < 0.5d ? 255 : (int) ((1.0d - ((d3 - 0.5d) * 2.0d)) * 255.0d), d3 <= 0.5d ? (int) (f23 * 510.0f) : 255, 0));
            boolean z3 = this.C0;
            if ((!z3 || this.D0) && this.T0 < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                if (z3) {
                    m1(0);
                    this.k1 = d2 + 0.5d;
                    this.j1 = true;
                    this.i1 = true;
                    this.l1 = false;
                } else {
                    a0(false, this.a.getResources().getString(xz1.W1));
                }
            }
        }
        if (this.i1 && this.j1 && d2 > this.k1) {
            this.j1 = false;
            if (this.C0) {
                X0();
                if (this.D0) {
                    T0();
                }
            } else {
                a0(false, this.a.getResources().getString(xz1.B1));
            }
        }
        if (this.C0) {
            ArrayList arrayList = this.J0;
            int size = arrayList.size();
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                p1((zq1) ((mf1) obj), d2);
            }
        }
        this.e1.z((-this.o1) + this.b, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        this.f1.e((-this.o1) + this.b, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
    }

    @Override // defpackage.uo0, defpackage.g33
    public void F() {
        super.F();
        float f2 = this.b;
        this.a1 = 0.12f * f2;
        this.s1.g = f2;
        this.t1.g = f2;
        float f3 = this.f;
        float f4 = 45.0f * f3;
        float f5 = this.o;
        this.R0 = f5;
        this.S0 = f5 + f4;
        this.Q0.l(15.0f * f3, f5 + (f4 / 2.0f) + (f3 * 11.0f));
        this.K1.l(this.d, this.c - (this.f * 10.0f));
    }

    @Override // defpackage.uo0, defpackage.g33
    public void K(double d2) {
        super.K(d2);
        this.e1.o0(d2);
        this.f1.s(d2);
        if (this.C0) {
            ArrayList arrayList = this.J0;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                mf1 mf1Var = (mf1) obj;
                mf1Var.f.o0(d2);
                ((zq1) mf1Var).t.s(d2);
            }
        }
    }

    public final boolean R0() {
        return (this.C0 && !this.D0 && this.H1) ? false : true;
    }

    public final void S0() throws JSONException {
        if (R0()) {
            int iD = this.h1.d() + 1;
            if (this.x1.get(iD) == 3) {
                ar1 ar1VarZ0 = Z0(iD);
                if (ar1VarZ0 != null) {
                    ar1VarZ0.u = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                }
                h1();
            } else {
                e1();
            }
            if (this.Z0) {
                return;
            }
            this.Z0 = true;
        }
    }

    public final void T0() throws JSONException {
        zq1 zq1Var;
        int i;
        if (this.i1) {
            zq1Var = null;
            i = 0;
        } else {
            zq1Var = (zq1) this.G0;
            i = 1;
        }
        ArrayList arrayList = this.J0;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            zq1 zq1Var2 = (zq1) ((mf1) obj);
            if (!zq1Var2.m) {
                i++;
                zq1Var = zq1Var2;
            }
        }
        if (i != 1) {
            if (i == 0) {
                w0();
                return;
            }
            return;
        }
        if ((zq1Var == this.G0 ? this.h1 : zq1Var.r).d() < this.u1) {
            this.L1 = true;
            return;
        }
        ff1 ff1Var = this.G0;
        double d2 = this.m0;
        if (zq1Var != ff1Var) {
            zq1Var.o = d2 + 0.5d;
            zq1Var.n = true;
            zq1Var.m = true;
            zq1Var.f.a();
            return;
        }
        this.k1 = d2 + 0.5d;
        this.j1 = true;
        this.i1 = true;
        this.l1 = false;
        this.e1.a();
    }

    public final void U0() throws JSONException {
        if (R0()) {
            int iD = this.h1.d() + 1;
            if (this.x1.get(iD) == 2) {
                ar1 ar1VarZ0 = Z0(iD);
                if (ar1VarZ0 != null) {
                    ar1VarZ0.E = -15;
                    ar1VarZ0.z += 90.0f;
                }
                h1();
            } else {
                e1();
            }
            if (this.Z0) {
                return;
            }
            this.Z0 = true;
        }
    }

    public final void V0() throws JSONException {
        if (R0()) {
            int iD = this.h1.d() + 1;
            if (this.x1.get(iD) == 1) {
                ar1 ar1VarZ0 = Z0(iD);
                if (ar1VarZ0 != null) {
                    ar1VarZ0.E = -15;
                    ar1VarZ0.n -= this.f * 100.0f;
                }
                h1();
            } else {
                e1();
            }
            if (this.Z0) {
                return;
            }
            this.Z0 = true;
        }
    }

    public final void W0(boolean z) {
        while (true) {
            int i = this.u1;
            int i2 = this.w1;
            int i3 = i + i2;
            int i4 = this.v1;
            if (i3 <= i4) {
                return;
            }
            int i5 = i2 + i4;
            while (i4 < i5) {
                this.x1.put(i4, (int) ((Math.random() * 3.0d) + 1.0d));
                i4++;
            }
            this.v1 = i5;
            if (z) {
                x0(411, Y0(i5 - this.w1).toString());
            }
        }
    }

    public final void X0() {
        ArrayList arrayList = this.J0;
        int size = arrayList.size();
        int i = 0;
        zq1 zq1Var = null;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            zq1 zq1Var2 = (zq1) ((mf1) obj);
            if (!zq1Var2.m && (zq1Var == null || zq1Var2.r.d() > zq1Var.r.d())) {
                zq1Var = zq1Var2;
            }
        }
        if (zq1Var == null) {
            ArrayList arrayList2 = this.J0;
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                zq1 zq1Var3 = (zq1) ((mf1) obj2);
                if (zq1Var == null || zq1Var3.r.d() > zq1Var.r.d()) {
                    zq1Var = zq1Var3;
                }
            }
            if (this.h1.d() > zq1Var.r.d()) {
                this.J1 = null;
                this.K1.a = "";
                this.p1 = (-this.h1.d()) * this.y1;
                this.q1 = this.b * 0.5f;
                this.y0.o(this.x0 + ": " + this.v0.d());
                C0(this.w0.d());
                this.e1.a();
                return;
            }
            zq1Var.f.a();
        }
        this.J1 = zq1Var;
        this.K1.o(zq1Var.d);
        this.p1 = (-zq1Var.r.d()) * this.y1;
        this.q1 = this.b * 0.5f;
        this.y0.o(this.x0 + ": " + zq1Var.j.d());
        C0(zq1Var.k.d());
    }

    public final JSONObject Y0(int i) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONArray jSONArray = new JSONArray();
            for (int i2 = i; i2 < this.v1; i2++) {
                jSONArray.put(this.x1.get(i2));
            }
            jSONObject.put("oT", jSONArray);
            jSONObject.put("sOI", i);
            jSONObject.put("nDO", this.v1);
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    public final ar1 Z0(int i) {
        for (ar1 ar1Var : this.G1) {
            if (ar1Var.K == i) {
                return ar1Var;
            }
        }
        return null;
    }

    public final void a1(zq1 zq1Var, JSONObject jSONObject) throws JSONException {
        int iD = zq1Var.r.d();
        int i = iD + 1;
        int iOptInt = jSONObject.optInt("tOT");
        if (zq1Var.m || this.x1.get(i) != iOptInt) {
            return;
        }
        l1(zq1Var.c, iD, iOptInt);
        synchronized (zq1Var) {
            try {
                if (zq1Var.s == null) {
                    zq1Var.s = new yq1(iD);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.uo0, defpackage.g33
    public void b(Canvas canvas, float f2) {
        canvas.drawRect(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, this.b, this.c, this.N0);
        if (this.b0 == null) {
            canvas.drawRect(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, this.R0, this.T0, this.S0, this.O0);
            canvas.drawRect(this.T0, this.R0, this.b, this.S0, this.P0);
            this.Q0.c(canvas);
            canvas.save();
            canvas.translate(this.q1 + this.o1, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            if (this.C0) {
                ArrayList arrayList = this.J0;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    mf1 mf1Var = (mf1) obj;
                    ((zq1) mf1Var).t.b(canvas);
                    mf1Var.f.d(canvas);
                }
            }
            this.s1.a(canvas);
            this.t1.a(canvas);
            for (ar1 ar1Var : this.G1) {
                ar1Var.f(canvas);
            }
            this.f1.b(canvas);
            this.e1.d(canvas);
            canvas.restore();
            if (this.J1 != null) {
                this.K1.c(canvas);
            }
        }
        super.b(canvas, f2);
    }

    public final void b1(JSONObject jSONObject) {
        int iOptInt = jSONObject.optInt("pI");
        int iOptInt2 = jSONObject.optInt("fOI");
        if (this.x1.get(iOptInt2 + 1) == jSONObject.optInt("tOT")) {
            if (iOptInt == this.F0) {
                synchronized (this.H0) {
                    this.I1 = new yq1(iOptInt2);
                }
            } else {
                zq1 zq1Var = (zq1) f0(iOptInt);
                if (zq1Var != null) {
                    synchronized (zq1Var) {
                        zq1Var.s = new yq1(iOptInt2);
                    }
                }
            }
        }
    }

    @Override // defpackage.uo0
    public JSONObject c0() {
        W0(false);
        return Y0(0);
    }

    public final void c1(JSONObject jSONObject) {
        int iOptInt = jSONObject.optInt("pI");
        if (iOptInt == this.F0) {
            this.U0 -= this.X0;
            return;
        }
        zq1 zq1Var = (zq1) f0(iOptInt);
        if (zq1Var != null) {
            zq1Var.q -= this.X0;
        }
    }

    @Override // defpackage.uo0
    public JSONObject d0() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("sOI", this.v1);
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    public final void d1(zq1 zq1Var, JSONObject jSONObject) throws JSONException {
        if (zq1Var.m) {
            return;
        }
        n1(zq1Var.c);
        zq1Var.q -= this.X0;
    }

    @Override // defpackage.uo0
    public JSONObject e0(JSONObject jSONObject) throws JSONException {
        int i = 0;
        JSONObject jSONObjectY0 = Y0(jSONObject == null ? 0 : jSONObject.optInt("sOI"));
        try {
            JSONArray jSONArray = new JSONArray();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("pI", 0);
            jSONObject2.put("sc", this.v0.d());
            jSONObject2.put("cC", this.w0.d());
            jSONObject2.put("oI", this.h1.d());
            jSONObject2.put("tR", this.T0 / this.b);
            jSONArray.put(jSONObject2);
            ArrayList arrayList = this.J0;
            int size = arrayList.size();
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                zq1 zq1Var = (zq1) ((mf1) obj);
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("pI", zq1Var.c);
                jSONObject3.put("sc", zq1Var.j.d());
                jSONObject3.put("cC", zq1Var.k.d());
                jSONObject3.put("oI", zq1Var.r.d());
                jSONObject3.put("tR", zq1Var.p / this.b);
                jSONArray.put(jSONObject3);
            }
            jSONObjectY0.put("pS", jSONArray);
        } catch (Exception unused) {
        }
        return jSONObjectY0;
    }

    public final void e1() throws JSONException {
        if (this.C0) {
            if (this.D0) {
                n1(0);
            } else {
                o1();
            }
        }
        if (!this.C0 || this.D0) {
            this.U0 -= this.X0;
        }
        this.a.m.d(ap2.f);
    }

    public final void f1(JSONObject jSONObject) {
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("oT");
        int iOptInt = jSONObject.optInt("sOI");
        if (jSONArrayOptJSONArray == null) {
            this.G0.a.i(Sdk.SDKError.Reason.BLACK_SCREEN_DETECTION_ERROR_VALUE, "{}");
        } else {
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                this.x1.put(iOptInt + i, jSONArrayOptJSONArray.optInt(i));
            }
        }
        this.v1 = jSONObject.optInt("nDO");
    }

    public final void g1(int i) throws JSONException {
        int i2 = i + 1;
        this.h1.g(i2);
        ut1 ut1Var = this.e1;
        float f2 = i2 * this.y1;
        ut1Var.f = f2;
        this.p1 = -f2;
        this.f1.g = f2 - this.a1;
        if (!this.C0 || this.D0) {
            this.v0.g(i2);
            this.y0.o(this.x0 + ": " + i2);
        }
        if (i2 > this.u1 && this.L1) {
            this.k1 = this.m0 + 0.5d;
            this.j1 = true;
            this.i1 = true;
            this.l1 = false;
            this.e1.a();
        }
        boolean z = this.C0;
        if (!z || this.D0) {
            if (z) {
                l1(0, i, this.x1.get(i2));
            }
            if (i2 % 6 == 0) {
                W(1);
                this.a.m.d(ap2.p);
                ar1 ar1VarZ0 = Z0(i2);
                if (ar1VarZ0 != null) {
                    d(this.q1 + this.o1 + ar1VarZ0.i(), ar1VarZ0.j());
                }
            }
            float f3 = this.U0 + this.Y0;
            this.U0 = f3;
            float f4 = this.b;
            if (f3 > f4) {
                this.U0 = f4;
            }
        }
        if (i2 > this.u1) {
            this.u1 = i2;
        }
        this.e1.m0(true);
        this.f1.q(true);
        this.a.m.d(ap2.B);
    }

    @Override // defpackage.uo0
    public void h0(JSONObject jSONObject) {
        f1(jSONObject);
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("pS");
        if (jSONArrayOptJSONArray != null) {
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                int iOptInt = jSONObjectOptJSONObject.optInt("pI");
                if (iOptInt == this.F0) {
                    this.v0.g(jSONObjectOptJSONObject.optInt("sc"));
                    this.w0.g(jSONObjectOptJSONObject.optInt("cC"));
                    int iOptInt2 = jSONObjectOptJSONObject.optInt("oI");
                    this.h1.g(iOptInt2);
                    float fOptDouble = (float) (jSONObjectOptJSONObject.optDouble("tR") * this.b);
                    this.U0 = fOptDouble;
                    this.T0 = fOptDouble;
                    j1(this.e1, this.f1, iOptInt2 * this.y1);
                    int i2 = iOptInt2 - this.E1;
                    while (true) {
                        i2++;
                        if (i2 > iOptInt2) {
                            break;
                        }
                        ar1 ar1VarZ0 = Z0(i2);
                        if (ar1VarZ0 != null) {
                            ar1VarZ0.n(0);
                        }
                    }
                    ar1 ar1VarZ02 = Z0(iOptInt2 + 1);
                    if (ar1VarZ02 != null) {
                        ar1VarZ02.y(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                        ar1VarZ02.z(Math.random() < 0.5d ? 1.0f : -1.0f, 1.0f);
                        ar1VarZ02.n(255);
                        ar1VarZ02.E = 0;
                    }
                    if (this.J1 == null) {
                        this.p1 = (-iOptInt2) * this.y1;
                    }
                    this.H1 = false;
                } else {
                    zq1 zq1Var = (zq1) f0(iOptInt);
                    if (zq1Var != null) {
                        zq1Var.j.g(jSONObjectOptJSONObject.optInt("sc"));
                        if (this.J1 == zq1Var) {
                            this.y0.o(this.x0 + ": " + zq1Var.j.d());
                        }
                        zq1Var.k.g(jSONObjectOptJSONObject.optInt("cC"));
                        if (this.J1 == zq1Var) {
                            C0(zq1Var.k.d());
                        }
                        int iOptInt3 = jSONObjectOptJSONObject.optInt("oI");
                        zq1Var.r.g(iOptInt3);
                        float fOptDouble2 = (float) (jSONObjectOptJSONObject.optDouble("tR") * this.b);
                        zq1Var.q = fOptDouble2;
                        zq1Var.p = fOptDouble2;
                        j1(zq1Var.f, zq1Var.t, iOptInt3 * this.y1);
                        if (this.J1 == zq1Var) {
                            this.p1 = (-iOptInt3) * this.y1;
                        }
                    }
                }
            }
        }
    }

    public final void h1() throws JSONException {
        if (this.C0 && !this.D0) {
            this.H1 = true;
            k1(this.x1.get(this.h1.d() + 1));
        }
        g1(this.h1.d());
    }

    public final void i1(zq1 zq1Var, yq1 yq1Var) {
        ut1 ut1Var = zq1Var.f;
        int i = yq1Var.a + 1;
        zq1Var.r.g(i);
        float f2 = i * this.y1;
        ut1Var.f = f2;
        if (this.J1 == zq1Var) {
            this.p1 = -f2;
        }
        zq1Var.t.g = this.e1.f - this.a1;
        zq1Var.j.g(i);
        if (this.J1 == zq1Var) {
            this.y0.o(this.x0 + ": " + i);
        }
        if (i > this.u1 && this.L1) {
            zq1Var.o = this.m0 + 0.5d;
            zq1Var.n = true;
            zq1Var.m = true;
            zq1Var.f.a();
        }
        if (i % 6 == 0) {
            zq1Var.k.a(1);
            if (this.J1 == zq1Var) {
                C0(zq1Var.k.d());
            }
        }
        if (i > this.u1) {
            this.u1 = i;
        }
        ut1Var.m0(true);
        zq1Var.t.q(true);
        float f3 = zq1Var.q + this.Y0;
        zq1Var.q = f3;
        float f4 = this.b;
        if (f3 > f4) {
            zq1Var.q = f4;
        }
    }

    public final void j1(ut1 ut1Var, ep1 ep1Var, float f2) {
        ut1Var.b(f2, this.g1 - (ut1Var.o(ut1Var.q()) * 0.9f));
        ep1Var.n(ut1Var.d - this.a1, this.g1);
        ut1Var.n0();
        ep1Var.r();
    }

    public final void k1(int i) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("tOT", i);
            this.G0.a.i(421, jSONObject.toString());
        } catch (Exception unused) {
        }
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
        this.e1 = ut1Var;
        ut1Var.g0(0.3f);
        ep1 ep1Var = new ep1();
        this.f1 = ep1Var;
        ep1Var.p(0.5f);
        this.f1.j(1.0f);
        this.f1.l(this.j.m0.d);
        float f2 = this.g;
        this.b1 = 9.0f * f2;
        this.c1 = 15.0f * f2;
        this.d1 = f2 * 200.0f;
        Bitmap bitmapT = n23.t("games/petwalk/ground.png");
        this.r1 = bitmapT;
        this.s1 = new bo0(bitmapT, true);
        this.t1 = new bo0(this.r1, true);
        this.B1 = n23.t("games/petwalk/cloud.png");
        this.C1 = n23.t("games/petwalk/tree.png");
        this.D1 = n23.t("games/petwalk/anthill.png");
        this.E1 = 4;
        this.G1 = new ar1[4];
        for (int i = 0; i < this.E1; i++) {
            this.G1[i] = new ar1();
        }
        this.w1 = 20;
        this.x1 = new SparseIntArray();
        this.y1 = this.g * 200.0f;
        Paint paint2 = new Paint();
        this.O0 = paint2;
        paint2.setColor(-16711936);
        Paint paint3 = new Paint();
        this.P0 = paint3;
        paint3.setColor(-12303292);
        this.Q0 = new dz2(App.X1(xz1.d6), 30.0f, -1, 6.0f, -16777216, this.a.z);
        float f3 = this.g;
        this.V0 = 0.45f * f3;
        this.W0 = 0.25f * f3;
        this.X0 = 25.0f * f3;
        this.Y0 = f3 * 5.0f;
        dz2 dz2Var = new dz2("", 30.0f, -1, 6.0f, -16777216, this.a.z);
        this.K1 = dz2Var;
        dz2Var.h(Paint.Align.CENTER);
        this.n1 = this.f * 50.0f;
    }

    public final void l1(int i, int i2, int i3) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("pI", i);
            jSONObject.put("fOI", i2);
            jSONObject.put("tOT", i3);
            x0(422, jSONObject.toString());
        } catch (Exception unused) {
        }
    }

    @Override // defpackage.uo0
    public void m0() {
        super.m0();
        this.l1 = true;
        this.Z0 = true;
    }

    public final void m1(int i) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("pI", i);
            x0(441, jSONObject.toString());
        } catch (Exception unused) {
        }
    }

    @Override // defpackage.uo0
    public void n0(mf1 mf1Var) {
        zq1 zq1Var = (zq1) mf1Var;
        zq1Var.o = this.m0 + 0.5d;
        zq1Var.n = true;
        zq1Var.m = true;
    }

    public final void n1(int i) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("pI", i);
            x0(432, jSONObject.toString());
        } catch (Exception unused) {
        }
    }

    @Override // defpackage.uo0
    public void o0(JSONObject jSONObject) {
        f1(jSONObject);
    }

    public final void o1() {
        this.G0.a.i(431, "{}");
    }

    @Override // defpackage.uo0
    public void p0() {
        A0(421, new a());
        A0(431, new b());
    }

    public final void p1(zq1 zq1Var, double d2) throws JSONException {
        synchronized (zq1Var) {
            try {
                yq1 yq1Var = zq1Var.s;
                if (yq1Var != null) {
                    i1(zq1Var, yq1Var);
                    zq1Var.s = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        ut1 ut1Var = zq1Var.f;
        float f2 = ut1Var.d;
        float f3 = ut1Var.f;
        if (f2 < f3) {
            float f4 = f3 - f2;
            float f5 = this.d1;
            float f6 = ut1Var.h;
            if (f4 > f5) {
                float f7 = this.c1;
                if (f6 != f7) {
                    zq1Var.t.i = f7;
                    ut1Var.h = f7;
                }
            } else {
                float f8 = this.b1;
                if (f6 != f8) {
                    zq1Var.t.i = f8;
                    ut1Var.h = f8;
                }
            }
            ut1Var.s0();
            zq1Var.t.t();
            if (ut1Var.d >= ut1Var.f) {
                ut1Var.n0();
                zq1Var.t.r();
            }
        }
        if (!zq1Var.m && this.Z0) {
            float f9 = zq1Var.q - (ut1Var.f0 ? this.W0 : this.V0);
            zq1Var.q = f9;
            float f10 = zq1Var.p;
            float f11 = f10 + ((f9 - f10) / 5.0f);
            zq1Var.p = f11;
            if (this.J1 == zq1Var) {
                this.T0 = f11;
                float f12 = f11 / this.b;
                double d3 = f12;
                this.O0.setColor(Color.rgb(d3 < 0.5d ? 255 : (int) ((1.0d - ((d3 - 0.5d) * 2.0d)) * 255.0d), d3 <= 0.5d ? (int) (f12 * 510.0f) : 255, 0));
            }
            if (this.D0 && zq1Var.p < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                m1(zq1Var.c);
                zq1Var.o = d2 + 0.5d;
                zq1Var.n = true;
                zq1Var.m = true;
            }
        }
        if (zq1Var.m && zq1Var.n && d2 > zq1Var.o) {
            zq1Var.n = false;
            if (this.J1 == zq1Var) {
                X0();
            }
            if (this.D0) {
                T0();
            }
        }
        ut1Var.z((-this.o1) + this.b, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        zq1Var.t.e((-this.o1) + this.b, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
    }

    @Override // defpackage.uo0
    public void q0() {
        this.G0.a.j(411, new c());
        this.G0.a.j(422, new d());
        this.G0.a.j(432, new e());
        this.G0.a.j(441, new f());
    }

    @Override // defpackage.g33
    public boolean s(int i, float f2, float f3) {
        if (!super.s(i, f2, f3) && this.b0 == null && this.l1) {
            this.m1 = true;
        }
        return true;
    }

    @Override // defpackage.g33
    public boolean t(int i, float f2, float f3, float f4, float f5) throws JSONException {
        if (super.t(i, f2, f3, f4, f5) || this.b0 != null || !this.m1 || !this.l1) {
            return true;
        }
        if (Math.abs(f5 - f3) <= Math.abs(f4 - f2)) {
            if (f4 <= f2) {
                return true;
            }
            U0();
            this.m1 = false;
            return true;
        }
        if (f5 > f3) {
            S0();
            this.m1 = false;
            return true;
        }
        V0();
        this.m1 = false;
        return true;
    }

    @Override // defpackage.uo0
    public void v0() {
        super.v0();
        this.y0.o(this.x0 + ": 0");
        this.Z0 = false;
        float f2 = this.b;
        this.U0 = f2;
        this.T0 = f2;
        this.O0.setColor(-16711936);
        this.h1 = new c62();
        this.i1 = false;
        this.g1 = this.c - (this.f * 100.0f);
        j1(this.e1, this.f1, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        if (this.C0) {
            ArrayList arrayList = this.J0;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                zq1 zq1Var = (zq1) ((mf1) obj);
                float f3 = this.b;
                zq1Var.q = f3;
                zq1Var.p = f3;
                j1(zq1Var.f, zq1Var.t, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            }
        }
        this.J1 = null;
        this.p1 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.o1 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.q1 = this.b * 0.2f;
        this.u1 = 0;
        this.v1 = 0;
        this.x1.clear();
        for (ar1 ar1Var : this.G1) {
            ar1Var.k = -this.b;
            ar1Var.K = -1;
        }
        this.z1 = 0;
        this.A1 = 0;
        this.t1.d(-this.q1);
        this.s1.d(this.t1.e - this.b);
        bo0 bo0Var = this.s1;
        bo0 bo0Var2 = this.t1;
        float f4 = this.g1;
        bo0Var2.f = f4;
        bo0Var.f = f4;
        this.l1 = !this.C0;
        this.m1 = false;
        this.H1 = false;
        this.I1 = null;
        this.L1 = false;
    }

    @Override // defpackage.g33
    public boolean x(int i, float f2, float f3, float f4, float f5, float f6, float f7) throws JSONException {
        if (super.x(i, f2, f3, f4, f5, f6, f7) || this.b0 != null || !this.m1 || !this.l1) {
            return true;
        }
        float f8 = f5 - f3;
        float fAbs = Math.abs(f8);
        float f9 = f4 - f2;
        float fAbs2 = Math.abs(f9);
        float f10 = this.n1;
        if (fAbs <= fAbs2) {
            if (f9 <= f10) {
                return true;
            }
            U0();
            this.m1 = false;
            return true;
        }
        if (f8 > f10) {
            S0();
            this.m1 = false;
            return true;
        }
        if (f3 - f5 <= f10) {
            return true;
        }
        V0();
        this.m1 = false;
        return true;
    }
}
