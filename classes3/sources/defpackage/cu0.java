package defpackage;

import java.util.ArrayList;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class cu0 extends fn1 {
    public bu0 U;
    public nu0 V;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a extends Thread {
        public final /* synthetic */ ArrayList a;
        public final /* synthetic */ cu0 b;

        public a(cu0 cu0Var, ArrayList arrayList) {
            this.a = arrayList;
            this.b = cu0Var;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            ArrayList arrayList = this.a;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((gu0) ((l60) obj)).f();
            }
        }
    }

    public cu0(App app, zp2 zp2Var, g33 g33Var, j60 j60Var, bu0 bu0Var, nu0 nu0Var) {
        super(app, zp2Var, g33Var, j60Var, true, bu0Var.j());
        this.U = bu0Var;
        this.V = nu0Var;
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
            j2 j2VarH = this.V.c.h((jl2) obj);
            this.V.a.add(j2VarH);
            arrayList.add(new gu0(this, (fu0) j2VarH, this.V));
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
                ((gu0) ((l60) obj)).g();
            }
        }
    }
}
