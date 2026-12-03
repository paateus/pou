package defpackage;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class e62 implements g81, Serializable {
    public static final a d = new a(null);
    public static final AtomicReferenceFieldUpdater e = AtomicReferenceFieldUpdater.newUpdater(e62.class, Object.class, "b");
    public volatile lm0 a;
    public volatile Object b;
    public final Object c;

    public e62(lm0 lm0Var) {
        lm0Var.getClass();
        this.a = lm0Var;
        qz2 qz2Var = qz2.a;
        this.b = qz2Var;
        this.c = qz2Var;
    }

    private final void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization is supported via proxy only");
    }

    private final Object writeReplace() {
        return new ry0(getValue());
    }

    public Object getValue() {
        Object obj = this.b;
        qz2 qz2Var = qz2.a;
        if (obj != qz2Var) {
            return obj;
        }
        lm0 lm0Var = this.a;
        if (lm0Var != null) {
            Object objInvoke = lm0Var.invoke();
            if (i0.a(e, this, qz2Var, objInvoke)) {
                this.a = null;
                return objInvoke;
            }
        }
        return this.b;
    }

    public boolean isInitialized() {
        return this.b != qz2.a;
    }

    public String toString() {
        return isInitialized() ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a {
        public /* synthetic */ a(d50 d50Var) {
            this();
        }

        public a() {
        }
    }
}
