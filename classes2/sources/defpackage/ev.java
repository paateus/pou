package defpackage;

import java.util.Objects;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class ev {
    public final byte[] a;
    public final int b;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a {
        public byte[] a;
        public int b = 1;

        public ev a() {
            return new ev(this.a, this.b);
        }

        public a b(int i) {
            this.b = i;
            return this;
        }

        public a c(byte[] bArr) {
            Objects.requireNonNull(bArr, "wasmBytes must not be null");
            this.a = (byte[]) bArr.clone();
            return this;
        }
    }

    public ev(byte[] bArr, int i) {
        this.a = bArr;
        this.b = i;
    }

    public int a() {
        return this.b;
    }

    public byte[] b() {
        return this.a;
    }
}
