package defpackage;

import java.util.ArrayList;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class d72 extends fn1 {
    public ArrayList U;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a implements m32 {
        public final /* synthetic */ ArrayList a;
        public final /* synthetic */ d72 b;

        public a(d72 d72Var, ArrayList arrayList) {
            this.a = arrayList;
            this.b = d72Var;
        }

        public void q0() {
            ArrayList arrayList = this.a;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                l60 l60Var = (l60) obj;
                if (l60Var instanceof f72) {
                    ((f72) l60Var).f();
                }
            }
        }
    }

    public d72(App app, zp2 zp2Var, g33 g33Var, j60 j60Var, String str, ArrayList arrayList) {
        super(app, zp2Var, g33Var, j60Var, true, app.b2(str), false);
        this.U = arrayList;
    }

    public ArrayList R() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.U;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            arrayList.add(new f72(this, (y13) obj));
        }
        n23.H(new a(this, arrayList));
        return arrayList;
    }

    public boolean a(boolean z) {
        return true;
    }
}
