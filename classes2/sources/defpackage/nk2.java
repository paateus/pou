package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class nk2 extends xq2 {
    public pt1 b;

    public nk2(pt1 pt1Var) {
        this.b = pt1Var;
    }

    public void x() {
        clear();
        pt1 pt1Var = this.b;
        int size = pt1Var.size();
        int i = 0;
        while (i < size) {
            Object obj = pt1Var.get(i);
            i++;
            nt1 nt1Var = (nt1) obj;
            int i2 = nt1Var.i();
            if (i2 > 0) {
                add(new ar2(nt1Var, i2));
            }
        }
    }
}
