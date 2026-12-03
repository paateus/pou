package ads_mobile_sdk;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.util.Base64;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class cx1 implements defpackage.gh3 {
    public final Context a;
    public final ts3 b;
    public final a c;
    public final String d;
    public final boolean e;

    public cx1(Context context, ts3 ts3Var, a aVar, na naVar) {
        this.a = context;
        this.b = ts3Var;
        this.c = aVar;
        this.d = naVar.M();
        this.e = naVar.G();
    }

    public final String a(long j) {
        String strEncodeToString;
        boolean z;
        sk skVarJ = th.v().i(this.d).p().l(this.a.getPackageName()).h(System.currentTimeMillis() / 1000).j((System.currentTimeMillis() - j) / 1000);
        if (this.e) {
            try {
                Signature[] signatureArr = this.a.getPackageManager().getPackageInfo(this.a.getPackageName(), 64).signatures;
                if (signatureArr == null || signatureArr.length <= 0) {
                    strEncodeToString = "E";
                } else {
                    byte[] bArrDigest = MessageDigest.getInstance("SHA-1").digest(signatureArr[0].toByteArray());
                    StringBuilder sb = new StringBuilder();
                    for (byte b : bArrDigest) {
                        String hexString = Integer.toHexString(b & 255);
                        if (hexString.length() == 1) {
                            sb.append('0');
                        }
                        sb.append(hexString);
                    }
                    strEncodeToString = Base64.encodeToString(sb.toString().getBytes(StandardCharsets.UTF_8), 11);
                }
            } catch (Exception unused) {
                strEncodeToString = "E";
            }
            skVarJ.n(strEncodeToString);
        }
        try {
            skVarJ.m(this.a.getPackageManager().getPackageInfo(this.a.getPackageName(), 0).versionCode);
        } catch (PackageManager.NameNotFoundException unused2) {
            skVarJ.m(-1L);
        }
        a aVar = this.c;
        synchronized (aVar) {
            z = aVar.d;
        }
        if (!z) {
            this.c.a();
        }
        return defpackage.mq3.a(true).h(((bi) this.c.a((String) null, ((th) skVarJ.b()).c()).l().i(ph.BITSLICER).b()).c());
    }
}
