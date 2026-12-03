package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class v1 extends fn1 {
    public int U;

    public v1(App app, zp2 zp2Var, g33 g33Var, j60 j60Var, int i) {
        super(app, zp2Var, g33Var, j60Var, true, app.b2(t1.g(i)), false);
        this.U = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ArrayList R() {
        ArrayList arrayList = new ArrayList();
        Iterator it = this.b.v0.f(this.U).iterator();
        while (it.hasNext()) {
            arrayList.add(new u1(this, (t1) it.next()));
        }
        return arrayList;
    }

    public boolean a(boolean z) {
        return true;
    }
}
