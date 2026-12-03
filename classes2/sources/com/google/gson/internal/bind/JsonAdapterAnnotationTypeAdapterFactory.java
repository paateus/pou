package com.google.gson.internal.bind;

import com.google.gson.Gson;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonSerializer;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.internal.ConstructorConstructor;
import com.google.gson.reflect.TypeToken;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class JsonAdapterAnnotationTypeAdapterFactory implements TypeAdapterFactory {
    public static final TypeAdapterFactory c;
    public static final TypeAdapterFactory d;
    public final ConstructorConstructor a;
    public final ConcurrentMap b = new ConcurrentHashMap();

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class DummyTypeAdapterFactory implements TypeAdapterFactory {
        private DummyTypeAdapterFactory() {
        }

        @Override // com.google.gson.TypeAdapterFactory
        public TypeAdapter a(Gson gson, TypeToken typeToken) {
            throw new AssertionError("Factory should not be used");
        }
    }

    static {
        c = new DummyTypeAdapterFactory();
        d = new DummyTypeAdapterFactory();
    }

    public JsonAdapterAnnotationTypeAdapterFactory(ConstructorConstructor constructorConstructor) {
        this.a = constructorConstructor;
    }

    public static Object b(ConstructorConstructor constructorConstructor, Class cls) {
        return constructorConstructor.w(TypeToken.a(cls), true).a();
    }

    public static JsonAdapter c(Class cls) {
        return (JsonAdapter) cls.getAnnotation(JsonAdapter.class);
    }

    @Override // com.google.gson.TypeAdapterFactory
    public TypeAdapter a(Gson gson, TypeToken typeToken) {
        JsonAdapter jsonAdapterC = c(typeToken.c());
        if (jsonAdapterC == null) {
            return null;
        }
        return d(this.a, gson, typeToken, jsonAdapterC, true);
    }

    public TypeAdapter d(ConstructorConstructor constructorConstructor, Gson gson, TypeToken typeToken, JsonAdapter jsonAdapter, boolean z) {
        TypeAdapter typeAdapterA;
        Object objB = b(constructorConstructor, jsonAdapter.value());
        boolean zNullSafe = jsonAdapter.nullSafe();
        if (objB instanceof TypeAdapter) {
            typeAdapterA = (TypeAdapter) objB;
        } else if (objB instanceof TypeAdapterFactory) {
            TypeAdapterFactory typeAdapterFactoryF = (TypeAdapterFactory) objB;
            if (z) {
                typeAdapterFactoryF = f(typeToken.c(), typeAdapterFactoryF);
            }
            typeAdapterA = typeAdapterFactoryF.a(gson, typeToken);
        } else {
            boolean z2 = objB instanceof JsonSerializer;
            if (!z2 && !(objB instanceof JsonDeserializer)) {
                throw new IllegalArgumentException("Invalid attempt to bind an instance of " + objB.getClass().getName() + " as a @JsonAdapter for " + typeToken.toString() + ". @JsonAdapter value must be a TypeAdapter, TypeAdapterFactory, JsonSerializer or JsonDeserializer.");
            }
            TreeTypeAdapter treeTypeAdapter = new TreeTypeAdapter(z2 ? (JsonSerializer) objB : null, objB instanceof JsonDeserializer ? (JsonDeserializer) objB : null, gson, typeToken, z ? c : d, zNullSafe);
            zNullSafe = false;
            typeAdapterA = treeTypeAdapter;
        }
        return (typeAdapterA == null || !zNullSafe) ? typeAdapterA : typeAdapterA.a();
    }

    public boolean e(TypeToken typeToken, TypeAdapterFactory typeAdapterFactory) {
        Objects.requireNonNull(typeToken);
        Objects.requireNonNull(typeAdapterFactory);
        if (typeAdapterFactory == c) {
            return true;
        }
        Class clsC = typeToken.c();
        TypeAdapterFactory typeAdapterFactory2 = (TypeAdapterFactory) this.b.get(clsC);
        if (typeAdapterFactory2 != null) {
            return typeAdapterFactory2 == typeAdapterFactory;
        }
        JsonAdapter jsonAdapterC = c(clsC);
        if (jsonAdapterC == null) {
            return false;
        }
        Class clsValue = jsonAdapterC.value();
        return TypeAdapterFactory.class.isAssignableFrom(clsValue) && f(clsC, (TypeAdapterFactory) b(this.a, clsValue)) == typeAdapterFactory;
    }

    public final TypeAdapterFactory f(Class cls, TypeAdapterFactory typeAdapterFactory) {
        TypeAdapterFactory typeAdapterFactory2 = (TypeAdapterFactory) this.b.putIfAbsent(cls, typeAdapterFactory);
        return typeAdapterFactory2 != null ? typeAdapterFactory2 : typeAdapterFactory;
    }
}
