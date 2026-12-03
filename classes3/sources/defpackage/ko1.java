package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class ko1 implements Comparable {
    public int a;
    public int b;

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(ko1 ko1Var) {
        int i = this.a;
        int i2 = ko1Var.a;
        if (i < i2) {
            return -1;
        }
        if (i == i2) {
            int i3 = this.b;
            int i4 = ko1Var.b;
            if (i3 < i4) {
                return -1;
            }
            if (i3 == i4) {
                return 0;
            }
        }
        return 1;
    }
}
