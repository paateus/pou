package defpackage;

import android.net.Uri;
import android.webkit.WebView;
import androidx.webkit.WebViewCompat;
import androidx.webkit.WebViewFeature;
import java.lang.reflect.InvocationHandler;
import org.chromium.support_lib_boundary.WebMessageBoundaryInterface;
import org.chromium.support_lib_boundary.WebMessageListenerBoundaryInterface;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class j53 implements WebMessageListenerBoundaryInterface {
    public final WebViewCompat.d a;

    public j53(WebViewCompat.d dVar) {
        this.a = dVar;
    }

    public String[] getSupportedFeatures() {
        return new String[]{WebViewFeature.WEB_MESSAGE_LISTENER, WebViewFeature.WEB_MESSAGE_ARRAY_BUFFER};
    }

    public void onPostMessage(WebView webView, InvocationHandler invocationHandler, Uri uri, boolean z, InvocationHandler invocationHandler2) {
        i53 i53VarC = g53.c((WebMessageBoundaryInterface) dn.a(WebMessageBoundaryInterface.class, invocationHandler));
        if (i53VarC != null) {
            this.a.onPostMessage(webView, i53VarC, uri, z, i01.b(invocationHandler2));
        }
    }
}
