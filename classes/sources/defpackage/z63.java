package defpackage;

import androidx.webkit.WebViewStartUpConfig;
import java.util.Set;
import java.util.concurrent.Executor;
import org.chromium.support_lib_boundary.WebViewStartUpConfigBoundaryInterface;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class z63 implements WebViewStartUpConfigBoundaryInterface {
    public final WebViewStartUpConfig a;

    public z63(WebViewStartUpConfig webViewStartUpConfig) {
        this.a = webViewStartUpConfig;
    }

    public Executor getBackgroundExecutor() {
        return this.a.getBackgroundExecutor();
    }

    public Set getProfileNamesToLoad() {
        return this.a.getProfilesToLoadDuringStartup();
    }

    public boolean shouldRunUiThreadStartUpTasks() {
        return this.a.shouldRunUiThreadStartUpTasks();
    }
}
