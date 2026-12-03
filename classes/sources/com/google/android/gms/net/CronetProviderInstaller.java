package com.google.android.gms.net;

import android.content.Context;
import android.content.Intent;
import android.util.Log;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.common.GooglePlayServicesRepairableException;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.lang.reflect.Method;
import org.chromium.net.ApiVersion;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class CronetProviderInstaller {
    public static final String a = "CronetProviderInstaller";
    public static final GoogleApiAvailabilityLight b = GoogleApiAvailabilityLight.g();
    public static final Object c = new Object();
    public static DynamiteModule d = null;
    public static String e = "0";

    private CronetProviderInstaller() {
    }

    public static Task a(final Context context) {
        Preconditions.j(context, "Context must not be null");
        final TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        if (b()) {
            taskCompletionSource.c(null);
            return taskCompletionSource.a();
        }
        new Thread(new Runnable() { // from class: com.google.android.gms.net.zza
            @Override // java.lang.Runnable
            public final void run() {
                Context context2 = context;
                TaskCompletionSource taskCompletionSource2 = taskCompletionSource;
                try {
                    CronetProviderInstaller.e(context2);
                    taskCompletionSource2.c(null);
                } catch (Exception e2) {
                    taskCompletionSource2.b(e2);
                }
            }
        }).start();
        return taskCompletionSource.a();
    }

    public static boolean b() {
        return c() != null;
    }

    public static DynamiteModule c() {
        DynamiteModule dynamiteModule;
        synchronized (c) {
            dynamiteModule = d;
        }
        return dynamiteModule;
    }

    public static String d() {
        String str;
        synchronized (c) {
            str = e;
        }
        return str;
    }

    public static void e(Context context) {
        synchronized (c) {
            try {
                if (b()) {
                    return;
                }
                Preconditions.j(context, "Context must not be null");
                try {
                    ((ClassLoader) Preconditions.i(CronetProviderInstaller.class.getClassLoader())).loadClass("org.chromium.net.CronetEngine");
                    int apiLevel = ApiVersion.getApiLevel();
                    GoogleApiAvailabilityLight googleApiAvailabilityLight = b;
                    googleApiAvailabilityLight.m(context, 11925000);
                    try {
                        DynamiteModule dynamiteModuleD = DynamiteModule.d(context, DynamiteModule.b, "com.google.android.gms.cronet_dynamite");
                        try {
                            Class<?> clsLoadClass = dynamiteModuleD.b().getClassLoader().loadClass("org.chromium.net.impl.ImplVersion");
                            if (clsLoadClass.getClassLoader() == CronetProviderInstaller.class.getClassLoader()) {
                                Log.e(a, "ImplVersion class is missing from Cronet module.");
                                throw new GooglePlayServicesNotAvailableException(8);
                            }
                            Method method = clsLoadClass.getMethod("getApiLevel", null);
                            Method method2 = clsLoadClass.getMethod("getCronetVersion", null);
                            int iIntValue = ((Integer) Preconditions.i((Integer) method.invoke(null, null))).intValue();
                            e = (String) Preconditions.i((String) method2.invoke(null, null));
                            if (apiLevel <= iIntValue) {
                                d = dynamiteModuleD;
                                return;
                            }
                            Intent intentC = googleApiAvailabilityLight.c(context, 2, "cr");
                            if (intentC == null) {
                                Log.e(a, "Unable to fetch error resolution intent");
                                throw new GooglePlayServicesNotAvailableException(2);
                            }
                            String str = e;
                            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 174);
                            sb.append("Google Play Services update is required. The API Level of the client is ");
                            sb.append(apiLevel);
                            sb.append(". The API Level of the implementation is ");
                            sb.append(iIntValue);
                            sb.append(". The Cronet implementation version is ");
                            sb.append(str);
                            throw new GooglePlayServicesRepairableException(2, sb.toString(), intentC);
                        } catch (Exception e2) {
                            Log.e(a, "Unable to read Cronet version from the Cronet module ", e2);
                            throw ((GooglePlayServicesNotAvailableException) new GooglePlayServicesNotAvailableException(8).initCause(e2));
                        }
                    } catch (DynamiteModule.LoadingException e3) {
                        Log.e(a, "Unable to load Cronet module", e3);
                        throw ((GooglePlayServicesNotAvailableException) new GooglePlayServicesNotAvailableException(8).initCause(e3));
                    }
                } catch (ClassNotFoundException e4) {
                    Log.e(a, "Cronet API is not available. Have you included all required dependencies?");
                    throw ((GooglePlayServicesNotAvailableException) new GooglePlayServicesNotAvailableException(10).initCause(e4));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
