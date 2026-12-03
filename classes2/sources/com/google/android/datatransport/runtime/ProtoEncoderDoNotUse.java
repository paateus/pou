package com.google.android.datatransport.runtime;

import com.google.android.datatransport.runtime.firebase.transport.ClientMetrics;
import com.google.firebase.encoders.annotations.Encodable;
import com.google.firebase.encoders.proto.ProtobufEncoder;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@Encodable
/* loaded from: /content/classes2.dex */
public abstract class ProtoEncoderDoNotUse {
    public static final ProtobufEncoder a = ProtobufEncoder.a().d(AutoProtoEncoderDoNotUseEncoder.a).c();

    private ProtoEncoderDoNotUse() {
    }

    public static byte[] a(Object obj) {
        return a.c(obj);
    }

    public abstract ClientMetrics b();
}
