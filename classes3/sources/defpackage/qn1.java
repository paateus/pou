package defpackage;

import java.util.ArrayList;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class qn1 extends fn1 {
    public boolean U;
    public jn1 V;
    public ArrayList W;
    public ut1 X;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a extends Thread {
        public final /* synthetic */ ArrayList a;
        public final /* synthetic */ qn1 b;

        public a(qn1 qn1Var, ArrayList arrayList) {
            this.a = arrayList;
            this.b = qn1Var;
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
            ut1Var.V.m((ld0) zp2VarK.O.i(1));
            ut1Var.g0(0.3f);
            ArrayList arrayList = this.a;
            int size = arrayList.size();
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                l60 l60Var = (l60) obj;
                if (l60Var instanceof ln1) {
                    ((ln1) l60Var).h(ut1Var);
                }
            }
        }
    }

    public qn1(App app, zp2 zp2Var, g33 g33Var, j60 j60Var, boolean z, jn1 jn1Var, ArrayList arrayList, ut1 ut1Var) {
        super(app, zp2Var, g33Var, j60Var, true, jn1Var == null ? App.X1(xz1.V3) : jn1Var.n());
        this.U = z;
        this.V = jn1Var;
        this.W = arrayList;
        this.X = ut1Var;
    }

    @Override // defpackage.fn1
    public ArrayList R() {
        ArrayList arrayListC;
        ArrayList arrayList = new ArrayList();
        if (this.U && ((j60) this).b.W.d != null) {
            arrayList.add(new m22(this, this.X));
        }
        jn1 jn1Var = this.V;
        if (jn1Var == null) {
            arrayListC = ((j60) this).b.W.a.h();
        } else {
            ArrayList arrayList2 = this.W;
            arrayListC = arrayList2 != null ? arrayList2 : jn1Var.c();
        }
        int size = arrayListC.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListC.get(i);
            i++;
            il2 il2Var = (il2) obj;
            if (!il2Var.d()) {
                arrayList.add(new ln1(this, (jn1) il2Var, this.X));
            }
        }
        new a(this, arrayList).start();
        return arrayList;
    }

    public boolean a(boolean z) {
        return true;
    }
}
