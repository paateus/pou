package defpackage;

import java.util.ArrayList;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class xe0 extends fn1 {
    public we0 U;
    public if0 V;

    public xe0(App app, zp2 zp2Var, g33 g33Var, j60 j60Var, we0 we0Var, if0 if0Var) {
        super(app, zp2Var, g33Var, j60Var, true, we0Var.e());
        this.U = we0Var;
        this.V = if0Var;
    }

    @Override // defpackage.fn1
    public ArrayList R() {
        ArrayList arrayList = new ArrayList();
        this.V.a = new ArrayList();
        ArrayList arrayListB = this.U.b();
        int size = arrayListB.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListB.get(i);
            i++;
            j2 j2VarH = this.V.e.h((jl2) obj);
            this.V.a.add(j2VarH);
            arrayList.add(new bf0(this, (af0) j2VarH, this.V));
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
                ((bf0) ((l60) obj)).f();
            }
        }
    }
}
