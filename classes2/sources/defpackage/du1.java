package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import java.util.Timer;
import java.util.TimerTask;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class du1 extends uo0 {
    public Paint N0;
    public String O0;
    public c62 P0;
    public ArrayList Q0;
    public int R0;
    public boolean S0;
    public double T0;
    public double U0;
    public double V0;
    public double W0;
    public ut1[] X0;
    public float Y0;
    public float Z0;
    public float a1;
    public float b1;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a extends TimerTask {
        public a() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            for (int i = 0; i < 4; i++) {
                du1.this.X0[i].z(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            }
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class b extends TimerTask {
        public b() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            for (int i = 0; i < 4; i++) {
                du1.this.X0[i].z(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            }
        }
    }

    public du1(App app, zp2 zp2Var, do0 do0Var) {
        super(app, zp2Var, do0Var);
    }

    @Override // defpackage.uo0, defpackage.g33
    public boolean A(int i, float f, float f2) {
        if (!super.A(i, f, f2) && this.b0 == null && !this.S0 && f2 > this.Y0 && f2 < this.a1) {
            float f3 = this.d;
            float f4 = this.Z0;
            int i2 = f < f3 ? f2 > f4 ? 2 : 0 : f2 < f4 ? 1 : 3;
            if (((Integer) this.Q0.get(this.R0)).intValue() == i2) {
                F0(i2);
                int i3 = this.R0 + 1;
                this.R0 = i3;
                if (i3 == this.Q0.size()) {
                    W(this.P0.d());
                    ut1 ut1Var = this.X0[i2];
                    d(ut1Var.d, ut1Var.e);
                    this.a.m.d(ap2.p);
                    this.a.m.d(ap2.A);
                    this.v0.a(1);
                    this.P0.e();
                    this.y0.o(this.O0 + " " + this.P0.d());
                    this.S0 = true;
                    this.R0 = 0;
                    this.T0 = this.m0 + 2.0d;
                    double d = this.U0;
                    if (d > this.V0) {
                        this.U0 = d - this.W0;
                    }
                    for (int i4 = 0; i4 < 4; i4++) {
                        this.X0[i4].a();
                    }
                    new Timer().schedule(new b(), 700L);
                }
            } else {
                a0(false, this.a.getResources().getString(xz1.Z1));
            }
        }
        return true;
    }

    @Override // defpackage.uo0
    public void D0(double d) {
        if (!this.S0 || d <= this.T0) {
            return;
        }
        this.T0 = d + this.U0;
        if (this.R0 != this.Q0.size()) {
            F0(((Integer) this.Q0.get(this.R0)).intValue());
            this.R0++;
            return;
        }
        int iRandom = (int) (Math.random() * 4.0d);
        this.Q0.add(Integer.valueOf(iRandom));
        F0(iRandom);
        this.S0 = false;
        this.R0 = 0;
        new Timer().schedule(new a(), 700L);
    }

    @Override // defpackage.uo0, defpackage.g33
    public void F() {
        super.F();
        float f = this.f;
        float f2 = 230.0f * f;
        float f3 = this.c;
        float f4 = (f * 150.0f) + ((f3 - (f * 150.0f)) / 2.0f);
        this.Z0 = f4;
        this.Y0 = f4 - f2;
        float f5 = f4 + f2;
        this.a1 = f5;
        if (f5 > f3) {
            this.a1 = f3;
            float f6 = f3 - f2;
            this.Z0 = f6;
            this.Y0 = f6 - f2;
        }
        this.X0[0].b(this.d / 2.0f, this.Y0 + (f2 / 2.0f));
        ut1[] ut1VarArr = this.X0;
        ut1 ut1Var = ut1VarArr[1];
        ut1 ut1Var2 = ut1VarArr[0];
        ut1Var.b(ut1Var2.d + this.d, ut1Var2.e);
        ut1[] ut1VarArr2 = this.X0;
        ut1 ut1Var3 = ut1VarArr2[2];
        ut1 ut1Var4 = ut1VarArr2[0];
        ut1Var3.b(ut1Var4.d, ut1Var4.e + f2);
        ut1[] ut1VarArr3 = this.X0;
        ut1VarArr3[3].b(ut1VarArr3[1].d, ut1VarArr3[2].e);
    }

    public final void F0(int i) {
        int i2 = ap2.H;
        if (i == 1) {
            i2 = ap2.I;
        } else if (i == 2) {
            i2 = ap2.J;
        } else if (i == 3) {
            i2 = ap2.K;
        }
        this.a.m.d(i2);
        ut1 ut1Var = this.X0[i];
        ut1Var.Y.k(0.8f);
        float f = ut1Var.d;
        float f2 = ut1Var.e - this.b1;
        for (int i3 = 0; i3 < 4; i3++) {
            this.X0[i3].z(f, f2);
        }
        ut1Var.z(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
    }

    @Override // defpackage.uo0, defpackage.g33
    public void K(double d) {
        super.K(d);
        for (int i = 0; i < 4; i++) {
            this.X0[i].o0(d);
        }
    }

    @Override // defpackage.uo0
    public void a0(boolean z, String str) {
        super.a0(z, str);
        for (int i = 0; i < 4; i++) {
            this.X0[i].z(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        }
    }

    @Override // defpackage.uo0, defpackage.g33
    public void b(Canvas canvas, float f) {
        canvas.drawRect(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, this.b, this.c, this.N0);
        for (int i = 0; i < 4; i++) {
            this.X0[i].d(canvas);
        }
        super.b(canvas, f);
    }

    @Override // defpackage.uo0, defpackage.g33
    public void l() {
        super.l();
        zp2 zp2VarK = this.j.K();
        zp2VarK.v = 80.0d;
        zp2VarK.t = false;
        zp2VarK.m = false;
        zp2VarK.q = false;
        zp2VarK.z = false;
        zp2VarK.y = false;
        zp2VarK.w = true;
        this.X0 = new ut1[4];
        int i = 0;
        while (i < 4) {
            ut1 ut1Var = new ut1(this.a, zp2VarK);
            ut1Var.g0(0.7f);
            ut1Var.a0(new mm(new lm(0, i != 0 ? i != 1 ? i != 2 ? i != 3 ? -16777216 : -3010 : -12669953 : -12648633 : -49602), (o2) null));
            this.X0[i] = ut1Var;
            i++;
        }
        this.b1 = this.X0[0].p(0.7f);
        Paint paint = new Paint();
        this.N0 = paint;
        paint.setColor(-3342337);
        this.O0 = App.X1(xz1.V1);
        this.P0 = new c62();
    }

    @Override // defpackage.uo0
    public void v0() {
        super.v0();
        this.P0.g(1);
        this.y0.o(this.O0 + " 1");
        this.Q0 = new ArrayList();
        this.R0 = 0;
        this.S0 = true;
        this.T0 = 1.0d;
        this.U0 = 1.0d;
        this.V0 = 0.55d;
        this.W0 = 0.1d;
        for (int i = 0; i < 4; i++) {
            this.X0[i].z(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        }
    }
}
