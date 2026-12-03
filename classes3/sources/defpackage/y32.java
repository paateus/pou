package defpackage;

import java.util.ArrayList;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class y32 extends fn1 {
    public int U;
    public int V;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a extends Thread {
        public final /* synthetic */ ArrayList a;
        public final /* synthetic */ y32 b;

        public a(y32 y32Var, ArrayList arrayList) {
            this.a = arrayList;
            this.b = y32Var;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            ArrayList arrayList = this.a;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((a42) ((l60) obj)).g();
            }
        }
    }

    public y32(App app, zp2 zp2Var, zn1 zn1Var, j60 j60Var, int i, int i2) {
        super(app, zp2Var, zn1Var, j60Var, true, App.Y1(x32.m(i)));
        this.U = i;
        this.V = i2;
    }

    @Override // defpackage.fn1
    public ArrayList R() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayListG = ((j60) this).b.d0.g(this.V + this.U);
        int size = arrayListG.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListG.get(i);
            i++;
            arrayList.add(new a42(this, (x32) ((gl2) obj)));
        }
        new a(this, arrayList).start();
        return arrayList;
    }

    public boolean a(boolean z) {
        return true;
    }
}
