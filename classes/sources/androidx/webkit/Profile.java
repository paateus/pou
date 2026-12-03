package androidx.webkit;

import android.os.CancellationSignal;
import android.webkit.CookieManager;
import android.webkit.GeolocationPermissions;
import android.webkit.ServiceWorkerController;
import android.webkit.WebStorage;
import defpackage.hp2;
import defpackage.in1;
import defpackage.jp2;
import defpackage.z30;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public interface Profile {
    default void addQuicHints(Set<String> set) {
        throw new UnsupportedOperationException("Profile#addQuicHints is not implemented.");
    }

    void clearAllOriginMatchedHeaders();

    void clearOriginMatchedHeader(String str);

    void clearPrefetchAsync(String str, Executor executor, in1 in1Var);

    CookieManager getCookieManager();

    default Set<z30> getCustomHeaders() {
        return Collections.EMPTY_SET;
    }

    GeolocationPermissions getGeolocationPermissions();

    String getName();

    ServiceWorkerController getServiceWorkerController();

    WebStorage getWebStorage();

    default boolean hasCustomHeader(String str) {
        return false;
    }

    boolean hasOriginMatchedHeader(String str);

    default void preconnect(String str) {
        throw new UnsupportedOperationException("Profile#preconnect is not implemented.");
    }

    void prefetchUrlAsync(String str, CancellationSignal cancellationSignal, Executor executor, in1 in1Var);

    void prefetchUrlAsync(String str, CancellationSignal cancellationSignal, Executor executor, jp2 jp2Var, in1 in1Var);

    void setOriginMatchedHeader(String str, String str2, Set<String> set);

    void setSpeculativeLoadingConfig(hp2 hp2Var);

    void warmUpRendererProcess();

    default void clearCustomHeader(String str, String str2) {
    }

    default Set<z30> getCustomHeaders(String str) {
        return Collections.EMPTY_SET;
    }

    default Set<z30> getCustomHeaders(String str, String str2) {
        return Collections.EMPTY_SET;
    }

    default void clearAllCustomHeaders() {
    }

    default void addCustomHeader(z30 z30Var) {
    }

    default void clearCustomHeader(String str) {
    }
}
