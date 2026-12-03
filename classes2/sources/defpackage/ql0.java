package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class ql0 extends p2 {
    public ij0 b;

    public ql0(ij0 ij0Var) {
        this.b = ij0Var;
    }

    public void w() {
        clear();
        Iterator it = this.b.l().iterator();
        while (it.hasNext()) {
            add(new n2((i2) it.next()));
        }
    }
}
