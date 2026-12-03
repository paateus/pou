package defpackage;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class e13 implements g81, Serializable {
    public lm0 a;
    public Object b;

    public e13(lm0 lm0Var) {
        lm0Var.getClass();
        this.a = lm0Var;
        this.b = qz2.a;
    }

    private final void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization is supported via proxy only");
    }

    private final Object writeReplace() {
        return new ry0(getValue());
    }

    public Object getValue() {
        if (this.b == qz2.a) {
            lm0 lm0Var = this.a;
            lm0Var.getClass();
            this.b = lm0Var.invoke();
            this.a = null;
        }
        return this.b;
    }

    public boolean isInitialized() {
        return this.b != qz2.a;
    }

    public String toString() {
        return isInitialized() ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
