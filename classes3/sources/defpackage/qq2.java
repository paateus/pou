package defpackage;

import android.util.SparseArray;
import java.util.ArrayList;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class qq2 extends fn1 {
    public boolean U;
    public jq2 V;
    public ArrayList W;
    public vq2 X;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a extends Thread {
        public final /* synthetic */ ArrayList a;
        public final /* synthetic */ qq2 b;

        public a(qq2 qq2Var, ArrayList arrayList) {
            this.a = arrayList;
            this.b = qq2Var;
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
                if (l60Var instanceof lq2) {
                    ((lq2) l60Var).h(sparseArray, sparseArray2);
                }
            }
        }
    }

    public qq2(App app, zp2 zp2Var, g33 g33Var, j60 j60Var, boolean z, jq2 jq2Var, ArrayList arrayList, vq2 vq2Var) {
        super(app, zp2Var, g33Var, j60Var, true, jq2Var == null ? App.Y1("stickers") : jq2Var.j());
        this.U = z;
        this.V = jq2Var;
        this.W = arrayList;
        this.X = vq2Var;
    }

    @Override // defpackage.fn1
    public ArrayList R() {
        ArrayList arrayListC;
        ArrayList arrayList = new ArrayList();
        if (this.U) {
            vq2 vq2Var = this.X;
            if (vq2Var.c.d != null) {
                arrayList.add(new o22(this, vq2Var));
            }
        }
        jq2 jq2Var = this.V;
        if (jq2Var == null) {
            arrayListC = this.X.c.a.h();
        } else {
            ArrayList arrayList2 = this.W;
            arrayListC = arrayList2 != null ? arrayList2 : jq2Var.c();
        }
        int size = arrayListC.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListC.get(i);
            i++;
            arrayList.add(new lq2(this, (jq2) ((il2) obj), this.X));
        }
        new a(this, arrayList).start();
        return arrayList;
    }

    public boolean a(boolean z) {
        return true;
    }
}
