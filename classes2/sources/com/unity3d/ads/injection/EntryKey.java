package com.unity3d.ads.injection;

import defpackage.d50;
import defpackage.l61;
import defpackage.vz0;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class EntryKey {
    private final l61 instanceClass;
    private final String named;

    public EntryKey(String str, l61 l61Var) {
        str.getClass();
        l61Var.getClass();
        this.named = str;
        this.instanceClass = l61Var;
    }

    public static /* synthetic */ EntryKey copy$default(EntryKey entryKey, String str, l61 l61Var, int i, Object obj) {
        if ((i & 1) != 0) {
            str = entryKey.named;
        }
        if ((i & 2) != 0) {
            l61Var = entryKey.instanceClass;
        }
        return entryKey.copy(str, l61Var);
    }

    public final String component1() {
        return this.named;
    }

    public final l61 component2() {
        return this.instanceClass;
    }

    public final EntryKey copy(String str, l61 l61Var) {
        str.getClass();
        l61Var.getClass();
        return new EntryKey(str, l61Var);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EntryKey)) {
            return false;
        }
        EntryKey entryKey = (EntryKey) obj;
        return vz0.a(this.named, entryKey.named) && vz0.a(this.instanceClass, entryKey.instanceClass);
    }

    public final l61 getInstanceClass() {
        return this.instanceClass;
    }

    public final String getNamed() {
        return this.named;
    }

    public int hashCode() {
        return (this.named.hashCode() * 31) + this.instanceClass.hashCode();
    }

    public String toString() {
        return "EntryKey(named=" + this.named + ", instanceClass=" + this.instanceClass + ')';
    }

    public /* synthetic */ EntryKey(String str, l61 l61Var, int i, d50 d50Var) {
        this((i & 1) != 0 ? "" : str, l61Var);
    }
}
