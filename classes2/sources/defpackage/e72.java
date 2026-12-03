package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class e72 extends cv2 {
    public do0 o;
    public String p;
    public String q;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a implements b23 {
        public a() {
        }

        public void a(ArrayList arrayList, int i) {
            ((l60) e72.this).d.I(new d72(((l60) e72.this).b, ((l60) e72.this).c, ((l60) e72.this).d, ((l60) e72.this).a, e72.this.q, arrayList));
        }
    }

    public e72(fn1 fn1Var, do0 do0Var, String str, String str2) {
        super(fn1Var, 440, 100, fn1Var.a.b2(str2), true);
        this.o = do0Var;
        this.p = str;
        this.q = str2;
    }

    public void c(float f, float f2) {
        ((l60) this).b.m.d(ap2.B);
        ((l60) this).b.h.M(this.o.e(), this.p, new a());
    }
}
