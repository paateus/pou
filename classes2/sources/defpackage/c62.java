package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class c62 {
    public String a;

    public c62() {
        this.a = "~";
    }

    public void a(int i) {
        this.a = n23.u(n23.G(this.a) + i);
    }

    public void b() {
        this.a = n23.u(n23.G(this.a) - 1);
    }

    public boolean c(c62 c62Var) {
        return this.a.equals(c62Var.a);
    }

    public int d() {
        return n23.G(this.a);
    }

    public void e() {
        this.a = n23.u(n23.G(this.a) + 1);
    }

    public void f(int i) {
        this.a = n23.u(n23.G(this.a) - i);
    }

    public void g(int i) {
        this.a = n23.u(i);
    }

    public c62(int i) {
        g(i);
    }
}
