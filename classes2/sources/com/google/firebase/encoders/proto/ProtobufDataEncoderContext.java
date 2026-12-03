package com.google.firebase.encoders.proto;

import com.google.firebase.encoders.EncodingException;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import com.google.firebase.encoders.ValueEncoder;
import com.google.firebase.encoders.proto.Protobuf;
import com.unity3d.services.UnityAdsConstants;
import com.vungle.ads.internal.protos.Sdk;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
final class ProtobufDataEncoderContext implements ObjectEncoderContext {
    public static final Charset f = Charset.forName("UTF-8");
    public static final FieldDescriptor g = FieldDescriptor.a("key").b(AtProtobuf.b().c(1).a()).a();
    public static final FieldDescriptor h = FieldDescriptor.a("value").b(AtProtobuf.b().c(2).a()).a();
    public static final ObjectEncoder i = new ObjectEncoder() { // from class: com.google.firebase.encoders.proto.a
        @Override // com.google.firebase.encoders.ObjectEncoder
        public final void a(Object obj, Object obj2) {
            ProtobufDataEncoderContext.b((Map.Entry) obj, (ObjectEncoderContext) obj2);
        }
    };
    public OutputStream a;
    public final Map b;
    public final Map c;
    public final ObjectEncoder d;
    public final ProtobufValueEncoderContext e = new ProtobufValueEncoderContext(this);

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    /* renamed from: com.google.firebase.encoders.proto.ProtobufDataEncoderContext$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[Protobuf.IntEncoding.values().length];
            a = iArr;
            try {
                iArr[Protobuf.IntEncoding.DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[Protobuf.IntEncoding.SIGNED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[Protobuf.IntEncoding.FIXED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public ProtobufDataEncoderContext(OutputStream outputStream, Map map, Map map2, ObjectEncoder objectEncoder) {
        this.a = outputStream;
        this.b = map;
        this.c = map2;
        this.d = objectEncoder;
    }

    public static /* synthetic */ void b(Map.Entry entry, ObjectEncoderContext objectEncoderContext) {
        objectEncoderContext.d(g, entry.getKey());
        objectEncoderContext.d(h, entry.getValue());
    }

    public static ByteBuffer l(int i2) {
        return ByteBuffer.allocate(i2).order(ByteOrder.LITTLE_ENDIAN);
    }

    public static Protobuf q(FieldDescriptor fieldDescriptor) {
        Protobuf protobuf = (Protobuf) fieldDescriptor.c(Protobuf.class);
        if (protobuf != null) {
            return protobuf;
        }
        throw new EncodingException("Field has no @Protobuf config");
    }

    public static int r(FieldDescriptor fieldDescriptor) {
        Protobuf protobuf = (Protobuf) fieldDescriptor.c(Protobuf.class);
        if (protobuf != null) {
            return protobuf.tag();
        }
        throw new EncodingException("Field has no @Protobuf config");
    }

    public ObjectEncoderContext c(FieldDescriptor fieldDescriptor, double d, boolean z) throws IOException {
        if (z && d == 0.0d) {
            return this;
        }
        s((r(fieldDescriptor) << 3) | 1);
        this.a.write(l(8).putDouble(d).array());
        return this;
    }

    public ObjectEncoderContext d(FieldDescriptor fieldDescriptor, Object obj) {
        return f(fieldDescriptor, obj, true);
    }

    public ObjectEncoderContext e(FieldDescriptor fieldDescriptor, float f2, boolean z) throws IOException {
        if (z && f2 == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            return this;
        }
        s((r(fieldDescriptor) << 3) | 5);
        this.a.write(l(4).putFloat(f2).array());
        return this;
    }

    public ObjectEncoderContext f(FieldDescriptor fieldDescriptor, Object obj, boolean z) throws IOException {
        if (obj != null) {
            if (obj instanceof CharSequence) {
                CharSequence charSequence = (CharSequence) obj;
                if (!z || charSequence.length() != 0) {
                    s((r(fieldDescriptor) << 3) | 2);
                    byte[] bytes = charSequence.toString().getBytes(f);
                    s(bytes.length);
                    this.a.write(bytes);
                    return this;
                }
            } else if (obj instanceof Collection) {
                Iterator it = ((Collection) obj).iterator();
                while (it.hasNext()) {
                    f(fieldDescriptor, it.next(), false);
                }
            } else if (obj instanceof Map) {
                Iterator it2 = ((Map) obj).entrySet().iterator();
                while (it2.hasNext()) {
                    n(i, fieldDescriptor, (Map.Entry) it2.next(), false);
                }
            } else {
                if (obj instanceof Double) {
                    return c(fieldDescriptor, ((Double) obj).doubleValue(), z);
                }
                if (obj instanceof Float) {
                    return e(fieldDescriptor, ((Float) obj).floatValue(), z);
                }
                if (obj instanceof Number) {
                    return j(fieldDescriptor, ((Number) obj).longValue(), z);
                }
                if (obj instanceof Boolean) {
                    return k(fieldDescriptor, ((Boolean) obj).booleanValue(), z);
                }
                if (!(obj instanceof byte[])) {
                    ObjectEncoder objectEncoder = (ObjectEncoder) this.b.get(obj.getClass());
                    if (objectEncoder != null) {
                        return n(objectEncoder, fieldDescriptor, obj, z);
                    }
                    ValueEncoder valueEncoder = (ValueEncoder) this.c.get(obj.getClass());
                    return valueEncoder != null ? o(valueEncoder, fieldDescriptor, obj, z) : obj instanceof ProtoEnum ? g(fieldDescriptor, ((ProtoEnum) obj).getNumber()) : obj instanceof Enum ? g(fieldDescriptor, ((Enum) obj).ordinal()) : n(this.d, fieldDescriptor, obj, z);
                }
                byte[] bArr = (byte[]) obj;
                if (!z || bArr.length != 0) {
                    s((r(fieldDescriptor) << 3) | 2);
                    s(bArr.length);
                    this.a.write(bArr);
                    return this;
                }
            }
        }
        return this;
    }

