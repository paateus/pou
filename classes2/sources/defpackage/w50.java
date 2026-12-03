package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class w50 implements p82 {
    public final CharSequence a;
    public final int b;
    public final int c;
    public final bn0 d;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a implements Iterator, p61 {
        public int a = -1;
        public int b;
        public int c;
        public qz0 d;
        public int e;

        public a() {
            int i = h02.i(w50.this.b, 0, w50.this.a.length());
            this.b = i;
            this.c = i;
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x0022  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private final void b() {
            lo1 lo1Var;
            if (this.c < 0) {
                this.a = 0;
                this.d = null;
                return;
            }
            if (w50.this.c > 0) {
                int i = this.e + 1;
                this.e = i;
                if (i >= w50.this.c) {
                    this.d = new qz0(this.b, es2.X(w50.this.a));
                    this.c = -1;
                } else if (this.c <= w50.this.a.length() && (lo1Var = (lo1) w50.this.d.invoke(w50.this.a, Integer.valueOf(this.c))) != null) {
                    int iIntValue = ((Number) lo1Var.a()).intValue();
                    int iIntValue2 = ((Number) lo1Var.b()).intValue();
                    this.d = h02.n(this.b, iIntValue);
                    int i2 = iIntValue + iIntValue2;
                    this.b = i2;
                    this.c = i2 + (iIntValue2 == 0 ? 1 : 0);
                } else {
                    this.d = new qz0(this.b, es2.X(w50.this.a));
                    this.c = -1;
                }
            }
            this.a = 1;
        }

        @Override // java.util.Iterator
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public qz0 next() {
            if (this.a == -1) {
                b();
            }
            if (this.a == 0) {
                nl3.a();
                return null;
            }
            qz0 qz0Var = this.d;
            qz0Var.getClass();
            this.d = null;
            this.a = -1;
            return qz0Var;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.a == -1) {
                b();
            }
            return this.a == 1;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public w50(CharSequence charSequence, int i, int i2, bn0 bn0Var) {
        charSequence.getClass();
        bn0Var.getClass();
        this.a = charSequence;
        this.b = i;
        this.c = i2;
        this.d = bn0Var;
    }

    @Override // defpackage.p82
    public Iterator iterator() {
        return new a();
    }
}
