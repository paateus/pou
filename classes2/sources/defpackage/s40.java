package defpackage;

import java.lang.reflect.Field;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class s40 {
    public static final void a(int i, int i2) {
        if (i2 <= i) {
            return;
        }
        throw new IllegalStateException(("Debug metadata version mismatch. Expected: " + i + ", got " + i2 + ". Please update the Kotlin standard library.").toString());
    }

    public static final r40 b(ok okVar) {
        return (r40) okVar.getClass().getAnnotation(r40.class);
    }

    public static final int c(ok okVar) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        try {
            Field declaredField = okVar.getClass().getDeclaredField("label");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(okVar);
            Integer num = obj instanceof Integer ? (Integer) obj : null;
            return (num != null ? num.intValue() : 0) - 1;
        } catch (Exception unused) {
            return -1;
        }
    }

    public static final StackTraceElement d(ok okVar) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        String strC;
        okVar.getClass();
        r40 r40VarB = b(okVar);
        if (r40VarB == null) {
            return null;
        }
        a(1, r40VarB.v());
        int iC = c(okVar);
        int i = iC < 0 ? -1 : r40VarB.l()[iC];
        String strB = se1.a.b(okVar);
        if (strB == null) {
            strC = r40VarB.c();
        } else {
            strC = strB + '/' + r40VarB.c();
        }
        return new StackTraceElement(strC, r40VarB.m(), r40VarB.f(), i);
    }
}
