package defpackage;

import java.util.ArrayList;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class q1 extends fn1 {
    public o1 U;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a implements App.y {
        public final /* synthetic */ fn1 a;
        public final /* synthetic */ q1 b;

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        /* renamed from: q1$a$a, reason: collision with other inner class name */
        public class C0015a implements m32 {
            public C0015a() {
            }

            @Override // defpackage.m32
            public void q0() {
                a.this.b.U.l = true;
                a aVar = a.this;
                q1 q1Var = aVar.b;
                q1Var.M(new yo1(aVar.a, q1Var.U), 2);
            }
        }

        public a(q1 q1Var, fn1 fn1Var) {
            this.a = fn1Var;
            this.b = q1Var;
        }

        public void a(String str) {
            ((j60) this.b).a.h.y("", str, new C0015a());
        }
    }

    public q1(App app, zp2 zp2Var, g33 g33Var, j60 j60Var, o1 o1Var) {
        super(app, zp2Var, g33Var, j60Var, true, app.getString(xz1.c), false);
        this.U = o1Var;
    }

    @Override // defpackage.fn1
    public ArrayList R() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new jk1(this, this.U));
        arrayList.add(new eb0(this, this.U));
        o1 o1Var = this.U;
        if (o1Var.l) {
            arrayList.add(new yo1(this, o1Var));
        }
        arrayList.add(new g62(this, this.U));
        arrayList.add(new xa1(this, this.U));
        arrayList.add(new v50(this, this.U));
        return arrayList;
    }

    public boolean a(boolean z) {
        return true;
    }

    public void o() {
        super/*j60*/.o();
        if (this.U.l) {
            return;
        }
        ((j60) this).a.R3(new a(this, this));
    }
}
