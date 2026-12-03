package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class v32 extends s21 {
    public q23 f;
    public q23 g;
    public float h;
    public boolean i;
    public float j;
    public float k;
    public boolean l;
    public float m;
    public float n;

    public v32() {
        this.a = u21.REVOLUTE;
        this.f = new q23(0.0f, 0.0f);
        this.g = new q23(0.0f, 0.0f);
        this.h = 0.0f;
        this.j = 0.0f;
        this.k = 0.0f;
        this.n = 0.0f;
        this.m = 0.0f;
        this.i = false;
        this.l = false;
    }

    public void a(km kmVar, km kmVar2, q23 q23Var) {
        this.c = kmVar;
        this.d = kmVar2;
        kmVar.g(q23Var, this.f);
        this.d.g(q23Var, this.g);
        this.h = this.d.d() - this.c.d();
    }
}
