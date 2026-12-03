package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.hardware.SensorEvent;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import java.util.Iterator;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class zc1 extends uo0 {
    public yc1 A1;
    public float B1;
    public float C1;
    public float D1;
    public boolean E1;
    public double F1;
    public double G1;
    public float H1;
    public float I1;
    public float J1;
    public float K1;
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
    public pn0 a1;
    public int b1;
    public int c1;
    public int d1;
    public float e1;
    public float f1;
    public float g1;
    public float h1;
    public float i1;
    public float j1;
    public float k1;
    public float l1;
    public float m1;
    public float n1;
    public float o1;
    public float p1;
    public float q1;
    public qn0[] r1;
    public ArrayList s1;
    public c62 t1;
    public int u1;
    public float v1;
    public double w1;
    public double x1;
    public double y1;
    public double z1;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a implements m32 {
        public a() {
        }

        public void q0() {
            for (int i = 0; i < zc1.this.d1; i++) {
                qn0 qn0Var = zc1.this.r1[i];
                qn0Var.P(qn0Var.X);
            }
        }
    }

    public zc1(App app, zp2 zp2Var, do0 do0Var) {
        super(app, zp2Var, do0Var);
    }

    @Override // defpackage.uo0
    public void D0(double d) {
        for (int i = 0; i < this.d1; i++) {
            qn0 qn0Var = this.r1[i];
            qn0Var.Q(d);
            if (qn0Var.q != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                qn0Var.C();
                qn0Var.c();
            }
            if (qn0Var.H) {
                qn0Var.B(d);
            }
        }
        synchronized (this.s1) {
            try {
                if (this.s1.size() > 0) {
                    Iterator it = this.s1.iterator();
                    while (it.hasNext()) {
                        qn0 qn0Var2 = (qn0) it.next();
                        qn0Var2.E();
                        qn0Var2.A();
                        if (qn0Var2.C == 0) {
                            it.remove();
                        }
                    }
                }
            } finally {
            }
        }
        float f = this.U0 + this.V0;
        this.U0 = f;
        float f2 = this.R0;
        float f3 = f2 + ((f - f2) / 5.0f);
        this.R0 = f3;
        if (f3 > this.b) {
            a0(false, this.a.getResources().getString(xz1.W1));
        }
        yc1 yc1Var = this.A1;
        if (yc1Var != null) {
            synchronized (yc1Var) {
                try {
                    if (d > this.y1) {
                        ArrayList arrayList = this.A1.b;
                        int size = arrayList.size();
                        int i2 = 0;
                        while (i2 < size) {
                            Object obj = arrayList.get(i2);
                            i2++;
                            ((qn0) obj).p(Boolean.TRUE);
                        }
                        this.y1 = 9999.0d + d;
                    }
                } finally {
                }
            }
        }
        if (this.E1) {
            if (d > this.F1) {
                this.E1 = false;
                this.J1 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                this.H1 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                return;
            }
            float f4 = this.H1;
            float f5 = this.I1;
            float f6 = f4 + ((f5 - f4) / 2.0f);
            this.H1 = f6;
            if (Math.abs(f6 - f5) < 1.0f) {
                this.I1 = (float) (((Math.random() * 10.0d) - 5.0d) * this.f);
            }
            float f7 = this.J1;
            float f8 = this.K1;
            float f9 = f7 + ((f8 - f7) / 2.0f);
            this.J1 = f9;
            if (Math.abs(f9 - f8) < 1.0f) {
                this.K1 = (float) (((Math.random() * 10.0d) - 5.0d) * this.f);
            }
        }
    }

    @Override // defpackage.uo0, defpackage.g33
    public void F() {
        super.F();
        float f = this.c;
        float f2 = this.f;
        float f3 = f - (75.0f * f2);
        this.h1 = f3;
        float f4 = this.l1;
        float f5 = f3 - f4;
        this.g1 = f5;
        float f6 = this.o;
        if (f5 < f6) {
            this.m1 = (f3 - f6) / (f3 - f5);
            this.g1 = f6;
        } else {
            this.m1 = 1.0f;
        }
        float f7 = this.m1;
        this.n1 = this.i1 * f7;
        this.o1 = this.j1 * f7;
        float f8 = this.k1 * f7;
        this.p1 = f8;
        this.q1 = f7 * f4;
        float f9 = this.d - (f8 / 2.0f);
        this.e1 = f9;
        this.f1 = this.b - f9;
        float f10 = this.g1;
        this.T0 = f10;
        float fMin = Math.min(f6, f10 - (f2 * 5.0f));
        this.S0 = fMin;
        float f11 = this.T0 - fMin;
        float f12 = this.f;
        boolean z = f11 > f12 * 40.0f;
        this.Z0 = z;
        if (z) {
            this.Q0.l(15.0f * f12, fMin + Math.min((f11 / 2.0f) + (10.0f * f12), f12 * 40.0f));
        }
        float f13 = 0.0f;
        for (int i = 0; i < this.b1; i++) {
            int i2 = this.c1 * i;
            float f14 = 0.0f;
            for (int i3 = 0; i3 < this.c1; i3++) {
                this.r1[i2 + i3].x(f14, f13);
                f14 += this.i1;
            }
            f13 += this.j1;
        }
    }

    public void G0(qn0 qn0Var, yc1 yc1Var) {
        if (qn0Var.d0 || qn0Var.X != yc1Var.a) {
            return;
        }
        yc1Var.b.add(qn0Var);
        qn0Var.d0 = true;
        int i = qn0Var.V;
        if (i > 0) {
            G0(this.r1[((i - 1) * this.c1) + qn0Var.W], yc1Var);
        }
        int i2 = qn0Var.W;
        if (i2 > 0) {
            G0(this.r1[(qn0Var.V * this.c1) + (i2 - 1)], yc1Var);
        }
        int i3 = qn0Var.W;
        int i4 = this.c1;
        if (i3 < i4 - 1) {
            G0(this.r1[(qn0Var.V * i4) + i3 + 1], yc1Var);
        }
        int i5 = qn0Var.V;
        if (i5 < this.b1 - 1) {
            G0(this.r1[((i5 + 1) * this.c1) + qn0Var.W], yc1Var);
        }
    }

    public final yc1 H0() {
        qn0[] qn0VarArr;
        int i = 0;
        while (true) {
            int i2 = this.d1;
            qn0VarArr = this.r1;
            if (i >= i2) {
                break;
            }
            qn0VarArr[i].d0 = false;
            i++;
        }
        synchronized (qn0VarArr) {
            for (int i3 = 0; i3 < this.b1; i3++) {
                try {
                    int i4 = this.c1 * i3;
                    for (int i5 = 0; i5 < this.c1; i5++) {
                        qn0 qn0Var = this.r1[i4 + i5];
                        if (!qn0Var.d0) {
                            yc1 yc1Var = new yc1();
                            yc1Var.a = qn0Var.X;
                            G0(qn0Var, yc1Var);
                            if (yc1Var.b.size() > 2) {
                                return yc1Var;
                            }
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return null;
        }
    }

    public final void I0(qn0 qn0Var, boolean z) {
        qn0[] qn0VarArr;
        qn0 qn0Var2 = new qn0(this.a1, 0, 0);
        qn0Var2.L(qn0Var);
        qn0Var2.O(false);
        qn0Var2.x(qn0Var.k, qn0Var.l);
        qn0Var2.E = -10;
        qn0Var2.x = 0.03f;
        qn0Var2.w = 0.03f;
        qn0Var2.o();
        synchronized (this.s1) {
            this.s1.add(qn0Var2);
        }
        float f = this.U0;
        int i = qn0Var.Y;
        float f2 = f - (i * this.Y0);
        this.U0 = f2;
        if (f2 < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            this.U0 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        }
        this.v0.a(i);
        this.y0.o(this.x0 + ": " + this.v0.d());
        if (z && qn0Var.c0) {
            W(1);
            d(qn0Var.k, this.g1 + qn0Var.l);
        }
        int i2 = qn0Var.V;
        while (true) {
            qn0VarArr = this.r1;
            if (i2 <= 0) {
                break;
            }
            int i3 = this.c1;
            int i4 = qn0Var.W;
            qn0 qn0Var3 = qn0VarArr[(i2 * i3) + i4];
            qn0 qn0Var4 = qn0VarArr[((i2 - 1) * i3) + i4];
            qn0Var3.L(qn0Var4);
            qn0Var3.Z = qn0Var4.Z + 1;
            i2--;
        }
        qn0 qn0Var5 = qn0VarArr[qn0Var.W];
        qn0Var5.P((int) (Math.random() * this.t1.d()));
        qn0Var5.O(Math.random() < ((double) this.B1));
        qn0Var5.Z = this.r1[this.c1 + qn0Var.W].Z + 1;
    }

    public final void J0() {
        for (int i = 0; i < this.d1; i++) {
            qn0 qn0Var = this.r1[i];
            qn0Var.P((int) (Math.random() * this.t1.d()));
            qn0Var.O(Math.random() < ((double) this.B1));
        }
    }

    @Override // defpackage.uo0, defpackage.g33
    public void b(Canvas canvas, float f) {
        int i;
        canvas.drawRect(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, this.b, this.c, this.N0);
        if (this.b0 == null) {
            canvas.drawRect(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, this.S0, this.R0, this.T0, this.O0);
            canvas.drawRect(this.R0, this.S0, this.b, this.T0, this.P0);
            if (this.Z0) {
                this.Q0.c(canvas);
            }
            canvas.save();
            canvas.clipRect(this.e1, this.g1, this.f1, this.h1);
            canvas.translate(this.e1, this.g1);
            if (this.E1) {
                canvas.translate(this.H1, this.J1);
            }
            float f2 = this.m1;
            if (f2 != 1.0f) {
                canvas.scale(f2, f2);
            }
            synchronized (this.s1) {
                try {
                    int size = this.s1.size();
                    for (int i2 = 0; i2 < size; i2++) {
                        ((qn0) this.s1.get(i2)).g(canvas, f);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            for (i = 0; i < this.d1; i++) {
                this.r1[i].f(canvas);
            }
            canvas.restore();
        }
        super.b(canvas, f);
    }

    @Override // defpackage.g33
    public int g() {
        return 4;
    }

    @Override // defpackage.g33
    public String h() {
        return "coin/coin_tiny.png";
    }

    @Override // defpackage.uo0, defpackage.g33
    public void l() {
        super.l();
        this.b1 = 7;
        this.c1 = 6;
        float f = (480 / 6) * this.f;
        this.i1 = f;
        float f2 = 0.9f * f;
        this.j1 = f2;
        this.k1 = 6 * f;
        this.l1 = f2 * 7;
        this.a1 = new pn0(this.a, this.j, 8, f, false, false, true, false, new a());
        this.t1 = new c62();
        int i = this.b1 * this.c1;
        this.d1 = i;
        this.r1 = new qn0[i];
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < this.d1; i4++) {
            qn0 qn0Var = new qn0(this.a1, i2, i3);
            qn0Var.o();
            this.r1[i4] = qn0Var;
            i3++;
            if (i3 == this.c1) {
                i2++;
                i3 = 0;
            }
        }
        this.v1 = this.f * 15.0f;
        this.s1 = new ArrayList();
        Paint paint = new Paint();
        this.N0 = paint;
        paint.setColor(-14540254);
        Paint paint2 = new Paint();
        this.O0 = paint2;
        paint2.setColor(-65536);
        Paint paint3 = new Paint();
        this.P0 = paint3;
        paint3.setColor(-12303292);
        this.Q0 = new dz2(App.X1(xz1.d6), 30.0f, -1, 6.0f, -16777216, this.a.z);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x009c  */
    @Override // defpackage.g33
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean s(int i, float f, float f2) {
        boolean z;
        int i2 = 0;
        if (super.s(i, f, f2) || this.b0 != null) {
            return false;
        }
        float f3 = f2 - this.g1;
        for (int i3 = 0; i3 < this.d1; i3++) {
            this.r1[i3].M(f, f3);
        }
        if (f > this.e1 && f < this.f1 && f2 > this.g1 && f2 < this.h1) {
            for (int i4 = 0; i4 < this.d1; i4++) {
                qn0 qn0Var = this.r1[i4];
                qn0Var.f0 = false;
                qn0Var.d0 = false;
                qn0Var.Z = 0;
            }
            qn0 qn0Var2 = this.r1[(((int) ((f2 - this.g1) / this.o1)) * this.c1) + ((int) ((f - this.e1) / this.n1))];
            yc1 yc1Var = new yc1();
            yc1Var.a = qn0Var2.X;
            G0(qn0Var2, yc1Var);
            if (yc1Var.b.size() > 2) {
                double d = this.m0;
                if (d < this.w1 + this.x1) {
                    int i5 = this.u1 + 1;
                    this.u1 = i5;
                    if (i5 < 10) {
                        z = false;
                        if (z) {
                            this.E1 = true;
                            this.F1 = 1.0d + d;
                        }
                    } else {
                        if (i5 == 10) {
                            this.G1 = 4.0d + d;
                        } else if (d > this.G1) {
                            this.u1 = 0;
                            z = false;
                            if (z) {
                            }
                        }
                        z = true;
                        if (z) {
                        }
                    }
                } else {
                    this.u1 = 0;
                    z = false;
                }
                this.w1 = d;
                ArrayList arrayList = yc1Var.b;
                int size = arrayList.size();
                boolean z2 = false;
                int i6 = 0;
                while (i6 < size) {
                    Object obj = arrayList.get(i6);
                    i6++;
                    qn0 qn0Var3 = (qn0) obj;
                    qn0Var3.f0 = true;
                    qn0Var3.Y = 1;
                    if (qn0Var3.c0) {
                        z2 = true;
                    }
                    if (z) {
                        int i7 = qn0Var3.V;
                        if (i7 > 0) {
                            this.r1[((i7 - 1) * this.c1) + qn0Var3.W].f0 = true;
                        }
                        if (i7 < this.b1 - 1) {
                            this.r1[((i7 + 1) * this.c1) + qn0Var3.W].f0 = true;
                        }
                        int i8 = qn0Var3.W;
                        if (i8 > 0) {
                            this.r1[(this.c1 * i7) + (i8 - 1)].f0 = true;
                        }
                        int i9 = this.c1;
                        if (i8 < i9 - 1) {
                            this.r1[(i7 * i9) + i8 + 1].f0 = true;
                        }
                    }
                }
                for (int i10 = 0; i10 < this.d1; i10++) {
                    qn0 qn0Var4 = this.r1[i10];
                    if (qn0Var4.f0) {
                        I0(qn0Var4, qn0Var4.X == yc1Var.a);
                    }
                }
                for (int i11 = 0; i11 < this.d1; i11++) {
                    qn0 qn0Var5 = this.r1[i11];
                    int i12 = qn0Var5.Z;
                    if (i12 > 0) {
                        qn0Var5.l -= i12 * this.j1;
                        qn0Var5.q = this.v1;
                    }
                }
                float f4 = this.V0;
                if (f4 < this.W0) {
                    this.V0 = f4 + this.X0;
                }
                float f5 = this.B1;
                if (f5 < this.C1) {
                    this.B1 = f5 + this.D1;
                }
                boolean z3 = this.E1;
                App app = this.a;
                if (z3) {
                    app.m.d(ap2.L);
                } else {
                    app.m.f(ap2.u, (this.u1 * 0.1f) + 1.0f);
                }
                if (z2) {
                    this.a.m.d(ap2.p);
                }
                yc1 yc1Var2 = this.A1;
                if (yc1Var2 != null) {
                    synchronized (yc1Var2) {
                        try {
                            ArrayList arrayList2 = this.A1.b;
                            int size2 = arrayList2.size();
                            while (i2 < size2) {
                                Object obj2 = arrayList2.get(i2);
                                i2++;
                                ((qn0) obj2).p(Boolean.FALSE);
                            }
                            this.y1 = this.m0 + this.z1;
                        } finally {
                        }
                    }
                } else {
                    this.y1 = this.m0 + this.z1;
                }
                this.A1 = H0();
                while (this.A1 == null) {
                    J0();
                    this.A1 = H0();
                }
            } else {
                this.U0 += this.V0 * 60.0f;
            }
        }
        return true;
    }

    @Override // defpackage.uo0
    public void v0() {
        yc1 yc1VarH0;
        super.v0();
        this.y0.o(this.x0 + ": 0");
        this.U0 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.R0 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        float f = this.f;
        this.V0 = 0.25f * f;
        this.X0 = 0.005f * f;
        this.W0 = 0.8f * f;
        this.Y0 = f * 10.0f;
        this.B1 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.C1 = 0.15f;
        this.D1 = 0.003f;
        this.z1 = 3.0d;
        this.y1 = 3.0d;
        yc1 yc1Var = this.A1;
        if (yc1Var != null) {
            synchronized (yc1Var) {
                try {
                    ArrayList arrayList = this.A1.b;
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        ((qn0) obj).p(Boolean.FALSE);
                    }
                } finally {
                }
            }
        }
        this.t1.g(4);
        do {
            J0();
            yc1VarH0 = H0();
            this.A1 = yc1VarH0;
        } while (yc1VarH0 == null);
        this.x1 = 1.5d;
        this.u1 = 0;
        this.w1 = 0.0d;
        for (int i2 = 0; i2 < this.d1; i2++) {
            this.r1[i2].N();
        }
        synchronized (this.s1) {
            this.s1.clear();
        }
        this.E1 = false;
    }

    @Override // defpackage.g33
    public boolean x(int i, float f, float f2, float f3, float f4, float f5, float f6) {
        boolean zX = super.x(i, f, f2, f3, f4, f5, f6);
        if (zX || this.b0 != null) {
            return false;
        }
        float f7 = f4 - this.g1;
        for (int i2 = 0; i2 < this.d1; i2++) {
            this.r1[i2].M(f3, f7);
        }
        return true;
    }

    @Override // defpackage.g33
    public void y(SensorEvent sensorEvent) {
    }
}
