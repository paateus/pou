package defpackage;

import android.net.http.ConnectionMigrationOptions;
import android.net.http.DnsOptions;
import android.net.http.HttpEngine;
import android.net.http.QuicOptions;
import android.util.Log;
import java.time.Duration;
import java.util.Date;
import java.util.Set;
import org.chromium.net.CronetEngine;
import org.chromium.net.ExperimentalCronetEngine;
import org.chromium.net.ICronetEngineBuilder;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class ba extends ICronetEngineBuilder {
    public static boolean b;
    public static boolean c;
    public final HttpEngine.Builder a;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[bn1.values().length];
            a = iArr;
            try {
                iArr[bn1.TRUE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[bn1.FALSE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[bn1.UNSET.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public ba(HttpEngine.Builder builder) {
        this.a = builder;
    }

    public static int a(bn1 bn1Var) {
        int i = a.a[bn1Var.ordinal()];
        int i2 = 1;
        if (i != 1) {
            i2 = 2;
            if (i != 2) {
                if (i == 3) {
                    return 0;
                }
                mn.a("Invalid OptionalBoolean value: ".concat(String.valueOf(bn1Var)));
                return 0;
            }
        }
        return i2;
    }

    public static ConnectionMigrationOptions b(id0 id0Var) {
        ConnectionMigrationOptions.Builder builderA = u8.a();
        builderA.setDefaultNetworkMigration(a(id0Var.o()));
        builderA.setPathDegradationMigration(a(id0Var.a()));
        bn1 bn1VarN = id0Var.n();
        builderA.setAllowNonDefaultNetworkUsage(a(bn1VarN));
        bn1 bn1Var = bn1.TRUE;
        if (bn1VarN == bn1Var) {
            builderA.setPathDegradationMigration(a(bn1Var));
        }
        return builderA.build();
    }

    public static DnsOptions c(id0 id0Var) {
        DnsOptions.StaleDnsOptions.Builder builderA = r8.a();
        int iT = id0Var.t();
        if (iT != -1) {
            builderA.setFreshLookupTimeout(Duration.ofMillis(iT));
        }
        int iV = id0Var.v();
        if (iV != -1) {
            builderA.setMaxExpiredDelay(Duration.ofMillis(iV));
        }
        builderA.setAllowCrossNetworkUsage(a(id0Var.s())).setUseStaleOnNameNotResolved(a(id0Var.z()));
        DnsOptions.Builder builderA2 = s8.a();
        builderA2.setUseHttpStackDnsResolver(a(id0Var.b())).setStaleDns(a(id0Var.u())).setStaleDnsOptions(builderA.build()).setPreestablishConnectionsToStaleDnsResults(a(id0Var.r())).setPersistHostCache(a(id0Var.y()));
        int iX = id0Var.x();
        if (iX != -1) {
            builderA2.setPersistHostCachePeriod(Duration.ofMillis(iX));
        }
        return builderA2.build();
    }

    public static QuicOptions d(id0 id0Var) {
        QuicOptions.Builder builderA = t8.a();
        if (id0Var.i() != null) {
            for (String str : id0Var.i().split(",")) {
                builderA.addAllowedQuicHost(str);
            }
        }
        int iL = id0Var.l();
        if (iL != -1) {
            builderA.setInMemoryServerConfigsCacheSize(iL);
        }
        String strB = id0Var.B();
        if (strB != null) {
            builderA.setHandshakeUserAgent(strB);
        }
        int iJ = id0Var.j();
        if (iJ != -1) {
            builderA.setIdleConnectionTimeout(Duration.ofSeconds(iJ));
        }
        return builderA.build();
    }

    @Override // org.chromium.net.ICronetEngineBuilder
    public ICronetEngineBuilder addPublicKeyPins(String str, Set set, boolean z, Date date) {
        this.a.addPublicKeyPins(str, set, z, date.toInstant());
        return this;
    }

    @Override // org.chromium.net.ICronetEngineBuilder
    public ICronetEngineBuilder addQuicHint(String str, int i, int i2) {
        this.a.addQuicHint(str, i, i2);
        return this;
    }

    @Override // org.chromium.net.ICronetEngineBuilder
    public ExperimentalCronetEngine build() {
        return new cb(this.a.build());
    }

    @Override // org.chromium.net.ICronetEngineBuilder
    public ICronetEngineBuilder enableBrotli(boolean z) {
        this.a.setEnableBrotli(z);
        return this;
    }

    @Override // org.chromium.net.ICronetEngineBuilder
    public ICronetEngineBuilder enableHttp2(boolean z) {
        this.a.setEnableHttp2(z);
        return this;
    }

    @Override // org.chromium.net.ICronetEngineBuilder
    public ICronetEngineBuilder enableHttpCache(int i, long j) {
        this.a.setEnableHttpCache(i, j);
        return this;
    }

    @Override // org.chromium.net.ICronetEngineBuilder
    public ICronetEngineBuilder enableNetworkQualityEstimator(boolean z) {
        if (!c) {
            Log.i("HttpEngBuilderWrap", "NetworkQualityEstimator is unsupported when HttpEngineNativeProvider is used");
            c = true;
        }
        return this;
    }

    @Override // org.chromium.net.ICronetEngineBuilder
    public ICronetEngineBuilder enablePublicKeyPinningBypassForLocalTrustAnchors(boolean z) {
        this.a.setEnablePublicKeyPinningBypassForLocalTrustAnchors(z);
        return this;
    }

    @Override // org.chromium.net.ICronetEngineBuilder
    public ICronetEngineBuilder enableQuic(boolean z) {
        this.a.setEnableQuic(z);
        return this;
    }

    @Override // org.chromium.net.ICronetEngineBuilder
    public String getDefaultUserAgent() {
        return this.a.getDefaultUserAgent();
    }

    @Override // org.chromium.net.ICronetEngineBuilder
    public ICronetEngineBuilder setExperimentalOptions(String str) {
        id0 id0Var = new id0(str);
        this.a.setConnectionMigrationOptions(b(id0Var));
        this.a.setDnsOptions(c(id0Var));
        this.a.setQuicOptions(d(id0Var));
        return this;
    }

    @Override // org.chromium.net.ICronetEngineBuilder
    public ICronetEngineBuilder setLibraryLoader(CronetEngine.Builder.LibraryLoader libraryLoader) {
        if (!b) {
            Log.i("HttpEngBuilderWrap", "Custom library loader is unsupported when HttpEngineNativeProvider is used.");
            b = true;
        }
        return this;
    }

    @Override // org.chromium.net.ICronetEngineBuilder
    public ICronetEngineBuilder setStoragePath(String str) {
        this.a.setStoragePath(str);
        return this;
    }

    @Override // org.chromium.net.ICronetEngineBuilder
    public ICronetEngineBuilder setUserAgent(String str) {
        this.a.setUserAgent(str);
        return this;
    }

    @Override // org.chromium.net.ICronetEngineBuilder
    public ICronetEngineBuilder enableSdch(boolean z) {
        return this;
    }

    @Override // org.chromium.net.ICronetEngineBuilder
    public ICronetEngineBuilder setThreadPriority(int i) {
        return this;
    }
}
