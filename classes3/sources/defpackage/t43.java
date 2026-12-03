package defpackage;

import java.util.ArrayList;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class t43 extends fn1 {
    public int U;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a extends Thread {
        public final /* synthetic */ ArrayList a;
        public final /* synthetic */ t43 b;

        public a(t43 t43Var, ArrayList arrayList) {
            this.a = arrayList;
            this.b = t43Var;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            ArrayList arrayList = this.a;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((v43) ((l60) obj)).g();
            }
        }
    }

    public t43(App app, zp2 zp2Var, g33 g33Var, j60 j60Var, int i) {
        super(app, zp2Var, g33Var, j60Var, true, app.b2(s43.l(i)));
        this.U = i;
    }

    @Override // defpackage.fn1
    public ArrayList R() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayListG = ((j60) this).b.E.g(this.U);
        try {
            int size = arrayListG.size();
            for (int i = 0; i < size; i++) {
                arrayList.add(new v43(this, (s43) arrayListG.get(i)));
            }
            new a(this, arrayList).start();
            return arrayList;
        } catch (OutOfMemoryError unused) {
            ((j60) this).a.e4("Oups, not enough memory! Try again");
            ((j60) this).e.j();
            return arrayList;
        }
    }

    public boolean a(boolean z) {
        return true;
    }
}
