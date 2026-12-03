package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.MapEntryLite;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@CheckReturnValue
/* loaded from: /content/classes2.dex */
final class MapFieldSchemaLite implements MapFieldSchema {
    public static int i(int i, Object obj, Object obj2) {
        MapFieldLite mapFieldLite = (MapFieldLite) obj;
        MapEntryLite mapEntryLite = (MapEntryLite) obj2;
        int iA = 0;
        if (mapFieldLite.isEmpty()) {
            return 0;
        }
        for (Map.Entry entry : mapFieldLite.entrySet()) {
            iA += mapEntryLite.a(i, entry.getKey(), entry.getValue());
        }
        return iA;
    }

    public static MapFieldLite j(Object obj, Object obj2) {
        MapFieldLite mapFieldLiteP = (MapFieldLite) obj;
        MapFieldLite mapFieldLite = (MapFieldLite) obj2;
        if (!mapFieldLite.isEmpty()) {
            if (!mapFieldLiteP.l()) {
                mapFieldLiteP = mapFieldLiteP.p();
            }
            mapFieldLiteP.n(mapFieldLite);
        }
        return mapFieldLiteP;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MapFieldSchema
    public Object a(Object obj, Object obj2) {
        return j(obj, obj2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MapFieldSchema
    public Object b(Object obj) {
        ((MapFieldLite) obj).m();
        return obj;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MapFieldSchema
    public MapEntryLite.Metadata c(Object obj) {
        return ((MapEntryLite) obj).c();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MapFieldSchema
    public Map d(Object obj) {
        return (MapFieldLite) obj;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MapFieldSchema
    public Object e(Object obj) {
        return MapFieldLite.g().p();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MapFieldSchema
    public int f(int i, Object obj, Object obj2) {
        return i(i, obj, obj2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MapFieldSchema
    public boolean g(Object obj) {
        return !((MapFieldLite) obj).l();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MapFieldSchema
    public Map h(Object obj) {
        return (MapFieldLite) obj;
    }
}
