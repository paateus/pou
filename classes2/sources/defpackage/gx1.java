package defpackage;

import defpackage.y82;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class gx1 implements y82 {
    public final String a;
    public final ex1 b;

    public gx1(String str, ex1 ex1Var) {
        str.getClass();
        ex1Var.getClass();
        this.a = str;
        this.b = ex1Var;
    }

    @Override // defpackage.y82
    public String a() {
        return this.a;
    }

    public final Void b() {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    @Override // defpackage.y82
    public boolean c() {
        return y82.a.c(this);
    }

    @Override // defpackage.y82
    public int d(String str) {
        str.getClass();
        b();
        throw new l71();
    }

    @Override // defpackage.y82
    public int e() {
        return 0;
    }

    @Override // defpackage.y82
    public String f(int i) {
        b();
        throw new l71();
    }

    @Override // defpackage.y82
    public List g(int i) {
        b();
        throw new l71();
    }

    @Override // defpackage.y82
    public List getAnnotations() {
        return y82.a.a(this);
    }

    @Override // defpackage.y82
    public y82 h(int i) {
        b();
        throw new l71();
    }

    @Override // defpackage.y82
    public boolean i(int i) {
        b();
        throw new l71();
    }

    @Override // defpackage.y82
    public boolean isInline() {
        return y82.a.b(this);
    }

    @Override // defpackage.y82
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    public ex1 getKind() {
        return this.b;
    }

    public String toString() {
        return "PrimitiveDescriptor(" + a() + ')';
    }
}
