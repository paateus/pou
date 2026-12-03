package defpackage;

import java.lang.reflect.Array;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class kj {
    public static final Object[] a(Object[] objArr, int i) throws NegativeArraySizeException {
        objArr.getClass();
        Object objNewInstance = Array.newInstance(objArr.getClass().getComponentType(), i);
        objNewInstance.getClass();
        return (Object[]) objNewInstance;
    }

    public static final void b(int i, int i2) {
        if (i <= i2) {
            return;
        }
        bs2.a("toIndex (", i, ") is greater than size (", i2);
    }
}
