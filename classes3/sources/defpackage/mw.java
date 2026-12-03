package defpackage;

import android.graphics.Bitmap;
import me.pou.app.App;
import org.chromium.net.NetworkException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public abstract class mw {
    public static Bitmap a(Bitmap bitmap, int i) {
        return b(bitmap, i, false);
    }

    public static Bitmap b(Bitmap bitmap, int i, boolean z) {
        float f = 1.0f;
        if (i != 1) {
            if (i == 2) {
                f = 0.5f;
            } else if (i != 6) {
                switch (i) {
                    case 20:
                        f = 0.5f;
                        break;
                }
            }
            return n23.d(bitmap, d(i), f);
        }
        float fG = g(i);
        if (i == 1) {
            f = z ? 0.0f : 0.07f;
        }
        return n23.g(bitmap, fG, f);
    }

    public static int c(int i) {
        switch (i) {
            case 1:
                return -16777216;
            case 2:
                return -8438016;
            case 3:
                return -256;
            case 4:
                return -11264;
            case 5:
                return -33024;
            case NetworkException.ERROR_CONNECTION_TIMED_OUT /* 6 */:
                return -65536;
            case NetworkException.ERROR_CONNECTION_REFUSED /* 7 */:
                return -65447;
            case NetworkException.ERROR_CONNECTION_RESET /* 8 */:
                return -65366;
            case NetworkException.ERROR_ADDRESS_UNREACHABLE /* 9 */:
                return -65281;
            case NetworkException.ERROR_QUIC_PROTOCOL_FAILED /* 10 */:
                return -5635841;
            case NetworkException.ERROR_OTHER /* 11 */:
                return -9830145;
            case 12:
                return -16755201;
            case 13:
                return -16733697;
            case 14:
                return -16711681;
            case 15:
                return -16711767;
            case 16:
                return -16711936;
            case 17:
                return -5570816;
            case 18:
                return -1;
            case 19:
                return -32640;
            case 20:
                return -7829368;
            default:
                return 0;
        }
    }

    public static int d(int i) {
        switch (i) {
        }
        return 30;
    }

    public static String e(int i) {
        return App.Y1(f(i));
    }

    public static String f(int i) {
        switch (i) {
            case 1:
                return "black";
            case 2:
                return "brown";
            case 3:
                return "yellow";
            case 4:
                return "gold";
            case 5:
                return "orange";
            case NetworkException.ERROR_CONNECTION_TIMED_OUT /* 6 */:
                return "red";
            case NetworkException.ERROR_CONNECTION_REFUSED /* 7 */:
                return "rose";
            case NetworkException.ERROR_CONNECTION_RESET /* 8 */:
                return "fuschia";
            case NetworkException.ERROR_ADDRESS_UNREACHABLE /* 9 */:
                return "magenta";
            case NetworkException.ERROR_QUIC_PROTOCOL_FAILED /* 10 */:
                return "purple";
            case NetworkException.ERROR_OTHER /* 11 */:
                return "violet";
            case 12:
                return "blue";
            case 13:
                return "turquoise";
            case 14:
                return "cyan";
            case 15:
                return "aqua";
            case 16:
                return "green";
            case 17:
                return "lime";
            case 18:
                return "white";
            case 19:
                return "pink";
            case 20:
                return "grey";
            default:
                return "";
        }
    }

    public static float g(int i) {
        if (i == 1) {
            return 0.0f;
        }
        switch (i) {
            case 18:
            case 20:
                return 0.0f;
            case 19:
                return 0.5f;
            default:
                return 1.0f;
        }
    }
}
