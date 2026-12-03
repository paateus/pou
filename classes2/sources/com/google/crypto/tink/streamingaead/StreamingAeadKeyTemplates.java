package com.google.crypto.tink.streamingaead;

import com.google.crypto.tink.proto.AesCtrHmacStreamingKeyFormat;
import com.google.crypto.tink.proto.AesCtrHmacStreamingParams;
import com.google.crypto.tink.proto.AesGcmHkdfStreamingKeyFormat;
import com.google.crypto.tink.proto.AesGcmHkdfStreamingParams;
import com.google.crypto.tink.proto.HashType;
import com.google.crypto.tink.proto.HmacParams;
import com.google.crypto.tink.proto.KeyTemplate;
import com.google.crypto.tink.proto.OutputPrefixType;
import com.google.protobuf.CodedOutputStream;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@Deprecated
/* loaded from: /content/classes2.dex */
public final class StreamingAeadKeyTemplates {
    public static final KeyTemplate a;
    public static final KeyTemplate b;
    public static final KeyTemplate c;
    public static final KeyTemplate d;
    public static final KeyTemplate e;
    public static final KeyTemplate f;
    public static final KeyTemplate g;
    public static final KeyTemplate h;

    static {
        HashType hashType = HashType.SHA256;
        a = a(16, hashType, 16, hashType, 32, CodedOutputStream.DEFAULT_BUFFER_SIZE);
        b = a(16, hashType, 16, hashType, 32, 1048576);
        c = a(32, hashType, 32, hashType, 32, CodedOutputStream.DEFAULT_BUFFER_SIZE);
        d = a(32, hashType, 32, hashType, 32, 1048576);
        e = b(16, hashType, 16, CodedOutputStream.DEFAULT_BUFFER_SIZE);
        f = b(16, hashType, 16, 1048576);
        g = b(32, hashType, 32, CodedOutputStream.DEFAULT_BUFFER_SIZE);
        h = b(32, hashType, 32, 1048576);
    }

    private StreamingAeadKeyTemplates() {
    }

    public static KeyTemplate a(int i, HashType hashType, int i2, HashType hashType2, int i3, int i4) {
        return (KeyTemplate) KeyTemplate.b0().D(((AesCtrHmacStreamingKeyFormat) AesCtrHmacStreamingKeyFormat.Y().C((AesCtrHmacStreamingParams) AesCtrHmacStreamingParams.d0().B(i4).C(i2).D(hashType).F((HmacParams) HmacParams.Z().B(hashType2).C(i3).build()).build()).B(i).build()).toByteString()).C(AesCtrHmacStreamingKeyManager.c()).B(OutputPrefixType.RAW).build();
    }

    public static KeyTemplate b(int i, HashType hashType, int i2, int i3) {
        return (KeyTemplate) KeyTemplate.b0().D(((AesGcmHkdfStreamingKeyFormat) AesGcmHkdfStreamingKeyFormat.Z().B(i).C((AesGcmHkdfStreamingParams) AesGcmHkdfStreamingParams.b0().B(i3).C(i2).D(hashType).build()).build()).toByteString()).C(AesGcmHkdfStreamingKeyManager.d()).B(OutputPrefixType.RAW).build();
    }
}
