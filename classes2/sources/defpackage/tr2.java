package defpackage;

import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class tr2 extends qr2 {
    public static final nm0 d(final String str) {
        return str.length() == 0 ? new nm0() { // from class: rr2
            @Override // defpackage.nm0
            public final Object invoke(Object obj) {
                return tr2.e((String) obj);
            }
        } : new nm0() { // from class: sr2
            @Override // defpackage.nm0
            public final Object invoke(Object obj) {
                return tr2.f(str, (String) obj);
            }
        };
    }

    public static final String e(String str) {
        str.getClass();
        return str;
    }

    public static final String f(String str, String str2) {
        str2.getClass();
        return str + str2;
    }

    public static final int g(String str) {
        int length = str.length();
        int i = 0;
        while (true) {
            if (i >= length) {
                i = -1;
                break;
            }
            if (!xs.c(str.charAt(i))) {
                break;
            }
            i++;
        }
        return i == -1 ? str.length() : i;
    }

    public static final String h(String str, String str2) {
        String str3;
        str.getClass();
        str2.getClass();
        List listM0 = es2.m0(str);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listM0) {
            if (!es2.f0((String) obj)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(uv.w(arrayList, 10));
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj2 = arrayList.get(i2);
            i2++;
            arrayList2.add(Integer.valueOf(g((String) obj2)));
        }
        Integer num = (Integer) bw.g0(arrayList2);
        int iIntValue = num != null ? num.intValue() : 0;
        int length = str.length() + (str2.length() * listM0.size());
        nm0 nm0VarD = d(str2);
        int iN = tv.n(listM0);
        ArrayList arrayList3 = new ArrayList();
        for (Object obj3 : listM0) {
            int i3 = i + 1;
            if (i < 0) {
                tv.v();
            }
            String str4 = (String) obj3;
            if ((i == 0 || i == iN) && es2.f0(str4)) {
                str4 = null;
            } else {
                String strC1 = hs2.c1(str4, iIntValue);
                if (strC1 != null && (str3 = (String) nm0VarD.invoke(strC1)) != null) {
                    str4 = str3;
                }
            }
            if (str4 != null) {
                arrayList3.add(str4);
            }
            i = i3;
        }
        return ((StringBuilder) bw.Z(arrayList3, new StringBuilder(length), (Sdk.SDKError.Reason.INVALID_LOG_ERROR_ENDPOINT_VALUE & 2) != 0 ? ", " : "\n", (Sdk.SDKError.Reason.INVALID_LOG_ERROR_ENDPOINT_VALUE & 4) != 0 ? "" : null, (Sdk.SDKError.Reason.INVALID_LOG_ERROR_ENDPOINT_VALUE & 8) == 0 ? null : "", (Sdk.SDKError.Reason.INVALID_LOG_ERROR_ENDPOINT_VALUE & 16) != 0 ? -1 : 0, (Sdk.SDKError.Reason.INVALID_LOG_ERROR_ENDPOINT_VALUE & 32) != 0 ? "..." : null, (Sdk.SDKError.Reason.INVALID_LOG_ERROR_ENDPOINT_VALUE & 64) != 0 ? null : null)).toString();
    }

    public static final String i(String str, String str2, String str3) {
        int i;
        String strSubstring;
        String str4;
        str.getClass();
        str2.getClass();
        str3.getClass();
        if (es2.f0(str3)) {
            kn.a("marginPrefix must be non-blank string.");
            return null;
        }
        List listM0 = es2.m0(str);
        int length = str.length() + (str2.length() * listM0.size());
        nm0 nm0VarD = d(str2);
        int iN = tv.n(listM0);
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        for (Object obj : listM0) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                tv.v();
            }
            String str5 = (String) obj;
            if ((i2 == 0 || i2 == iN) && es2.f0(str5)) {
                str5 = null;
            } else {
                int length2 = str5.length();
                int i4 = 0;
                while (true) {
                    if (i4 >= length2) {
                        i = -1;
                        break;
                    }
                    if (!xs.c(str5.charAt(i4))) {
                        i = i4;
                        break;
                    }
                    i4++;
                }
                if (i != -1 && as2.K(str5, str3, i, false, 4, null)) {
                    int length3 = i + str3.length();
                    str5.getClass();
                    strSubstring = str5.substring(length3);
                } else {
                    strSubstring = null;
                }
                if (strSubstring != null && (str4 = (String) nm0VarD.invoke(strSubstring)) != null) {
                    str5 = str4;
                }
            }
            if (str5 != null) {
                arrayList.add(str5);
            }
            i2 = i3;
        }
        return ((StringBuilder) bw.Z(arrayList, new StringBuilder(length), (Sdk.SDKError.Reason.INVALID_LOG_ERROR_ENDPOINT_VALUE & 2) != 0 ? ", " : "\n", (Sdk.SDKError.Reason.INVALID_LOG_ERROR_ENDPOINT_VALUE & 4) != 0 ? "" : null, (Sdk.SDKError.Reason.INVALID_LOG_ERROR_ENDPOINT_VALUE & 8) == 0 ? null : "", (Sdk.SDKError.Reason.INVALID_LOG_ERROR_ENDPOINT_VALUE & 16) != 0 ? -1 : 0, (Sdk.SDKError.Reason.INVALID_LOG_ERROR_ENDPOINT_VALUE & 32) != 0 ? "..." : null, (Sdk.SDKError.Reason.INVALID_LOG_ERROR_ENDPOINT_VALUE & 64) != 0 ? null : null)).toString();
    }

    public static String j(String str) {
        str.getClass();
        return h(str, "");
    }

    public static final String k(String str, String str2) {
        str.getClass();
        str2.getClass();
        return i(str, "", str2);
    }

    public static /* synthetic */ String l(String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str2 = "|";
        }
        return k(str, str2);
    }
}
