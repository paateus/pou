package defpackage;

import java.util.ArrayList;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class c83 extends fn1 {
    public b83 U;
    public bw0 V;

    public c83(App app, zp2 zp2Var, g33 g33Var, j60 j60Var, b83 b83Var, bw0 bw0Var) {
        super(app, zp2Var, g33Var, j60Var, true, app.getString(xz1.q5));
        this.U = b83Var;
        this.V = bw0Var;
    }

    @Override // defpackage.fn1
    public ArrayList R() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayListB = this.U.b();
        int size = arrayListB.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListB.get(i);
            i++;
            j2 j2VarH = ((j60) this).b.f0.h((jl2) obj);
            arrayList2.add(j2VarH);
            arrayList.add(new e93(this, arrayList2, j2VarH, this.V));
        }
        return arrayList;
    }

    public boolean a(boolean z) {
        return true;
    }

    public void o() {
        super/*j60*/.o();
        if (((j60) this).i) {
            ArrayList arrayList = this.F;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((e93) ((l60) obj)).f();
            }
        }
    }
}
