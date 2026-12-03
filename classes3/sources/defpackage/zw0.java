package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.ResolveInfo;
import android.util.Log;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import org.chromium.net.impl.d;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public abstract class zw0 {
    public static a32 a;
    public static String b;
    public static final Object c = new Object();

    public static File a(ApplicationInfo applicationInfo) {
        return new File(new File(new File(applicationInfo.deviceProtectedDataDir), "app_httpflags"), "flags.binarypb");
    }

    public static a32 b(Context context, String str, boolean z, boolean z2) {
        ah0 ah0VarD;
        synchronized (c) {
            try {
                String str2 = b;
                if (str2 != null && !str.equals(str2)) {
                    throw new IllegalStateException("getHttpFlags() called multiple times with different versions");
                }
                a32 a32Var = a;
                if (a32Var != null) {
                    return a32Var;
                }
                b = str;
                b72 b72VarA = b72.a("HttpFlagsLoader#getHttpFlags loading flags");
                try {
                    if (d.d(context)) {
                        ah0VarD = d(context);
                    } else {
                        Log.d("HttpFlagsLoader", "Not loading HTTP flags because they are disabled in the manifest");
                        ah0VarD = null;
                    }
                    if (ah0VarD == null) {
                        ah0VarD = (ah0) ah0.d().build();
                    }
                    a32 a32VarC = a32.c(ah0VarD, context.getPackageName(), str, z2);
                    a = a32VarC;
                    a32 a32Var2 = a;
                    if (b72VarA != null) {
                        b72VarA.close();
                    }
                    return a32Var2;
                } finally {
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static ApplicationInfo c(Context context) {
        b72 b72VarA = b72.a("HttpFlagsLoader#getProviderApplicationInfo");
        try {
            ResolveInfo resolveInfoResolveService = context.getPackageManager().resolveService(new Intent("android.net.http.FLAGS_FILE_PROVIDER"), 1048576);
            if (resolveInfoResolveService == null) {
                Log.i("HttpFlagsLoader", "Unable to resolve the HTTP flags file provider package. This is expected if the host system is not set up to provide HTTP flags.");
                if (b72VarA != null) {
                    b72VarA.close();
                }
                return null;
            }
            ApplicationInfo applicationInfo = resolveInfoResolveService.serviceInfo.applicationInfo;
            if (b72VarA != null) {
                b72VarA.close();
            }
            return applicationInfo;
        } catch (Throwable th) {
            if (b72VarA != null) {
                try {
                    b72VarA.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public static ah0 d(Context context) {
        try {
            ApplicationInfo applicationInfoC = c(context);
            if (applicationInfoC == null) {
                return null;
            }
            Log.d("HttpFlagsLoader", String.format("Found application exporting HTTP flags: %s", applicationInfoC.packageName));
            File fileA = a(applicationInfoC);
            Log.d("HttpFlagsLoader", String.format("HTTP flags file path: %s", fileA.getAbsolutePath()));
            ah0 ah0VarE = e(fileA);
            if (ah0VarE == null) {
                return null;
            }
            Log.d("HttpFlagsLoader", String.format("Successfully loaded HTTP flags: %s", ah0VarE));
            return ah0VarE;
        } catch (RuntimeException e) {
            Log.i("HttpFlagsLoader", "Unable to load HTTP flags file", e);
            return null;
        }
    }

    public static ah0 e(File file) {
        b72 b72VarA = b72.a("HttpFlagsLoader#loadFlagsFile");
        try {
            try {
                FileInputStream fileInputStream = new FileInputStream(file);
                try {
                    ah0 ah0VarE = ah0.e(fileInputStream);
                    fileInputStream.close();
                    if (b72VarA != null) {
                        b72VarA.close();
                    }
                    return ah0VarE;
                } catch (Throwable th) {
                    try {
                        fileInputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                if (b72VarA != null) {
                    try {
                        b72VarA.close();
                    } catch (Throwable th4) {
                        th3.addSuppressed(th4);
                    }
                }
                throw th3;
            }
        } catch (FileNotFoundException unused) {
            Log.i("HttpFlagsLoader", String.format("HTTP flags file `%s` is missing. This is expected if HTTP flags functionality is currently disabled in the host system.", file.getPath()));
            if (b72VarA == null) {
                return null;
            }
            b72VarA.close();
            return null;
        } catch (IOException e) {
            throw new RuntimeException("Unable to read HTTP flags file", e);
        }
    }
}
