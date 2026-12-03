package com.amazon.device.iap.internal.b;

import defpackage.cl3;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class h {
    static final /* synthetic */ boolean b = true;
    public final Map<String, Object> a = new HashMap();

    public void a(Object obj) {
        if (b || obj != null) {
            this.a.put("RESPONSE", obj);
        } else {
            cl3.a();
        }
    }

    public void b() {
        this.a.remove("RESPONSE");
    }

    public void a(String str, Object obj) {
        this.a.put(str, obj);
    }

    public Object a(String str) {
        return this.a.get(str);
    }

    public Object a() {
        return this.a.get("RESPONSE");
    }
}
