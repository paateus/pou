package defpackage;

import me.pou.app.App;
import org.chromium.net.NetworkException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class kd0 extends jl2 {
    public kd0(int i) {
        super(null, i);
    }

    private int o() {
        switch (f()) {
            case 1:
                return 1;
            case 2:
                return 2;
            case 3:
                return 16;
            case 4:
            default:
                return 0;
            case 5:
                return 20;
            case NetworkException.ERROR_CONNECTION_TIMED_OUT /* 6 */:
                return 12;
            case NetworkException.ERROR_CONNECTION_REFUSED /* 7 */:
                return 5;
            case NetworkException.ERROR_CONNECTION_RESET /* 8 */:
                return 10;
            case NetworkException.ERROR_ADDRESS_UNREACHABLE /* 9 */:
                return 7;
            case NetworkException.ERROR_QUIC_PROTOCOL_FAILED /* 10 */:
                return 6;
            case NetworkException.ERROR_OTHER /* 11 */:
                return 15;
        }
    }

    @Override // defpackage.jl2
    public int j() {
        return 4;
    }

    @Override // defpackage.jl2
    public int k(j2 j2Var) {
        switch (f()) {
            case 2:
            case 4:
            case 5:
                return 249;
            case 3:
            case NetworkException.ERROR_CONNECTION_TIMED_OUT /* 6 */:
                return 299;
            case NetworkException.ERROR_CONNECTION_REFUSED /* 7 */:
            case NetworkException.ERROR_CONNECTION_RESET /* 8 */:
            case NetworkException.ERROR_ADDRESS_UNREACHABLE /* 9 */:
                return 399;
            case NetworkException.ERROR_QUIC_PROTOCOL_FAILED /* 10 */:
            case NetworkException.ERROR_OTHER /* 11 */:
                return 499;
            default:
                return 0;
        }
    }

    @Override // defpackage.jl2
    public int l(j2 j2Var) {
        switch (f()) {
            case NetworkException.ERROR_CONNECTION_REFUSED /* 7 */:
            case NetworkException.ERROR_CONNECTION_RESET /* 8 */:
            case NetworkException.ERROR_ADDRESS_UNREACHABLE /* 9 */:
                return 20;
            case NetworkException.ERROR_QUIC_PROTOCOL_FAILED /* 10 */:
            case NetworkException.ERROR_OTHER /* 11 */:
                return 22;
            default:
                return 1;
        }
    }

    public int n() {
        switch (f()) {
            case 2:
                return 9531716;
            case 3:
                return 3585068;
            case 4:
                return 13148160;
            case 5:
                return 9539985;
            case NetworkException.ERROR_CONNECTION_TIMED_OUT /* 6 */:
                return 5882078;
            case NetworkException.ERROR_CONNECTION_REFUSED /* 7 */:
                return 14979613;
            case NetworkException.ERROR_CONNECTION_RESET /* 8 */:
                return 10314200;
            case NetworkException.ERROR_ADDRESS_UNREACHABLE /* 9 */:
                return 16737760;
            case NetworkException.ERROR_QUIC_PROTOCOL_FAILED /* 10 */:
                return 14680064;
            case NetworkException.ERROR_OTHER /* 11 */:
                return 1036714;
            default:
                return 0;
        }
    }

    public String p() {
        return f() == 4 ? App.Y1("hazel") : App.Y1(mw.f(o()));
    }
}
