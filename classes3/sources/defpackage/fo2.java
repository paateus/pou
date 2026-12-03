package defpackage;

import java.util.ArrayList;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class fo2 extends fn1 {

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a implements pr2 {
        public final /* synthetic */ fn1 a;
        public final /* synthetic */ fo2 b;

        public a(fo2 fo2Var, fn1 fn1Var) {
            this.a = fn1Var;
            this.b = fo2Var;
        }

        public void a(ArrayList arrayList) {
            ArrayList arrayList2 = new ArrayList(arrayList.size());
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                arrayList2.add(new go2(this.a, arrayList, (String) obj));
            }
            this.b.N(arrayList2);
        }
    }

    public fo2(App app, zp2 zp2Var, g33 g33Var, j60 j60Var) {
        super(app, zp2Var, g33Var, j60Var, true, App.X1(xz1.m4), false);
    }

    @Override // defpackage.fn1
    public ArrayList R() {
        return new ArrayList();
    }

    public boolean a(boolean z) {
        return true;
    }

    public void o() {
        super/*j60*/.o();
        if (((j60) this).i) {
            return;
        }
        ((j60) this).a.a2(new a(this, this));
    }
}
