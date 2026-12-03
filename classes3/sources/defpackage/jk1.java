package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class jk1 extends l60 {
    public o1 j;
    public dz2 k;
    public dz2 l;
    public cz2 m;
    public Paint n;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a implements App.y {

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        /* renamed from: jk1$a$a, reason: collision with other inner class name */
        public class C0009a implements m32 {
            public C0009a() {
            }

            @Override // defpackage.m32
            public void q0() {
                jk1.this.l.o(((y13) jk1.this.j).i);
                jk1.this.b.P3((String) null, jk1.this.b.getString(xz1.s3));
            }
        }

        public a() {
        }

        public void a(String str) {
            jk1.this.b.h.x(str, new C0009a());
        }
    }

    public jk1(fn1 fn1Var, o1 o1Var) {
        super(fn1Var, 440.0f, 100.0f);
        this.j = o1Var;
        dz2 dz2Var = new dz2(((j60) fn1Var).a.b2("nickname") + ":", 30.0f, -1, 6.0f, -16777216, ((j60) fn1Var).a.z, this.e * 230.0f);
        this.k = dz2Var;
        float f = this.e;
        dz2Var.l(f * 10.0f, f * 45.0f);
        dz2 dz2Var2 = new dz2(((y13) o1Var).i, 25.0f, -16777216, 2.0f, -1, ((j60) fn1Var).a.z, this.e * 230.0f);
        this.l = dz2Var2;
        dz2 dz2Var3 = this.k;
        dz2Var2.l(dz2Var3.b, dz2Var3.c + (this.e * 30.0f));
        cz2 cz2Var = new cz2(((j60) fn1Var).a.getString(xz1.U), 25, -256, ((j60) fn1Var).a.z, this.e * 100.0f);
        this.m = cz2Var;
        float f2 = this.h - cz2Var.l;
        float f3 = this.e;
        cz2Var.h(f2 - (10.0f * f3), f3 * 20.0f);
        this.n = new Paint();
    }

    @Override // defpackage.l60
    public void a(Canvas canvas) {
        this.k.c(canvas);
        this.l.c(canvas);
        this.m.b(canvas);
        float f = this.i;
        canvas.drawLine(0.0f, f, this.h, f, this.n);
    }

    @Override // defpackage.l60
    public void c(float f, float f2) {
        if (this.m.k(f, f2)) {
            this.b.m.d(ap2.B);
            this.b.L3(new a(), ((y13) this.j).i, false, false);
        }
    }

    @Override // defpackage.l60
    public void e(double d) {
    }
}
