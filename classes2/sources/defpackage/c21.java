package defpackage;

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class c21 extends CancellationException {
    public final transient b21 a;

    public c21(String str, Throwable th, b21 b21Var) {
        super(str);
        this.a = b21Var;
        if (th != null) {
            initCause(th);
        }
    }

    public final b21 a() {
        b21 b21Var = this.a;
        return b21Var == null ? rk1.b : b21Var;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof c21)) {
            return false;
        }
        c21 c21Var = (c21) obj;
        return vz0.a(c21Var.getMessage(), getMessage()) && vz0.a(c21Var.a(), a()) && vz0.a(c21Var.getCause(), getCause());
    }

    @Override // java.lang.Throwable
    public Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    public int hashCode() {
        String message = getMessage();
        message.getClass();
        int iHashCode = message.hashCode() * 31;
        b21 b21VarA = a();
        int iHashCode2 = (iHashCode + (b21VarA != null ? b21VarA.hashCode() : 0)) * 31;
        Throwable cause = getCause();
        return iHashCode2 + (cause != null ? cause.hashCode() : 0);
    }

    @Override // java.lang.Throwable
    public String toString() {
        return super.toString() + "; job=" + a();
    }
}
