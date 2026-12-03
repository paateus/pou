package defpackage;

import android.util.SparseArray;
import java.util.ArrayList;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class hn2 extends fn1 {
    public an2 U;
    public ArrayList V;
    public ln2 W;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a extends Thread {
        public final /* synthetic */ ArrayList a;
        public final /* synthetic */ hn2 b;

        public a(hn2 hn2Var, ArrayList arrayList) {
            this.a = arrayList;
            this.b = hn2Var;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            SparseArray sparseArray = new SparseArray();
            SparseArray sparseArray2 = new SparseArray();
            ArrayList arrayList = this.a;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                l60 l60Var = (l60) obj;
                if (l60Var instanceof cn2) {
                    ((cn2) l60Var).h(sparseArray, sparseArray2);
                }
            }
        }
    }

    public hn2(App app, zp2 zp2Var, g33 g33Var, j60 j60Var, an2 an2Var, ArrayList arrayList, ln2 ln2Var) {
        super(app, zp2Var, g33Var, j60Var, true, an2Var == null ? App.X1(xz1.s5) : an2Var.i());
        this.U = an2Var;
        this.V = arrayList;
        this.W = ln2Var;
    }

    @Override // defpackage.fn1
    public ArrayList R() {
        ArrayList arrayListC;
        ArrayList arrayList = new ArrayList();
        an2 an2Var = this.U;
        if (an2Var == null) {
            arrayListC = this.W.c.a.h();
        } else {
            ArrayList arrayList2 = this.V;
            arrayListC = arrayList2 != null ? arrayList2 : an2Var.c();
        }
        int size = arrayListC.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListC.get(i);
            i++;
            arrayList.add(new cn2(this, (an2) ((il2) obj), this.W));
        }
        new a(this, arrayList).start();
        return arrayList;
    }

    public boolean a(boolean z) {
        return true;
    }
}
