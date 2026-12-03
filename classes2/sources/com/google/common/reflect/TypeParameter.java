package com.google.common.reflect;

import com.google.common.base.Preconditions;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@ElementTypesAreNonnullByDefault
/* loaded from: /content/classes2.dex */
public abstract class TypeParameter<T> extends TypeCapture<T> {
    public final TypeVariable a;

    public TypeParameter() {
        Type typeA = a();
        Preconditions.k(typeA instanceof TypeVariable, "%s should be a type variable.", typeA);
        this.a = (TypeVariable) typeA;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof TypeParameter) {
            return this.a.equals(((TypeParameter) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public String toString() {
        return this.a.toString();
    }
}
