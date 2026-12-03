package defpackage;

import android.util.SparseArray;
import java.util.ArrayList;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class tm2 extends fn1 {
    public mm2 U;
    public ArrayList V;
    public xm2 W;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a extends Thread {
        public final /* synthetic */ ArrayList a;
        public final /* synthetic */ tm2 b;

        public a(tm2 tm2Var, ArrayList arrayList) {
            this.a = arrayList;
            this.b = tm2Var;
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
                if (l60Var instanceof om2) {
                    ((om2) l60Var).h(sparseArray, sparseArray2);
                }
            }
        }
    }

    public tm2(App app, zp2 zp2Var, g33 g33Var, j60 j60Var, mm2 mm2Var, ArrayList arrayList, xm2 xm2Var) {
        super(app, zp2Var, g33Var, j60Var, true, mm2Var == null ? App.X1(xz1.s5) : mm2Var.i());
        this.U = mm2Var;
        this.V = arrayList;
        this.W = xm2Var;
    }

    @Override // defpackage.fn1
    public ArrayList R() {
        ArrayList arrayListC;
        ArrayList arrayList = new ArrayList();
        mm2 mm2Var = this.U;
        if (mm2Var == null) {
            arrayListC = this.W.c.a.h();
        } else {
            ArrayList arrayList2 = this.V;
            arrayListC = arrayList2 != null ? arrayList2 : mm2Var.c();
        }
        int size = arrayListC.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListC.get(i);
            i++;
            arrayList.add(new om2(this, (mm2) ((il2) obj), this.W));
        }
        new a(this, arrayList).start();
        return arrayList;
    }

    public boolean a(boolean z) {
        return true;
    }
}
