package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public abstract class gn1 {
    public final Object[] a;
    public int b;
    public final int c;
    public final Object[] d;

    public gn1(int i, int i2) {
        this.c = i;
        this.a = new Object[i];
        for (int i3 = 0; i3 < i; i3++) {
            this.a[i3] = a();
        }
        this.b = 0;
        this.d = new Object[i2];
    }

    public abstract Object a();

    public final Object b() {
        Object[] objArr = this.a;
        int i = this.b;
        this.b = i + 1;
        return objArr[i];
    }

    public final void c(int i) {
        this.b -= i;
    }
}
