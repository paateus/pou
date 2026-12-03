package defpackage;

import android.util.SparseArray;
import java.util.ArrayList;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class s73 extends fn1 {
    public boolean U;
    public l73 V;
    public ArrayList W;
    public x73 X;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a extends Thread {
        public final /* synthetic */ ArrayList a;
        public final /* synthetic */ s73 b;

        public a(s73 s73Var, ArrayList arrayList) {
            this.a = arrayList;
            this.b = s73Var;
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
                if (l60Var instanceof n73) {
                    ((n73) l60Var).h(sparseArray, sparseArray2);
                }
            }
        }
    }

    public s73(App app, zp2 zp2Var, g33 g33Var, j60 j60Var, boolean z, l73 l73Var, ArrayList arrayList, x73 x73Var) {
        super(app, zp2Var, g33Var, j60Var, true, l73Var == null ? App.Y1("wigs") : l73Var.i());
        this.U = z;
        this.V = l73Var;
        this.W = arrayList;
        this.X = x73Var;
    }

    @Override // defpackage.fn1
    public ArrayList R() {
        ArrayList arrayListC;
        ArrayList arrayList = new ArrayList();
        if (this.U) {
            x73 x73Var = this.X;
            if (x73Var.c.d != null) {
                arrayList.add(new p22(this, x73Var));
            }
        }
        l73 l73Var = this.V;
        if (l73Var == null) {
            arrayListC = this.X.c.a.h();
        } else {
            ArrayList arrayList2 = this.W;
            arrayListC = arrayList2 != null ? arrayList2 : l73Var.c();
        }
        int size = arrayListC.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListC.get(i);
            i++;
            arrayList.add(new n73(this, (l73) ((il2) obj), this.X));
        }
        new a(this, arrayList).start();
        return arrayList;
    }

    public boolean a(boolean z) {
        return true;
    }
}
