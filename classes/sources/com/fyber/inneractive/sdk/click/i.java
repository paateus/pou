package com.fyber.inneractive.sdk.click;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.fyber.inneractive.sdk.util.IAlog;
import com.fyber.inneractive.sdk.util.e0;
import com.fyber.inneractive.sdk.util.g0;
import com.fyber.inneractive.sdk.util.i0;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class i extends a {
    public final String a;
    public final boolean b;
    public boolean c = false;

    public i(boolean z, String str) {
        this.a = str;
        this.b = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0032  */
    @Override // com.fyber.inneractive.sdk.click.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final b a(Context context, Uri uri, List list) {
        String queryParameter;
        String string = uri.toString();
        if (!TextUtils.isEmpty(string)) {
            Uri uri2 = Uri.parse(string);
            String scheme = uri2.getScheme();
            String host = uri2.getHost();
            queryParameter = (scheme == null || !scheme.equals("fybernativebrowser") || host == null || !host.equals("navigate")) ? null : uri2.getQueryParameter("url");
        }
        if (queryParameter != null) {
            try {
                uri = Uri.parse(queryParameter);
            } catch (Exception unused) {
                IAlog.a("IAJavaUtil: getValidUri: Invalid url %s", queryParameter);
                uri = null;
            }
            string = queryParameter;
        }
        if (this.c) {
            return r.a(uri.toString(), null, "The process was cancelled");
        }
        e0 e0VarA = i0.a(context, string, g0.OPEN_EVERYTHING);
        if (list != null) {
            Throwable th = e0VarA.b;
            if (th != null) {
                list.add(new j(string, false, null, th.toString()));
            } else {
                list.add(new j(string, true, a.a(uri, q.OPENED_IN_EXTERNAL_BROWSER), null));
            }
        }
        return new b(uri.toString(), a.a(uri, q.OPENED_IN_EXTERNAL_BROWSER), "FyberNativeBrowser", null);
    }

    @Override // com.fyber.inneractive.sdk.click.a
    public final boolean a(Uri uri, r rVar) {
        if (this.c) {
            return false;
        }
        return "fybernativebrowser".equalsIgnoreCase(uri.getScheme()) || "fybernativebrowser".equalsIgnoreCase(this.a) || this.b || uri.toString().contains("FYBER_OPEN_BROWSER");
    }

    @Override // com.fyber.inneractive.sdk.click.a
    public final void a() {
        this.c = true;
    }
}
