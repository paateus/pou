package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class qb1 {
    public final rb1[] a = new rb1[2];
    public final q23 b;
    public final q23 c;
    public a d;
    public int e;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public enum a {
        CIRCLES,
        FACE_A,
        FACE_B
    }

    public qb1() {
        for (int i = 0; i < 2; i++) {
            this.a[i] = new rb1();
        }
        this.b = new q23();
        this.c = new q23();
        this.e = 0;
    }

    public void a(qb1 qb1Var) {
        for (int i = 0; i < qb1Var.e; i++) {
            this.a[i].a(qb1Var.a[i]);
        }
        this.d = qb1Var.d;
        this.b.n(qb1Var.b);
        this.c.n(qb1Var.c);
        this.e = qb1Var.e;
    }
}
