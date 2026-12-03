package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class v31 extends f41 {
    public final boolean c;
    public final String d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v31(Object obj, boolean z) {
        super(null);
        obj.getClass();
        this.c = z;
        this.d = obj.toString();
    }

    @Override // defpackage.f41
    public String d() {
        return this.d;
    }

    public boolean e() {
        return this.c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !vz0.a(g12.b(v31.class), g12.b(obj.getClass()))) {
            return false;
        }
        v31 v31Var = (v31) obj;
        return e() == v31Var.e() && vz0.a(d(), v31Var.d());
    }

    public int hashCode() {
        return (Boolean.hashCode(e()) * 31) + d().hashCode();
    }

    @Override // defpackage.f41
    public String toString() {
        if (!e()) {
            return d();
        }
        StringBuilder sb = new StringBuilder();
        mr2.c(sb, d());
        return sb.toString();
    }
}
