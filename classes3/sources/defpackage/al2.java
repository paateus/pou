package defpackage;

import android.util.SparseArray;
import java.util.ArrayList;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class al2 extends fn1 {
    public boolean U;
    public qk2 V;
    public ArrayList W;
    public zk2 X;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a extends Thread {
        public final /* synthetic */ ArrayList a;
        public final /* synthetic */ al2 b;

        public a(al2 al2Var, ArrayList arrayList) {
            this.a = arrayList;
            this.b = al2Var;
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
                if (l60Var instanceof sk2) {
                    ((sk2) l60Var).h(sparseArray, sparseArray2);
                }
            }
        }
    }

    public al2(App app, zp2 zp2Var, g33 g33Var, j60 j60Var, boolean z, qk2 qk2Var, ArrayList arrayList, zk2 zk2Var) {
        super(app, zp2Var, g33Var, j60Var, true, qk2Var == null ? App.X1(xz1.K5) : qk2Var.k());
        this.U = z;
        this.V = qk2Var;
        this.W = arrayList;
        this.X = zk2Var;
    }

    @Override // defpackage.fn1
    public ArrayList R() {
        ArrayList arrayListC;
        ArrayList arrayList = new ArrayList();
        if (this.U) {
            zk2 zk2Var = this.X;
            if (zk2Var.c.d != null) {
                arrayList.add(new n22(this, zk2Var));
            }
        }
        qk2 qk2Var = this.V;
        if (qk2Var == null) {
            arrayListC = this.X.c.a.h();
        } else {
            ArrayList arrayList2 = this.W;
            arrayListC = arrayList2 != null ? arrayList2 : qk2Var.c();
        }
        int size = arrayListC.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListC.get(i);
            i++;
            arrayList.add(new sk2(this, (qk2) ((il2) obj), this.X));
        }
        new a(this, arrayList).start();
        return arrayList;
    }

    public boolean a(boolean z) {
        return true;
    }
}
