package com.fyber.inneractive.sdk.tcf;

import android.util.Base64;
import com.fyber.inneractive.sdk.util.IAlog;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class b {
    public byte[] a = new byte[0];
    public int b;

    public final void a(String str) {
        if (str.trim().isEmpty()) {
            kn.a("TC string cannot be empty");
            return;
        }
        IAlog.a("%s decoding: %s", "GppTcfBitReader", str);
        this.b = 0;
        byte[] bArrDecode = Base64.decode(str, 9);
        this.a = bArrDecode;
        if (bArrDecode.length != 0) {
            return;
        }
        kn.a("Invalid TC string");
    }

    public final int a(int i) {
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            if (a()) {
                i2 |= 1 << ((i - 1) - i3);
            }
        }
        return i2;
    }

    public final boolean a() {
        int i;
        byte[] bArr = this.a;
        if (bArr != null && bArr.length != 0 && (i = this.b) < bArr.length * 8) {
            int i2 = i / 8;
            if (i2 >= bArr.length) {
                return false;
            }
            z = (bArr[i2] & (1 << (7 - (i % 8)))) != 0;
            this.b = i + 1;
        }
        return z;
    }
}
