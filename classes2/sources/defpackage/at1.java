package defpackage;

import defpackage.f92;
import defpackage.js2;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class at1 implements w92 {
    public final boolean a;
    public final String b;

    public at1(boolean z, String str) {
        str.getClass();
        this.a = z;
        this.b = str;
    }

    @Override // defpackage.w92
    public void a(l61 l61Var, nm0 nm0Var) {
        l61Var.getClass();
        nm0Var.getClass();
    }

    @Override // defpackage.w92
    public void b(l61 l61Var, nm0 nm0Var) {
        l61Var.getClass();
        nm0Var.getClass();
    }

    @Override // defpackage.w92
    public void c(l61 l61Var, l61 l61Var2, y61 y61Var) {
        l61Var.getClass();
        l61Var2.getClass();
        y61Var.getClass();
        y82 descriptor = y61Var.getDescriptor();
        e(descriptor, l61Var2);
        if (this.a) {
            return;
        }
        d(descriptor, l61Var2);
    }

    public final void d(y82 y82Var, l61 l61Var) {
        int iE = y82Var.e();
        for (int i = 0; i < iE; i++) {
            String strF = y82Var.f(i);
            if (vz0.a(strF, this.b)) {
                throw new IllegalArgumentException("Polymorphic serializer for " + l61Var + " has property '" + strF + "' that conflicts with JSON class discriminator. You can either change class discriminator in JsonConfiguration, rename property with @SerialName annotation or fall back to array polymorphism");
            }
        }
    }

    public final void e(y82 y82Var, l61 l61Var) {
        f92 kind = y82Var.getKind();
        if ((kind instanceof ws1) || vz0.a(kind, f92.a.a)) {
            pu1.a("Serializer for ", l61Var.c(), " can't be registered as a subclass for polymorphic serialization because its kind ", kind, " is not concrete. To work with multiple hierarchies, register it as a base class.");
            return;
        }
        if (this.a) {
            return;
        }
        if (vz0.a(kind, js2.b.a) || vz0.a(kind, js2.c.a) || (kind instanceof ex1) || (kind instanceof f92.b)) {
            pu1.a("Serializer for ", l61Var.c(), " of kind ", kind, " cannot be serialized polymorphically with class discriminator.");
        }
    }
}
