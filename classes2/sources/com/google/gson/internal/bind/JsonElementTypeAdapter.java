package com.google.gson.internal.bind;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.google.gson.TypeAdapter;
import com.google.gson.internal.LazilyParsedNumber;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import defpackage.h31;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
class JsonElementTypeAdapter extends TypeAdapter<JsonElement> {
    public static final JsonElementTypeAdapter a = new JsonElementTypeAdapter();

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    /* renamed from: com.google.gson.internal.bind.JsonElementTypeAdapter$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[JsonToken.values().length];
            a = iArr;
            try {
                iArr[JsonToken.BEGIN_ARRAY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[JsonToken.BEGIN_OBJECT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[JsonToken.STRING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[JsonToken.NUMBER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[JsonToken.BOOLEAN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[JsonToken.NULL.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    private JsonElementTypeAdapter() {
    }

    private JsonElement f(JsonReader jsonReader, JsonToken jsonToken) throws IOException {
        int i = AnonymousClass1.a[jsonToken.ordinal()];
        if (i == 3) {
            return new JsonPrimitive(jsonReader.nextString());
        }
        if (i == 4) {
            return new JsonPrimitive(new LazilyParsedNumber(jsonReader.nextString()));
        }
        if (i == 5) {
            return new JsonPrimitive(Boolean.valueOf(jsonReader.nextBoolean()));
        }
        if (i == 6) {
            jsonReader.nextNull();
            return JsonNull.a;
        }
        h31.a("Unexpected token: ", jsonToken);
        return null;
    }

    private JsonElement g(JsonReader jsonReader, JsonToken jsonToken) throws IOException {
        int i = AnonymousClass1.a[jsonToken.ordinal()];
        if (i == 1) {
            jsonReader.beginArray();
            return new JsonArray();
        }
        if (i != 2) {
            return null;
        }
        jsonReader.beginObject();
        return new JsonObject();
    }

    @Override // com.google.gson.TypeAdapter
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public JsonElement b(JsonReader jsonReader) throws IOException {
        if (jsonReader instanceof JsonTreeReader) {
            return ((JsonTreeReader) jsonReader).b();
        }
        JsonToken jsonTokenPeek = jsonReader.peek();
        JsonElement jsonElementG = g(jsonReader, jsonTokenPeek);
        if (jsonElementG == null) {
            return f(jsonReader, jsonTokenPeek);
        }
        ArrayDeque arrayDeque = new ArrayDeque();
        while (true) {
            if (jsonReader.hasNext()) {
                String strNextName = jsonElementG instanceof JsonObject ? jsonReader.nextName() : null;
                JsonToken jsonTokenPeek2 = jsonReader.peek();
                JsonElement jsonElementG2 = g(jsonReader, jsonTokenPeek2);
                boolean z = jsonElementG2 != null;
                if (jsonElementG2 == null) {
                    jsonElementG2 = f(jsonReader, jsonTokenPeek2);
                }
                if (jsonElementG instanceof JsonArray) {
                    ((JsonArray) jsonElementG).x(jsonElementG2);
                } else {
                    ((JsonObject) jsonElementG).x(strNextName, jsonElementG2);
                }
                if (z) {
                    arrayDeque.addLast(jsonElementG);
                    jsonElementG = jsonElementG2;
                }
            } else {
                if (jsonElementG instanceof JsonArray) {
                    jsonReader.endArray();
                } else {
                    jsonReader.endObject();
                }
                if (arrayDeque.isEmpty()) {
                    return jsonElementG;
                }
                jsonElementG = (JsonElement) arrayDeque.removeLast();
            }
        }
    }

    @Override // com.google.gson.TypeAdapter
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public void d(JsonWriter jsonWriter, JsonElement jsonElement) throws IOException {
        if (jsonElement == null || jsonElement.u()) {
            jsonWriter.nullValue();
            return;
        }
        if (jsonElement.w()) {
            JsonPrimitive jsonPrimitiveK = jsonElement.k();
            if (jsonPrimitiveK.D()) {
                jsonWriter.value(jsonPrimitiveK.q());
                return;
            } else if (jsonPrimitiveK.B()) {
                jsonWriter.value(jsonPrimitiveK.d());
                return;
            } else {
                jsonWriter.value(jsonPrimitiveK.r());
                return;
            }
        }
        if (jsonElement.s()) {
            jsonWriter.beginArray();
            Iterator it = jsonElement.h().iterator();
            while (it.hasNext()) {
                d(jsonWriter, (JsonElement) it.next());
            }
            jsonWriter.endArray();
            return;
        }
        if (!jsonElement.v()) {
            on.a("Couldn't write ", jsonElement.getClass());
            return;
        }
        jsonWriter.beginObject();
        for (Map.Entry entry : jsonElement.i().entrySet()) {
            jsonWriter.name((String) entry.getKey());
            d(jsonWriter, (JsonElement) entry.getValue());
        }
        jsonWriter.endObject();
    }
}
