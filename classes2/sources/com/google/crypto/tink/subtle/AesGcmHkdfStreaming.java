package com.google.crypto.tink.subtle;

import com.google.crypto.tink.InsecureSecretKeyAccess;
import com.google.crypto.tink.StreamingAead;
import com.google.crypto.tink.streamingaead.AesGcmHkdfStreamingKey;
import com.google.crypto.tink.streamingaead.AesGcmHkdfStreamingParameters;
import com.vungle.ads.internal.protos.Sdk;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.ReadableByteChannel;
import java.nio.channels.SeekableByteChannel;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class AesGcmHkdfStreaming extends NonceBasedStreamingAead {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final String e;
    public final byte[] f;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class AesGcmHkdfStreamDecrypter implements StreamSegmentDecrypter {
        public SecretKeySpec a;
        public Cipher b;
        public byte[] c;

        public AesGcmHkdfStreamDecrypter() {
        }

        @Override // com.google.crypto.tink.subtle.StreamSegmentDecrypter
        public synchronized void a(ByteBuffer byteBuffer, byte[] bArr) {
            if (byteBuffer.remaining() != AesGcmHkdfStreaming.this.g()) {
                throw new InvalidAlgorithmParameterException("Invalid header length");
            }
            if (byteBuffer.get() != AesGcmHkdfStreaming.this.g()) {
                throw new GeneralSecurityException("Invalid ciphertext");
            }
            this.c = new byte[7];
            byte[] bArr2 = new byte[AesGcmHkdfStreaming.this.a];
            byteBuffer.get(bArr2);
            byteBuffer.get(this.c);
            this.a = AesGcmHkdfStreaming.this.p(bArr2, bArr);
            this.b = AesGcmHkdfStreaming.n();
        }

        @Override // com.google.crypto.tink.subtle.StreamSegmentDecrypter
        public synchronized void b(ByteBuffer byteBuffer, int i, boolean z, ByteBuffer byteBuffer2) {
            this.b.init(2, this.a, AesGcmHkdfStreaming.r(this.c, i, z));
            this.b.doFinal(byteBuffer, byteBuffer2);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class AesGcmHkdfStreamEncrypter implements StreamSegmentEncrypter {
        public final SecretKeySpec a;
        public final Cipher b;
        public final byte[] c;
        public long d;

        @Override // com.google.crypto.tink.subtle.StreamSegmentEncrypter
        public synchronized void a(ByteBuffer byteBuffer, boolean z, ByteBuffer byteBuffer2) {
            this.b.init(1, this.a, AesGcmHkdfStreaming.r(this.c, this.d, z));
            this.d++;
            this.b.doFinal(byteBuffer, byteBuffer2);
        }

        @Override // com.google.crypto.tink.subtle.StreamSegmentEncrypter
        public synchronized void b(ByteBuffer byteBuffer, ByteBuffer byteBuffer2, boolean z, ByteBuffer byteBuffer3) {
            try {
                this.b.init(1, this.a, AesGcmHkdfStreaming.r(this.c, this.d, z));
                this.d++;
                boolean zHasRemaining = byteBuffer2.hasRemaining();
                Cipher cipher = this.b;
                if (zHasRemaining) {
                    cipher.update(byteBuffer, byteBuffer3);
                    this.b.doFinal(byteBuffer2, byteBuffer3);
                } else {
                    cipher.doFinal(byteBuffer, byteBuffer3);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public AesGcmHkdfStreaming(AesGcmHkdfStreamingKey aesGcmHkdfStreamingKey) throws GeneralSecurityException {
        String str;
        this.f = aesGcmHkdfStreamingKey.e().d(InsecureSecretKeyAccess.a());
        if (aesGcmHkdfStreamingKey.b().e().equals(AesGcmHkdfStreamingParameters.HashType.b)) {
            str = "HmacSha1";
        } else if (aesGcmHkdfStreamingKey.b().e().equals(AesGcmHkdfStreamingParameters.HashType.c)) {
            str = "HmacSha256";
        } else {
            if (!aesGcmHkdfStreamingKey.b().e().equals(AesGcmHkdfStreamingParameters.HashType.d)) {
                throw new GeneralSecurityException("Unknown HKDF algorithm " + aesGcmHkdfStreamingKey.b().e());
            }
            str = "HmacSha512";
        }
        this.e = str;
        this.a = aesGcmHkdfStreamingKey.b().d();
        int iC = aesGcmHkdfStreamingKey.b().c();
        this.b = iC;
        this.d = 0;
        this.c = iC - 16;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Cipher n() {
        return (Cipher) EngineFactory.b.a("AES/GCM/NoPadding");
    }

    public static StreamingAead o(AesGcmHkdfStreamingKey aesGcmHkdfStreamingKey) {
        return new AesGcmHkdfStreaming(aesGcmHkdfStreamingKey);
    }

    public static GCMParameterSpec r(byte[] bArr, long j, boolean z) throws GeneralSecurityException {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(12);
        byteBufferAllocate.order(ByteOrder.BIG_ENDIAN);
        byteBufferAllocate.put(bArr);
        SubtleUtil.e(byteBufferAllocate, j);
        byteBufferAllocate.put(z ? (byte) 1 : (byte) 0);
        return new GCMParameterSpec(Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE, byteBufferAllocate.array());
    }

    @Override // com.google.crypto.tink.subtle.NonceBasedStreamingAead, com.google.crypto.tink.StreamingAead
    public /* bridge */ /* synthetic */ ReadableByteChannel a(ReadableByteChannel readableByteChannel, byte[] bArr) {
        return super.a(readableByteChannel, bArr);
    }

    @Override // com.google.crypto.tink.subtle.NonceBasedStreamingAead, com.google.crypto.tink.StreamingAead
    public /* bridge */ /* synthetic */ SeekableByteChannel b(SeekableByteChannel seekableByteChannel, byte[] bArr) {
        return super.b(seekableByteChannel, bArr);
    }

    @Override // com.google.crypto.tink.subtle.NonceBasedStreamingAead, com.google.crypto.tink.StreamingAead
    public /* bridge */ /* synthetic */ InputStream c(InputStream inputStream, byte[] bArr) {
        return super.c(inputStream, bArr);
    }

    @Override // com.google.crypto.tink.subtle.NonceBasedStreamingAead
    public int d() {
        return g() + this.d;
    }

    @Override // com.google.crypto.tink.subtle.NonceBasedStreamingAead
    public int e() {
        return 16;
    }

    @Override // com.google.crypto.tink.subtle.NonceBasedStreamingAead
    public int f() {
        return this.b;
    }

    @Override // com.google.crypto.tink.subtle.NonceBasedStreamingAead
    public int g() {
        return this.a + 8;
    }

    @Override // com.google.crypto.tink.subtle.NonceBasedStreamingAead
    public int h() {
        return this.c;
    }

    public final SecretKeySpec p(byte[] bArr, byte[] bArr2) {
        return new SecretKeySpec(Hkdf.a(this.e, this.f, bArr, bArr2, this.a), "AES");
    }

    @Override // com.google.crypto.tink.subtle.NonceBasedStreamingAead
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public AesGcmHkdfStreamDecrypter i() {
        return new AesGcmHkdfStreamDecrypter();
    }
}
