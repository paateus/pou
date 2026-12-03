package defpackage;

import java.util.ArrayList;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class ak2 extends fn1 {
    public ak2(App app, zp2 zp2Var, g33 g33Var, j60 j60Var) {
        super(app, zp2Var, g33Var, j60Var, true, App.X1(xz1.E5), false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ArrayList R() {
        ArrayList arrayList = new ArrayList();
        boolean z = this.e instanceof uo0;
        if (!z) {
            arrayList.add(new c81(this));
        }
        if (!z) {
            arrayList.add(new pb3(this));
        }
        arrayList.add(new bp2(this));
        arrayList.add(new qf1(this));
        arrayList.add(new kl1(this));
        if (App.j4() && !z) {
            arrayList.add(new it0(this));
        }
        arrayList.add(new sn0(this));
        if (!this.a.q2()) {
            if (this.a.u3()) {
                arrayList.add(new kx1(this));
                return arrayList;
            }
            arrayList.add(new dp1(this));
        }
        return arrayList;
    }

    public void W() {
        U(((fn1) this).F.size() - 1);
        K(new sn0(this));
    }

    public boolean a(boolean z) {
        return true;
    }
}
