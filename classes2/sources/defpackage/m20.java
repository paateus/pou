package defpackage;

import defpackage.a20;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class m20 extends h {
    public static final a c = new a(null);
    public final String b;

    public m20(String str) {
        super(c);
        this.b = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof m20) && vz0.a(this.b, ((m20) obj).b);
    }

    public int hashCode() {
        return this.b.hashCode();
    }

    public final String j() {
        return this.b;
    }

    public String toString() {
        return "CoroutineName(" + this.b + ')';
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a implements a20.c {
        public /* synthetic */ a(d50 d50Var) {
            this();
        }

        public a() {
        }
    }
}
