package defpackage;

import com.unity3d.ads.metadata.MediationMetaData;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class se1 {
    public static final se1 a = new se1();
    public static final a b = new a(null, null, null);
    public static a c;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a {
        public final Method a;
        public final Method b;
        public final Method c;

        public a(Method method, Method method2, Method method3) {
            this.a = method;
            this.b = method2;
            this.c = method3;
        }
    }

    public final a a(ok okVar) {
        try {
            a aVar = new a(Class.class.getDeclaredMethod("getModule", null), okVar.getClass().getClassLoader().loadClass("java.lang.Module").getDeclaredMethod("getDescriptor", null), okVar.getClass().getClassLoader().loadClass("java.lang.module.ModuleDescriptor").getDeclaredMethod(MediationMetaData.KEY_NAME, null));
            c = aVar;
            return aVar;
        } catch (Exception unused) {
            a aVar2 = b;
            c = aVar2;
            return aVar2;
        }
    }

    public final String b(ok okVar) {
        Method method;
        Object objInvoke;
        Method method2;
        Object objInvoke2;
        okVar.getClass();
        a aVarA = c;
        if (aVarA == null) {
            aVarA = a(okVar);
        }
        if (aVarA != b && (method = aVarA.a) != null && (objInvoke = method.invoke(okVar.getClass(), null)) != null && (method2 = aVarA.b) != null && (objInvoke2 = method2.invoke(objInvoke, null)) != null) {
            Method method3 = aVarA.c;
            Object objInvoke3 = method3 != null ? method3.invoke(objInvoke2, null) : null;
            if (objInvoke3 instanceof String) {
                return (String) objInvoke3;
            }
        }
        return null;
    }
}
