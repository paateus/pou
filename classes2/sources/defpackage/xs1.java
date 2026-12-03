package defpackage;

import defpackage.f92;
import java.lang.annotation.Annotation;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class xs1 {
    public static final void b(f92 f92Var) {
        f92Var.getClass();
        if (f92Var instanceof f92.b) {
            t72.a("Enums cannot be serialized polymorphically with 'type' parameter. You can use 'JsonBuilder.useArrayPolymorphism' instead");
        } else if (f92Var instanceof ex1) {
            t72.a("Primitives cannot be serialized polymorphically with 'type' parameter. You can use 'JsonBuilder.useArrayPolymorphism' instead");
        } else if (f92Var instanceof ws1) {
            t72.a("Actual serializer for polymorphic cannot be polymorphic itself");
        }
    }

    public static final String c(y82 y82Var, v21 v21Var) {
        y82Var.getClass();
        v21Var.getClass();
        for (Annotation annotation : y82Var.getAnnotations()) {
            if (annotation instanceof z21) {
                return ((z21) annotation).discriminator();
            }
        }
        return v21Var.e().c();
    }

    public static final Object d(e31 e31Var, b60 b60Var) {
        f41 f41VarL;
        e31Var.getClass();
        b60Var.getClass();
        if (!(b60Var instanceof f0) || e31Var.d().e().k()) {
            return b60Var.deserialize(e31Var);
        }
        String strC = c(b60Var.getDescriptor(), e31Var.d());
        i31 i31VarJ = e31Var.j();
        y82 descriptor = b60Var.getDescriptor();
        if (!(i31VarJ instanceof b41)) {
            throw r31.e(-1, "Expected " + g12.b(b41.class) + " as the serialized body of " + descriptor.a() + ", but had " + g12.b(i31VarJ.getClass()));
        }
        b41 b41Var = (b41) i31VarJ;
        i31 i31Var = (i31) b41Var.get(strC);
        String strD = (i31Var == null || (f41VarL = k31.l(i31Var)) == null) ? null : f41VarL.d();
        b60 b60VarC = ((f0) b60Var).c(e31Var, strD);
        if (b60VarC != null) {
            return hx2.b(e31Var.d(), strC, b41Var, b60VarC);
        }
        e(strD, b41Var);
        jb4.a();
        return null;
    }

    public static final Void e(String str, b41 b41Var) {
        String str2;
        b41Var.getClass();
        if (str == null) {
            str2 = "missing class discriminator ('null')";
        } else {
            str2 = "class discriminator '" + str + '\'';
        }
        throw r31.f(-1, "Polymorphic serializer was not found for ".concat(str2), b41Var.toString());
    }

    public static final void f(l92 l92Var, l92 l92Var2, String str) {
    }
}
