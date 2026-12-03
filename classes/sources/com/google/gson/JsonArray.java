package com.google.gson;

import defpackage.nb4;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class JsonArray extends JsonElement implements Iterable<JsonElement> {
    public final ArrayList a;

    public JsonArray() {
        this.a = new ArrayList();
    }

    public JsonElement B(int i) {
        return (JsonElement) this.a.get(i);
    }

    public final JsonElement C() {
        int size = this.a.size();
        if (size == 1) {
            return (JsonElement) this.a.get(0);
        }
        nb4.a("Array must have size 1, but has size ", size);
        return null;
    }

    public boolean d() {
        return C().d();
    }

    public double e() {
        return C().e();
    }

    public boolean equals(Object obj) {
        if (obj != this) {
            return (obj instanceof JsonArray) && ((JsonArray) obj).a.equals(this.a);
        }
        return true;
    }

    public float f() {
        return C().f();
    }

    public int g() {
        return C().g();
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public boolean isEmpty() {
        return this.a.isEmpty();
    }

    @Override // java.lang.Iterable
    public Iterator<JsonElement> iterator() {
        return this.a.iterator();
    }

    public long o() {
        return C().o();
    }

    public Number q() {
        return C().q();
    }

    public String r() {
        return C().r();
    }

    public int size() {
        return this.a.size();
    }

    public void x(JsonElement jsonElement) {
        if (jsonElement == null) {
            jsonElement = JsonNull.a;
        }
        this.a.add(jsonElement);
    }

    public void y(String str) {
        this.a.add(str == null ? JsonNull.a : new JsonPrimitive(str));
    }

    /* renamed from: z, reason: merged with bridge method [inline-methods] */
    public JsonArray c() {
        if (this.a.isEmpty()) {
            return new JsonArray();
        }
        JsonArray jsonArray = new JsonArray(this.a.size());
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            jsonArray.x(((JsonElement) obj).c());
        }
        return jsonArray;
    }

    public JsonArray(int i) {
        this.a = new ArrayList(i);
    }
}
