package defpackage;

import android.graphics.Bitmap;
import android.util.SparseArray;
import java.util.ArrayList;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class oj1 extends fn1 {
    public boolean U;
    public hj1 V;
    public ArrayList W;
    public tj1 X;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a extends Thread {
        public final /* synthetic */ ArrayList a;
        public final /* synthetic */ oj1 b;

        public a(oj1 oj1Var, ArrayList arrayList) {
            this.a = arrayList;
            this.b = oj1Var;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            zp2 zp2VarK = ((j60) this.b).b.K();
            zp2VarK.j = 1.0f;
            zp2VarK.l = 0.0d;
            zp2VarK.v = 80.0d;
            int i = 0;
            zp2VarK.m = false;
            zp2VarK.y = false;
            zp2VarK.z = false;
            zp2VarK.q = false;
            zp2VarK.t = false;
            zp2VarK.w = true;
            ut1 ut1Var = new ut1(((j60) this.b).a, zp2VarK);
            ut1Var.W();
            ut1Var.a0((mm) zp2VarK.N.i(1));
            ut1Var.V.m((ld0) zp2VarK.O.i(1));
            ut1Var.g0(0.3f);
            Bitmap bitmapG = ut1Var.g();
            SparseArray sparseArray = new SparseArray();
            SparseArray sparseArray2 = new SparseArray();
            ArrayList arrayList = this.a;
            int size = arrayList.size();
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                l60 l60Var = (l60) obj;
                if (l60Var instanceof jj1) {
                    ((jj1) l60Var).h(bitmapG, 0.3f, sparseArray, sparseArray2);
                }
            }
        }
    }

    public oj1(App app, zp2 zp2Var, g33 g33Var, j60 j60Var, boolean z, hj1 hj1Var, ArrayList arrayList, tj1 tj1Var) {
        super(app, zp2Var, g33Var, j60Var, true, hj1Var == null ? App.X1(xz1.j3) : hj1Var.j());
        this.U = z;
        this.V = hj1Var;
        this.W = arrayList;
        this.X = tj1Var;
    }

    @Override // defpackage.fn1
    public ArrayList R() {
        ArrayList arrayListC;
        ArrayList arrayList = new ArrayList();
        if (this.U) {
            tj1 tj1Var = this.X;
            if (tj1Var.c.d != null) {
                arrayList.add(new l22(this, tj1Var));
            }
        }
        hj1 hj1Var = this.V;
        if (hj1Var == null) {
            arrayListC = this.X.c.a.h();
        } else {
            ArrayList arrayList2 = this.W;
            arrayListC = arrayList2 != null ? arrayList2 : hj1Var.c();
        }
        int size = arrayListC.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListC.get(i);
            i++;
            arrayList.add(new jj1(this, (hj1) ((il2) obj), this.X));
        }
        new a(this, arrayList).start();
        return arrayList;
    }

    public boolean a(boolean z) {
        return true;
    }
}
