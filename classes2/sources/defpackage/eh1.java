package defpackage;

import java.util.ArrayList;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class eh1 extends fn1 {
    public ut1 U;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a extends Thread {
        public final /* synthetic */ ArrayList a;
        public final /* synthetic */ eh1 b;

        public a(eh1 eh1Var, ArrayList arrayList) {
            this.a = arrayList;
            this.b = eh1Var;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            int size = this.a.size();
            for (int i = 0; i < size; i++) {
                l60 l60Var = (l60) this.a.get(i);
                if (l60Var instanceof fh1) {
                    ((fh1) l60Var).f();
                }
            }
        }
    }

    public eh1(App app, zp2 zp2Var, g33 g33Var, j60 j60Var, ut1 ut1Var) {
        super(app, zp2Var, g33Var, j60Var, true, app.getString(xz1.a1));
        this.U = ut1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ArrayList R() {
        ArrayList arrayList = new ArrayList();
        if (this.b.S.d != null) {
            arrayList.add(new x12(this, this.U));
        }
        ArrayList arrayListL = this.b.S.l();
        int size = arrayListL.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListL.get(i);
            i++;
            arrayList.add(new fh1(this, (j2) obj, this.U));
        }
        if (this.e instanceof m42) {
            arrayList.add(new ge0(this, this.U));
        }
        new a(this, arrayList).start();
        return arrayList;
    }
}
