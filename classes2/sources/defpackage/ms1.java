package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class ms1 {
    public static final void a(int i, int i2, y82 y82Var) {
        y82Var.getClass();
        ArrayList arrayList = new ArrayList();
        int i3 = (~i) & i2;
        for (int i4 = 0; i4 < 32; i4++) {
            if ((i3 & 1) != 0) {
                arrayList.add(y82Var.f(i4));
            }
            i3 >>>= 1;
        }
        throw new ke1(arrayList, y82Var.a());
    }
}
