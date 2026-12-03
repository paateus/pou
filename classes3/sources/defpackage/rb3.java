package defpackage;

import android.graphics.Canvas;
import java.util.ArrayList;
import java.util.Calendar;
import me.pou.app.App;
import me.pou.app.App$w;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class rb3 extends fn1 {
    public m32 U;
    public l60 V;
    public cz2 W;

    public rb3(App app, zp2 zp2Var, g33 g33Var, j60 j60Var, boolean z, m32 m32Var) {
        super(app, zp2Var, g33Var, j60Var, z, App.X1(xz1.D6), false);
        this.U = m32Var;
        this.W = new cz2(App.X1(xz1.O4), 20, -1, app.z);
    }

    @Override // defpackage.fn1
    public float P() {
        return ((j60) this).d * 60.0f;
    }

    @Override // defpackage.fn1
    public ArrayList R() {
        ArrayList arrayList = new ArrayList();
        int i = Calendar.getInstance().get(1);
        int i2 = i - 120;
        int iU1 = ((j60) this).a.U1();
        while (i >= i2) {
            sb3 sb3Var = new sb3(this, i, this.U);
            arrayList.add(sb3Var);
            if (i == iU1) {
                this.V = sb3Var;
            }
            i--;
        }
        return arrayList;
    }

    public final /* synthetic */ void X(boolean z) {
        if (z) {
            s();
        }
    }

    public boolean a(boolean z) {
        return true;
    }

    @Override // defpackage.fn1
    public void c(Canvas canvas) {
        super.c(canvas);
        this.W.b(canvas);
    }

    public void h() {
        super/*j60*/.h();
        ((j60) this).a.I3(true, App$w.AgeSelectDialog, new ym() { // from class: qb3
            @Override // defpackage.ym
            public final void a(boolean z) {
                this.a.X(z);
            }
        });
    }

    public void o() {
        super/*j60*/.o();
    }

    @Override // defpackage.fn1
    public boolean q(float f, float f2) {
        if (super.q(f, f2) || !this.W.k(f, f2)) {
            return false;
        }
        ((j60) this).a.m.d(ap2.B);
        ((j60) this).a.o3("http://help.pou.me/privacy-policy.php");
        return false;
    }

    @Override // defpackage.fn1
    public void s() {
        super.s();
        cz2 cz2Var = this.W;
        cz2Var.h(((j60) this).r - (cz2Var.l * 0.5f), this.K + ((j60) this).l);
    }
}
