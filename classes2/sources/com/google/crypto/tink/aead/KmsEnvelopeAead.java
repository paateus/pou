package com.google.crypto.tink.aead;

import com.google.crypto.tink.Aead;
import com.google.crypto.tink.InsecureSecretKeyAccess;
import com.google.crypto.tink.Key;
import com.google.crypto.tink.Parameters;
import com.google.crypto.tink.TinkProtoParametersFormat;
import com.google.crypto.tink.internal.MutableKeyCreationRegistry;
import com.google.crypto.tink.internal.MutablePrimitiveRegistry;
import com.google.crypto.tink.internal.MutableSerializationRegistry;
import com.google.crypto.tink.internal.ProtoKeySerialization;
import com.google.crypto.tink.proto.KeyData;
import com.google.crypto.tink.proto.KeyTemplate;
import com.google.crypto.tink.proto.OutputPrefixType;
import com.google.crypto.tink.shaded.protobuf.ByteString;
import com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite;
import com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;
import defpackage.av3;
import defpackage.bv3;
import defpackage.lq0;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class KmsEnvelopeAead implements Aead {
    public static final byte[] d = new byte[0];
    public static final Set e = g();
    public final String a;
    public final Parameters b;
    public final Aead c;

    public KmsEnvelopeAead(KeyTemplate keyTemplate, Aead aead) {
        if (!f(keyTemplate.Z())) {
            lq0.a("Unsupported DEK key type: ", keyTemplate.Z(), ". Only Tink AEAD key types are supported.");
            throw null;
        }
        this.a = keyTemplate.Z();
        this.b = e(keyTemplate);
        this.c = aead;
    }

    public static Aead d(AeadParameters aeadParameters, Aead aead) throws GeneralSecurityException {
        try {
            return new KmsEnvelopeAead(KeyTemplate.d0(TinkProtoParametersFormat.b(aeadParameters), ExtensionRegistryLite.b()), aead);
        } catch (InvalidProtocolBufferException e2) {
            throw new GeneralSecurityException(e2);
        }
    }

    public static boolean f(String str) {
        return e.contains(str);
    }

    public static Set g() {
        HashSet hashSet = new HashSet();
        hashSet.add("type.googleapis.com/google.crypto.tink.AesGcmKey");
        hashSet.add("type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key");
        hashSet.add("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key");
        hashSet.add("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey");
        hashSet.add("type.googleapis.com/google.crypto.tink.AesGcmSivKey");
        hashSet.add("type.googleapis.com/google.crypto.tink.AesEaxKey");
        return Collections.unmodifiableSet(hashSet);
    }

    @Override // com.google.crypto.tink.Aead
    public byte[] a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        Key keyC = MutableKeyCreationRegistry.f().c(this.b, null);
        byte[] bArrA = this.c.a(((ProtoKeySerialization) MutableSerializationRegistry.c().n(keyC, ProtoKeySerialization.class, InsecureSecretKeyAccess.a())).g().L(), d);
        if (bArrA.length <= 4096) {
            return c(bArrA, ((Aead) MutablePrimitiveRegistry.b().a(keyC, Aead.class)).a(bArr, bArr2));
        }
        av3.a("length of encrypted DEK too large");
        return null;
    }

    @Override // com.google.crypto.tink.Aead
    public byte[] b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        try {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
            int i = byteBufferWrap.getInt();
            if (i <= 0 || i > 4096 || i > bArr.length - 4) {
                throw new GeneralSecurityException("length of encrypted DEK too large");
            }
            byte[] bArr3 = new byte[i];
            byteBufferWrap.get(bArr3, 0, i);
            byte[] bArr4 = new byte[byteBufferWrap.remaining()];
            byteBufferWrap.get(bArr4, 0, byteBufferWrap.remaining());
            return ((Aead) MutablePrimitiveRegistry.b().a(MutableSerializationRegistry.c().f(ProtoKeySerialization.b(this.a, ByteString.q(this.c.b(bArr3, d)), KeyData.KeyMaterialType.SYMMETRIC, OutputPrefixType.RAW, null), InsecureSecretKeyAccess.a()), Aead.class)).b(bArr4, bArr2);
        } catch (IndexOutOfBoundsException e2) {
            e = e2;
            bv3.a("invalid ciphertext", e);
            return null;
        } catch (NegativeArraySizeException e3) {
            e = e3;
            bv3.a("invalid ciphertext", e);
            return null;
        } catch (BufferUnderflowException e4) {
            e = e4;
            bv3.a("invalid ciphertext", e);
            return null;
        }
    }

    public final byte[] c(byte[] bArr, byte[] bArr2) {
        return ByteBuffer.allocate(bArr.length + 4 + bArr2.length).putInt(bArr.length).put(bArr).put(bArr2).array();
    }

    public final Parameters e(KeyTemplate keyTemplate) {
        return TinkProtoParametersFormat.a(((KeyTemplate) KeyTemplate.c0(keyTemplate).B(OutputPrefixType.RAW).build()).i());
    }
}
