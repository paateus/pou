package defpackage;

import android.util.SparseArray;
import java.util.ArrayList;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class ee0 extends fn1 {
    public boolean U;
    public ud0 V;
    public ArrayList W;
    public de0 X;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a extends Thread {
        public final /* synthetic */ boolean a;
        public final /* synthetic */ ArrayList b;
        public final /* synthetic */ ee0 c;

        public a(ee0 ee0Var, boolean z, ArrayList arrayList) {
            this.a = z;
            this.b = arrayList;
            this.c = ee0Var;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            SparseArray sparseArray;
            SparseArray sparseArray2;
            if (this.a) {
                sparseArray = new SparseArray();
                sparseArray2 = new SparseArray();
            } else {
                sparseArray = null;
                sparseArray2 = null;
            }
            ArrayList arrayList = this.b;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                l60 l60Var = (l60) obj;
                if (l60Var instanceof wd0) {
                    ((wd0) l60Var).h(sparseArray, sparseArray2);
                } else if (l60Var instanceof ie0) {
                    ((ie0) l60Var).f();
                }
            }
        }
    }

    public ee0(App app, zp2 zp2Var, g33 g33Var, j60 j60Var, boolean z, ud0 ud0Var, ArrayList arrayList, de0 de0Var) {
        super(app, zp2Var, g33Var, j60Var, true, ud0Var == null ? App.X1(xz1.a1) : ud0Var.e());
        this.U = z;
        this.V = ud0Var;
        this.W = arrayList;
        this.X = de0Var;
    }

    @Override // defpackage.fn1
    public ArrayList R() {
        ArrayList arrayListC;
        ArrayList arrayList = new ArrayList();
        if (this.U) {
            de0 de0Var = this.X;
            if (de0Var.e.d != null) {
                arrayList.add(new n12(this, de0Var));
            }
        }
        ud0 ud0Var = this.V;
        if (ud0Var == null) {
            arrayListC = this.X.e.a.h();
        } else {
            ArrayList arrayList2 = this.W;
            arrayListC = arrayList2 != null ? arrayList2 : ud0Var.c();
        }
        int size = arrayListC.size();
        boolean z = false;
        int i = 0;
        while (i < size) {
            Object obj = arrayListC.get(i);
            i++;
            il2 il2Var = (il2) obj;
            if (il2Var instanceof he0) {
                arrayList.add(new ie0(this, (he0) il2Var, this.X));
            } else {
                if (!z) {
                    z = true;
                }
                arrayList.add(new wd0(this, (ud0) il2Var, this.X));
            }
        }
        new a(this, z, arrayList).start();
        return arrayList;
    }

    public boolean a(boolean z) {
        return true;
    }
}
