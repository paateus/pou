package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.hardware.SensorEvent;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class ts2 extends uo0 {
    public Paint N0;
    public pn0 O0;
    public int P0;
    public int Q0;
    public int R0;
    public float S0;
    public float T0;
    public float U0;
    public float V0;
    public float W0;
    public float X0;
    public float Y0;
    public float Z0;
    public float a1;
    public float b1;
    public float c1;
    public float d1;
    public float e1;
    public os2[] f1;
    public ez2 g1;
    public ss2[] h1;
    public ss2 i1;
    public ez2 j1;
    public rs2 k1;
    public c62[] l1;
    public int m1;
    public double n1;
    public double o1;
    public boolean p1;
    public double q1;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a implements bm {
        public final /* synthetic */ float a;
        public final /* synthetic */ ts2 b;

        public a(ts2 ts2Var, float f) {
            this.a = f;
            this.b = ts2Var;
        }

        @Override // defpackage.bm
        public void a(Canvas canvas) {
            Paint paint = new Paint();
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(this.b.f * 2.0f);
            canvas.drawLine(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f, this.b.Y0, 1.0f, paint);
            float f = this.b.W0 + 0.5f;
            float f2 = this.b.X0 + 2.0f + 0.5f;
            for (int i = 1; i < 9; i++) {
                if (i == 3 || i == 6) {
                    f += 0.5f;
                    f2 += 0.5f;
                    paint.setStrokeWidth(this.b.f * 4.0f);
                } else if (i == 1 || i == 4 || i == 7) {
                    paint.setStrokeWidth(this.b.f * 1.0f);
                }
                float f3 = f2;
                float f4 = f;
                canvas.drawLine(f4, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f4, this.a, paint);
                canvas.drawLine(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f3, this.b.Y0, f3, paint);
                f = this.b.W0 + 1.0f + f4;
                f2 = this.b.X0 + 1.0f + f3;
            }
            paint.setStrokeWidth(this.b.f * 2.0f);
            float f5 = f2 + 1.0f;
            canvas.drawLine(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f5, this.b.Y0, f5, paint);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class b implements m32 {
        public b() {
        }

        public void q0() {
            for (os2 os2Var : ts2.this.f1) {
                if (os2Var.k) {
                    os2Var.l(0);
                }
            }
            for (ss2 ss2Var : ts2.this.h1) {
                ss2Var.P(ss2Var.X);
            }
        }
    }

    public ts2(App app, zp2 zp2Var, do0 do0Var) {
        super(app, zp2Var, do0Var);
    }

    @Override // defpackage.uo0, defpackage.g33
    public boolean A(int i, float f, float f2) {
        if (!super.A(i, f, f2) && this.b0 == null && !this.p1) {
            float f3 = this.S0;
            if (f > f3 && f < this.T0) {
                float f4 = this.U0;
                if (f2 > f4 && f2 < this.V0) {
                    if (f2 < this.e1 + f4) {
                        ss2 ss2Var = this.i1;
                        if (ss2Var != null) {
                            os2 os2Var = this.f1[((int) ((f - f3) / this.c1)) + (((int) ((f2 - f4) / this.d1)) * this.Q0)];
                            if (!os2Var.j) {
                                int i2 = ss2Var.j0;
                                boolean zF = os2Var.f(i2);
                                boolean z = os2Var.k;
                                if (zF) {
                                    if (z) {
                                        this.m1++;
                                        if (os2Var.m) {
                                            T0(os2Var, i2);
                                        }
                                        if (os2Var.n) {
                                            U0(i2);
                                        }
                                    }
                                    os2Var.h(i2);
                                    if (os2Var.k) {
                                        int iE = os2Var.e();
                                        N0(os2Var, iE);
                                        if (!os2Var.m) {
                                            O0(iE);
                                        }
                                    }
                                    O0(i2);
                                } else {
                                    if (z) {
                                        int iE2 = os2Var.e();
                                        if (os2Var.m) {
                                            T0(os2Var, iE2);
                                        }
                                        if (os2Var.n) {
                                            U0(iE2);
                                        }
                                    }
                                    os2Var.a(i2, true);
                                    if (os2Var.k) {
                                        this.m1--;
                                        N0(os2Var, i2);
                                        if (!os2Var.m) {
                                            O0(i2);
                                        }
                                    }
                                }
                                if (this.m1 == 0) {
                                    P0();
                                }
                                this.a.m.d(ap2.B);
                            }
                        }
                    } else {
                        ss2 ss2Var2 = this.h1[(int) ((f - f3) / this.c1)];
                        if (this.i1 != null) {
                            for (os2 os2Var2 : this.f1) {
                                if (os2Var2.l) {
                                    os2Var2.l = false;
                                }
                            }
                            if (this.i1 == ss2Var2) {
                                this.i1 = null;
                            } else {
                                this.i1 = ss2Var2;
                            }
                        } else {
                            this.i1 = ss2Var2;
                        }
                        if (this.i1 == ss2Var2) {
                            for (os2 os2Var3 : this.f1) {
                                if (os2Var3.k && os2Var3.f(ss2Var2.j0)) {
                                    os2Var3.l = true;
                                }
                            }
                            this.j1.v(ss2Var2.i());
                        } else {
                            this.j1.k = -this.b;
                        }
                        this.a.m.d(ap2.B);
                    }
                }
            }
        }
        return true;
    }

    @Override // defpackage.g33
    public void B(int i, float f, float f2) {
        if (this.b0 != null || f2 <= this.o) {
            return;
        }
        for (ss2 ss2Var : this.h1) {
            ss2Var.M(f, f2 - this.U0);
        }
    }

    @Override // defpackage.uo0
    public void D0(double d) {
        for (ss2 ss2Var : this.h1) {
            ss2Var.Q(d);
        }
        if (this.p1) {
            if (d > this.q1) {
                a0(true, App.X1(xz1.d2));
                return;
            }
            return;
        }
        if (d > this.n1) {
            this.n1 = 1.0d + d;
            this.y0.o(((qs2) this.k0).B() + ": " + n23.q((int) this.m0));
        }
        if (d > this.o1) {
            this.o1 = 60.0d + d;
            C0(((qs2) this.k0).z(d));
        }
    }

    @Override // defpackage.uo0, defpackage.g33
    public void F() {
        super.F();
        float f = this.c - (this.f * 75.0f);
        this.V0 = f;
        float f2 = f - this.Z0;
        this.U0 = f2;
        float f3 = this.o;
        if (f2 < f3) {
            this.b1 = (f - f3) / (f - f2);
            this.U0 = f3;
        } else {
            this.b1 = 1.0f;
        }
        float f4 = this.b1;
        float f5 = this.Y0 * f4;
        int i = this.Q0;
        this.c1 = f5 / i;
        float f6 = f4 * this.g1.f;
        this.e1 = f6;
        this.d1 = f6 / i;
        float f7 = this.d - (f5 / 2.0f);
        this.S0 = f7;
        this.T0 = this.b - f7;
        float f8 = (this.X0 * 0.5f) + 2.0f;
        for (int i2 = 0; i2 < this.P0; i2++) {
            float f9 = this.W0 * 0.5f;
            int i3 = this.Q0 * i2;
            for (int i4 = 0; i4 < this.Q0; i4++) {
                this.f1[i3 + i4].b(f9, f8);
                f9 += this.W0 + 1.0f;
                if (i4 == 3 || i4 == 6) {
                    f9 += 1.0f;
                }
            }
            f8 += this.X0 + 1.0f;
            if (i2 == 3 || i2 == 6) {
                f8 += 1.0f;
            }
        }
        ez2 ez2Var = this.g1;
        float f10 = ez2Var.f + (this.W0 / 2.0f);
        float f11 = ez2Var.e / 18.0f;
        for (int i5 = 0; i5 < 9; i5++) {
            this.h1[i5].s(((i5 * 2) + 1) * f11, f10);
        }
        ez2 ez2Var2 = this.j1;
        ez2Var2.l = this.Z0 - ez2Var2.f;
    }

    public final void N0(os2 os2Var, int i) {
        for (int i2 = 0; i2 < 9; i2++) {
            if (i2 != os2Var.p) {
                Q0(os2Var, this.f1[(os2Var.o * 9) + i2], i);
            }
        }
        for (int i3 = 0; i3 < 9; i3++) {
            if (i3 != os2Var.o) {
                Q0(os2Var, this.f1[(i3 * 9) + os2Var.p], i);
            }
        }
        int iR0 = R0(os2Var.o);
        int iS0 = S0(os2Var.p);
        int iR02 = R0(os2Var.p);
        for (int iS02 = S0(os2Var.o); iS02 <= iR0; iS02++) {
            for (int i4 = iS0; i4 <= iR02; i4++) {
                if (iS02 != os2Var.o || i4 != os2Var.p) {
                    Q0(os2Var, this.f1[(iS02 * 9) + i4], i);
                }
            }
        }
        if (os2Var.q > 0) {
            os2Var.j(true);
        }
    }

    public final void O0(int i) {
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        for (int i3 = 0; i3 < 9; i3 += 3) {
            for (int i4 = 0; i4 < 9; i4 += 3) {
                boolean z = false;
                for (int i5 = i3; i5 < i3 + 3; i5++) {
                    int i6 = i5 * 9;
                    for (int i7 = i4; i7 < i4 + 3; i7++) {
                        os2 os2Var = this.f1[i6 + i7];
                        if (os2Var.k && !os2Var.m && os2Var.e() == i) {
                            if (z) {
                                return;
                            }
                            arrayList.add(os2Var);
                            z = true;
                        }
                    }
                }
            }
        }
        if (arrayList.size() == 9) {
            int size = arrayList.size();
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                ((os2) obj).k(true);
            }
        }
    }

    public final void P0() {
        for (int i = 0; i < 81; i++) {
            os2 os2Var = this.f1[i];
            if (!os2Var.g() || os2Var.e() != this.l1[i].d()) {
                return;
            }
        }
        this.v0.g((int) this.m0);
        this.y0.o(((qs2) this.k0).B() + ": " + n23.q((int) this.m0));
        this.q1 = this.m0 + 4.0d;
        this.p1 = true;
        for (int i2 = 0; i2 < 81; i2++) {
            os2 os2Var2 = this.f1[i2];
            os2Var2.k(true);
            os2Var2.l = true;
        }
        int iZ = ((qs2) this.k0).z(this.m0);
        C0(iZ);
        W(iZ);
        this.a.m.d(ap2.A);
        this.j1.k = -this.b;
    }

    public final void Q0(os2 os2Var, os2 os2Var2, int i) {
        if (os2Var2.k && os2Var2.e() == i) {
            os2Var.q++;
            int i2 = os2Var2.q + 1;
            os2Var2.q = i2;
            if (i2 == 1) {
                os2Var2.j(true);
            }
        }
    }

    public final int R0(int i) {
        if (i < 3) {
            return 2;
        }
        return i < 6 ? 5 : 8;
    }

    public final int S0(int i) {
        if (i > 5) {
            return 6;
        }
        return i > 2 ? 3 : 0;
    }

    public final void T0(os2 os2Var, int i) {
        for (int i2 = 0; i2 < 9; i2++) {
            if (i2 != os2Var.p) {
                V0(os2Var, this.f1[(os2Var.o * 9) + i2], i);
            }
        }
        for (int i3 = 0; i3 < 9; i3++) {
            if (i3 != os2Var.o) {
                V0(os2Var, this.f1[(i3 * 9) + os2Var.p], i);
            }
        }
        int iR0 = R0(os2Var.o);
        int iS0 = S0(os2Var.p);
        int iR02 = R0(os2Var.p);
        for (int iS02 = S0(os2Var.o); iS02 <= iR0; iS02++) {
            for (int i4 = iS0; i4 <= iR02; i4++) {
                if (iS02 != os2Var.o || i4 != os2Var.p) {
                    V0(os2Var, this.f1[(iS02 * 9) + i4], i);
                }
            }
        }
        os2Var.q = 0;
        os2Var.j(false);
    }

    public final void U0(int i) {
        for (int i2 = 0; i2 < 81; i2++) {
            os2 os2Var = this.f1[i2];
            if (os2Var.k && os2Var.e() == i) {
                os2Var.k(false);
            }
        }
    }

    public final void V0(os2 os2Var, os2 os2Var2, int i) {
        if (os2Var2.m && os2Var2.e() == i) {
            int i2 = os2Var2.q - 1;
            os2Var2.q = i2;
            if (i2 == 0) {
                os2Var2.j(false);
            }
        }
    }

    @Override // defpackage.uo0, defpackage.g33
    public void b(Canvas canvas, float f) {
        canvas.drawRect(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, this.b, this.c, this.N0);
        if (this.b0 == null) {
            canvas.save();
            canvas.translate(this.S0, this.U0);
            float f2 = this.b1;
            if (f2 != 1.0f) {
                canvas.scale(f2, f2);
            }
            for (os2 os2Var : this.f1) {
                os2Var.c(canvas);
            }
            this.g1.f(canvas);
            for (ss2 ss2Var : this.h1) {
                ss2Var.f(canvas);
            }
            this.j1.f(canvas);
            canvas.restore();
        }
        super.b(canvas, f);
    }

    @Override // defpackage.g33
    public int g() {
        return 0;
    }

    @Override // defpackage.uo0, defpackage.g33
    public void l() {
        super.l();
        Paint paint = new Paint();
        this.N0 = paint;
        paint.setColor(-2236963);
        this.Q0 = 9;
        this.P0 = 9;
        float f = this.f;
        float f2 = ((480.0f - (10.0f / f)) / 9) * f;
        this.W0 = f2;
        this.X0 = f2;
        float f3 = f * 480.0f;
        this.Y0 = f3;
        float f4 = 4.0f + f3;
        float f5 = f2 * 1.15f;
        this.a1 = f5;
        this.Z0 = f5 + f4;
        this.g1 = new ez2(n23.j((int) Math.ceil(f3), (int) Math.ceil(f4), new a(this, f4))).o();
        this.O0 = new pn0(this.a, this.j, 9, this.W0, false, false, false, false, new b());
        float f6 = this.a1 * 0.43f;
        this.h1 = new ss2[9];
        int i = 0;
        while (i < 9) {
            int i2 = i + 1;
            this.h1[i] = new ss2(this.O0, i2, f6);
            i = i2;
        }
        this.j1 = new ez2(n23.t("games/sudoku/arrow.png"));
        RectF rectF = new RectF(-r0, -r2, (int) Math.ceil(this.W0 / 2.0f), (int) Math.ceil(this.X0 / 2.0f));
        int i3 = this.P0 * this.Q0;
        this.R0 = i3;
        this.f1 = new os2[i3];
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 0; i6 < this.R0; i6++) {
            this.f1[i6] = new os2(this.O0, i4, i5, this.W0, this.X0, rectF);
            i5++;
            if (i5 == this.Q0) {
                i4++;
                i5 = 0;
            }
        }
        this.k1 = new rs2();
    }

    @Override // defpackage.uo0
    public void v0() {
        super.v0();
        this.y0.a = ((qs2) this.k0).B();
        C0(((qs2) this.k0).z(0.0d));
        boolean z = false;
        do {
            try {
                this.k1.n();
                this.k1.d(((qs2) this.k0).A());
                this.m1 = this.k1.e();
                rs2 rs2VarB = this.k1.b();
                rs2VarB.p();
                this.l1 = new c62[81];
                for (int i = 0; i < 81; i++) {
                    this.l1[i] = new c62(rs2VarB.a[i]);
                }
                z = true;
            } catch (StackOverflowError unused) {
            }
        } while (!z);
        for (int i2 = 0; i2 < 81; i2++) {
            os2 os2Var = this.f1[i2];
            int i3 = this.k1.a[i2];
            os2Var.i(i3 != 0);
            if (i3 != 0) {
                os2Var.a(i3, false);
            }
        }
        for (ss2 ss2Var : this.h1) {
            ss2Var.N();
        }
        this.i1 = null;
        this.j1.k = -this.b;
        this.n1 = 1.0d;
        this.o1 = 60.0d;
        this.p1 = false;
    }

    @Override // defpackage.g33
    public void y(SensorEvent sensorEvent) {
    }
}
