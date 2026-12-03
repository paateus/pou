package defpackage;

import android.util.SparseArray;
import java.util.ArrayList;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class as1 extends fn1 {
    public qr1 U;
    public ArrayList V;
    public zr1 W;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a extends Thread {
        public final /* synthetic */ ArrayList a;
        public final /* synthetic */ as1 b;

        public a(as1 as1Var, ArrayList arrayList) {
            this.a = arrayList;
            this.b = as1Var;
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
                if (l60Var instanceof sr1) {
                    ((sr1) l60Var).h(sparseArray, sparseArray2);
                }
            }
        }
    }

    public as1(App app, zp2 zp2Var, g33 g33Var, j60 j60Var, qr1 qr1Var, ArrayList arrayList, zr1 zr1Var) {
        super(app, zp2Var, g33Var, j60Var, true, qr1Var == null ? App.Y1("pillows") : qr1Var.i());
        this.U = qr1Var;
        this.V = arrayList;
        this.W = zr1Var;
    }

    @Override // defpackage.fn1
    public ArrayList R() {
        ArrayList arrayListC;
        ArrayList arrayList = new ArrayList();
        qr1 qr1Var = this.U;
        if (qr1Var == null) {
            arrayListC = this.W.c.a.h();
        } else {
            ArrayList arrayList2 = this.V;
            arrayListC = arrayList2 != null ? arrayList2 : qr1Var.c();
        }
        int size = arrayListC.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListC.get(i);
            i++;
            arrayList.add(new sr1(this, (qr1) ((il2) obj), this.W));
        }
        new a(this, arrayList).start();
        return arrayList;
    }

    public boolean a(boolean z) {
        return true;
    }
}
