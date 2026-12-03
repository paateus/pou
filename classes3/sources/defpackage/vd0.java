package defpackage;

import java.util.ArrayList;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class vd0 extends fn1 {
    public ud0 U;
    public de0 V;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a extends Thread {
        public final /* synthetic */ ArrayList a;
        public final /* synthetic */ vd0 b;

        public a(vd0 vd0Var, ArrayList arrayList) {
            this.a = arrayList;
            this.b = vd0Var;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            ArrayList arrayList = this.a;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((be0) ((l60) obj)).f();
            }
        }
    }

    public vd0(App app, zp2 zp2Var, g33 g33Var, j60 j60Var, ud0 ud0Var, de0 de0Var) {
        super(app, zp2Var, g33Var, j60Var, true, ud0Var.e());
        this.U = ud0Var;
        this.V = de0Var;
    }

    @Override // defpackage.fn1
    public ArrayList R() {
        ArrayList arrayList = new ArrayList();
        this.V.a = new ArrayList();
        ArrayList arrayListB = this.U.b();
        int size = arrayListB.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListB.get(i);
            i++;
            j2 j2VarH = this.V.e.h((jl2) obj);
            this.V.a.add(j2VarH);
            arrayList.add(new be0(this, (zd0) j2VarH, this.V));
        }
        new a(this, arrayList).start();
        return arrayList;
    }

    public boolean a(boolean z) {
        return true;
    }

    public void o() {
        super/*j60*/.o();
        if (((j60) this).i) {
            ArrayList arrayList = this.F;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((be0) ((l60) obj)).g();
            }
        }
    }
}
