package ads_mobile_sdk;

import android.content.ContentResolver;
import android.content.Context;
import android.content.pm.ProviderInfo;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.ParcelFileDescriptor;
import android.os.Process;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import android.system.StructStat;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.common.collect.UnmodifiableIterator;
import defpackage.pe4;
import defpackage.q94;
import defpackage.t54;
import defpackage.vb4;
import defpackage.x74;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.concurrent.Callable;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class w93 {
    public static final String[] a = {"com.android.", "com.google.", "com.chrome.", "com.nest.", "com.waymo.", "com.waze", "com.waze."};
    public static final String[] b;
    public static final String[] c;

    static {
        String str = Build.HARDWARE;
        boolean zEquals = str.equals("goldfish");
        String str2 = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
        b = new String[]{"media", (zEquals || str.equals("ranchu")) ? "androidx.test.services.storage.runfiles" : RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED};
        int i = Build.VERSION.SDK_INT;
        String str3 = i <= 25 ? "com.google.android.inputmethod.latin.inputcontent" : RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
        if (i <= 25) {
            str2 = "com.google.android.inputmethod.latin.dev.inputcontent";
        }
        c = new String[]{str3, str2, "com.google.android.apps.docs.storage.legacy"};
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x00ab, code lost:
    
        if (r13 == false) goto L68;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x005c A[PHI: r1 r2
      0x005c: PHI (r1v5 java.lang.String) = (r1v4 java.lang.String), (r1v9 java.lang.String) binds: [B:11:0x0041, B:15:0x0056] A[DONT_GENERATE, DONT_INLINE]
      0x005c: PHI (r2v8 android.content.pm.ProviderInfo) = (r2v7 android.content.pm.ProviderInfo), (r2v9 android.content.pm.ProviderInfo) binds: [B:11:0x0041, B:15:0x0056] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static FileOutputStream a(Context context, Uri uri, v93 v93Var) throws IOException, ErrnoException {
        AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor;
        int i;
        boolean z;
        ContentResolver contentResolver = context.getContentResolver();
        if (Build.VERSION.SDK_INT < 30) {
            uri = Uri.parse(uri.toString());
        }
        String scheme = uri.getScheme();
        if ("android.resource".equals(scheme)) {
            assetFileDescriptorOpenAssetFileDescriptor = contentResolver.openAssetFileDescriptor(uri, "w");
        } else if ("content".equals(scheme)) {
            String authority = uri.getAuthority();
            ProviderInfo providerInfoResolveContentProvider = context.getPackageManager().resolveContentProvider(authority, 0);
            if (providerInfoResolveContentProvider != null) {
                UnmodifiableIterator it = v93Var.b.iterator();
                while (true) {
                    i = 3;
                    if (!it.hasNext()) {
                        break;
                    }
                    ((q94) ((x74) it.next())).getClass();
                    if (uri.getAuthority().lastIndexOf(64) > -1 && defpackage.cp1.b(context, "android.permission.INTERACT_ACROSS_USERS") == 0) {
                        i = 2;
                    }
                    int iA = pe4.a(i);
                    if (iA == 0) {
                        i = 1;
                        break;
                    }
                    if (iA == 1) {
                        i = 2;
                        break;
                    }
                }
                int iA2 = pe4.a(i);
                if (iA2 != 0) {
                    if (iA2 != 1) {
                        boolean zEquals = context.getPackageName().equals(providerInfoResolveContentProvider.packageName);
                        boolean z2 = v93Var.a;
                        if (zEquals) {
                            z = z2;
                        } else if (!z2) {
                            if (context.checkUriPermission(uri, Process.myPid(), Process.myUid(), 2) != 0 && providerInfoResolveContentProvider.exported) {
                                String[] strArr = b;
                                int length = strArr.length;
                                int i2 = 0;
                                while (true) {
                                    if (i2 >= length) {
                                        String[] strArr2 = c;
                                        int length2 = strArr2.length;
                                        int i3 = 0;
                                        while (true) {
                                            if (i3 >= length2) {
                                                String[] strArr3 = a;
                                                for (int i4 = 0; i4 < 7; i4++) {
                                                    String str = strArr3[i4];
                                                    char cCharAt = str.charAt(str.length() - 1);
                                                    String str2 = providerInfoResolveContentProvider.packageName;
                                                    if (cCharAt == '.') {
                                                        if (!str2.startsWith(str)) {
                                                        }
                                                    } else if (!str2.equals(str)) {
                                                    }
                                                }
                                            } else {
                                                if (strArr2[i3].equals(authority)) {
                                                    break;
                                                }
                                                i3++;
                                            }
                                        }
                                    } else {
                                        if (strArr[i2].equals(authority)) {
                                            break;
                                        }
                                        i2++;
                                    }
                                }
                            }
                        }
                    }
                    throw new FileNotFoundException("Can't open content uri.");
                }
                assetFileDescriptorOpenAssetFileDescriptor = contentResolver.openAssetFileDescriptor(uri, "w");
                if (assetFileDescriptorOpenAssetFileDescriptor == null) {
                    throw new FileNotFoundException("Content resolver returned null value.");
                }
            } else {
                int iLastIndexOf = authority.lastIndexOf(64);
                if (iLastIndexOf > -1) {
                    authority = authority.substring(iLastIndexOf + 1);
                    providerInfoResolveContentProvider = context.getPackageManager().resolveContentProvider(authority, 0);
                }
                if (providerInfoResolveContentProvider == null) {
                    z = !v93Var.a;
                }
            }
        } else {
            if (!"file".equals(scheme)) {
                throw new FileNotFoundException("Unsupported scheme");
            }
            AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor2 = contentResolver.openAssetFileDescriptor(uri, "w");
            if (assetFileDescriptorOpenAssetFileDescriptor2 == null) {
                throw new FileNotFoundException("Content resolver returned null value.");
            }
            try {
                a(context, assetFileDescriptorOpenAssetFileDescriptor2.getParcelFileDescriptor(), uri, v93Var);
                assetFileDescriptorOpenAssetFileDescriptor = assetFileDescriptorOpenAssetFileDescriptor2;
            } catch (FileNotFoundException e) {
                try {
                    assetFileDescriptorOpenAssetFileDescriptor2.close();
                } catch (IOException e2) {
                    e.addSuppressed(e2);
                }
                throw e;
            } catch (IOException e3) {
                FileNotFoundException fileNotFoundException = new FileNotFoundException("Validation failed.");
                fileNotFoundException.initCause(e3);
                try {
                    assetFileDescriptorOpenAssetFileDescriptor2.close();
                    throw fileNotFoundException;
                } catch (IOException e4) {
                    fileNotFoundException.addSuppressed(e4);
                    throw fileNotFoundException;
                }
            }
        }
        if (assetFileDescriptorOpenAssetFileDescriptor == null) {
            return null;
        }
        try {
            return assetFileDescriptorOpenAssetFileDescriptor.createOutputStream();
        } catch (IOException e5) {
            FileNotFoundException fileNotFoundException2 = new FileNotFoundException("Unable to create stream");
            fileNotFoundException2.initCause(e5);
            try {
                assetFileDescriptorOpenAssetFileDescriptor.close();
                throw fileNotFoundException2;
            } catch (IOException e6) {
                fileNotFoundException2.addSuppressed(e6);
                throw fileNotFoundException2;
            }
        }
    }

    public static boolean a(final Context context, String str) throws IOException {
        try {
            for (File file : (File[]) new Callable() { // from class: wb4
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return m10.h(context, null);
                }
            }.call()) {
                if (file != null) {
                    String canonicalPath = file.getCanonicalPath();
                    if (!canonicalPath.endsWith("/")) {
                        canonicalPath = canonicalPath.concat("/");
                    }
                    if (str.startsWith(canonicalPath)) {
                        return true;
                    }
                }
            }
            try {
                for (File file2 : (File[]) new Callable() { // from class: xb4
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return m10.g(context);
                    }
                }.call()) {
                    if (file2 != null) {
                        String canonicalPath2 = file2.getCanonicalPath();
                        if (!canonicalPath2.endsWith("/")) {
                            canonicalPath2 = canonicalPath2.concat("/");
                        }
                        if (str.startsWith(canonicalPath2)) {
                            return true;
                        }
                    }
                }
                return false;
            } catch (NullPointerException e) {
                throw e;
            } catch (Exception e2) {
                cx0.a(e2);
                return false;
            }
        } catch (NullPointerException e3) {
            throw e3;
        } catch (Exception e4) {
            cx0.a(e4);
            return false;
        }
    }

    public static void a(ParcelFileDescriptor parcelFileDescriptor, String str) throws IOException, ErrnoException {
        try {
            StructStat structStatFstat = Os.fstat(parcelFileDescriptor.getFileDescriptor());
            try {
                StructStat structStatLstat = Os.lstat(str);
                if (OsConstants.S_ISLNK(structStatLstat.st_mode)) {
                    vb4.a("Can't open file: ", str);
                } else {
                    if (structStatFstat.st_dev == structStatLstat.st_dev && structStatFstat.st_ino == structStatLstat.st_ino) {
                        return;
                    }
                    vb4.a("Can't open file: ", str);
                }
            } catch (ErrnoException e) {
                throw new IOException(e);
            }
        } catch (ErrnoException e2) {
            throw new IOException(e2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x008f A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void a(Context context, ParcelFileDescriptor parcelFileDescriptor, Uri uri, v93 v93Var) throws IOException, ErrnoException {
        boolean zA;
        File fileE;
        String canonicalPath = new File(uri.getPath()).getCanonicalPath();
        a(parcelFileDescriptor, canonicalPath);
        if (!canonicalPath.startsWith("/proc/") && !canonicalPath.startsWith("/data/misc/")) {
            v93Var.getClass();
            UnmodifiableIterator it = v93Var.c.iterator();
            if (!it.hasNext()) {
                File fileE2 = defpackage.m10.e(context);
                if (fileE2 != null) {
                    String canonicalPath2 = fileE2.getCanonicalPath();
                    if (!canonicalPath2.endsWith("/")) {
                        canonicalPath2 = canonicalPath2.concat("/");
                    }
                    if (!canonicalPath.startsWith(canonicalPath2)) {
                        Context contextB = defpackage.m10.b(context);
                        if (contextB != null && (fileE = defpackage.m10.e(contextB)) != null) {
                            String canonicalPath3 = fileE.getCanonicalPath();
                            if (!canonicalPath3.endsWith("/")) {
                                canonicalPath3 = canonicalPath3.concat("/");
                            }
                            if (canonicalPath.startsWith(canonicalPath3)) {
                            }
                            if (zA == v93Var.a) {
                            }
                        }
                        zA = a(context, canonicalPath);
                        if (zA == v93Var.a) {
                        }
                    } else {
                        zA = true;
                        if (zA == v93Var.a) {
                            return;
                        }
                    }
                } else {
                    String canonicalPath4 = Environment.getDataDirectory().getCanonicalPath();
                    if (!canonicalPath4.endsWith("/")) {
                        canonicalPath4 = canonicalPath4.concat("/");
                    }
                    if (canonicalPath.startsWith(canonicalPath4)) {
                    }
                }
            } else {
                it.next().getClass();
                t54.a();
                return;
            }
        }
        throw new FileNotFoundException("Can't open file: ".concat(canonicalPath));
    }
}
