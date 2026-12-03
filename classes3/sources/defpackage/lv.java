package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class lv extends fn1 {
    public kv U;

    public lv(App app, zp2 zp2Var, g33 g33Var, j60 j60Var, kv kvVar) {
        super(app, zp2Var, g33Var, j60Var, true, app.getString(xz1.m2));
        this.U = kvVar;
    }

    @Override // defpackage.fn1
    public ArrayList R() {
        ArrayList arrayList = new ArrayList();
        boolean zF2 = ((j60) this).a.f2();
        if ((!zF2 && ((j60) this).a.o1()) || (zF2 && ((j60) this).a.t1())) {
            arrayList.add(new nv(this));
        }
        if (!App.C0 && ((j60) this).b.D.o.d() < hv.C()) {
            arrayList.add(new mv(this));
        }
        if (!App.A0) {
            Iterator it = ((j60) this).b.D.g(1).iterator();
            while (it.hasNext()) {
                arrayList.add(new jv(this, (iv) it.next(), this.U));
            }
        }
        return arrayList;
    }

    public boolean a(boolean z) {
        return true;
    }

    public void o() {
        super/*j60*/.o();
        ((j60) this).a.q1();
    }
}
