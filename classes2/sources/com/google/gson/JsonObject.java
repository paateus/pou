package com.google.gson;

import com.google.gson.internal.LinkedTreeMap;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class JsonObject extends JsonElement {
    public final LinkedTreeMap a = new LinkedTreeMap(false);

    public void B(String str, String str2) {
        x(str, str2 == null ? JsonNull.a : new JsonPrimitive(str2));
    }

    public Map C() {
        return this.a;
    }

    @Override // com.google.gson.JsonElement
    /* renamed from: D, reason: merged with bridge method [inline-methods] */
    public JsonObject c() {
        JsonObject jsonObject = new JsonObject();
        for (Map.Entry entry : this.a.entrySet()) {
            jsonObject.x((String) entry.getKey(), ((JsonElement) entry.getValue()).c());
        }
        return jsonObject;
    }

    public JsonElement E(String str) {
        return (JsonElement) this.a.get(str);
    }

    public JsonArray F(String str) {
        return (JsonArray) this.a.get(str);
    }

    public JsonObject H(String str) {
        return (JsonObject) this.a.get(str);
    }

    public boolean I(String str) {
        return this.a.containsKey(str);
    }

    public Set J() {
        return this.a.keySet();
    }

    public JsonElement K(String str) {
        return (JsonElement) this.a.remove(str);
    }

    public Set entrySet() {
        return this.a.entrySet();
    }

    public boolean equals(Object obj) {
        if (obj != this) {
            return (obj instanceof JsonObject) && ((JsonObject) obj).a.equals(this.a);
        }
        return true;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public boolean isEmpty() {
        return this.a.isEmpty();
    }

    public int size() {
        return this.a.size();
    }

    public void x(String str, JsonElement jsonElement) {
        LinkedTreeMap linkedTreeMap = this.a;
        if (jsonElement == null) {
            jsonElement = JsonNull.a;
        }
        linkedTreeMap.put(str, jsonElement);
    }

    public void y(String str, Boolean bool) {
        x(str, bool == null ? JsonNull.a : new JsonPrimitive(bool));
    }

    public void z(String str, Number number) {
        x(str, number == null ? JsonNull.a : new JsonPrimitive(number));
    }
}
