package com.fyber.inneractive.sdk.config.global;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class f implements d {
    public final String a;
    public final boolean b;

    public f(boolean z, String str) {
        this.a = str;
        this.b = z;
    }

    @Override // com.fyber.inneractive.sdk.config.global.d
    public final boolean a(e eVar) {
        String str = this.a;
        if (str == null) {
            return false;
        }
        boolean zEqualsIgnoreCase = str.equalsIgnoreCase("android");
        boolean z = this.b;
        return zEqualsIgnoreCase ? !z : z;
    }

    public final String toString() {
        return "os - " + this.a + " include: " + this.b;
    }
}
