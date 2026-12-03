package com.fyber.inneractive.sdk.metrics;

import java.util.HashMap;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class d {
    public static final d d = new d();
    public final HashMap a = new HashMap();
    public final HashMap b = new HashMap();
    public final f c = new f();

    public final g a(String str) {
        try {
            if (str == null) {
                return this.c;
            }
            g gVar = (g) this.a.get(str);
            if (gVar != null) {
                return gVar;
            }
            e eVar = new e();
            this.a.put(str, eVar);
            return eVar;
        } catch (Exception unused) {
            return this.c;
        }
    }

    public final i b(String str) {
        i iVar = (i) this.b.get(str);
        if (iVar == null) {
            iVar = new i();
        }
        this.b.put(str, iVar);
        return iVar;
    }
}
