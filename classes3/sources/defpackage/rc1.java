package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class rc1 {
    public float a;
    public final q23 b;
    public float c;

    public rc1(rc1 rc1Var) {
        this.a = rc1Var.a;
        this.c = rc1Var.c;
        this.b = rc1Var.b.clone();
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public rc1 clone() {
        return new rc1(this);
    }

    public rc1() {
        this.c = 0.0f;
        this.a = 0.0f;
        this.b = new q23();
    }
}