    public ProtobufDataEncoderContext g(FieldDescriptor fieldDescriptor, int i2) {
        return h(fieldDescriptor, i2, true);
    }

    public ProtobufDataEncoderContext h(FieldDescriptor fieldDescriptor, int i2, boolean z) throws IOException {
        if (!z || i2 != 0) {
            Protobuf protobufQ = q(fieldDescriptor);
            int i3 = AnonymousClass1.a[protobufQ.intEncoding().ordinal()];
            if (i3 == 1) {
                s(protobufQ.tag() << 3);
                s(i2);
                return this;
            }
            if (i3 == 2) {
                s(protobufQ.tag() << 3);
                s((i2 << 1) ^ (i2 >> 31));
                return this;
            }
            if (i3 == 3) {
                s((protobufQ.tag() << 3) | 5);
                this.a.write(l(4).putInt(i2).array());
                return this;
            }
        }
        return this;
    }

    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public ProtobufDataEncoderContext a(FieldDescriptor fieldDescriptor, long j) {
        return j(fieldDescriptor, j, true);
    }

    public ProtobufDataEncoderContext j(FieldDescriptor fieldDescriptor, long j, boolean z) throws IOException {
        if (!z || j != 0) {
            Protobuf protobufQ = q(fieldDescriptor);
            int i2 = AnonymousClass1.a[protobufQ.intEncoding().ordinal()];
            if (i2 == 1) {
                s(protobufQ.tag() << 3);
                t(j);
                return this;
            }
            if (i2 == 2) {
                s(protobufQ.tag() << 3);
                t((j >> 63) ^ (j << 1));
                return this;
            }
            if (i2 == 3) {
                s((protobufQ.tag() << 3) | 1);
                this.a.write(l(8).putLong(j).array());
                return this;
            }
        }
        return this;
    }

    public ProtobufDataEncoderContext k(FieldDescriptor fieldDescriptor, boolean z, boolean z2) {
        return h(fieldDescriptor, z ? 1 : 0, z2);
    }

    public final long m(ObjectEncoder objectEncoder, Object obj) throws IOException {
        LengthCountingOutputStream lengthCountingOutputStream = new LengthCountingOutputStream();
        try {
            OutputStream outputStream = this.a;
            this.a = lengthCountingOutputStream;
            try {
                objectEncoder.a(obj, this);
                this.a = outputStream;
                long jA = lengthCountingOutputStream.a();
                lengthCountingOutputStream.close();
                return jA;
            } catch (Throwable th) {
                this.a = outputStream;
                throw th;
            }
        } catch (Throwable th2) {
            try {
                lengthCountingOutputStream.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    public final ProtobufDataEncoderContext n(ObjectEncoder objectEncoder, FieldDescriptor fieldDescriptor, Object obj, boolean z) throws IOException {
        long jM = m(objectEncoder, obj);
        if (z && jM == 0) {
            return this;
        }
        s((r(fieldDescriptor) << 3) | 2);
        t(jM);
        objectEncoder.a(obj, this);
        return this;
    }

    public final ProtobufDataEncoderContext o(ValueEncoder valueEncoder, FieldDescriptor fieldDescriptor, Object obj, boolean z) {
        this.e.d(fieldDescriptor, z);
        valueEncoder.a(obj, this.e);
        return this;
    }

    public ProtobufDataEncoderContext p(Object obj) {
        if (obj == null) {
            return this;
        }
        ObjectEncoder objectEncoder = (ObjectEncoder) this.b.get(obj.getClass());
        if (objectEncoder != null) {
            objectEncoder.a(obj, this);
            return this;
        }
        throw new EncodingException("No encoder for " + obj.getClass());
    }

    public final void s(int i2) throws IOException {
        while (true) {
            long j = i2 & (-128);
            OutputStream outputStream = this.a;
            if (j == 0) {
                outputStream.write(i2 & Sdk.SDKError.Reason.ASSET_FAILED_MAX_SPACE_EXCEEDED_VALUE);
                return;
            } else {
                outputStream.write((i2 & Sdk.SDKError.Reason.ASSET_FAILED_MAX_SPACE_EXCEEDED_VALUE) | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE);
                i2 >>>= 7;
            }
        }
    }

    public final void t(long j) throws IOException {
        while (true) {
            long j2 = (-128) & j;
            OutputStream outputStream = this.a;
            if (j2 == 0) {
                outputStream.write(((int) j) & Sdk.SDKError.Reason.ASSET_FAILED_MAX_SPACE_EXCEEDED_VALUE);
                return;
            } else {
                outputStream.write((((int) j) & Sdk.SDKError.Reason.ASSET_FAILED_MAX_SPACE_EXCEEDED_VALUE) | Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE);
                j >>>= 7;
            }
        }
    }
}
