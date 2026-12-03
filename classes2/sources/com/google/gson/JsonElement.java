package com.google.gson;

import com.google.gson.internal.Streams;
import com.google.gson.stream.JsonWriter;
import defpackage.h31;
import java.io.IOException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class JsonElement {
    @Deprecated
    public JsonElement() {
    }

    public abstract JsonElement c();

    public boolean d() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    public double e() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    public float f() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    public int g() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    public JsonArray h() {
        if (s()) {
            return (JsonArray) this;
        }
        h31.a("Not a JSON Array: ", this);
        return null;
    }

    public JsonObject i() {
        if (v()) {
            return (JsonObject) this;
        }
        h31.a("Not a JSON Object: ", this);
        return null;
    }

    public JsonPrimitive k() {
        if (w()) {
            return (JsonPrimitive) this;
        }
        h31.a("Not a JSON Primitive: ", this);
        return null;
    }

    public long o() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    public Number q() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    public String r() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    public boolean s() {
        return this instanceof JsonArray;
    }

    public String toString() {
        try {
            StringBuilder sb = new StringBuilder();
            JsonWriter jsonWriter = new JsonWriter(Streams.c(sb));
            jsonWriter.setStrictness(Strictness.LENIENT);
            Streams.b(this, jsonWriter);
            return sb.toString();
        } catch (IOException e) {
            mn.a(e);
            return null;
        }
    }

    public boolean u() {
        return this instanceof JsonNull;
    }

    public boolean v() {
        return this instanceof JsonObject;
    }

    public boolean w() {
        return this instanceof JsonPrimitive;
    }
}
