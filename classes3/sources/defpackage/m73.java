package defpackage;

import java.util.ArrayList;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class m73 extends fn1 {
    public l73 U;
    public x73 V;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a extends Thread {
        public final /* synthetic */ ArrayList a;
        public final /* synthetic */ m73 b;

        public a(m73 m73Var, ArrayList arrayList) {
            this.a = arrayList;
            this.b = m73Var;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            ArrayList arrayList = this.a;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((q73) ((l60) obj)).f();
            }
        }
    }

    public m73(App app, zp2 zp2Var, g33 g33Var, j60 j60Var, l73 l73Var, x73 x73Var) {
        super(app, zp2Var, g33Var, j60Var, true, l73Var.i());
        this.U = l73Var;
        this.V = x73Var;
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
            arrayList.add(new q73(this, (p73) j2VarH, this.V));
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
                ((q73) ((l60) obj)).g();
            }
        }
    }
}
