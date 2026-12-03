package defpackage;

import java.util.ArrayList;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class q62 extends fn1 {
    public int U;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a extends Thread {
        public final /* synthetic */ ArrayList a;
        public final /* synthetic */ q62 b;

        public a(q62 q62Var, ArrayList arrayList) {
            this.a = arrayList;
            this.b = q62Var;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            ArrayList arrayList = this.a;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                l60 l60Var = (l60) obj;
                if (l60Var instanceof s62) {
                    ((s62) l60Var).f();
                }
            }
        }
    }

    public q62(App app, zp2 zp2Var, zn1 zn1Var, j60 j60Var, int i) {
        super(app, zp2Var, zn1Var, j60Var, true, app.b2(p62.m(i)));
        this.U = i;
    }

    @Override // defpackage.fn1
    public ArrayList R() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayListG = ((j60) this).b.c0.g(this.U);
        int size = arrayListG.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListG.get(i);
            i++;
            arrayList.add(new s62(this, (p62) ((gl2) obj)));
        }
        if (this.U == 1) {
            arrayList.add(new r62(this, 2));
        }
        new a(this, arrayList).start();
        return arrayList;
    }

    public boolean a(boolean z) {
        return true;
    }
}
