package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import java.util.ArrayList;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class py0 extends fn1 {
    public boolean U;
    public dz2 V;
    public dz2 W;
    public dz2 X;
    public dz2 Y;

    public py0(App app, zp2 zp2Var, g33 g33Var, j60 j60Var) {
        String strX1;
        y13 y13Var;
        super(app, zp2Var, g33Var, j60Var, true, App.X1(xz1.G2), false);
        String str = "";
        this.U = app.h.f.equals("") || (y13Var = zp2Var.b) == null || y13Var.f;
        int iH = zp2Var.h();
        this.V = new dz2(App.X1(xz1.Q2) + " " + iH, 35.0f, -1, 6.0f, -16777216, app.z, ((j60) this).d * 220.0f);
        int iK = zp2Var.k();
        int i = (int) ((((float) (iK - zp2Var.g)) / ((float) iK)) * 100.0f);
        if (iH == zp2.w0.d()) {
            strX1 = App.X1(xz1.d3);
        } else {
            strX1 = App.X1(xz1.q3) + ": " + i + "%";
        }
        this.W = new dz2(strX1, 24.0f, -16777216, 0.0f, 0, app.z, ((j60) this).d * 220.0f);
        int i2 = xz1.g;
        int i3 = zp2Var.i();
        if (i3 == 1) {
            i2 = xz1.l;
        } else if (i3 == 2) {
            i2 = xz1.V;
        }
        dz2 dz2Var = new dz2(App.X1(xz1.N5) + ": " + App.X1(i2), 35.0f, -1, 6.0f, -16777216, app.z, ((j60) this).d * 220.0f);
        this.X = dz2Var;
        Paint.Align align = Paint.Align.RIGHT;
        dz2Var.h(align);
        int i4 = (int) ((zp2Var.j - 0.5f) * 200.0f);
        if (i4 != 100) {
            str = i4 + "% " + App.X1(xz1.g);
        }
        dz2 dz2Var2 = new dz2(str, 24.0f, -16777216, 0.0f, 0, app.z, ((j60) this).d * 220.0f);
        this.Y = dz2Var2;
        dz2Var2.h(align);
    }

    @Override // defpackage.fn1
    public float Q() {
        return ((j60) this).d * 70.0f;
    }

    @Override // defpackage.fn1
    public ArrayList R() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new a2(this));
        if (this.U && !(((j60) this).e instanceof uo0)) {
            arrayList.add(new nr1(this));
        }
        arrayList.add(new bk2(this));
        if (this.U) {
            arrayList.add(new yo0(this));
        }
        if (!App.D0) {
            arrayList.add(new am0(this));
        }
        if (!this.U) {
            arrayList.add(new rp0(this));
            return arrayList;
        }
        if (!App.D0) {
            arrayList.add(new s1(this));
        }
        if (((j60) this).e instanceof m42) {
            arrayList.add(new sp0(this));
        } else {
            arrayList.add(new rp0(this));
        }
        if (!App.B0) {
            arrayList.add(new uu0(this));
            arrayList.add(new lx1(this));
            if (!App.C0) {
                arrayList.add(new vf0(this));
                arrayList.add(new iz0(this));
                arrayList.add(new ay2(this));
            }
        }
        return arrayList;
    }

    public boolean a(boolean z) {
        return true;
    }

    @Override // defpackage.fn1
    public void c(Canvas canvas) {
        super.c(canvas);
        this.V.c(canvas);
        this.W.c(canvas);
        this.X.c(canvas);
        this.Y.c(canvas);
    }

    public void o() {
        String str;
        super/*j60*/.o();
        if (this.U) {
            if (((j60) this).a.i.equals("")) {
                str = App.X1(xz1.L4) + " !";
            } else {
                str = ((j60) this).a.i;
            }
            J(str);
        }
    }

    @Override // defpackage.fn1
    public void s() {
        super.s();
        this.V.l(((j60) this).n + ((j60) this).m, ((j60) this).o + (((j60) this).d * 110.0f));
        dz2 dz2Var = this.W;
        dz2 dz2Var2 = this.V;
        dz2Var.l(dz2Var2.b, dz2Var2.c + (((j60) this).d * 30.0f));
        this.X.l(((j60) this).p - ((j60) this).m, this.V.c);
        this.Y.l(this.X.b, this.V.c + (((j60) this).d * 30.0f));
    }
}
