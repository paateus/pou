package defpackage;

import android.graphics.Bitmap;
import java.util.ArrayList;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class gi1 extends fn1 {
    public ut1 U;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a extends Thread {
        public final /* synthetic */ ArrayList a;
        public final /* synthetic */ gi1 b;

        public a(gi1 gi1Var, ArrayList arrayList) {
            this.a = arrayList;
            this.b = gi1Var;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            zp2 zp2VarK = this.b.b.K();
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
            ut1 ut1Var = new ut1(this.b.a, zp2VarK);
            ut1Var.W();
            ut1Var.a0((mm) zp2VarK.N.i(1));
            ut1Var.V.m((ld0) zp2VarK.O.i(1));
            ut1Var.g0(0.5f);
            Bitmap bitmapG = ut1Var.g();
            ArrayList arrayList = this.a;
            int size = arrayList.size();
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                l60 l60Var = (l60) obj;
                if (l60Var instanceof ei1) {
                    ((ei1) l60Var).f(bitmapG, 0.5f);
                }
            }
        }
    }

    public gi1(App app, zp2 zp2Var, g33 g33Var, j60 j60Var, ut1 ut1Var) {
        super(app, zp2Var, g33Var, j60Var, true, app.getString(xz1.j3));
        this.U = ut1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ArrayList R() {
        ArrayList arrayList = new ArrayList();
        if (this.b.b0.d != null) {
            arrayList.add(new g22(this, this.U));
        }
        ArrayList arrayListL = this.b.b0.l();
        int size = arrayListL.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListL.get(i);
            i++;
            arrayList.add(new ei1(this, (j2) obj, this.U));
        }
        if (this.e instanceof m42) {
            arrayList.add(new qj1(this, this.U));
        }
        new a(this, arrayList).start();
        return arrayList;
    }
}
