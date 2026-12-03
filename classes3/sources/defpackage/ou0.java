package defpackage;

import defpackage.uo;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public final class ou0 {
    public static final a d = new a(null);
    public static final uo e;
    public static final uo f;
    public static final uo g;
    public static final uo h;
    public static final uo i;
    public static final uo j;
    public final uo a;
    public final uo b;
    public final int c;

    static {
        uo.a aVar = uo.d;
        e = aVar.d(":");
        f = aVar.d(":status");
        g = aVar.d(":method");
        h = aVar.d(":path");
        i = aVar.d(":scheme");
        j = aVar.d(":authority");
    }

    public ou0(uo uoVar, uo uoVar2) {
        uoVar.getClass();
        uoVar2.getClass();
        this.a = uoVar;
        this.b = uoVar2;
        this.c = uoVar.B() + 32 + uoVar2.B();
    }

    public final uo a() {
        return this.a;
    }

    public final uo b() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ou0)) {
            return false;
        }
        ou0 ou0Var = (ou0) obj;
        return vz0.a(this.a, ou0Var.a) && vz0.a(this.b, ou0Var.b);
    }

    public int hashCode() {
        return (this.a.hashCode() * 31) + this.b.hashCode();
    }

    public String toString() {
        return this.a.E() + ": " + this.b.E();
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a {
        public /* synthetic */ a(d50 d50Var) {
            this();
        }

        public a() {
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ou0(String str, String str2) {
        str.getClass();
        str2.getClass();
        uo.a aVar = uo.d;
        this(aVar.d(str), aVar.d(str2));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ou0(uo uoVar, String str) {
        this(uoVar, uo.d.d(str));
        uoVar.getClass();
        str.getClass();
    }
}
