package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class yi implements CharSequence {
    public final char[] a;
    public int b;

    public yi(char[] cArr) {
        cArr.getClass();
        this.a = cArr;
        this.b = cArr.length;
    }

    public char a(int i) {
        return this.a[i];
    }

    public final char[] b() {
        return this.a;
    }

    public int c() {
        return this.b;
    }

    @Override // java.lang.CharSequence
    public final /* bridge */ char charAt(int i) {
        return a(i);
    }

    public void d(int i) {
        this.b = i;
    }

    public final String e(int i, int i2) {
        return as2.v(this.a, i, Math.min(i2, length()));
    }

    public final void f(int i) {
        d(Math.min(this.a.length, i));
    }

    @Override // java.lang.CharSequence
    public final /* bridge */ int length() {
        return c();
    }

    @Override // java.lang.CharSequence
    public CharSequence subSequence(int i, int i2) {
        return as2.v(this.a, i, Math.min(i2, length()));
    }
}
