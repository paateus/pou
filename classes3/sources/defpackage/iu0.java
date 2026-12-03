package defpackage;

import android.util.SparseArray;
import java.util.ArrayList;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class iu0 extends fn1 {
    public boolean U;
    public bu0 V;
    public ArrayList W;
    public nu0 X;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a extends Thread {
        public final /* synthetic */ ArrayList a;
        public final /* synthetic */ iu0 b;

        public a(iu0 iu0Var, ArrayList arrayList) {
            this.a = arrayList;
            this.b = iu0Var;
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
                if (l60Var instanceof du0) {
                    ((du0) l60Var).h(sparseArray, sparseArray2);
                }
            }
        }
    }

    public iu0(App app, zp2 zp2Var, g33 g33Var, j60 j60Var, boolean z, bu0 bu0Var, ArrayList arrayList, nu0 nu0Var) {
        super(app, zp2Var, g33Var, j60Var, true, bu0Var == null ? App.Y1("headbands") : bu0Var.j());
        this.U = z;
        this.V = bu0Var;
        this.W = arrayList;
        this.X = nu0Var;
    }

    @Override // defpackage.fn1
    public ArrayList R() {
        ArrayList arrayListC;
        ArrayList arrayList = new ArrayList();
        if (this.U) {
            nu0 nu0Var = this.X;
            if (nu0Var.c.d != null) {
                arrayList.add(new s12(this, nu0Var));
            }
        }
        bu0 bu0Var = this.V;
        if (bu0Var == null) {
            arrayListC = this.X.c.a.h();
        } else {
            ArrayList arrayList2 = this.W;
            arrayListC = arrayList2 != null ? arrayList2 : bu0Var.c();
        }
        int size = arrayListC.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListC.get(i);
            i++;
            arrayList.add(new du0(this, (bu0) ((il2) obj), this.X));
        }
        new a(this, arrayList).start();
        return arrayList;
    }

    public boolean a(boolean z) {
        return true;
    }
}
