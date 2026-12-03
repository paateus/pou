package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public abstract class lg1 implements nx0 {
    public Object[] a = null;
    public int b = 0;
    public int c;

    public lg1(int i) {
        a(i);
    }

    public final void a(int i) {
        Object[] objArr = new Object[i];
        Object[] objArr2 = this.a;
        if (objArr2 != null) {
            System.arraycopy(objArr2, 0, objArr, 0, this.c);
        }
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = b();
        }
        this.a = objArr;
        this.c = i;
    }

    public abstract Object b();

    @Override // defpackage.nx0
    public final Object pop() {
        int i = this.b;
        int i2 = this.c;
        if (i >= i2) {
            a(i2 * 2);
        }
        Object[] objArr = this.a;
        int i3 = this.b;
        this.b = i3 + 1;
        return objArr[i3];
    }

    @Override // defpackage.nx0
    public final void push(Object obj) {
        Object[] objArr = this.a;
        int i = this.b - 1;
        this.b = i;
        objArr[i] = obj;
    }
}
