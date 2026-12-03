package androidx.webkit;

import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class WebViewStartUpConfig {
    public final Executor a;
    public final boolean b;
    public final Set c;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class Builder {
        public final Executor a;
        public boolean b = true;
        public Set c = null;

        public Builder(Executor executor) {
            this.a = executor;
        }

        public WebViewStartUpConfig build() {
            return new WebViewStartUpConfig(this.a, this.b, this.c);
        }

        public Builder setProfilesToLoadDuringStartup(Set<String> set) {
            if (this.b) {
                this.c = new HashSet(set);
                return this;
            }
            kn.a("Can't specify profiles to load without running UI thread startup tasks");
            return null;
        }

        public Builder setShouldRunUiThreadStartUpTasks(boolean z) {
            if (this.c == null || z) {
                this.b = z;
                return this;
            }
            kn.a("Can't specify profiles to load without running UI thread startup tasks");
            return null;
        }
    }

    public WebViewStartUpConfig(Executor executor, boolean z, Set set) {
        this.a = executor;
        this.b = z;
        this.c = set;
    }

    public Executor getBackgroundExecutor() {
        return this.a;
    }

    public Set<String> getProfilesToLoadDuringStartup() {
        return this.c;
    }

    public boolean shouldRunUiThreadStartUpTasks() {
        return this.b;
    }
}
