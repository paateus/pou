package defpackage;

import java.util.ArrayList;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class rr1 extends fn1 {
    public qr1 U;
    public zr1 V;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a extends Thread {
        public final /* synthetic */ ArrayList a;
        public final /* synthetic */ rr1 b;

        public a(rr1 rr1Var, ArrayList arrayList) {
            this.a = arrayList;
            this.b = rr1Var;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            ArrayList arrayList = this.a;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((vr1) ((l60) obj)).f();
            }
        }
    }

    public rr1(App app, zp2 zp2Var, g33 g33Var, j60 j60Var, qr1 qr1Var, zr1 zr1Var) {
        super(app, zp2Var, g33Var, j60Var, true, qr1Var.i());
        this.U = qr1Var;
        this.V = zr1Var;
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
            arrayList.add(new vr1(this, (ur1) j2VarH, this.V));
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
                ((vr1) ((l60) obj)).g();
            }
        }
    }
}
