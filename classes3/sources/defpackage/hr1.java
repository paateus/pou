package defpackage;

import java.util.ArrayList;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class hr1 extends fn1 {
    public int U;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a extends Thread {
        public final /* synthetic */ ArrayList a;
        public final /* synthetic */ hr1 b;

        public a(hr1 hr1Var, ArrayList arrayList) {
            this.a = arrayList;
            this.b = hr1Var;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            ArrayList arrayList = this.a;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((jr1) ((l60) obj)).g();
            }
        }
    }

    public hr1(App app, zp2 zp2Var, zn1 zn1Var, j60 j60Var, int i) {
        super(app, zp2Var, zn1Var, j60Var, true, cr1.l(i));
        this.U = i;
    }

    @Override // defpackage.fn1
    public ArrayList R() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayListG = ((j60) this).b.M.g(this.U);
        int size = arrayListG.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListG.get(i);
            i++;
            arrayList.add(new jr1(this, (cr1) ((gl2) obj)));
        }
        new a(this, arrayList).start();
        return arrayList;
    }

    public boolean a(boolean z) {
        return true;
    }
}
