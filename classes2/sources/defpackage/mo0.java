package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class mo0 extends fn1 {
    public do0 U;
    public ArrayList V;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a implements m32 {
        public final /* synthetic */ ArrayList a;
        public final /* synthetic */ mo0 b;

        public a(mo0 mo0Var, ArrayList arrayList) {
            this.a = arrayList;
            this.b = mo0Var;
        }

        public void q0() {
            ArrayList arrayList = this.a;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                l60 l60Var = (l60) obj;
                if (l60Var instanceof ko0) {
                    ((ko0) l60Var).l();
                }
            }
        }
    }

    public mo0(App app, zp2 zp2Var, g33 g33Var, j60 j60Var, do0 do0Var, ArrayList arrayList) {
        super(app, zp2Var, g33Var, j60Var, true, do0Var.v().w(), false);
        this.U = do0Var;
        this.V = arrayList;
    }

    public ArrayList R() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new gk1(this, this.U));
        Iterator it = this.V.iterator();
        while (it.hasNext()) {
            arrayList.add(new ko0(this, (io0) it.next()));
        }
        n23.H(new a(this, arrayList));
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean q(float f, float f2) {
        if (this.f == null && E().k(f, f2, false)) {
            g33 g33Var = this.e;
            if (!(g33Var instanceof m42) && !(g33Var instanceof zn1)) {
                this.f = this.U.v().s(this.a, this.b, this.e, this.U, null);
            }
        }
        return super.q(f, f2);
    }
}
