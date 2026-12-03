package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class ex {
    public final Object a;
    public final up b;
    public final cn0 c;
    public final Object d;
    public final Throwable e;

    public /* synthetic */ ex(Object obj, up upVar, cn0 cn0Var, Object obj2, Throwable th, int i, d50 d50Var) {
        this(obj, (i & 2) != 0 ? null : upVar, (i & 4) != 0 ? null : cn0Var, (i & 8) != 0 ? null : obj2, (i & 16) != 0 ? null : th);
    }

    public static /* synthetic */ ex b(ex exVar, Object obj, up upVar, cn0 cn0Var, Object obj2, Throwable th, int i, Object obj3) {
        if ((i & 1) != 0) {
            obj = exVar.a;
        }
        if ((i & 2) != 0) {
            upVar = exVar.b;
        }
        if ((i & 4) != 0) {
            cn0Var = exVar.c;
        }
        if ((i & 8) != 0) {
            obj2 = exVar.d;
        }
        if ((i & 16) != 0) {
            th = exVar.e;
        }
        Throwable th2 = th;
        cn0 cn0Var2 = cn0Var;
        return exVar.a(obj, upVar, cn0Var2, obj2, th2);
    }

    public final ex a(Object obj, up upVar, cn0 cn0Var, Object obj2, Throwable th) {
        return new ex(obj, upVar, cn0Var, obj2, th);
    }

    public final boolean c() {
        return this.e != null;
    }

    public final void d(zp zpVar, Throwable th) {
        up upVar = this.b;
        if (upVar != null) {
            zpVar.l(upVar, th);
        }
        cn0 cn0Var = this.c;
        if (cn0Var != null) {
            zpVar.m(cn0Var, th, this.a);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ex)) {
            return false;
        }
        ex exVar = (ex) obj;
        return vz0.a(this.a, exVar.a) && vz0.a(this.b, exVar.b) && vz0.a(this.c, exVar.c) && vz0.a(this.d, exVar.d) && vz0.a(this.e, exVar.e);
    }

    public int hashCode() {
        Object obj = this.a;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        up upVar = this.b;
        int iHashCode2 = (iHashCode + (upVar == null ? 0 : upVar.hashCode())) * 31;
        cn0 cn0Var = this.c;
        int iHashCode3 = (iHashCode2 + (cn0Var == null ? 0 : cn0Var.hashCode())) * 31;
        Object obj2 = this.d;
        int iHashCode4 = (iHashCode3 + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Throwable th = this.e;
        return iHashCode4 + (th != null ? th.hashCode() : 0);
    }

    public String toString() {
        return "CompletedContinuation(result=" + this.a + ", cancelHandler=" + this.b + ", onCancellation=" + this.c + ", idempotentResume=" + this.d + ", cancelCause=" + this.e + ')';
    }

    public ex(Object obj, up upVar, cn0 cn0Var, Object obj2, Throwable th) {
        this.a = obj;
        this.b = upVar;
        this.c = cn0Var;
        this.d = obj2;
        this.e = th;
    }
}
