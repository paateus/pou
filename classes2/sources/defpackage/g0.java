package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class g0 {
    public static final Void a(l61 l61Var, l61 l61Var2) {
        l61Var.getClass();
        l61Var2.getClass();
        String strC = l61Var.c();
        if (strC == null) {
            strC = String.valueOf(l61Var);
        }
        b(strC, l61Var2);
        throw new l71();
    }

    public static final Void b(String str, l61 l61Var) {
        String strConcat;
        l61Var.getClass();
        String str2 = "in the scope of '" + l61Var.c() + '\'';
        if (str == null) {
            strConcat = "Class discriminator was missing and no default polymorphic serializers were registered ".concat(str2);
        } else {
            strConcat = "Class '" + str + "' is not registered for polymorphic serialization " + str2 + ".\nMark the base class as 'sealed' or register the serializer explicitly.";
        }
        throw new k92(strConcat);
    }
}
