package defpackage;

import java.util.ArrayList;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class iq1 extends fn1 {
    public ep1 U;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a extends Thread {
        public final /* synthetic */ ArrayList a;
        public final /* synthetic */ iq1 b;

        public a(iq1 iq1Var, ArrayList arrayList) {
            this.a = arrayList;
            this.b = iq1Var;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            ArrayList arrayList = this.a;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((gq1) ((l60) obj)).f();
            }
        }
    }

    public iq1(App app, zp2 zp2Var, g33 g33Var, j60 j60Var, ep1 ep1Var) {
        super(app, zp2Var, g33Var, j60Var, true, app.getString(xz1.w5));
        this.U = ep1Var;
    }

    @Override // defpackage.fn1
    public ArrayList R() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayListI = ((j60) this).b.m0.a.i();
        int size = arrayListI.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListI.get(i);
            i++;
            arrayList.add(new gq1(this, (fq1) ((j60) this).b.m0.h((jl2) obj), this.U));
        }
        new a(this, arrayList).start();
        return arrayList;
    }

    public boolean a(boolean z) {
        return true;
    }
}
