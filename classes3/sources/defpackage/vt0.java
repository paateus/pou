package defpackage;

import android.util.SparseArray;
import java.util.ArrayList;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class vt0 extends fn1 {
    public boolean U;
    public ot0 V;
    public ArrayList W;
    public au0 X;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a extends Thread {
        public final /* synthetic */ ArrayList a;
        public final /* synthetic */ vt0 b;

        public a(vt0 vt0Var, ArrayList arrayList) {
            this.a = arrayList;
            this.b = vt0Var;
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
                if (l60Var instanceof qt0) {
                    ((qt0) l60Var).h(sparseArray, sparseArray2);
                }
            }
        }
    }

    public vt0(App app, zp2 zp2Var, g33 g33Var, j60 j60Var, boolean z, ot0 ot0Var, ArrayList arrayList, au0 au0Var) {
        super(app, zp2Var, g33Var, j60Var, true, ot0Var == null ? App.Y1("hats") : ot0Var.k());
        this.U = z;
        this.V = ot0Var;
        this.W = arrayList;
        this.X = au0Var;
    }

    @Override // defpackage.fn1
    public ArrayList R() {
        ArrayList arrayListC;
        ArrayList arrayList = new ArrayList();
        if (this.U) {
            au0 au0Var = this.X;
            if (au0Var.c.d != null) {
                arrayList.add(new r12(this, au0Var));
            }
        }
        ot0 ot0Var = this.V;
        if (ot0Var == null) {
            arrayListC = this.X.c.a.h();
        } else {
            ArrayList arrayList2 = this.W;
            arrayListC = arrayList2 != null ? arrayList2 : ot0Var.c();
        }
        int size = arrayListC.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListC.get(i);
            i++;
            arrayList.add(new qt0(this, (ot0) ((il2) obj), this.X));
        }
        new a(this, arrayList).start();
        return arrayList;
    }

    public boolean a(boolean z) {
        return true;
    }
}
