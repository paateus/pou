package androidx.lifecycle;

import android.os.Binder;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Size;
import android.util.SizeF;
import android.util.SparseArray;
import androidx.lifecycle.l;
import androidx.savedstate.a;
import defpackage.cg1;
import defpackage.go;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class l {
    public static final a f = new a(null);
    public static final Class[] g = {Boolean.TYPE, boolean[].class, Double.TYPE, double[].class, Integer.TYPE, int[].class, Long.TYPE, long[].class, String.class, String[].class, Binder.class, Bundle.class, Byte.TYPE, byte[].class, Character.TYPE, char[].class, CharSequence.class, CharSequence[].class, ArrayList.class, Float.TYPE, float[].class, Parcelable.class, Parcelable[].class, Serializable.class, Short.TYPE, short[].class, SparseArray.class, Size.class, SizeF.class};
    public final Map a;
    public final Map b;
    public final Map c;
    public final Map d;
    public final a.c e;

    public l(Map map) {
        map.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.a = linkedHashMap;
        this.b = new LinkedHashMap();
        this.c = new LinkedHashMap();
        this.d = new LinkedHashMap();
        this.e = new a.c() { // from class: h62
            @Override // androidx.savedstate.a.c
            public final Bundle a() {
                return l.a(this.a);
            }
        };
        linkedHashMap.putAll(map);
    }

    public static Bundle a(l lVar) {
        lVar.getClass();
        for (Map.Entry entry : dc1.v(lVar.b).entrySet()) {
            lVar.d((String) entry.getKey(), ((a.c) entry.getValue()).a());
        }
        Set<String> setKeySet = lVar.a.keySet();
        ArrayList arrayList = new ArrayList(setKeySet.size());
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        for (String str : setKeySet) {
            arrayList.add(str);
            arrayList2.add(lVar.a.get(str));
        }
        return go.a(xx2.a("keys", arrayList), xx2.a("values", arrayList2));
    }

    public final a.c c() {
        return this.e;
    }

    public final void d(String str, Object obj) {
        str.getClass();
        if (!f.b(obj)) {
            obj.getClass();
            lq0.a("Can't put value with type ", obj.getClass(), " into saved state");
            return;
        }
        Object obj2 = this.c.get(str);
        cg1 cg1Var = obj2 instanceof cg1 ? (cg1) obj2 : null;
        if (cg1Var != null) {
            cg1Var.j(obj);
        } else {
            this.a.put(str, obj);
        }
        mg1 mg1Var = (mg1) this.d.get(str);
        if (mg1Var == null) {
            return;
        }
        mg1Var.setValue(obj);
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a {
        public /* synthetic */ a(d50 d50Var) {
            this();
        }

        public final l a(Bundle bundle, Bundle bundle2) {
            if (bundle == null) {
                if (bundle2 == null) {
                    return new l();
                }
                HashMap map = new HashMap();
                for (String str : bundle2.keySet()) {
                    str.getClass();
                    map.put(str, bundle2.get(str));
                }
                return new l(map);
            }
            ArrayList parcelableArrayList = bundle.getParcelableArrayList("keys");
            ArrayList parcelableArrayList2 = bundle.getParcelableArrayList("values");
            if (parcelableArrayList == null || parcelableArrayList2 == null || parcelableArrayList.size() != parcelableArrayList2.size()) {
                t72.a("Invalid bundle passed as restored state");
                return null;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            int size = parcelableArrayList.size();
            for (int i = 0; i < size; i++) {
                Object obj = parcelableArrayList.get(i);
                obj.getClass();
                linkedHashMap.put((String) obj, parcelableArrayList2.get(i));
            }
            return new l(linkedHashMap);
        }

        public final boolean b(Object obj) {
            if (obj == null) {
                return true;
            }
            for (Class cls : l.g) {
                cls.getClass();
                if (cls.isInstance(obj)) {
                    return true;
                }
            }
            return false;
        }

        public a() {
        }
    }

    public l() {
        this.a = new LinkedHashMap();
        this.b = new LinkedHashMap();
        this.c = new LinkedHashMap();
        this.d = new LinkedHashMap();
        this.e = new a.c() { // from class: h62
            @Override // androidx.savedstate.a.c
            public final Bundle a() {
                return l.a(this.a);
            }
        };
    }
}
