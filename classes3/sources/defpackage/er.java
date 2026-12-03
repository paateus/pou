package defpackage;

import java.util.ArrayList;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class er extends fn1 {
    public dr U;
    public h2 V;
    public fq W;

    public er(App app, zp2 zp2Var, g33 g33Var, j60 j60Var, dr drVar, h2 h2Var, fq fqVar) {
        super(app, zp2Var, g33Var, j60Var, true, app.getString(xz1.q5));
        this.U = drVar;
        this.V = h2Var;
        this.W = fqVar;
    }

    @Override // defpackage.fn1
    public ArrayList R() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        jr jrVarX = this.V.x();
        ArrayList arrayListB = this.U.b();
        int size = arrayListB.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListB.get(i);
            i++;
            j2 j2VarH = jrVarX.h((jl2) obj);
            arrayList2.add(j2VarH);
            arrayList.add(new gr(this, arrayList2, j2VarH, this.W));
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
                ((gr) ((l60) obj)).f();
            }
        }
    }
}
