package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class o00 implements Comparable {
    public byte a;
    public byte b;
    public byte c;
    public byte d;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public enum a {
        VERTEX,
        FACE
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(o00 o00Var) {
        return e() - o00Var.e();
    }

    public void d() {
        byte b = this.a;
        this.a = this.b;
        this.b = b;
        byte b2 = this.c;
        this.c = this.d;
        this.d = b2;
    }

    public int e() {
        return this.d | (this.a << 24) | (this.b << 16) | (this.c << 8);
    }

    public boolean f(o00 o00Var) {
        return e() == o00Var.e();
    }

    public void i(o00 o00Var) {
        this.a = o00Var.a;
        this.b = o00Var.b;
        this.c = o00Var.c;
        this.d = o00Var.d;
    }

    public void j() {
        this.a = (byte) 0;
        this.b = (byte) 0;
        this.c = (byte) 0;
        this.d = (byte) 0;
    }
}
