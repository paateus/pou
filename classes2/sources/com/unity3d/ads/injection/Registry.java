package com.unity3d.ads.injection;

import defpackage.cc1;
import defpackage.dc1;
import defpackage.dq2;
import defpackage.g12;
import defpackage.h31;
import defpackage.i81;
import defpackage.lm0;
import defpackage.mg1;
import defpackage.vz0;
import defpackage.xx2;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class Registry {
    private final mg1 _services = dq2.a(dc1.i());

    public static /* synthetic */ EntryKey factory$default(Registry registry, String str, lm0 lm0Var, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "";
        }
        str.getClass();
        lm0Var.getClass();
        vz0.e(4, "T");
        EntryKey entryKey = new EntryKey(str, g12.b(Object.class));
        registry.add(entryKey, new Factory(lm0Var));
        return entryKey;
    }

    public static /* synthetic */ Object get$default(Registry registry, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "";
        }
        str.getClass();
        vz0.e(4, "T");
        EntryKey entryKey = new EntryKey(str, g12.b(Object.class));
        g81 g81Var = registry.getServices().get(entryKey);
        if (g81Var == null) {
            h31.a("No entry found for ", entryKey);
            return null;
        }
        Object value = g81Var.getValue();
        vz0.e(1, "T");
        return value;
    }

    public static /* synthetic */ Object getOrNull$default(Registry registry, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "";
        }
        str.getClass();
        vz0.e(4, "T");
        g81 g81Var = registry.getServices().get(new EntryKey(str, g12.b(Object.class)));
        if (g81Var == null) {
            return null;
        }
        Object value = g81Var.getValue();
        vz0.e(1, "T");
        return value;
    }

    public static /* synthetic */ EntryKey single$default(Registry registry, String str, lm0 lm0Var, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "";
        }
        str.getClass();
        lm0Var.getClass();
        vz0.e(4, "T");
        EntryKey entryKey = new EntryKey(str, g12.b(Object.class));
        registry.add(entryKey, i81.a(lm0Var));
        return entryKey;
    }

    public final <T> void add(EntryKey entryKey, g81 g81Var) {
        Object value;
        entryKey.getClass();
        g81Var.getClass();
        if (getServices().containsKey(entryKey)) {
            t72.a("Cannot have identical entries.");
            return;
        }
        mg1 mg1Var = this._services;
        do {
            value = mg1Var.getValue();
        } while (!mg1Var.a(value, dc1.q((Map) value, cc1.f(xx2.a(entryKey, g81Var)))));
    }

    public final /* synthetic */ <T> EntryKey factory(String str, lm0 lm0Var) {
        str.getClass();
        lm0Var.getClass();
        vz0.e(4, "T");
        EntryKey entryKey = new EntryKey(str, g12.b(Object.class));
        add(entryKey, new Factory(lm0Var));
        return entryKey;
    }

    public final /* synthetic */ <T> T get(String str) {
        str.getClass();
        vz0.e(4, "T");
        EntryKey entryKey = new EntryKey(str, g12.b(Object.class));
        g81 g81Var = getServices().get(entryKey);
        if (g81Var == null) {
            h31.a("No entry found for ", entryKey);
            return null;
        }
        T t = (T) g81Var.getValue();
        vz0.e(1, "T");
        return t;
    }

    public final /* synthetic */ <T> T getOrNull(String str) {
        str.getClass();
        vz0.e(4, "T");
        g81 g81Var = getServices().get(new EntryKey(str, g12.b(Object.class)));
        if (g81Var == null) {
            return null;
        }
        T t = (T) g81Var.getValue();
        vz0.e(1, "T");
        return t;
    }

    public final Map<EntryKey, g81> getServices() {
        return (Map) this._services.getValue();
    }

    public final /* synthetic */ <T> EntryKey single(String str, lm0 lm0Var) {
        str.getClass();
        lm0Var.getClass();
        vz0.e(4, "T");
        EntryKey entryKey = new EntryKey(str, g12.b(Object.class));
        add(entryKey, i81.a(lm0Var));
        return entryKey;
    }
}
