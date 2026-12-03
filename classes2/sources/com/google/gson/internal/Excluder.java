package com.google.gson.internal;

import com.google.gson.ExclusionStrategy;
import com.google.gson.FieldAttributes;
import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.Since;
import com.google.gson.annotations.Until;
import com.google.gson.internal.reflect.ReflectionHelper;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import com.vungle.ads.internal.protos.Sdk;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class Excluder implements TypeAdapterFactory, Cloneable {
    public static final Excluder g = new Excluder();
    public double a = -1.0d;
    public int b = Sdk.SDKError.Reason.PRIVACY_URL_ERROR_VALUE;
    public boolean c = true;
    public boolean d;
    public List e;
    public List f;

    public Excluder() {
        List list = Collections.EMPTY_LIST;
        this.e = list;
        this.f = list;
    }

    public static boolean i(Class cls) {
        return cls.isMemberClass() && !ReflectionHelper.n(cls);
    }

    @Override // com.google.gson.TypeAdapterFactory
    public TypeAdapter a(final Gson gson, final TypeToken typeToken) {
        Class clsC = typeToken.c();
        final boolean zF = f(clsC, true);
        final boolean zF2 = f(clsC, false);
        if (zF || zF2) {
            return new TypeAdapter<Object>() { // from class: com.google.gson.internal.Excluder.1
                public volatile TypeAdapter a;

                @Override // com.google.gson.TypeAdapter
                public Object b(JsonReader jsonReader) throws IOException {
                    if (!zF2) {
                        return e().b(jsonReader);
                    }
                    jsonReader.skipValue();
                    return null;
                }

                @Override // com.google.gson.TypeAdapter
                public void d(JsonWriter jsonWriter, Object obj) throws IOException {
                    if (zF) {
                        jsonWriter.nullValue();
                    } else {
                        e().d(jsonWriter, obj);
                    }
                }

                public final TypeAdapter e() {
                    TypeAdapter typeAdapter = this.a;
                    if (typeAdapter != null) {
                        return typeAdapter;
                    }
                    TypeAdapter delegateAdapter = gson.getDelegateAdapter(Excluder.this, typeToken);
                    this.a = delegateAdapter;
                    return delegateAdapter;
                }
            };
        }
        return null;
    }

    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public Excluder clone() {
        try {
            return (Excluder) super.clone();
        } catch (CloneNotSupportedException e) {
            mn.a(e);
            return null;
        }
    }

    public Excluder d() {
        Excluder excluderClone = clone();
        excluderClone.c = false;
        return excluderClone;
    }

    public boolean f(Class cls, boolean z) {
        if (this.a != -1.0d && !m((Since) cls.getAnnotation(Since.class), (Until) cls.getAnnotation(Until.class))) {
            return true;
        }
        if (!this.c && i(cls)) {
            return true;
        }
        if (!z && !Enum.class.isAssignableFrom(cls) && ReflectionHelper.l(cls)) {
            return true;
        }
        Iterator it = (z ? this.e : this.f).iterator();
        while (it.hasNext()) {
            if (((ExclusionStrategy) it.next()).b(cls)) {
                return true;
            }
        }
        return false;
    }

    public boolean g(Field field, boolean z) {
        Expose expose;
        if ((this.b & field.getModifiers()) != 0) {
            return true;
        }
        if ((this.a != -1.0d && !m((Since) field.getAnnotation(Since.class), (Until) field.getAnnotation(Until.class))) || field.isSynthetic()) {
            return true;
        }
        if ((this.d && ((expose = (Expose) field.getAnnotation(Expose.class)) == null || (!z ? expose.deserialize() : expose.serialize()))) || f(field.getType(), z)) {
            return true;
        }
        List list = z ? this.e : this.f;
        if (list.isEmpty()) {
            return false;
        }
        FieldAttributes fieldAttributes = new FieldAttributes(field);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (((ExclusionStrategy) it.next()).a(fieldAttributes)) {
                return true;
            }
        }
        return false;
    }

    public Excluder h() {
        Excluder excluderClone = clone();
        excluderClone.d = true;
        return excluderClone;
    }

    public final boolean j(Since since) {
        if (since != null) {
            return this.a >= since.value();
        }
        return true;
    }

    public final boolean l(Until until) {
        if (until != null) {
            return this.a < until.value();
        }
        return true;
    }

    public final boolean m(Since since, Until until) {
        return j(since) && l(until);
    }

    public Excluder n(ExclusionStrategy exclusionStrategy, boolean z, boolean z2) {
        Excluder excluderClone = clone();
        if (z) {
            ArrayList arrayList = new ArrayList(this.e);
            excluderClone.e = arrayList;
            arrayList.add(exclusionStrategy);
        }
        if (z2) {
            ArrayList arrayList2 = new ArrayList(this.f);
            excluderClone.f = arrayList2;
            arrayList2.add(exclusionStrategy);
        }
        return excluderClone;
    }

    public Excluder p(int... iArr) {
        Excluder excluderClone = clone();
        excluderClone.b = 0;
        for (int i : iArr) {
            excluderClone.b = i | excluderClone.b;
        }
        return excluderClone;
    }

    public Excluder q(double d) {
        Excluder excluderClone = clone();
        excluderClone.a = d;
        return excluderClone;
    }
}
