package androidx.webkit;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.Looper;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.webkit.WebViewRenderProcess;
import android.webkit.WebViewRenderProcessClient;
import androidx.webkit.WebViewCompat;
import androidx.webkit.WebViewStartUpResult;
import com.google.android.gms.ads.RequestConfiguration;
import defpackage.ce;
import defpackage.fj1;
import defpackage.g01;
import defpackage.g53;
import defpackage.g72;
import defpackage.i53;
import defpackage.i63;
import defpackage.j63;
import defpackage.jp2;
import defpackage.l53;
import defpackage.m53;
import defpackage.md;
import defpackage.n53;
import defpackage.o63;
import defpackage.p63;
import defpackage.pd;
import defpackage.r63;
import defpackage.s63;
import defpackage.tw1;
import defpackage.u63;
import defpackage.ud;
import defpackage.w63;
import defpackage.xd;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.Executor;
import org.chromium.support_lib_boundary.WebViewProviderBoundaryInterface;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class WebViewCompat {
    public static final Uri a = Uri.parse("*");
    public static final Uri b = Uri.parse(RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED);
    public static final WeakHashMap c = new WeakHashMap();

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public interface WebViewStartUpCallback {
        void onSuccess(WebViewStartUpResult webViewStartUpResult);
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a extends WebView.VisualStateCallback {
        public a(c cVar) {
        }

        @Override // android.webkit.WebView.VisualStateCallback
        public void onComplete(long j) {
            throw null;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public interface c {
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public interface d {
        void onPostMessage(WebView webView, i53 i53Var, Uri uri, boolean z, g01 g01Var);
    }

    public static g72 addDocumentStartJavaScript(WebView webView, String str, Set<String> set) {
        if (i63.W.c()) {
            return j(webView).e(str, (String[]) set.toArray(new String[0]));
        }
        throw i63.a();
    }

    public static void addNavigationListener(WebView webView, Executor executor, fj1 fj1Var) {
        if (!i63.v0.c()) {
            throw i63.a();
        }
        j(webView).f(executor, fj1Var);
    }

    public static void addWebMessageListener(WebView webView, String str, Set<String> set, d dVar) {
        if (!i63.V.c()) {
            throw i63.a();
        }
        j(webView).g(str, (String[]) set.toArray(new String[0]), dVar);
    }

    public static /* synthetic */ void b(WebViewStartUpConfig webViewStartUpConfig, final WebViewStartUpCallback webViewStartUpCallback, Context context) {
        j63.e();
        if (i63.o0.c()) {
            g().a(webViewStartUpConfig, new WebViewStartUpCallback() { // from class: f63
                @Override // androidx.webkit.WebViewCompat.WebViewStartUpCallback
                public final void onSuccess(WebViewStartUpResult webViewStartUpResult) {
                    new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: h63
                        @Override // java.lang.Runnable
                        public final void run() {
                            webViewStartUpCallback.onSuccess(webViewStartUpResult);
                        }
                    });
                }
            });
            return;
        }
        if (webViewStartUpConfig.shouldRunUiThreadStartUpTasks()) {
            WebSettings.getDefaultUserAgent(context.getApplicationContext());
        }
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: g63
            @Override // java.lang.Runnable
            public final void run() {
                webViewStartUpCallback.onSuccess(new WebViewCompat.b(null));
            }
        });
    }

    public static l53[] createWebMessageChannel(WebView webView) {
        return m53.g(webView.createWebMessageChannel());
    }

    public static void e(WebView webView) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        if (Build.VERSION.SDK_INT < 28) {
            try {
                Method declaredMethod = WebView.class.getDeclaredMethod("checkThread", null);
                declaredMethod.setAccessible(true);
                declaredMethod.invoke(webView, null);
                return;
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException e) {
                cx0.a(e);
                return;
            }
        }
        Looper looperB = xd.b(webView);
        if (looperB == Looper.myLooper()) {
            return;
        }
        StringBuilder sb = new StringBuilder("A WebView method was called on thread '");
        sb.append(Thread.currentThread().getName());
        sb.append("'. All WebView methods must be called on the same thread. (Expected Looper ");
        sb.append(looperB);
        sb.append(" called on ");
        sb.append(Looper.myLooper());
        Looper mainLooper = Looper.getMainLooper();
        sb.append(", FYI main Looper is ");
        sb.append(mainLooper);
        sb.append(")");
        throw new RuntimeException(sb.toString());
    }

    public static WebViewProviderBoundaryInterface f(WebView webView) {
        return g().createWebView(webView);
    }

    public static p63 g() {
        return j63.d();
    }

    public static PackageInfo getCurrentLoadedWebViewPackage() {
        if (Build.VERSION.SDK_INT >= 26) {
            return pd.a();
        }
        try {
            return h();
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            return null;
        }
    }

    public static PackageInfo getCurrentWebViewPackage(Context context) {
        PackageInfo currentLoadedWebViewPackage = getCurrentLoadedWebViewPackage();
        return currentLoadedWebViewPackage != null ? currentLoadedWebViewPackage : i(context);
    }

    public static Profile getProfile(WebView webView) {
        if (i63.e0.c()) {
            return j(webView).h();
        }
        throw i63.a();
    }

    public static Uri getSafeBrowsingPrivacyPolicyUrl() {
        md.f fVar = i63.j;
        if (fVar.b()) {
            return ud.a();
        }
        if (fVar.c()) {
            return g().getStatics().getSafeBrowsingPrivacyPolicyUrl();
        }
        throw i63.a();
    }

    public static String getVariationsHeader() {
        if (i63.Y.c()) {
            return g().getStatics().getVariationsHeader();
        }
        throw i63.a();
    }

    public static WebChromeClient getWebChromeClient(WebView webView) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        md.e eVar = i63.I;
        if (eVar.b()) {
            return pd.b(webView);
        }
        if (!eVar.c()) {
            throw i63.a();
        }
        e(webView);
        return j(webView).i();
    }

    @Deprecated
    public static n53 getWebNavigationClient(WebView webView) {
        if (!i63.u0.c()) {
            throw i63.a();
        }
        j(webView).j();
        return null;
    }

    public static WebViewClient getWebViewClient(WebView webView) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        md.e eVar = i63.H;
        if (eVar.b()) {
            return pd.c(webView);
        }
        if (!eVar.c()) {
            throw i63.a();
        }
        e(webView);
        return j(webView).k();
    }

    public static r63 getWebViewRenderProcess(WebView webView) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        md.h hVar = i63.J;
        if (hVar.b()) {
            WebViewRenderProcess webViewRenderProcessA = ce.a(webView);
            if (webViewRenderProcessA != null) {
                return w63.b(webViewRenderProcessA);
            }
            return null;
        }
        if (!hVar.c()) {
            throw i63.a();
        }
        e(webView);
        return j(webView).l();
    }

    public static s63 getWebViewRenderProcessClient(WebView webView) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        md.h hVar = i63.P;
        if (hVar.b()) {
            WebViewRenderProcessClient webViewRenderProcessClientB = ce.b(webView);
            if (webViewRenderProcessClientB != null && (webViewRenderProcessClientB instanceof u63)) {
                ((u63) webViewRenderProcessClientB).a();
            }
            return null;
        }
        if (!hVar.c()) {
            throw i63.a();
        }
        e(webView);
        j(webView).m();
        return null;
    }

    public static PackageInfo h() {
        return (PackageInfo) Class.forName("android.webkit.WebViewFactory").getMethod("getLoadedPackageInfo", null).invoke(null, null);
    }

    public static PackageInfo i(Context context) {
        try {
            String str = (String) Class.forName("android.webkit.WebViewUpdateService").getMethod("getCurrentWebViewPackageName", null).invoke(null, null);
            if (str == null) {
                return null;
            }
            return context.getPackageManager().getPackageInfo(str, 0);
        } catch (PackageManager.NameNotFoundException | ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            return null;
        }
    }

    public static boolean isAudioMuted(WebView webView) {
        if (i63.h0.c()) {
            return j(webView).n();
        }
        throw i63.a();
    }

    public static boolean isMultiProcessEnabled() {
        if (i63.S.c()) {
            return g().getStatics().isMultiProcessEnabled();
        }
        throw i63.a();
    }

    public static o63 j(WebView webView) {
        if (!i63.w0.c()) {
            return new o63(f(webView));
        }
        WeakHashMap weakHashMap = c;
        o63 o63Var = (o63) weakHashMap.get(webView);
        if (o63Var != null) {
            return o63Var;
        }
        o63 o63Var2 = new o63(f(webView));
        weakHashMap.put(webView, o63Var2);
        return o63Var2;
    }

    public static void postVisualStateCallback(WebView webView, long j, c cVar) {
        webView.postVisualStateCallback(j, new a(cVar));
    }

    public static void postWebMessage(WebView webView, i53 i53Var, Uri uri) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        if (a.equals(uri)) {
            uri = b;
        }
        md.b bVar = i63.F;
        if (i53Var.e() == 0) {
            webView.postWebMessage(m53.c(i53Var), uri);
        } else {
            if (!bVar.c() || !g53.a(i53Var.e())) {
                throw i63.a();
            }
            e(webView);
            j(webView).o(i53Var, uri);
        }
    }

    public static void prerenderUrlAsync(WebView webView, String str, CancellationSignal cancellationSignal, Executor executor, tw1 tw1Var) {
        if (!i63.r0.c()) {
            throw i63.a();
        }
        j(webView).p(str, cancellationSignal, executor, tw1Var);
    }

    public static void removeNavigationListener(WebView webView, fj1 fj1Var) {
        if (!i63.v0.c()) {
            throw i63.a();
        }
        j(webView).r(fj1Var);
    }

    public static void removeWebMessageListener(WebView webView, String str) {
        if (!i63.V.c()) {
            throw i63.a();
        }
        j(webView).s(str);
    }

    public static void saveState(WebView webView, Bundle bundle, int i, boolean z) {
        if (!i63.t0.c()) {
            throw i63.a();
        }
        j(webView).t(bundle, i, z);
    }

    public static void setAudioMuted(WebView webView, boolean z) {
        if (!i63.h0.c()) {
            throw i63.a();
        }
        j(webView).u(z);
    }

    public static void setDefaultTrafficStatsTag(int i) {
        if (!i63.q0.c()) {
            throw i63.a();
        }
        g().getStatics().setDefaultTrafficStatsTag(i);
    }

    public static void setProfile(WebView webView, String str) {
        if (!i63.e0.c()) {
            throw i63.a();
        }
        j(webView).v(str);
    }

    public static void setSafeBrowsingAllowlist(Set<String> set, ValueCallback<Boolean> valueCallback) {
        md.f fVar = i63.i;
        md.f fVar2 = i63.h;
        if (fVar.c()) {
            g().getStatics().setSafeBrowsingAllowlist(set, valueCallback);
            return;
        }
        ArrayList arrayList = new ArrayList(set);
        if (fVar2.b()) {
            ud.b(arrayList, valueCallback);
        } else {
            if (!fVar2.c()) {
                throw i63.a();
            }
            g().getStatics().setSafeBrowsingWhitelist(arrayList, valueCallback);
        }
    }

    @Deprecated
    public static void setSafeBrowsingWhitelist(List<String> list, ValueCallback<Boolean> valueCallback) {
        setSafeBrowsingAllowlist(new HashSet(list), valueCallback);
    }

    @Deprecated
    public static void setWebNavigationClient(WebView webView, n53 n53Var) {
        if (!i63.u0.c()) {
            throw i63.a();
        }
        j(webView).w(n53Var);
    }

    public static void setWebViewRenderProcessClient(WebView webView, s63 s63Var) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        md.h hVar = i63.P;
        if (hVar.b()) {
            ce.c(webView, s63Var);
        } else {
            if (!hVar.c()) {
                throw i63.a();
            }
            e(webView);
            j(webView).x(null, s63Var);
        }
    }

    @Deprecated
    public static void startSafeBrowsing(Context context, ValueCallback<Boolean> valueCallback) {
        md.f fVar = i63.e;
        if (fVar.b()) {
            ud.d(context, valueCallback);
        } else {
            if (!fVar.c()) {
                throw i63.a();
            }
            g().getStatics().initSafeBrowsing(context, valueCallback);
        }
    }

    public static void startUpWebView(final Context context, final WebViewStartUpConfig webViewStartUpConfig, final WebViewStartUpCallback webViewStartUpCallback) {
        webViewStartUpConfig.getBackgroundExecutor().execute(new Runnable() { // from class: e63
            @Override // java.lang.Runnable
            public final void run() {
                WebViewCompat.b(webViewStartUpConfig, webViewStartUpCallback, context);
            }
        });
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class b implements WebViewStartUpResult {
        public b() {
        }

        @Override // androidx.webkit.WebViewStartUpResult
        public Long getMaxTimePerTaskInUiThreadMillis() {
            return null;
        }

        @Override // androidx.webkit.WebViewStartUpResult
        public List getNonUiThreadBlockingStartUpLocations() {
            return null;
        }

        @Override // androidx.webkit.WebViewStartUpResult
        public Long getTotalTimeInUiThreadMillis() {
            return null;
        }

        @Override // androidx.webkit.WebViewStartUpResult
        public List getUiThreadBlockingStartUpLocations() {
            return null;
        }

        public /* synthetic */ b(a aVar) {
            this();
        }
    }

    public static void addNavigationListener(WebView webView, fj1 fj1Var) {
        final Handler handler = new Handler(Looper.getMainLooper());
        addNavigationListener(webView, new Executor() { // from class: d63
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                handler.post(runnable);
            }
        }, fj1Var);
    }

    public static void prerenderUrlAsync(WebView webView, String str, CancellationSignal cancellationSignal, Executor executor, jp2 jp2Var, tw1 tw1Var) {
        if (i63.r0.c()) {
            j(webView).q(str, cancellationSignal, executor, jp2Var, tw1Var);
            return;
        }
        throw i63.a();
    }

    public static void setWebViewRenderProcessClient(WebView webView, Executor executor, s63 s63Var) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        md.h hVar = i63.P;
        if (hVar.b()) {
            ce.d(webView, executor, s63Var);
        } else {
            if (hVar.c()) {
                e(webView);
                j(webView).x(executor, s63Var);
                return;
            }
            throw i63.a();
        }
    }
}
