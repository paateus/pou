package defpackage;

import android.os.CancellationSignal;
import android.webkit.CookieManager;
import android.webkit.GeolocationPermissions;
import android.webkit.ServiceWorkerController;
import android.webkit.WebStorage;
import androidx.webkit.Profile;
import java.lang.reflect.InvocationHandler;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Executor;
import org.chromium.support_lib_boundary.OriginMatchedHeaderBoundaryInterface;
import org.chromium.support_lib_boundary.ProfileBoundaryInterface;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class vx1 implements Profile {
    public final ProfileBoundaryInterface a;

    public vx1(ProfileBoundaryInterface profileBoundaryInterface) {
        this.a = profileBoundaryInterface;
    }

    public final Set a(String str, String str2) {
        HashSet hashSet = new HashSet();
        Iterator<InvocationHandler> it = this.a.getOriginMatchedHeaders(str, str2).iterator();
        while (it.hasNext()) {
            OriginMatchedHeaderBoundaryInterface originMatchedHeaderBoundaryInterface = (OriginMatchedHeaderBoundaryInterface) dn.a(OriginMatchedHeaderBoundaryInterface.class, it.next());
            hashSet.add(new z30(originMatchedHeaderBoundaryInterface.getName(), originMatchedHeaderBoundaryInterface.getValue(), originMatchedHeaderBoundaryInterface.getRules()));
        }
        return hashSet;
    }

    @Override // androidx.webkit.Profile
    public void addCustomHeader(z30 z30Var) {
        if (!i63.C0.c()) {
            throw i63.a();
        }
        this.a.addOriginMatchedHeader(z30Var.a(), z30Var.c(), z30Var.b());
    }

    @Override // androidx.webkit.Profile
    public void addQuicHints(Set set) {
        if (!i63.H0.c()) {
            throw i63.a();
        }
        this.a.addQuicHints(set);
    }

    @Override // androidx.webkit.Profile
    public void clearAllCustomHeaders() {
        if (!i63.C0.c()) {
            throw i63.a();
        }
        this.a.clearAllOriginMatchedHeaders();
    }

    @Override // androidx.webkit.Profile
    public void clearAllOriginMatchedHeaders() {
        if (!i63.B0.c()) {
            throw i63.a();
        }
        this.a.clearAllOriginMatchedHeaders();
    }

    @Override // androidx.webkit.Profile
    public void clearCustomHeader(String str) {
        if (!i63.C0.c()) {
            throw i63.a();
        }
        this.a.clearOriginMatchedHeader(str, null);
    }

    @Override // androidx.webkit.Profile
    public void clearOriginMatchedHeader(String str) {
        if (!i63.B0.c()) {
            throw i63.a();
        }
        this.a.clearOriginMatchedHeader(str);
    }

    @Override // androidx.webkit.Profile
    public void clearPrefetchAsync(String str, Executor executor, in1 in1Var) {
        if (!i63.n0.c()) {
            throw i63.a();
        }
        this.a.clearPrefetch(str, executor, rw1.a(in1Var));
    }

    @Override // androidx.webkit.Profile
    public CookieManager getCookieManager() {
        if (i63.e0.c()) {
            return this.a.getCookieManager();
        }
        throw i63.a();
    }

    @Override // androidx.webkit.Profile
    public Set getCustomHeaders() {
        if (i63.C0.c()) {
            return a(null, null);
        }
        throw i63.a();
    }

    @Override // androidx.webkit.Profile
    public GeolocationPermissions getGeolocationPermissions() {
        if (i63.e0.c()) {
            return this.a.getGeoLocationPermissions();
        }
        throw i63.a();
    }

    @Override // androidx.webkit.Profile
    public String getName() {
        if (i63.e0.c()) {
            return this.a.getName();
        }
        throw i63.a();
    }

    @Override // androidx.webkit.Profile
    public ServiceWorkerController getServiceWorkerController() {
        if (i63.e0.c()) {
            return this.a.getServiceWorkerController();
        }
        throw i63.a();
    }

    @Override // androidx.webkit.Profile
    public WebStorage getWebStorage() {
        if (i63.e0.c()) {
            return this.a.getWebStorage();
        }
        throw i63.a();
    }

    @Override // androidx.webkit.Profile
    public boolean hasCustomHeader(String str) {
        if (i63.C0.c()) {
            return this.a.hasOriginMatchedHeader(str);
        }
        throw i63.a();
    }

    @Override // androidx.webkit.Profile
    public boolean hasOriginMatchedHeader(String str) {
        if (i63.B0.c()) {
            return this.a.hasOriginMatchedHeader(str);
        }
        throw i63.a();
    }

    @Override // androidx.webkit.Profile
    public void preconnect(String str) {
        if (!i63.G0.c()) {
            throw i63.a();
        }
        this.a.preconnect(str);
    }

    @Override // androidx.webkit.Profile
    public void prefetchUrlAsync(String str, CancellationSignal cancellationSignal, Executor executor, jp2 jp2Var, in1 in1Var) {
        if (!i63.n0.c()) {
            throw i63.a();
        }
        this.a.prefetchUrl(str, cancellationSignal, executor, dn.c(new kp2(jp2Var)), rw1.a(in1Var));
    }

    @Override // androidx.webkit.Profile
    public void setOriginMatchedHeader(String str, String str2, Set set) {
        if (!i63.B0.c()) {
            throw i63.a();
        }
        this.a.setOriginMatchedHeader(str, str2, set);
    }

    @Override // androidx.webkit.Profile
    public void setSpeculativeLoadingConfig(hp2 hp2Var) {
        if (!i63.s0.c()) {
            throw i63.a();
        }
        this.a.setSpeculativeLoadingConfig(dn.c(new ip2(hp2Var)));
    }

    @Override // androidx.webkit.Profile
    public void warmUpRendererProcess() {
        if (!i63.A0.c()) {
            throw i63.a();
        }
        this.a.warmUpRendererProcess();
    }

    @Override // androidx.webkit.Profile
    public Set getCustomHeaders(String str) {
        if (i63.C0.c()) {
            return a(str, null);
        }
        throw i63.a();
    }

    @Override // androidx.webkit.Profile
    public void clearCustomHeader(String str, String str2) {
        if (i63.C0.c()) {
            this.a.clearOriginMatchedHeader(str, str2);
            return;
        }
        throw i63.a();
    }

    @Override // androidx.webkit.Profile
    public Set getCustomHeaders(String str, String str2) {
        if (i63.C0.c()) {
            return a(str, str2);
        }
        throw i63.a();
    }

    @Override // androidx.webkit.Profile
    public void prefetchUrlAsync(String str, CancellationSignal cancellationSignal, Executor executor, in1 in1Var) {
        if (i63.n0.c()) {
            this.a.prefetchUrl(str, cancellationSignal, executor, rw1.a(in1Var));
            return;
        }
        throw i63.a();
    }
}
