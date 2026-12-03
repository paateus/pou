package defpackage;

import java.util.LinkedHashSet;
import java.util.Set;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public final class r42 {
    public final Set a = new LinkedHashSet();

    public final synchronized void a(q42 q42Var) {
        q42Var.getClass();
        this.a.remove(q42Var);
    }

    public final synchronized void b(q42 q42Var) {
        q42Var.getClass();
        this.a.add(q42Var);
    }

    public final synchronized boolean c(q42 q42Var) {
        q42Var.getClass();
        return this.a.contains(q42Var);
    }
}
