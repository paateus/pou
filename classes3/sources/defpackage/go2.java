package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import java.util.ArrayList;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class go2 extends am {
    public String o;
    public ArrayList p;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a extends Thread {

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        /* renamed from: go2$a$a, reason: collision with other inner class name */
        public class C0007a implements bm {
            public C0007a() {
            }

            public void a(Canvas canvas) {
                ez2 ez2VarO = new ez2(go2.this.b.Z1(go2.this.o)).o();
                ez2VarO.z(0.5f, 0.5f);
                go2 go2Var = go2.this;
                ez2VarO.s(go2Var.h / 2.0f, go2Var.i / 2.0f);
                ez2VarO.f(canvas);
            }
        }

        public a() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            String strP = n23.p(go2.this.o);
            Bitmap bitmapW1 = App.W1("snapshots", strP);
            if (bitmapW1 == null) {
                go2 go2Var = go2.this;
                bitmapW1 = n23.j((int) go2Var.h, (int) go2Var.i, new C0007a());
                App.C3(bitmapW1, "snapshots", strP);
            }
            go2.this.f(bitmapW1);
        }
    }

    public go2(fn1 fn1Var, ArrayList arrayList, String str) {
        super(fn1Var, 215, 215, null, true);
        this.p = arrayList;
        this.o = str;
    }

    @Override // defpackage.l60
    public void b() {
        super.b();
        f(null);
    }

    @Override // defpackage.l60
    public void c(float f, float f2) {
        this.b.m.d(ap2.B);
        g33 g33Var = this.d;
        g33Var.I(new b43(this.b, this.c, g33Var, this.p, this.o));
    }

    @Override // defpackage.l60
    public void d() {
        super.d();
        new a().start();
    }
}
