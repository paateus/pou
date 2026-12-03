package defpackage;

import android.util.SparseArray;
import java.util.ArrayList;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class lc1 extends fn1 {
    public boolean U;
    public ec1 V;
    public ArrayList W;
    public qc1 X;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a extends Thread {
        public final /* synthetic */ ArrayList a;
        public final /* synthetic */ lc1 b;

        public a(lc1 lc1Var, ArrayList arrayList) {
            this.a = arrayList;
            this.b = lc1Var;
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
                if (l60Var instanceof gc1) {
                    ((gc1) l60Var).h(sparseArray, sparseArray2);
                }
            }
        }
    }

    public lc1(App app, zp2 zp2Var, g33 g33Var, j60 j60Var, boolean z, ec1 ec1Var, ArrayList arrayList, qc1 qc1Var) {
        super(app, zp2Var, g33Var, j60Var, true, ec1Var == null ? App.Y1("masks") : ec1Var.j());
        this.U = z;
        this.V = ec1Var;
        this.W = arrayList;
        this.X = qc1Var;
    }

    @Override // defpackage.fn1
    public ArrayList R() {
        ArrayList arrayListC;
        ArrayList arrayList = new ArrayList();
        if (this.U) {
            qc1 qc1Var = this.X;
            if (qc1Var.e.d != null) {
                arrayList.add(new u12(this, qc1Var));
            }
        }
        ec1 ec1Var = this.V;
        if (ec1Var == null) {
            arrayListC = this.X.e.a.h();
        } else {
            ArrayList arrayList2 = this.W;
            arrayListC = arrayList2 != null ? arrayList2 : ec1Var.c();
        }
        int size = arrayListC.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListC.get(i);
            i++;
            arrayList.add(new gc1(this, (ec1) ((il2) obj), this.X));
        }
        new a(this, arrayList).start();
        return arrayList;
    }

    public boolean a(boolean z) {
        return true;
    }
}
