package defpackage;

import androidx.webkit.StartUpLocation;
import androidx.webkit.WebViewCompat;
import androidx.webkit.WebViewStartUpResult;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.reflect.InvocationHandler;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import org.chromium.support_lib_boundary.WebViewStartUpCallbackBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewStartUpResultBoundaryInterface;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class y63 implements WebViewStartUpCallbackBoundaryInterface {
    public final WebViewCompat.WebViewStartUpCallback a;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a implements WebViewStartUpResult {
        public final List a;
        public final List b;
        public final /* synthetic */ List c;
        public final /* synthetic */ List d;
        public final /* synthetic */ WebViewStartUpResultBoundaryInterface e;

        public a(List list, List list2, WebViewStartUpResultBoundaryInterface webViewStartUpResultBoundaryInterface) {
            this.c = list;
            this.d = list2;
            this.e = webViewStartUpResultBoundaryInterface;
            this.a = list;
            this.b = list2;
        }

        @Override // androidx.webkit.WebViewStartUpResult
        public Long getMaxTimePerTaskInUiThreadMillis() {
            return this.e.getMaxTimePerTaskInUiThreadMillis();
        }

        @Override // androidx.webkit.WebViewStartUpResult
        public List getNonUiThreadBlockingStartUpLocations() {
            return this.b;
        }

        @Override // androidx.webkit.WebViewStartUpResult
        public Long getTotalTimeInUiThreadMillis() {
            return this.e.getTotalTimeInUiThreadMillis();
        }

        @Override // androidx.webkit.WebViewStartUpResult
        public List getUiThreadBlockingStartUpLocations() {
            return this.a;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class b implements StartUpLocation {
        public final Throwable a;

        public b(Throwable th) {
            this.a = th;
        }

        @Override // androidx.webkit.StartUpLocation
        public String getStackInformation() {
            StringWriter stringWriter = new StringWriter();
            this.a.printStackTrace(new PrintWriter(stringWriter));
            return stringWriter.toString();
        }
    }

    public y63(WebViewCompat.WebViewStartUpCallback webViewStartUpCallback) {
        this.a = webViewStartUpCallback;
    }

    public final List a(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new b((Throwable) it.next()));
        }
        return arrayList;
    }

    public final WebViewStartUpResult b(WebViewStartUpResultBoundaryInterface webViewStartUpResultBoundaryInterface) {
        return new a(a(webViewStartUpResultBoundaryInterface.getBlockingStartUpLocations()), i63.p0.c() ? a(webViewStartUpResultBoundaryInterface.getAsyncStartUpLocations()) : null, webViewStartUpResultBoundaryInterface);
    }

    @Override // org.chromium.support_lib_boundary.WebViewStartUpCallbackBoundaryInterface
    public void onSuccess(InvocationHandler invocationHandler) {
        WebViewStartUpResultBoundaryInterface webViewStartUpResultBoundaryInterface = (WebViewStartUpResultBoundaryInterface) dn.a(WebViewStartUpResultBoundaryInterface.class, invocationHandler);
        Objects.requireNonNull(webViewStartUpResultBoundaryInterface);
        this.a.onSuccess(b(webViewStartUpResultBoundaryInterface));
    }
}
