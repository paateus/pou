package defpackage;

import java.util.ArrayList;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class wg1 extends fn1 {
    public ut1 U;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a extends Thread {
        public final /* synthetic */ ArrayList a;
        public final /* synthetic */ wg1 b;

        public a(wg1 wg1Var, ArrayList arrayList) {
            this.a = arrayList;
            this.b = wg1Var;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            int size = this.a.size();
            for (int i = 0; i < size; i++) {
                l60 l60Var = (l60) this.a.get(i);
                if (l60Var instanceof ug1) {
                    ((ug1) l60Var).f();
                }
            }
        }
    }

    public wg1(App app, zp2 zp2Var, g33 g33Var, j60 j60Var, ut1 ut1Var) {
        super(app, zp2Var, g33Var, j60Var, true, app.getString(xz1.q));
        this.U = ut1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ArrayList R() {
        ArrayList arrayList = new ArrayList();
        if (this.b.U.d != null) {
            arrayList.add(new w12(this, this.U));
        }
        ArrayList arrayListL = this.b.U.l();
        int size = arrayListL.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListL.get(i);
            i++;
            arrayList.add(new ug1(this, (j2) obj, this.U));
        }
        if (this.e instanceof m42) {
            arrayList.add(new ql(this, this.U));
        }
        new a(this, arrayList).start();
        return arrayList;
    }
}
