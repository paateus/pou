package com.google.common.hash;

import com.google.errorprone.annotations.Immutable;
import java.nio.charset.Charset;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@Immutable
@ElementTypesAreNonnullByDefault
/* loaded from: /content/classes.dex */
abstract class AbstractCompositeHashFunction extends AbstractHashFunction {
    public final HashFunction[] a;

    @Override // com.google.common.hash.HashFunction
    public Hasher a() {
        int length = this.a.length;
        Hasher[] hasherArr = new Hasher[length];
        for (int i = 0; i < length; i++) {
            hasherArr[i] = this.a[i].a();
        }
        return d(hasherArr);
    }

    public final Hasher d(final Hasher[] hasherArr) {
        return new Hasher() { // from class: com.google.common.hash.AbstractCompositeHashFunction.1
            @Override // com.google.common.hash.Hasher, com.google.common.hash.PrimitiveSink
            public Hasher a(byte[] bArr) {
                for (Hasher hasher : hasherArr) {
                    hasher.a(bArr);
                }
                return this;
            }

            @Override // com.google.common.hash.Hasher, com.google.common.hash.PrimitiveSink
            public Hasher b(byte b) {
                for (Hasher hasher : hasherArr) {
                    hasher.b(b);
                }
                return this;
            }

            @Override // com.google.common.hash.Hasher, com.google.common.hash.PrimitiveSink
            public Hasher c(CharSequence charSequence) {
                for (Hasher hasher : hasherArr) {
                    hasher.c(charSequence);
                }
                return this;
            }

            @Override // com.google.common.hash.Hasher, com.google.common.hash.PrimitiveSink
            public Hasher d(byte[] bArr, int i, int i2) {
                for (Hasher hasher : hasherArr) {
                    hasher.d(bArr, i, i2);
                }
                return this;
            }

            @Override // com.google.common.hash.Hasher, com.google.common.hash.PrimitiveSink
            public Hasher e(int i) {
                for (Hasher hasher : hasherArr) {
                    hasher.e(i);
                }
                return this;
            }

            @Override // com.google.common.hash.Hasher, com.google.common.hash.PrimitiveSink
            public Hasher f(CharSequence charSequence, Charset charset) {
                for (Hasher hasher : hasherArr) {
                    hasher.f(charSequence, charset);
                }
                return this;
            }

            @Override // com.google.common.hash.Hasher, com.google.common.hash.PrimitiveSink
            public Hasher g(long j) {
                for (Hasher hasher : hasherArr) {
                    hasher.g(j);
                }
                return this;
            }

            @Override // com.google.common.hash.Hasher
            public Hasher h(Object obj, Funnel funnel) {
                for (Hasher hasher : hasherArr) {
                    hasher.h(obj, funnel);
                }
                return this;
            }

            @Override // com.google.common.hash.Hasher
            public HashCode i() {
                return AbstractCompositeHashFunction.this.e(hasherArr);
            }
        };
    }

    public abstract HashCode e(Hasher[] hasherArr);
}
