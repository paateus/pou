package defpackage;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class js1 {
    public static final y82[] a = new y82[0];

    public static final Set a(y82 y82Var) {
        y82Var.getClass();
        if (y82Var instanceof ep) {
            return ((ep) y82Var).b();
        }
        HashSet hashSet = new HashSet(y82Var.e());
        int iE = y82Var.e();
        for (int i = 0; i < iE; i++) {
            hashSet.add(y82Var.f(i));
        }
        return hashSet;
    }

    public static final y82[] b(List list) {
        List list2 = list;
        if (list2 == null || list2.isEmpty()) {
            list = null;
        }
        if (list != null) {
            Object[] array = list.toArray(new y82[0]);
            array.getClass();
            y82[] y82VarArr = (y82[]) array;
            if (y82VarArr != null) {
                return y82VarArr;
            }
        }
        return a;
    }

    public static final l61 c(z61 z61Var) {
        z61Var.getClass();
        m61 m61VarE = z61Var.e();
        if (m61VarE instanceof l61) {
            return (l61) m61VarE;
        }
        n21.a("Only KClass supported as classifier, got ", m61VarE);
        return null;
    }

    public static final Void d(l61 l61Var) {
        l61Var.getClass();
        throw new k92("Serializer for class '" + l61Var.c() + "' is not found.\nMark the class as @Serializable or provide the serializer explicitly.");
    }
}
