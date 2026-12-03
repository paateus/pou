package defpackage;

import java.util.ArrayList;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class sq extends fn1 {
    public fq U;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a extends Thread {
        public final /* synthetic */ ArrayList a;
        public final /* synthetic */ sq b;

        public a(sq sqVar, ArrayList arrayList) {
            this.a = arrayList;
            this.b = sqVar;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            ArrayList arrayList = this.a;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((rq) ((l60) obj)).f();
            }
        }
    }

    public sq(App app, zp2 zp2Var, g33 g33Var, j60 j60Var, fq fqVar) {
        super(app, zp2Var, g33Var, j60Var, true, app.getString(xz1.z5));
        this.U = fqVar;
    }

    @Override // defpackage.fn1
    public ArrayList R() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayListI = ((j60) this).b.l0.a.i();
        int size = arrayListI.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListI.get(i);
            i++;
            arrayList.add(new rq(this, (h2) ((j60) this).b.l0.h((jl2) obj), this.U));
        }
        new a(this, arrayList).start();
        return arrayList;
    }

    public boolean a(boolean z) {
        return true;
    }
}
