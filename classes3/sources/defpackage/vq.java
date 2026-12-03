package defpackage;

import java.util.ArrayList;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class vq extends fn1 {
    public h2 U;
    public fq V;

    public vq(App app, zp2 zp2Var, g33 g33Var, j60 j60Var, fq fqVar) {
        super(app, zp2Var, g33Var, j60Var, true, app.getString(xz1.N));
        this.U = zp2Var.l0.d;
        this.V = fqVar;
    }

    @Override // defpackage.fn1
    public ArrayList R() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new uq(this, this.V));
        arrayList.add(new mq(this, this.U, this.V));
        arrayList.add(new lr(this, this.U, this.V));
        arrayList.add(new oq(this, this.U));
        arrayList.add(new yq(this, this.U));
        arrayList.add(new ar(this, this.U));
        return arrayList;
    }

    public boolean a(boolean z) {
        return true;
    }
}
