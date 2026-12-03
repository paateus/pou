package com.google.android.gms.internal.consent_sdk;

import defpackage.pg3;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zzrk extends LinkedHashMap {
    public static final zzrk b;
    public boolean a;

    static {
        zzrk zzrkVar = new zzrk();
        b = zzrkVar;
        zzrkVar.a = false;
    }

    private zzrk() {
        this.a = true;
    }

    public static zzrk d() {
        return b;
    }

    public static int j(Object obj) {
        if (!(obj instanceof byte[])) {
            if (!(obj instanceof zzqo)) {
                return obj.hashCode();
            }
            pg3.a();
            return 0;
        }
        byte[] bArr = (byte[]) obj;
        int length = bArr.length;
        int iB = zzqs.b(length, bArr, 0, length);
        if (iB == 0) {
            return 1;
        }
        return iB;
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final void clear() {
        l();
        super.clear();
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        return isEmpty() ? Collections.EMPTY_SET : super.entrySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        if (!(obj instanceof Map)) {
            return false;
        }
        Map map = (Map) obj;
        if (this == map) {
            return true;
        }
        if (size() != map.size()) {
            return false;
        }
        Iterator it = entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (!map.containsKey(entry.getKey())) {
                return false;
            }
            Object value = entry.getValue();
            Object obj2 = map.get(entry.getKey());
            if (!(((value instanceof byte[]) && (obj2 instanceof byte[])) ? Arrays.equals((byte[]) value, (byte[]) obj2) : value.equals(obj2))) {
                return false;
            }
        }
        return true;
    }

    public final zzrk f() {
        return isEmpty() ? new zzrk() : new zzrk(this);
    }

    public final void g() {
        this.a = false;
    }

    public final void h(zzrk zzrkVar) {
        l();
        if (zzrkVar.isEmpty()) {
            return;
        }
        putAll(zzrkVar);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        Iterator it = entrySet().iterator();
        int iJ = 0;
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            iJ += j(entry.getValue()) ^ j(entry.getKey());
        }
        return iJ;
    }

    public final boolean i() {
        return this.a;
    }

    public final void l() {
        if (this.a) {
            return;
        }
        pg3.a();
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        l();
        Charset charset = zzqs.a;
        obj.getClass();
        obj2.getClass();
        return super.put(obj, obj2);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final void putAll(Map map) {
        l();
        for (Object obj : map.keySet()) {
            Charset charset = zzqs.a;
            obj.getClass();
            map.get(obj).getClass();
        }
        super.putAll(map);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        l();
        return super.remove(obj);
    }

    public zzrk(Map map) {
        super(map);
        this.a = true;
    }
}
