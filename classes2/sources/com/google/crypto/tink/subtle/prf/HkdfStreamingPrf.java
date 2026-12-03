package com.google.crypto.tink.subtle.prf;

import com.google.crypto.tink.InsecureSecretKeyAccess;
import com.google.crypto.tink.internal.EnumTypeProtoConverter;
import com.google.crypto.tink.prf.HkdfPrfKey;
import com.google.crypto.tink.prf.HkdfPrfParameters;
import com.google.crypto.tink.subtle.EngineFactory;
import com.google.crypto.tink.subtle.Enums;
import com.google.crypto.tink.util.Bytes;
import com.google.errorprone.annotations.Immutable;
import defpackage.mw0;
import java.io.IOException;
import java.io.InputStream;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import java.util.Arrays;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@Immutable
/* loaded from: /content/classes2.dex */
public class HkdfStreamingPrf implements StreamingPrf {
    public static final EnumTypeProtoConverter d = EnumTypeProtoConverter.a().a(Enums.HashType.SHA1, HkdfPrfParameters.HashType.b).a(Enums.HashType.SHA224, HkdfPrfParameters.HashType.c).a(Enums.HashType.SHA256, HkdfPrfParameters.HashType.d).a(Enums.HashType.SHA384, HkdfPrfParameters.HashType.e).a(Enums.HashType.SHA512, HkdfPrfParameters.HashType.f).b();
    public final Enums.HashType a;
    public final byte[] b;
    public final byte[] c;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    /* renamed from: com.google.crypto.tink.subtle.prf.HkdfStreamingPrf$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[Enums.HashType.values().length];
            a = iArr;
            try {
                iArr[Enums.HashType.SHA1.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[Enums.HashType.SHA256.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[Enums.HashType.SHA384.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[Enums.HashType.SHA512.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public HkdfStreamingPrf(Enums.HashType hashType, byte[] bArr, byte[] bArr2) {
        this.a = hashType;
        this.b = Arrays.copyOf(bArr, bArr.length);
        this.c = Arrays.copyOf(bArr2, bArr2.length);
    }

    public static StreamingPrf g(HkdfPrfKey hkdfPrfKey) {
        Bytes bytesE = hkdfPrfKey.b().e();
        return new HkdfStreamingPrf((Enums.HashType) d.c(hkdfPrfKey.b().c()), hkdfPrfKey.e().d(InsecureSecretKeyAccess.a()), bytesE == null ? new byte[0] : bytesE.d());
    }

    public static String h(Enums.HashType hashType) throws GeneralSecurityException {
        int i = AnonymousClass1.a[hashType.ordinal()];
        if (i == 1) {
            return "HmacSha1";
        }
        if (i == 2) {
            return "HmacSha256";
        }
        if (i == 3) {
            return "HmacSha384";
        }
        if (i == 4) {
            return "HmacSha512";
        }
        mw0.a("No getJavaxHmacName for given hash ", hashType, " known");
        return null;
    }

    @Override // com.google.crypto.tink.subtle.prf.StreamingPrf
    public InputStream a(byte[] bArr) {
        return new HkdfInputStream(bArr);
    }

    public static Buffer i(ByteBuffer byteBuffer) {
        return byteBuffer;
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class HkdfInputStream extends InputStream {
        public final byte[] a;
        public Mac b;
        public byte[] c;
        public ByteBuffer d;
        public int e = -1;

        public HkdfInputStream(byte[] bArr) {
            this.a = Arrays.copyOf(bArr, bArr.length);
        }

        public final void a() throws IllegalStateException, InvalidKeyException, IOException {
            try {
                this.b = (Mac) EngineFactory.c.a(HkdfStreamingPrf.h(HkdfStreamingPrf.this.a));
                if (HkdfStreamingPrf.this.c == null || HkdfStreamingPrf.this.c.length == 0) {
                    this.b.init(new SecretKeySpec(new byte[this.b.getMacLength()], HkdfStreamingPrf.h(HkdfStreamingPrf.this.a)));
                } else {
                    this.b.init(new SecretKeySpec(HkdfStreamingPrf.this.c, HkdfStreamingPrf.h(HkdfStreamingPrf.this.a)));
                }
                this.b.update(HkdfStreamingPrf.this.b);
                this.c = this.b.doFinal();
                ByteBuffer byteBufferAllocate = ByteBuffer.allocate(0);
                this.d = byteBufferAllocate;
                HkdfStreamingPrf.i(byteBufferAllocate).mark();
                this.e = 0;
            } catch (GeneralSecurityException e) {
                throw new IOException("Creating HMac failed", e);
            }
        }

        public final void b() throws IllegalStateException, InvalidKeyException {
            this.b.init(new SecretKeySpec(this.c, HkdfStreamingPrf.h(HkdfStreamingPrf.this.a)));
            HkdfStreamingPrf.i(this.d).reset();
            this.b.update(this.d);
            this.b.update(this.a);
            int i = this.e + 1;
            this.e = i;
            this.b.update((byte) i);
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(this.b.doFinal());
            this.d = byteBufferWrap;
            HkdfStreamingPrf.i(byteBufferWrap).mark();
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i, int i2) throws IllegalStateException, IOException {
            try {
                if (this.e == -1) {
                    a();
                }
                int i3 = 0;
                while (i3 < i2) {
                    if (!this.d.hasRemaining()) {
                        if (this.e == 255) {
                            break;
                        }
                        b();
                    }
                    int iMin = Math.min(i2 - i3, this.d.remaining());
                    this.d.get(bArr, i, iMin);
                    i += iMin;
                    i3 += iMin;
                }
                return i3;
            } catch (GeneralSecurityException e) {
                this.b = null;
                throw new IOException("HkdfInputStream failed", e);
            }
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr) {
            return read(bArr, 0, bArr.length);
        }

        @Override // java.io.InputStream
        public int read() throws IllegalStateException, IOException {
            byte[] bArr = new byte[1];
            int i = read(bArr, 0, 1);
            if (i == 1) {
                return bArr[0] & 255;
            }
            if (i == -1) {
                return i;
            }
            uq0.a("Reading failed");
            return 0;
        }
    }
}
