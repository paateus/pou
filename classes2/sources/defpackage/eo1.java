package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class eo1 implements mt {
    public final Class a;
    public final String b;

    public eo1(Class cls, String str) {
        cls.getClass();
        str.getClass();
        this.a = cls;
        this.b = str;
    }

    public boolean equals(Object obj) {
        return (obj instanceof eo1) && vz0.a(f(), ((eo1) obj).f());
    }

    @Override // defpackage.mt
    public Class f() {
        return this.a;
    }

    public int hashCode() {
        return f().hashCode();
    }

    public String toString() {
        return f() + " (Kotlin reflection is not available)";
    }
}
