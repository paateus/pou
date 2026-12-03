package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import com.unity3d.services.UnityAdsConstants;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class ho0 extends ez2 {
    public ua3 K;
    public float L;
    public float M;
    public km N;
    public boolean O;
    public boolean P;
    public boolean Q;
    public double R;

    public ho0(Bitmap bitmap, ua3 ua3Var, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9) {
        super(bitmap);
        o();
        this.K = ua3Var;
        this.L = f;
        z(f2, f2);
        this.M = 57.295647f;
        lt ltVar = new lt();
        ((ck2) ltVar).b = ((50.0f * f2) * this.d) / this.L;
        um umVar = new um();
        umVar.a = vm.DYNAMIC;
        q23 q23Var = umVar.c;
        float f10 = this.L;
        q23Var.m(f3 / f10, (-f4) / f10);
        q23 q23Var2 = umVar.e;
        float f11 = this.L;
        q23Var2.m(f5 / f11, (-f6) / f11);
        km kmVarC = this.K.c(umVar);
        this.N = kmVarC;
        kmVarC.y = this;
        wg0 wg0Var = new wg0();
        wg0Var.a = ltVar;
        wg0Var.e = f7 * f2;
        wg0Var.c = f8;
        wg0Var.d = f9;
        this.N.c(wg0Var);
    }

    public void I() {
        this.K.e(this.N);
    }

    public void J() {
        this.k = (this.N.k().a * this.L) - this.g;
        this.l = ((-this.N.k().b) * this.L) - this.h;
        this.y = (-this.N.d()) * this.M;
    }

    @Override // defpackage.ez2
    public void g(Canvas canvas, float f) {
        this.b.setScale(this.r, this.t, this.i, this.j);
        float f2 = this.y;
        if (f2 != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            this.b.postRotate(f2, this.i, this.j);
        }
        Matrix matrix = this.b;
        float f3 = this.k;
        q23 q23Var = this.N.f;
        matrix.postTranslate(f3 + (q23Var.a * f), this.l - (q23Var.b * f));
        h(canvas);
    }
}
