package com.google.android.gms.internal.play_billing;

import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
final class zzgw implements Map.Entry {
    public final Map.Entry a;

    public final zzgz a() {
        return (zzgz) this.a.getValue();
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.a.getKey();
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        zzgz zzgzVar = (zzgz) this.a.getValue();
        if (zzgzVar == null) {
            return null;
        }
        return zzgzVar.c();
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        if (!(obj instanceof zzhr)) {
            kn.a("Lazy field only supports MessageLite values.");
            return null;
        }
        Map.Entry entry = this.a;
        zzhr zzhrVar = ((zzgz) entry.getValue()).d;
        entry.setValue(new zzgz((zzhr) obj));
        return zzhrVar;
    }
}
