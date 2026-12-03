package com.fyber.inneractive.sdk.response;

import android.text.TextUtils;
import com.fyber.inneractive.sdk.config.n;
import com.fyber.inneractive.sdk.config.w0;
import com.fyber.inneractive.sdk.util.o;
import com.fyber.inneractive.sdk.util.t0;
import java.io.IOException;
import java.io.StringWriter;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class c extends b {
    @Override // com.fyber.inneractive.sdk.response.b
    public final void a(String str, w0 w0Var) throws IOException, NumberFormatException {
        f fVar = (f) this.a;
        if (TextUtils.isEmpty(fVar.z) && w0Var != null) {
            fVar.z = w0Var.b;
        }
        if (str == null) {
            str = null;
        } else {
            t0 t0Var = t0.c;
            t0Var.getClass();
            int iIndexOf = str.indexOf(38);
            if (iIndexOf >= 0) {
                StringWriter stringWriter = new StringWriter((int) ((str.length() * 0.1d) + str.length()));
                try {
                    t0Var.a(stringWriter, str, iIndexOf);
                } catch (IOException unused) {
                }
                str = stringWriter.toString();
            }
        }
        int i = n.a;
        String property = System.getProperty("ia.testEnvironmentConfiguration.assetResponse");
        if (!TextUtils.isEmpty(property)) {
            String strB = o.b(property);
            if (!TextUtils.isEmpty(strB)) {
                str = strB;
            }
        }
        fVar.M = str;
    }

    @Override // com.fyber.inneractive.sdk.response.b
    public final e a() {
        f fVar = new f();
        this.a = fVar;
        return fVar;
    }
}
