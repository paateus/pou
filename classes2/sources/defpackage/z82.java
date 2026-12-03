package defpackage;

import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class z82 implements y82, ep {
    public final y82 a;
    public final String b;
    public final Set c;

    public z82(y82 y82Var) {
        y82Var.getClass();
        this.a = y82Var;
        this.b = y82Var.a() + '?';
        this.c = js1.a(y82Var);
    }

    @Override // defpackage.y82
    public String a() {
        return this.b;
    }

    @Override // defpackage.ep
    public Set b() {
        return this.c;
    }

    @Override // defpackage.y82
    public boolean c() {
        return true;
    }

    @Override // defpackage.y82
    public int d(String str) {
        str.getClass();
        return this.a.d(str);
    }

    @Override // defpackage.y82
    public int e() {
        return this.a.e();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof z82) && vz0.a(this.a, ((z82) obj).a);
    }

    @Override // defpackage.y82
    public String f(int i) {
        return this.a.f(i);
    }

    @Override // defpackage.y82
    public List g(int i) {
        return this.a.g(i);
    }

    @Override // defpackage.y82
    public List getAnnotations() {
        return this.a.getAnnotations();
    }

    @Override // defpackage.y82
    public f92 getKind() {
        return this.a.getKind();
    }

    @Override // defpackage.y82
    public y82 h(int i) {
        return this.a.h(i);
    }

    public int hashCode() {
        return this.a.hashCode() * 31;
    }

    @Override // defpackage.y82
    public boolean i(int i) {
        return this.a.i(i);
    }

    @Override // defpackage.y82
    public boolean isInline() {
        return this.a.isInline();
    }

    public final y82 j() {
        return this.a;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.a);
        sb.append('?');
        return sb.toString();
    }
}
