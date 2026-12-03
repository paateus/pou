package defpackage;

import java.util.ArrayList;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class di1 extends fn1 {
    public ut1 U;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a extends Thread {
        public final /* synthetic */ ArrayList a;
        public final /* synthetic */ di1 b;

        public a(di1 di1Var, ArrayList arrayList) {
            this.a = arrayList;
            this.b = di1Var;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            int size = this.a.size();
            for (int i = 0; i < size; i++) {
                l60 l60Var = (l60) this.a.get(i);
                if (l60Var instanceof bi1) {
                    ((bi1) l60Var).f();
                }
            }
        }
    }

    public di1(App app, zp2 zp2Var, g33 g33Var, j60 j60Var, ut1 ut1Var) {
        super(app, zp2Var, g33Var, j60Var, true, app.getString(xz1.i3));
        this.U = ut1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ArrayList R() {
        ArrayList arrayList = new ArrayList();
        if (this.b.T.b != null) {
            arrayList.add(new f22(this, this.U));
        }
        ArrayList arrayListR = this.b.T.r();
        int size = arrayListR.size();
        for (int i = 0; i < size; i++) {
            arrayList.add(new bi1(this, (rf1) arrayListR.get(i), this.U));
        }
        if (this.e instanceof m42) {
            arrayList.add(new zf1(this, this.U));
        }
        new a(this, arrayList).start();
        return arrayList;
    }
}
