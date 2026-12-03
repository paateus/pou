package defpackage;

import android.graphics.Bitmap;
import java.util.ArrayList;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class ij1 extends fn1 {
    public hj1 U;
    public tj1 V;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a extends Thread {
        public final /* synthetic */ ArrayList a;
        public final /* synthetic */ ij1 b;

        public a(ij1 ij1Var, ArrayList arrayList) {
            this.a = arrayList;
            this.b = ij1Var;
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
            ut1Var.g0(0.48f);
            Bitmap bitmapG = ut1Var.g();
            ArrayList arrayList = this.a;
            int size = arrayList.size();
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                l60 l60Var = (l60) obj;
                if (l60Var instanceof mj1) {
                    ((mj1) l60Var).f(bitmapG, 0.48f);
                }
            }
        }
    }

    public ij1(App app, zp2 zp2Var, g33 g33Var, j60 j60Var, hj1 hj1Var, tj1 tj1Var) {
        super(app, zp2Var, g33Var, j60Var, true, hj1Var.j());
        this.U = hj1Var;
        this.V = tj1Var;
    }

    @Override // defpackage.fn1
    public ArrayList R() {
        ArrayList arrayList = new ArrayList();
        this.V.a = new ArrayList();
        ArrayList arrayListB = this.U.b();
        int size = arrayListB.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListB.get(i);
            i++;
            j2 j2VarH = this.V.c.h((jl2) obj);
            this.V.a.add(j2VarH);
            arrayList.add(new mj1(this, (lj1) j2VarH, this.V));
        }
        new a(this, arrayList).start();
        return arrayList;
    }

    public boolean a(boolean z) {
        return true;
    }

    public void o() {
        super/*j60*/.o();
        if (((j60) this).i) {
            ArrayList arrayList = this.F;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((mj1) ((l60) obj)).g();
            }
        }
    }
}
