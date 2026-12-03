package com.unity3d.ads.core.extensions;

import defpackage.bw;
import defpackage.es2;
import defpackage.i12;
import defpackage.vz0;
import defpackage.zr2;
import java.net.URLConnection;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class StringExtensionsKt {
    private static final i12 VERSION_REGEX = new i12("[0-9.]+");

    public static final int compareVersion(String str, String str2) {
        Integer numQ;
        Integer numQ2;
        str.getClass();
        str2.getClass();
        if (str.length() == 0 || str2.length() == 0) {
            return -1;
        }
        String strW0 = es2.w0(es2.w0(str, "v"), "V");
        String strW02 = es2.w0(es2.w0(str2, "v"), "V");
        i12 i12Var = VERSION_REGEX;
        if (!i12Var.e(strW0) || !i12Var.e(strW02) || es2.R(strW0, "..", false, 2, null) || es2.R(strW02, "..", false, 2, null)) {
            return -1;
        }
        List listF0 = es2.F0(strW0, new String[]{"."}, false, 0, 6, null);
        List listF02 = es2.F0(strW02, new String[]{"."}, false, 0, 6, null);
        int iMax = Math.max(listF0.size(), listF02.size());
        for (int i = 0; i < iMax; i++) {
            String str3 = (String) bw.X(listF0, i);
            int iIntValue = (str3 == null || (numQ2 = zr2.q(str3)) == null) ? 0 : numQ2.intValue();
            String str4 = (String) bw.X(listF02, i);
            int iIntValue2 = (str4 == null || (numQ = zr2.q(str4)) == null) ? 0 : numQ.intValue();
            if (iIntValue != iIntValue2) {
                return vz0.b(iIntValue, iIntValue2);
            }
        }
        return 0;
    }

    public static final String getSHA256Hash(String str) {
        str.getClass();
        byte[] bytes = str.getBytes(zs.b);
        bytes.getClass();
        String strQ = uo.v(Arrays.copyOf(bytes, bytes.length)).A().q();
        strQ.getClass();
        return strQ;
    }

    public static final String guessMimeType(String str) {
        str.getClass();
        return URLConnection.guessContentTypeFromName(str);
    }
}
