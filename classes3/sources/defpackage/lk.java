package defpackage;

import java.util.ArrayList;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class lk extends fn1 {
    public ck U;
    public ArrayList V;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a extends Thread {
        public final /* synthetic */ ArrayList a;
        public final /* synthetic */ lk b;

        public a(lk lkVar, ArrayList arrayList) {
            this.a = arrayList;
            this.b = lkVar;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            ArrayList arrayList = this.a;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((ek) ((l60) obj)).h();
            }
        }
    }

    public lk(App app, zp2 zp2Var, g33 g33Var, j60 j60Var, ck ckVar, ArrayList arrayList) {
        super(app, zp2Var, g33Var, j60Var, true, ckVar != null ? ckVar.f() : app.getString(xz1.n));
        this.U = ckVar;
        this.V = arrayList;
    }

    @Override // defpackage.fn1
    public ArrayList R() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayListH = this.U != null ? this.V : ((j60) this).b.J.a.h();
        int size = arrayListH.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListH.get(i);
            i++;
            arrayList.add(new ek(this, (ck) ((il2) obj)));
        }
        new a(this, arrayList).start();
        return arrayList;
    }

    public boolean a(boolean z) {
        return true;
    }
}
