package defpackage;

import java.io.Serializable;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class pt2 implements g81, Serializable {
    public lm0 a;
    public volatile Object b;
    public final Object c;

    public pt2(lm0 lm0Var, Object obj) {
        lm0Var.getClass();
        this.a = lm0Var;
        this.b = qz2.a;
        this.c = obj == null ? this : obj;
    }

    private final Object writeReplace() {
        return new ry0(getValue());
    }

    public Object getValue() {
        Object objInvoke;
        Object obj = this.b;
        qz2 qz2Var = qz2.a;
        if (obj != qz2Var) {
            return obj;
        }
        synchronized (this.c) {
            objInvoke = this.b;
            if (objInvoke == qz2Var) {
                lm0 lm0Var = this.a;
                lm0Var.getClass();
                objInvoke = lm0Var.invoke();
                this.b = objInvoke;
                this.a = null;
            }
        }
        return objInvoke;
    }

    public boolean isInitialized() {
        return this.b != qz2.a;
    }

    public String toString() {
        return isInitialized() ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }

    public /* synthetic */ pt2(lm0 lm0Var, Object obj, int i, d50 d50Var) {
        this(lm0Var, (i & 2) != 0 ? null : obj);
    }
}
