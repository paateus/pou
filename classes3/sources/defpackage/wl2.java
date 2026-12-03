package defpackage;

import java.util.ArrayList;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class wl2 extends fn1 {
    public int U;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a extends Thread {
        public final /* synthetic */ ArrayList a;
        public final /* synthetic */ wl2 b;

        public a(wl2 wl2Var, ArrayList arrayList) {
            this.a = arrayList;
            this.b = wl2Var;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            ArrayList arrayList = this.a;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((xl2) ((l60) obj)).g();
            }
        }
    }

    public wl2(App app, zp2 zp2Var, g33 g33Var, j60 j60Var, int i) {
        super(app, zp2Var, g33Var, j60Var, true, app.b2(vl2.l(i)));
        this.U = i;
    }

    @Override // defpackage.fn1
    public ArrayList R() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayListG = ((j60) this).b.H.g(this.U);
        int size = arrayListG.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListG.get(i);
            i++;
            arrayList.add(new xl2(this, (vl2) ((gl2) obj)));
        }
        new a(this, arrayList).start();
        return arrayList;
    }

    public boolean a(boolean z) {
        return true;
    }
}
