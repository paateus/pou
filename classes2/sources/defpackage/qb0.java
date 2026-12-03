package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class qb0 implements iy0 {
    public final boolean a;

    public qb0(boolean z) {
        this.a = z;
    }

    @Override // defpackage.iy0
    public pk1 b() {
        return null;
    }

    @Override // defpackage.iy0
    public boolean isActive() {
        return this.a;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Empty{");
        sb.append(isActive() ? "Active" : "New");
        sb.append('}');
        return sb.toString();
    }
}
