package ads_mobile_sdk;

import defpackage.en3;
import defpackage.o64;
import defpackage.w74;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
class uz0 implements w74 {
    private static final uz0 a = new uz0();

    private uz0() {
    }

    @Override // defpackage.w74
    public o64 a(Class<?> cls) {
        if (!vz0.class.isAssignableFrom(cls)) {
            kn.a("Unsupported message type: ".concat(cls.getName()));
            return null;
        }
        try {
            return (o64) vz0.a(cls.asSubclass(vz0.class)).d();
        } catch (Exception e) {
            en3.a("Unable to get message info for ".concat(cls.getName()), e);
            return null;
        }
    }

    public static uz0 a() {
        return a;
    }
}
