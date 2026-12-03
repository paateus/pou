package ads_mobile_sdk;

import ads_mobile_sdk.yh1;
import defpackage.o74;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public enum ik2 implements yh1.a {
    /* JADX INFO: Fake field, exist only in values array */
    FILL_DISABLED_REASON_UNKNOWN(0),
    FILL_DISABLED_REASON_NO_CAPACITY(1),
    FILL_DISABLED_REASON_CONSENT_NOT_ALLOWED(2),
    FILL_DISABLED_REASON_WEB_PROPERTY_DISABLED(3),
    FILL_DISABLED_REASON_CELLULAR_NETWORK(4),
    UNRECOGNIZED(-1);

    public final int a;

    ik2(int i) {
        this.a = i;
    }

    @Override // ads_mobile_sdk.yh1.a
    public final int getNumber() {
        return this == UNRECOGNIZED ? yh1.a() : this.a;
    }

    @Override // java.lang.Enum
    public final String toString() {
        StringBuilder sb = new StringBuilder("<");
        o74.a(ik2.class, sb, '@').append(Integer.toHexString(System.identityHashCode(this)));
        if (this != UNRECOGNIZED) {
            sb.append(" number=");
            sb.append(getNumber());
        }
        sb.append(" name=");
        sb.append(name());
        sb.append('>');
        return sb.toString();
    }
}
