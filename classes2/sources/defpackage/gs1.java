package defpackage;

import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class gs1 {
    public static final Object a(Class cls) {
        try {
            Field declaredField = cls.getDeclaredField("Companion");
            declaredField.setAccessible(true);
            return declaredField.get(null);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static final y61 b(l61 l61Var) {
        l61Var.getClass();
        return c(l61Var, new y61[0]);
    }

    public static final y61 c(l61 l61Var, y61... y61VarArr) {
        l61Var.getClass();
        y61VarArr.getClass();
        return d(w41.a(l61Var), (y61[]) Arrays.copyOf(y61VarArr, y61VarArr.length));
    }

    public static final y61 d(Class cls, y61... y61VarArr) throws IllegalAccessException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Object obj;
        Field field;
        y61 y61VarG;
        cls.getClass();
        y61VarArr.getClass();
        if (cls.isEnum() && j(cls)) {
            return e(cls);
        }
        if (cls.isInterface() && (y61VarG = g(cls)) != null) {
            return y61VarG;
        }
        y61 y61VarH = h(cls, (y61[]) Arrays.copyOf(y61VarArr, y61VarArr.length));
        if (y61VarH != null) {
            return y61VarH;
        }
        y61 y61VarF = f(cls);
        if (y61VarF != null) {
            return y61VarF;
        }
        try {
            Class<?>[] declaredClasses = cls.getDeclaredClasses();
            declaredClasses.getClass();
            int length = declaredClasses.length;
            int i = 0;
            Class<?> cls2 = null;
            boolean z = false;
            while (true) {
                if (i < length) {
                    Class<?> cls3 = declaredClasses[i];
                    if (vz0.a(cls3.getSimpleName(), "$serializer")) {
                        if (z) {
                            break;
                        }
                        z = true;
                        cls2 = cls3;
                    }
                    i++;
                } else if (!z) {
                }
            }
            cls2 = null;
            obj = (cls2 == null || (field = cls2.getField("INSTANCE")) == null) ? null : field.get(null);
        } catch (NoSuchFieldException unused) {
        }
        y61 y61Var = obj instanceof y61 ? (y61) obj : null;
        if (y61Var != null) {
            return y61Var;
        }
        if (k(cls)) {
            return new ys1(w41.c(cls));
        }
        return null;
    }

    public static final y61 e(Class cls) {
        Object[] enumConstants = cls.getEnumConstants();
        String canonicalName = cls.getCanonicalName();
        canonicalName.getClass();
        enumConstants.getClass();
        return new mc0(canonicalName, (Enum[]) enumConstants);
    }

    public static final y61 f(Class cls) throws IllegalAccessException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Field[] declaredFields = cls.getDeclaredFields();
        declaredFields.getClass();
        int length = declaredFields.length;
        int i = 0;
        Field field = null;
        int i2 = 0;
        boolean z = false;
        while (true) {
            if (i2 >= length) {
                if (!z) {
                    break;
                }
            } else {
                Field field2 = declaredFields[i2];
                if (vz0.a(field2.getName(), "INSTANCE") && vz0.a(field2.getType(), cls) && Modifier.isStatic(field2.getModifiers())) {
                    if (z) {
                        break;
                    }
                    z = true;
                    field = field2;
                }
                i2++;
            }
        }
        field = null;
        if (field == null) {
            return null;
        }
        Object obj = field.get(null);
        Method[] methods = cls.getMethods();
        methods.getClass();
        int length2 = methods.length;
        Method method = null;
        boolean z2 = false;
        while (true) {
            if (i >= length2) {
                if (!z2) {
                    break;
                }
            } else {
                Method method2 = methods[i];
                if (vz0.a(method2.getName(), "serializer")) {
                    Class<?>[] parameterTypes = method2.getParameterTypes();
                    parameterTypes.getClass();
                    if (parameterTypes.length == 0 && vz0.a(method2.getReturnType(), y61.class)) {
                        if (z2) {
                            break;
                        }
                        method = method2;
                        z2 = true;
                    }
                }
                i++;
            }
        }
        method = null;
        if (method == null) {
            return null;
        }
        Object objInvoke = method.invoke(obj, null);
        if (objInvoke instanceof y61) {
            return (y61) objInvoke;
        }
        return null;
    }

    public static final y61 g(Class cls) {
        i92 i92Var = (i92) cls.getAnnotation(i92.class);
        if (i92Var == null || vz0.a(g12.b(i92Var.with()), g12.b(ys1.class))) {
            return new ys1(w41.c(cls));
        }
        return null;
    }

    public static final y61 h(Class cls, y61... y61VarArr) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Class[] clsArr;
        Object objA = a(cls);
        if (objA == null) {
            return null;
        }
        try {
            if (y61VarArr.length == 0) {
                clsArr = new Class[0];
            } else {
                int length = y61VarArr.length;
                Class[] clsArr2 = new Class[length];
                for (int i = 0; i < length; i++) {
                    clsArr2[i] = y61.class;
                }
                clsArr = clsArr2;
            }
            Object objInvoke = objA.getClass().getDeclaredMethod("serializer", (Class[]) Arrays.copyOf(clsArr, clsArr.length)).invoke(objA, Arrays.copyOf(y61VarArr, y61VarArr.length));
            if (objInvoke instanceof y61) {
                return (y61) objInvoke;
            }
            return null;
        } catch (NoSuchMethodException unused) {
            return null;
        } catch (InvocationTargetException e) {
            Throwable cause = e.getCause();
            if (cause == null) {
                throw e;
            }
            String message = cause.getMessage();
            if (message == null) {
                message = e.getMessage();
            }
            throw new InvocationTargetException(cause, message);
        }
    }

    public static final boolean i(Object obj, l61 l61Var) {
        obj.getClass();
        l61Var.getClass();
        return w41.b(l61Var).isInstance(obj);
    }

    public static final boolean j(Class cls) {
        return cls.getAnnotation(i92.class) == null && cls.getAnnotation(vs1.class) == null;
    }

    public static final boolean k(Class cls) {
        if (cls.getAnnotation(vs1.class) != null) {
            return true;
        }
        i92 i92Var = (i92) cls.getAnnotation(i92.class);
        return i92Var != null && vz0.a(g12.b(i92Var.with()), g12.b(ys1.class));
    }

    public static final boolean l(l61 l61Var) {
        l61Var.getClass();
        return w41.a(l61Var).isArray();
    }

    public static final Void m(l61 l61Var) {
        l61Var.getClass();
        js1.d(l61Var);
        throw new l71();
    }

    public static final Object[] n(ArrayList arrayList, l61 l61Var) throws NegativeArraySizeException {
        arrayList.getClass();
        l61Var.getClass();
        Object objNewInstance = Array.newInstance((Class<?>) w41.a(l61Var), arrayList.size());
        objNewInstance.getClass();
        Object[] array = arrayList.toArray((Object[]) objNewInstance);
        array.getClass();
        return array;
    }
}
