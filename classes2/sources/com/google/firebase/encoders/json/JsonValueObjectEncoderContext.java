package com.google.firebase.encoders.json;

import android.util.Base64;
import android.util.JsonWriter;
import com.google.firebase.encoders.EncodingException;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import com.google.firebase.encoders.ValueEncoder;
import com.google.firebase.encoders.ValueEncoderContext;
import java.io.IOException;
import java.io.Writer;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
final class JsonValueObjectEncoderContext implements ObjectEncoderContext, ValueEncoderContext {
    public JsonValueObjectEncoderContext a = null;
    public boolean b = true;
    public final JsonWriter c;
    public final Map d;
    public final Map e;
    public final ObjectEncoder f;
    public final boolean g;

    public JsonValueObjectEncoderContext(Writer writer, Map map, Map map2, ObjectEncoder objectEncoder, boolean z) {
        this.c = new JsonWriter(writer);
        this.d = map;
        this.e = map2;
        this.f = objectEncoder;
        this.g = z;
    }

    public ObjectEncoderContext a(FieldDescriptor fieldDescriptor, long j) {
        return h(fieldDescriptor.b(), j);
    }

    public ObjectEncoderContext d(FieldDescriptor fieldDescriptor, Object obj) {
        return i(fieldDescriptor.b(), obj);
    }

    public JsonValueObjectEncoderContext e(long j) throws IOException {
        q();
        this.c.value(j);
        return this;
    }

    public JsonValueObjectEncoderContext f(Object obj, boolean z) throws IOException {
        if (z && l(obj)) {
            throw new EncodingException(String.format("%s cannot be encoded inline", obj == null ? null : obj.getClass()));
        }
        if (obj == null) {
            this.c.nullValue();
            return this;
        }
        if (obj instanceof Number) {
            this.c.value((Number) obj);
            return this;
        }
        int i = 0;
        if (!obj.getClass().isArray()) {
            if (obj instanceof Collection) {
                this.c.beginArray();
                Iterator it = ((Collection) obj).iterator();
                while (it.hasNext()) {
                    f(it.next(), false);
                }
                this.c.endArray();
                return this;
            }
            if (obj instanceof Map) {
                this.c.beginObject();
                for (Map.Entry entry : ((Map) obj).entrySet()) {
                    Object key = entry.getKey();
                    try {
                        i((String) key, entry.getValue());
                    } catch (ClassCastException e) {
                        throw new EncodingException(String.format("Only String keys are currently supported in maps, got %s of type %s instead.", key, key.getClass()), e);
                    }
                }
                this.c.endObject();
                return this;
            }
            ObjectEncoder objectEncoder = (ObjectEncoder) this.d.get(obj.getClass());
            if (objectEncoder != null) {
                return n(objectEncoder, obj, z);
            }
            ValueEncoder valueEncoder = (ValueEncoder) this.e.get(obj.getClass());
            if (valueEncoder != null) {
                valueEncoder.a(obj, this);
                return this;
            }
            if (!(obj instanceof Enum)) {
                return n(this.f, obj, z);
            }
            b(((Enum) obj).name());
            return this;
        }
        if (obj instanceof byte[]) {
            return k((byte[]) obj);
        }
        this.c.beginArray();
        if (obj instanceof int[]) {
            int length = ((int[]) obj).length;
            while (i < length) {
                this.c.value(r6[i]);
                i++;
            }
        } else if (obj instanceof long[]) {
            long[] jArr = (long[]) obj;
            int length2 = jArr.length;
            while (i < length2) {
                e(jArr[i]);
                i++;
            }
        } else if (obj instanceof double[]) {
            double[] dArr = (double[]) obj;
            int length3 = dArr.length;
            while (i < length3) {
                this.c.value(dArr[i]);
                i++;
            }
        } else if (obj instanceof boolean[]) {
            boolean[] zArr = (boolean[]) obj;
            int length4 = zArr.length;
            while (i < length4) {
                this.c.value(zArr[i]);
                i++;
            }
        } else if (obj instanceof Number[]) {
            for (Number number : (Number[]) obj) {
                f(number, false);
            }
        } else {
            for (Object obj2 : (Object[]) obj) {
                f(obj2, false);
            }
        }
        this.c.endArray();
        return this;
    }

    @Override // com.google.firebase.encoders.ValueEncoderContext
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public JsonValueObjectEncoderContext b(String str) throws IOException {
        q();
        this.c.value(str);
        return this;
    }

    public JsonValueObjectEncoderContext h(String str, long j) throws IOException {
        q();
        this.c.name(str);
        return e(j);
    }

    public JsonValueObjectEncoderContext i(String str, Object obj) {
        return this.g ? p(str, obj) : o(str, obj);
    }

    @Override // com.google.firebase.encoders.ValueEncoderContext
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    public JsonValueObjectEncoderContext c(boolean z) throws IOException {
        q();
        this.c.value(z);
        return this;
    }

    public JsonValueObjectEncoderContext k(byte[] bArr) throws IOException {
        q();
        JsonWriter jsonWriter = this.c;
        if (bArr == null) {
            jsonWriter.nullValue();
            return this;
        }
        jsonWriter.value(Base64.encodeToString(bArr, 2));
        return this;
    }

    public final boolean l(Object obj) {
        return obj == null || obj.getClass().isArray() || (obj instanceof Collection) || (obj instanceof Date) || (obj instanceof Enum) || (obj instanceof Number);
    }

    public void m() throws IOException {
        q();
        this.c.flush();
    }

    public JsonValueObjectEncoderContext n(ObjectEncoder objectEncoder, Object obj, boolean z) throws IOException {
        if (!z) {
            this.c.beginObject();
        }
        objectEncoder.a(obj, this);
        if (!z) {
            this.c.endObject();
        }
        return this;
    }

    public final JsonValueObjectEncoderContext o(String str, Object obj) throws IOException {
        q();
        this.c.name(str);
        if (obj != null) {
            return f(obj, false);
        }
        this.c.nullValue();
        return this;
    }

    public final JsonValueObjectEncoderContext p(String str, Object obj) throws IOException {
        if (obj == null) {
            return this;
        }
        q();
        this.c.name(str);
        return f(obj, false);
    }

    public final void q() throws IOException {
        if (!this.b) {
            t72.a("Parent context used since this context was created. Cannot use this context anymore.");
            return;
        }
        JsonValueObjectEncoderContext jsonValueObjectEncoderContext = this.a;
        if (jsonValueObjectEncoderContext != null) {
            jsonValueObjectEncoderContext.q();
            this.a.b = false;
            this.a = null;
            this.c.endObject();
        }
    }
}
