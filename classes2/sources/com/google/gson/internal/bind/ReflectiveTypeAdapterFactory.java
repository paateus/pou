package com.google.gson.internal.bind;

import com.google.gson.FieldNamingStrategy;
import com.google.gson.Gson;
import com.google.gson.JsonIOException;
import com.google.gson.JsonParseException;
import com.google.gson.JsonSyntaxException;
import com.google.gson.ReflectionAccessFilter;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.google.gson.internal.ConstructorConstructor;
import com.google.gson.internal.Excluder;
import com.google.gson.internal.GsonTypes;
import com.google.gson.internal.ObjectConstructor;
import com.google.gson.internal.Primitives;
import com.google.gson.internal.ReflectionAccessFilterHelper;
import com.google.gson.internal.TroubleshootingGuide;
import com.google.gson.internal.reflect.ReflectionHelper;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import com.unity3d.services.UnityAdsConstants;
import java.io.IOException;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class ReflectiveTypeAdapterFactory implements TypeAdapterFactory {
    public final ConstructorConstructor a;
    public final FieldNamingStrategy b;
    public final Excluder c;
    public final JsonAdapterAnnotationTypeAdapterFactory d;
    public final List e;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static abstract class Adapter<T, A> extends TypeAdapter<T> {
        public final FieldsData a;

        public Adapter(FieldsData fieldsData) {
            this.a = fieldsData;
        }

        @Override // com.google.gson.TypeAdapter
        public Object b(JsonReader jsonReader) throws IOException {
            if (jsonReader.peek() == JsonToken.NULL) {
                jsonReader.nextNull();
                return null;
            }
            Object objE = e();
            Map map = this.a.a;
            try {
                jsonReader.beginObject();
                while (jsonReader.hasNext()) {
                    BoundField boundField = (BoundField) map.get(jsonReader.nextName());
                    if (boundField == null) {
                        jsonReader.skipValue();
                    } else {
                        g(objE, jsonReader, boundField);
                    }
                }
                jsonReader.endObject();
                return f(objE);
            } catch (IllegalAccessException e) {
                throw ReflectionHelper.e(e);
            } catch (IllegalStateException e2) {
                throw new JsonSyntaxException(e2);
            }
        }

        @Override // com.google.gson.TypeAdapter
        public void d(JsonWriter jsonWriter, Object obj) throws IOException {
            if (obj == null) {
                jsonWriter.nullValue();
                return;
            }
            jsonWriter.beginObject();
            try {
                Iterator it = this.a.b.iterator();
                while (it.hasNext()) {
                    ((BoundField) it.next()).c(jsonWriter, obj);
                }
                jsonWriter.endObject();
            } catch (IllegalAccessException e) {
                throw ReflectionHelper.e(e);
            }
        }

        public abstract Object e();

        public abstract Object f(Object obj);

        public abstract void g(Object obj, JsonReader jsonReader, BoundField boundField);
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static abstract class BoundField {
        public final String a;
        public final Field b;
        public final String c;

        public BoundField(String str, Field field) {
            this.a = str;
            this.b = field;
            this.c = field.getName();
        }

        public abstract void a(JsonReader jsonReader, int i, Object[] objArr);

        public abstract void b(JsonReader jsonReader, Object obj);

        public abstract void c(JsonWriter jsonWriter, Object obj);
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class FieldsData {
        public static final FieldsData c = new FieldsData(Collections.EMPTY_MAP, Collections.EMPTY_LIST);
        public final Map a;
        public final List b;

        public FieldsData(Map map, List list) {
            this.a = map;
            this.b = list;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class RecordAdapter<T> extends Adapter<T, Object[]> {
        public static final Map e = j();
        public final Constructor b;
        public final Object[] c;
        public final Map d;

        public RecordAdapter(Class cls, FieldsData fieldsData, boolean z) throws SecurityException {
            super(fieldsData);
            this.d = new HashMap();
            Constructor constructorI = ReflectionHelper.i(cls);
            this.b = constructorI;
            if (z) {
                ReflectiveTypeAdapterFactory.c(null, constructorI);
            } else {
                ReflectionHelper.o(constructorI);
            }
            String[] strArrK = ReflectionHelper.k(cls);
            for (int i = 0; i < strArrK.length; i++) {
                this.d.put(strArrK[i], Integer.valueOf(i));
            }
            Class<?>[] parameterTypes = this.b.getParameterTypes();
            this.c = new Object[parameterTypes.length];
            for (int i2 = 0; i2 < parameterTypes.length; i2++) {
                this.c[i2] = e.get(parameterTypes[i2]);
            }
        }

        public static Map j() {
            HashMap map = new HashMap();
            map.put(Byte.TYPE, (byte) 0);
            map.put(Short.TYPE, (short) 0);
            map.put(Integer.TYPE, 0);
            map.put(Long.TYPE, 0L);
            map.put(Float.TYPE, Float.valueOf(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT));
            map.put(Double.TYPE, Double.valueOf(0.0d));
            map.put(Character.TYPE, (char) 0);
            map.put(Boolean.TYPE, Boolean.FALSE);
            return map;
        }

        @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.Adapter
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public Object[] e() {
            return (Object[]) this.c.clone();
        }

        @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.Adapter
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public Object f(Object[] objArr) {
            try {
                return this.b.newInstance(objArr);
            } catch (IllegalAccessException e2) {
                throw ReflectionHelper.e(e2);
            } catch (IllegalArgumentException e3) {
                e = e3;
                throw new RuntimeException("Failed to invoke constructor '" + ReflectionHelper.c(this.b) + "' with args " + Arrays.toString(objArr), e);
            } catch (InstantiationException e4) {
                e = e4;
                throw new RuntimeException("Failed to invoke constructor '" + ReflectionHelper.c(this.b) + "' with args " + Arrays.toString(objArr), e);
            } catch (InvocationTargetException e5) {
                en3.a("Failed to invoke constructor '" + ReflectionHelper.c(this.b) + "' with args " + Arrays.toString(objArr), e5.getCause());
                return null;
            }
        }

        @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.Adapter
        /* renamed from: k, reason: merged with bridge method [inline-methods] */
        public void g(Object[] objArr, JsonReader jsonReader, BoundField boundField) {
            Integer num = (Integer) this.d.get(boundField.c);
            if (num != null) {
                boundField.a(jsonReader, num.intValue(), objArr);
            } else {
                d3.a("Could not find the index in the constructor '", ReflectionHelper.c(this.b), "' for field with name '", boundField.c, "', unable to determine which argument in the constructor the field corresponds to. This is unexpected behavior, as we expect the RecordComponents to have the same names as the fields in the Java class, and that the order of the RecordComponents is the same as the order of the canonical constructor parameters.");
            }
        }
    }

    public ReflectiveTypeAdapterFactory(ConstructorConstructor constructorConstructor, FieldNamingStrategy fieldNamingStrategy, Excluder excluder, JsonAdapterAnnotationTypeAdapterFactory jsonAdapterAnnotationTypeAdapterFactory, List list) {
        this.a = constructorConstructor;
        this.b = fieldNamingStrategy;
        this.c = excluder;
        this.d = jsonAdapterAnnotationTypeAdapterFactory;
        this.e = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void c(Object obj, AccessibleObject accessibleObject) {
        if (Modifier.isStatic(((Member) accessibleObject).getModifiers())) {
            obj = null;
        }
        if (ReflectionAccessFilterHelper.a(accessibleObject, obj)) {
            return;
        }
        throw new JsonIOException(ReflectionHelper.g(accessibleObject, true) + " is not accessible and ReflectionAccessFilter does not permit making it accessible. Register a TypeAdapter for the declaring type, adjust the access filter or increase the visibility of the element and its declaring type.");
    }

    public static IllegalArgumentException e(Class cls, String str, Field field, Field field2) {
        throw new IllegalArgumentException("Class " + cls.getName() + " declares multiple JSON fields named '" + str + "'; conflict is caused by fields " + ReflectionHelper.f(field) + " and " + ReflectionHelper.f(field2) + "\nSee " + TroubleshootingGuide.a("duplicate-fields"));
    }

    @Override // com.google.gson.TypeAdapterFactory
    public TypeAdapter a(Gson gson, TypeToken typeToken) {
        Class clsC = typeToken.c();
        if (!Object.class.isAssignableFrom(clsC)) {
            return null;
        }
        if (ReflectionHelper.l(clsC)) {
            return new TypeAdapter<Object>() { // from class: com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.1
                @Override // com.google.gson.TypeAdapter
                public Object b(JsonReader jsonReader) throws IOException {
                    jsonReader.skipValue();
                    return null;
                }

                @Override // com.google.gson.TypeAdapter
                public void d(JsonWriter jsonWriter, Object obj) throws IOException {
                    jsonWriter.nullValue();
                }

                public String toString() {
                    return "AnonymousOrNonStaticLocalClassAdapter";
                }
            };
        }
        ReflectionAccessFilter.FilterResult filterResultB = ReflectionAccessFilterHelper.b(this.e, clsC);
        if (filterResultB != ReflectionAccessFilter.FilterResult.BLOCK_ALL) {
            boolean z = filterResultB == ReflectionAccessFilter.FilterResult.BLOCK_INACCESSIBLE;
            return ReflectionHelper.m(clsC) ? new RecordAdapter(clsC, f(gson, typeToken, clsC, z, true), z) : new FieldReflectionAdapter(this.a.w(typeToken, true), f(gson, typeToken, clsC, z, false));
        }
        throw new JsonIOException("ReflectionAccessFilter does not permit using reflection for " + clsC + ". Register a TypeAdapter for this type or adjust the access filter.");
    }

    public final BoundField d(Gson gson, Field field, final Method method, String str, TypeToken typeToken, boolean z, final boolean z2) {
        boolean z3;
        final TypeAdapter typeAdapterRuntimeTypeWrapper;
        final boolean zA = Primitives.a(typeToken.c());
        int modifiers = field.getModifiers();
        final boolean z4 = false;
        if (Modifier.isStatic(modifiers) && Modifier.isFinal(modifiers)) {
            z3 = false;
            z4 = true;
        } else {
            z3 = false;
        }
        JsonAdapter jsonAdapter = (JsonAdapter) field.getAnnotation(JsonAdapter.class);
        TypeAdapter typeAdapterD = jsonAdapter != null ? this.d.d(this.a, gson, typeToken, jsonAdapter, false) : null;
        boolean z5 = typeAdapterD == null ? z3 : true;
        if (typeAdapterD == null) {
            typeAdapterD = gson.getAdapter(typeToken);
        }
        final TypeAdapter typeAdapter = typeAdapterD;
        if (z) {
            typeAdapterRuntimeTypeWrapper = z5 ? typeAdapter : new TypeAdapterRuntimeTypeWrapper(gson, typeAdapter, typeToken.d());
        } else {
            typeAdapterRuntimeTypeWrapper = typeAdapter;
        }
        return new BoundField(str, field) { // from class: com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.2
            @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.BoundField
            public void a(JsonReader jsonReader, int i, Object[] objArr) {
                Object objB = typeAdapter.b(jsonReader);
                if (objB != null || !zA) {
                    objArr[i] = objB;
                    return;
                }
                throw new JsonParseException("null is not allowed as value for record component '" + this.c + "' of primitive type; at path " + jsonReader.getPath());
            }

            @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.BoundField
            public void b(JsonReader jsonReader, Object obj) throws IllegalAccessException, IllegalArgumentException {
                Object objB = typeAdapter.b(jsonReader);
                if (objB == null && zA) {
                    return;
                }
                if (z2) {
                    ReflectiveTypeAdapterFactory.c(obj, this.b);
                } else if (z4) {
                    throw new JsonIOException("Cannot set value of 'static final' " + ReflectionHelper.g(this.b, false));
                }
                this.b.set(obj, objB);
            }

            @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.BoundField
            public void c(JsonWriter jsonWriter, Object obj) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
                Object objInvoke;
                if (z2) {
                    Method method2 = method;
                    if (method2 == null) {
                        ReflectiveTypeAdapterFactory.c(obj, this.b);
                    } else {
                        ReflectiveTypeAdapterFactory.c(obj, method2);
                    }
                }
                Method method3 = method;
                if (method3 != null) {
                    try {
                        objInvoke = method3.invoke(obj, null);
                    } catch (InvocationTargetException e) {
                        throw new JsonIOException("Accessor " + ReflectionHelper.g(method, false) + " threw exception", e.getCause());
                    }
                } else {
                    objInvoke = this.b.get(obj);
                }
                if (objInvoke == obj) {
                    return;
                }
                jsonWriter.name(this.a);
                typeAdapterRuntimeTypeWrapper.d(jsonWriter, objInvoke);
            }
        };
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00c2 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0126 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final FieldsData f(Gson gson, TypeToken typeToken, Class cls, boolean z, boolean z2) throws SecurityException {
        boolean z3;
        TypeToken typeToken2;
        boolean z4;
        int i;
        int i2;
        BoundField boundField;
        ReflectiveTypeAdapterFactory reflectiveTypeAdapterFactory = this;
        if (cls.isInterface()) {
            return FieldsData.c;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        TypeToken typeTokenB = typeToken;
        boolean z5 = z;
        Class clsC = cls;
        while (clsC != Object.class) {
            Field[] declaredFields = clsC.getDeclaredFields();
            boolean z6 = true;
            boolean z7 = false;
            if (clsC != cls && declaredFields.length > 0) {
                ReflectionAccessFilter.FilterResult filterResultB = ReflectionAccessFilterHelper.b(reflectiveTypeAdapterFactory.e, clsC);
                if (filterResultB == ReflectionAccessFilter.FilterResult.BLOCK_ALL) {
                    throw new JsonIOException("ReflectionAccessFilter does not permit using reflection for " + clsC + " (supertype of " + cls + "). Register a TypeAdapter for this type or adjust the access filter.");
                }
                z5 = filterResultB == ReflectionAccessFilter.FilterResult.BLOCK_INACCESSIBLE;
            }
            boolean z8 = z5;
            int length = declaredFields.length;
            int i3 = 0;
            while (i3 < length) {
                int i4 = i3;
                Field field = declaredFields[i4];
                boolean zH = reflectiveTypeAdapterFactory.h(field, z6);
                boolean zH2 = reflectiveTypeAdapterFactory.h(field, z7);
                if (zH || zH2) {
                    Method methodH = null;
                    if (!z2) {
                        z3 = zH2;
                        if (!z8 && methodH == null) {
                            ReflectionHelper.o(field);
                        }
                        Type typeP = GsonTypes.p(typeTokenB.d(), clsC, field.getGenericType());
                        List<String> listG = reflectiveTypeAdapterFactory.g(field);
                        typeToken2 = typeTokenB;
                        z4 = false;
                        String str = (String) listG.get(0);
                        i = i4;
                        i2 = length;
                        BoundField boundFieldD = reflectiveTypeAdapterFactory.d(gson, field, methodH, str, TypeToken.b(typeP), zH, z8);
                        if (z3) {
                            for (String str2 : listG) {
                                BoundField boundField2 = (BoundField) linkedHashMap.put(str2, boundFieldD);
                                if (boundField2 != null) {
                                    throw e(cls, str2, boundField2.b, field);
                                }
                            }
                        }
                        if (!zH && (boundField = (BoundField) linkedHashMap2.put(str, boundFieldD)) != null) {
                            throw e(cls, str, boundField.b, field);
                        }
                    } else if (Modifier.isStatic(field.getModifiers())) {
                        z3 = z7;
                        if (!z8) {
                            ReflectionHelper.o(field);
                        }
                        Type typeP2 = GsonTypes.p(typeTokenB.d(), clsC, field.getGenericType());
                        List<String> listG2 = reflectiveTypeAdapterFactory.g(field);
                        typeToken2 = typeTokenB;
                        z4 = false;
                        String str3 = (String) listG2.get(0);
                        i = i4;
                        i2 = length;
                        BoundField boundFieldD2 = reflectiveTypeAdapterFactory.d(gson, field, methodH, str3, TypeToken.b(typeP2), zH, z8);
                        if (z3) {
                        }
                        if (!zH) {
                            continue;
                        }
                    } else {
                        methodH = ReflectionHelper.h(clsC, field);
                        if (!z8) {
                            ReflectionHelper.o(methodH);
                        }
                        if (methodH.getAnnotation(SerializedName.class) != null && field.getAnnotation(SerializedName.class) == null) {
                            throw new JsonIOException("@SerializedName on " + ReflectionHelper.g(methodH, z7) + " is not supported");
                        }
                        z3 = zH2;
                        if (!z8) {
                        }
                        Type typeP22 = GsonTypes.p(typeTokenB.d(), clsC, field.getGenericType());
                        List<String> listG22 = reflectiveTypeAdapterFactory.g(field);
                        typeToken2 = typeTokenB;
                        z4 = false;
                        String str32 = (String) listG22.get(0);
                        i = i4;
                        i2 = length;
                        BoundField boundFieldD22 = reflectiveTypeAdapterFactory.d(gson, field, methodH, str32, TypeToken.b(typeP22), zH, z8);
                        if (z3) {
                        }
                        if (!zH) {
                        }
                    }
                } else {
                    i2 = length;
                    i = i4;
                    typeToken2 = typeTokenB;
                    z4 = z7;
                }
                i3 = i + 1;
                reflectiveTypeAdapterFactory = this;
                z7 = z4;
                typeTokenB = typeToken2;
                length = i2;
                z6 = true;
            }
            typeTokenB = TypeToken.b(GsonTypes.p(typeTokenB.d(), clsC, clsC.getGenericSuperclass()));
            clsC = typeTokenB.c();
            reflectiveTypeAdapterFactory = this;
            z5 = z8;
        }
        return new FieldsData(linkedHashMap, new ArrayList(linkedHashMap2.values()));
    }

    public final List g(Field field) {
        String strTranslateName;
        List<String> listAlternateNames;
        SerializedName serializedName = (SerializedName) field.getAnnotation(SerializedName.class);
        if (serializedName == null) {
            strTranslateName = this.b.translateName(field);
            listAlternateNames = this.b.alternateNames(field);
        } else {
            String strValue = serializedName.value();
            List<String> listAsList = Arrays.asList(serializedName.alternate());
            strTranslateName = strValue;
            listAlternateNames = listAsList;
        }
        if (listAlternateNames.isEmpty()) {
            return Collections.singletonList(strTranslateName);
        }
        ArrayList arrayList = new ArrayList(listAlternateNames.size() + 1);
        arrayList.add(strTranslateName);
        arrayList.addAll(listAlternateNames);
        return arrayList;
    }

    public final boolean h(Field field, boolean z) {
        return !this.c.g(field, z);
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class FieldReflectionAdapter<T> extends Adapter<T, T> {
        public final ObjectConstructor b;

        public FieldReflectionAdapter(ObjectConstructor objectConstructor, FieldsData fieldsData) {
            super(fieldsData);
            this.b = objectConstructor;
        }

        @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.Adapter
        public Object e() {
            return this.b.a();
        }

        @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.Adapter
        public void g(Object obj, JsonReader jsonReader, BoundField boundField) {
            boundField.b(jsonReader, obj);
        }

        @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.Adapter
        public Object f(Object obj) {
            return obj;
        }
    }
}
