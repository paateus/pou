package com.google.crypto.tink.subtle;

import com.google.crypto.tink.InsecureSecretKeyAccess;
import com.google.crypto.tink.StreamingAead;
import com.google.crypto.tink.config.internal.TinkFipsUtil;
import com.google.crypto.tink.streamingaead.AesCtrHmacStreamingKey;
import com.google.crypto.tink.streamingaead.AesCtrHmacStreamingParameters;
import defpackage.av3;
import java.io.InputStream;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.ReadableByteChannel;
import java.nio.channels.SeekableByteChannel;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.Mac;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class AesCtrHmacStreaming extends NonceBasedStreamingAead {
    public static final TinkFipsUtil.AlgorithmFipsCompatibility i = TinkFipsUtil.AlgorithmFipsCompatibility.ALGORITHM_NOT_FIPS;
    public final int a;
    public final String b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final String g;
    public final byte[] h;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class AesCtrHmacStreamDecrypter implements StreamSegmentDecrypter {
        public SecretKeySpec a;
        public SecretKeySpec b;
        public Cipher c;
        public Mac d;
        public byte[] e;

        public AesCtrHmacStreamDecrypter() {
        }

        @Override // com.google.crypto.tink.subtle.StreamSegmentDecrypter
        public synchronized void a(ByteBuffer byteBuffer, byte[] bArr) {
            if (byteBuffer.remaining() != AesCtrHmacStreaming.this.g()) {
                throw new InvalidAlgorithmParameterException("Invalid header length");
            }
            if (byteBuffer.get() != AesCtrHmacStreaming.this.g()) {
                throw new GeneralSecurityException("Invalid ciphertext");
            }
            this.e = new byte[7];
            byte[] bArr2 = new byte[AesCtrHmacStreaming.this.a];
            byteBuffer.get(bArr2);
            byteBuffer.get(this.e);
            byte[] bArrV = AesCtrHmacStreaming.this.v(bArr2, bArr);
            this.a = AesCtrHmacStreaming.this.w(bArrV);
            this.b = AesCtrHmacStreaming.this.u(bArrV);
            this.c = AesCtrHmacStreaming.s();
            this.d = AesCtrHmacStreaming.this.x();
        }

        @Override // com.google.crypto.tink.subtle.StreamSegmentDecrypter
        public synchronized void b(ByteBuffer byteBuffer, int i, boolean z, ByteBuffer byteBuffer2) {
            int iPosition = AesCtrHmacStreaming.A(byteBuffer).position();
            byte[] bArrZ = AesCtrHmacStreaming.this.z(this.e, i, z);
            int iRemaining = byteBuffer.remaining();
            if (iRemaining < AesCtrHmacStreaming.this.c) {
                throw new GeneralSecurityException("Ciphertext too short");
            }
            int i2 = iPosition + (iRemaining - AesCtrHmacStreaming.this.c);
            ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
            AesCtrHmacStreaming.A(byteBufferDuplicate).limit(i2);
            ByteBuffer byteBufferDuplicate2 = byteBuffer.duplicate();
            AesCtrHmacStreaming.A(byteBufferDuplicate2).position(i2);
            this.d.init(this.b);
            this.d.update(bArrZ);
            this.d.update(byteBufferDuplicate);
            byte[] bArrCopyOf = Arrays.copyOf(this.d.doFinal(), AesCtrHmacStreaming.this.c);
            byte[] bArr = new byte[AesCtrHmacStreaming.this.c];
            byteBufferDuplicate2.get(bArr);
            if (!Bytes.b(bArr, bArrCopyOf)) {
                throw new GeneralSecurityException("Tag mismatch");
            }
            AesCtrHmacStreaming.A(byteBuffer).limit(i2);
            this.c.init(1, this.a, new IvParameterSpec(bArrZ));
            this.c.doFinal(byteBuffer, byteBuffer2);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class AesCtrHmacStreamEncrypter implements StreamSegmentEncrypter {
        public final SecretKeySpec a;
        public final SecretKeySpec b;
        public final Cipher c;
        public final Mac d;
        public final byte[] e;
        public long f;
        public final /* synthetic */ AesCtrHmacStreaming g;

        @Override // com.google.crypto.tink.subtle.StreamSegmentEncrypter
        public synchronized void a(ByteBuffer byteBuffer, boolean z, ByteBuffer byteBuffer2) {
            int iPosition = AesCtrHmacStreaming.A(byteBuffer2).position();
            byte[] bArrZ = this.g.z(this.e, this.f, z);
            this.c.init(1, this.a, new IvParameterSpec(bArrZ));
            this.f++;
            this.c.doFinal(byteBuffer, byteBuffer2);
            ByteBuffer byteBufferDuplicate = byteBuffer2.duplicate();
            AesCtrHmacStreaming.A(byteBufferDuplicate).flip();
            AesCtrHmacStreaming.A(byteBufferDuplicate).position(iPosition);
            this.d.init(this.b);
            this.d.update(bArrZ);
            this.d.update(byteBufferDuplicate);
            byteBuffer2.put(this.d.doFinal(), 0, this.g.c);
        }

        @Override // com.google.crypto.tink.subtle.StreamSegmentEncrypter
        public synchronized void b(ByteBuffer byteBuffer, ByteBuffer byteBuffer2, boolean z, ByteBuffer byteBuffer3) {
            int iPosition = AesCtrHmacStreaming.A(byteBuffer3).position();
            byte[] bArrZ = this.g.z(this.e, this.f, z);
            this.c.init(1, this.a, new IvParameterSpec(bArrZ));
            this.f++;
            this.c.update(byteBuffer, byteBuffer3);
            this.c.doFinal(byteBuffer2, byteBuffer3);
            ByteBuffer byteBufferDuplicate = byteBuffer3.duplicate();
            AesCtrHmacStreaming.A(byteBufferDuplicate).flip();
            AesCtrHmacStreaming.A(byteBufferDuplicate).position(iPosition);
            this.d.init(this.b);
            this.d.update(bArrZ);
            this.d.update(byteBufferDuplicate);
            byteBuffer3.put(this.d.doFinal(), 0, this.g.c);
        }
    }

    public AesCtrHmacStreaming(AesCtrHmacStreamingKey aesCtrHmacStreamingKey) throws GeneralSecurityException {
        if (!i.e()) {
            av3.a("Can not use AES-CTR-HMAC streaming in FIPS-mode.");
            throw null;
        }
        this.h = aesCtrHmacStreamingKey.e().d(InsecureSecretKeyAccess.a());
        AesCtrHmacStreamingParameters.HashType hashTypeE = aesCtrHmacStreamingKey.b().e();
        AesCtrHmacStreamingParameters.HashType hashType = AesCtrHmacStreamingParameters.HashType.b;
        String str = "HmacSha512";
        this.g = hashTypeE.equals(hashType) ? "HmacSha1" : aesCtrHmacStreamingKey.b().e().equals(AesCtrHmacStreamingParameters.HashType.c) ? "HmacSha256" : aesCtrHmacStreamingKey.b().e().equals(AesCtrHmacStreamingParameters.HashType.d) ? "HmacSha512" : "";
        this.a = aesCtrHmacStreamingKey.b().d();
        if (aesCtrHmacStreamingKey.b().f().equals(hashType)) {
            str = "HmacSha1";
        } else if (aesCtrHmacStreamingKey.b().f().equals(AesCtrHmacStreamingParameters.HashType.c)) {
            str = "HmacSha256";
        } else if (!aesCtrHmacStreamingKey.b().f().equals(AesCtrHmacStreamingParameters.HashType.d)) {
            str = "";
        }
        this.b = str;
        int iG = aesCtrHmacStreamingKey.b().g();
        this.c = iG;
        int iC = aesCtrHmacStreamingKey.b().c();
        this.d = iC;
        this.f = 0;
        this.e = iC - iG;
    }

    public static Cipher s() {
        return (Cipher) EngineFactory.b.a("AES/CTR/NoPadding");
    }

    public static StreamingAead t(AesCtrHmacStreamingKey aesCtrHmacStreamingKey) {
        return new AesCtrHmacStreaming(aesCtrHmacStreamingKey);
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
        return g() + this.f;
    }

    @Override // com.google.crypto.tink.subtle.NonceBasedStreamingAead
    public int e() {
        return this.c;
    }

    @Override // com.google.crypto.tink.subtle.NonceBasedStreamingAead
    public int f() {
        return this.d;
    }

    @Override // com.google.crypto.tink.subtle.NonceBasedStreamingAead
    public int g() {
        return this.a + 8;
    }

    @Override // com.google.crypto.tink.subtle.NonceBasedStreamingAead
    public int h() {
        return this.e;
    }

    public final SecretKeySpec u(byte[] bArr) {
        return new SecretKeySpec(bArr, this.a, 32, this.b);
    }

    public final byte[] v(byte[] bArr, byte[] bArr2) {
        return Hkdf.a(this.g, this.h, bArr, bArr2, this.a + 32);
    }

    public final SecretKeySpec w(byte[] bArr) {
        return new SecretKeySpec(bArr, 0, this.a, "AES");
    }

    public final Mac x() {
        return (Mac) EngineFactory.c.a(this.b);
    }

    @Override // com.google.crypto.tink.subtle.NonceBasedStreamingAead
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public AesCtrHmacStreamDecrypter i() {
        return new AesCtrHmacStreamDecrypter();
    }

    public final byte[] z(byte[] bArr, long j, boolean z) throws GeneralSecurityException {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(16);
        byteBufferAllocate.order(ByteOrder.BIG_ENDIAN);
        byteBufferAllocate.put(bArr);
        SubtleUtil.e(byteBufferAllocate, j);
        byteBufferAllocate.put(z ? (byte) 1 : (byte) 0);
        byteBufferAllocate.putInt(0);
        return byteBufferAllocate.array();
    }

    public static Buffer A(ByteBuffer byteBuffer) {
        return byteBuffer;
    }
}
