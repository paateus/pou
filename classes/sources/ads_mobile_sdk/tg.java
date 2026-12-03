package ads_mobile_sdk;

import ads_mobile_sdk.yh1;
import defpackage.o74;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public enum tg implements yh1.a {
    NETWORK_INTERFACE_UNSPECIFIED(0),
    NETWORK_INTERFACE_NOT_SET(1),
    NETWORK_INTERFACE_ERROR(2),
    NETWORK_INTERFACE_WIFI(3),
    NETWORK_INTERFACE_CELLULAR(4),
    NETWORK_INTERFACE_ETHERNET(5),
    NETWORK_INTERFACE_LOOPBACK(6),
    NETWORK_INTERFACE_OTHER(7),
    NETWORK_INTERFACE_NO_CONNECTION(8);

    public final int a;

    tg(int i) {
        this.a = i;
    }

    @Override // ads_mobile_sdk.yh1.a
    public final int getNumber() {
        return this.a;
    }

    @Override // java.lang.Enum
    public final String toString() {
        StringBuilder sb = new StringBuilder("<");
        o74.a(tg.class, sb, '@').append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" number=");
        sb.append(this.a);
        sb.append(" name=");
        sb.append(name());
        sb.append('>');
        return sb.toString();
    }
}
