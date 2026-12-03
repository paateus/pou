package defpackage;

import me.pou.app.App;
import org.chromium.net.NetworkException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class lm extends jl2 {
    public int c;

    public lm(int i, int i2) {
        super(null, i);
        this.c = i2;
    }

    private String o() {
        switch (f()) {
            case 1:
                return "brown";
            case 2:
                return "turquoise";
            case 3:
                return "red";
            case 4:
                return "orange";
            case 5:
                return "yellow";
            case NetworkException.ERROR_CONNECTION_TIMED_OUT /* 6 */:
                return "green";
            case NetworkException.ERROR_CONNECTION_REFUSED /* 7 */:
                return "rose";
            case NetworkException.ERROR_CONNECTION_RESET /* 8 */:
                return "white";
            case NetworkException.ERROR_ADDRESS_UNREACHABLE /* 9 */:
                return "violet";
            case NetworkException.ERROR_QUIC_PROTOCOL_FAILED /* 10 */:
                return "salmon";
            case NetworkException.ERROR_OTHER /* 11 */:
                return "olive";
            case 12:
                return "aqua";
            case 13:
                return "gold";
            case 14:
                return "grey";
            case 15:
                return "black";
            case 16:
                return "fuschia";
            case 17:
                return "magenta";
            case 18:
                return "purple";
            case 19:
                return "cyan";
            case 20:
                return "blue";
            case 21:
                return "pink";
            case 22:
                return "lime";
            default:
                return "";
        }
    }

    @Override // defpackage.jl2
    public String g() {
        return f() == 14 ? "Grey Body Color" : "";
    }

    @Override // defpackage.jl2
    public String h() {
        return f() == 14 ? "me.pou.bodycolor.grey" : "";
    }

    @Override // defpackage.jl2
    public String i() {
        return f() == 14 ? "0.99" : "";
    }

    @Override // defpackage.jl2
    public int j() {
        return 2;
    }

    @Override // defpackage.jl2
    public int k(j2 j2Var) {
        switch (f()) {
            case 1:
            case 2:
            case 3:
            case 5:
            case NetworkException.ERROR_CONNECTION_TIMED_OUT /* 6 */:
                return 199;
            case 4:
            case NetworkException.ERROR_CONNECTION_REFUSED /* 7 */:
            case NetworkException.ERROR_ADDRESS_UNREACHABLE /* 9 */:
            case 16:
            case 17:
            case 18:
            case 20:
                return 299;
            case NetworkException.ERROR_CONNECTION_RESET /* 8 */:
                return 999;
            case NetworkException.ERROR_QUIC_PROTOCOL_FAILED /* 10 */:
            case NetworkException.ERROR_OTHER /* 11 */:
                return 499;
            case 12:
            case 19:
            case 21:
            case 22:
                return 399;
            case 13:
                return 699;
            case 14:
                return App.A0 ? 2999 : -1;
            case 15:
                return 1999;
            default:
                return 1;
        }
    }

    @Override // defpackage.jl2
    public int l(j2 j2Var) {
        switch (f()) {
            case 4:
            case NetworkException.ERROR_CONNECTION_REFUSED /* 7 */:
            case NetworkException.ERROR_ADDRESS_UNREACHABLE /* 9 */:
            case 16:
            case 17:
            case 18:
            case 20:
                return 8;
            case 5:
            case NetworkException.ERROR_CONNECTION_TIMED_OUT /* 6 */:
            case 14:
            default:
                return 1;
            case NetworkException.ERROR_CONNECTION_RESET /* 8 */:
            case 15:
                return zp2.w0.d() + 1;
            case NetworkException.ERROR_QUIC_PROTOCOL_FAILED /* 10 */:
            case NetworkException.ERROR_OTHER /* 11 */:
                return 22;
            case 12:
            case 19:
            case 21:
            case 22:
                return 16;
            case 13:
                return 30;
        }
    }

    public String n() {
        return App.Y1(o());
    }
}
