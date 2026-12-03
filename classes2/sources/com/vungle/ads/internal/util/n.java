package com.vungle.ads.internal.util;

import android.os.Build;
import android.webkit.URLUtil;
import com.vungle.ads.AssetFailedToDeleteError;
import com.vungle.ads.internal.util.n;
import defpackage.es2;
import defpackage.tv;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.nio.charset.Charset;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class n {
    public static m a = new m() { // from class: tz3
        @Override // com.vungle.ads.internal.util.m
        public final ObjectInputStream a(InputStream inputStream) {
            return n.a(inputStream);
        }
    };
    public static final List b = tv.o(LinkedHashSet.class, HashSet.class, HashMap.class, ArrayList.class, File.class);

    public static final void a(File file, Set set) {
        if (file != null) {
            try {
                if (file.exists()) {
                    if (file.isDirectory()) {
                        if (set != null && set.contains(file.getName())) {
                            boolean z = u.a;
                            t.a("FileUtility", "Skipping deletion of directory: " + file.getName());
                            return;
                        }
                        File[] fileArrListFiles = file.listFiles();
                        if (fileArrListFiles != null) {
                            for (File file2 : fileArrListFiles) {
                                a(file2, set);
                            }
                        }
                    }
                    if (set != null && set.contains(file.getName())) {
                        boolean z2 = u.a;
                        t.a("FileUtility", "Skipping deletion of file: " + file.getName());
                        return;
                    }
                    if (file.delete()) {
                        return;
                    }
                    boolean z3 = u.a;
                    t.a("FileUtility", "Failed to delete file: " + file);
                }
            } catch (Exception e) {
                boolean z4 = u.a;
                StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("Failed to delete file: ");
                sbA.append(e.getLocalizedMessage());
                t.b("FileUtility", sbA.toString());
            }
        }
    }

    public static final void b(File file) throws IOException {
        file.getClass();
        try {
            if (Build.VERSION.SDK_INT >= 26) {
                Files.delete(file.toPath());
            } else {
                if (file.delete()) {
                    return;
                }
                new AssetFailedToDeleteError("Cannot delete " + file.getName()).logErrorNoReturnValue$vungle_ads_release();
            }
        } catch (Exception e) {
            StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("Failed to delete ");
            sbA.append(file.getName());
            sbA.append(" with error :");
            sbA.append(e.getMessage());
            new AssetFailedToDeleteError(sbA.toString()).logErrorNoReturnValue$vungle_ads_release();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x002a: MOVE (r5 I:??[OBJECT, ARRAY]) = (r6 I:??[OBJECT, ARRAY]) (LINE:43), block:B:11:0x002a */
    /* JADX WARN: Type inference failed for: r4v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9, types: [java.io.Closeable, java.io.FileInputStream, java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r6v11, types: [com.vungle.ads.internal.util.m] */
    public static final Object c(File file) throws Throwable {
        Closeable closeable;
        Closeable closeable2;
        ObjectInputStream objectInputStreamA;
        Closeable closeable3;
        file.getClass();
        ?? Exists = file.exists();
        Closeable closeable4 = null;
        try {
            if (Exists == 0) {
                return null;
            }
            try {
                Exists = new FileInputStream(file);
            } catch (IOException e) {
                e = e;
                Exists = 0;
                objectInputStreamA = null;
            } catch (ClassNotFoundException e2) {
                e = e2;
                Exists = 0;
                objectInputStreamA = null;
            } catch (Exception e3) {
                e = e3;
                Exists = 0;
                objectInputStreamA = null;
            } catch (Throwable th) {
                th = th;
                closeable2 = null;
                a(closeable2);
                a(closeable4);
                throw th;
            }
            try {
                objectInputStreamA = a.a(Exists);
                try {
                    Object object = objectInputStreamA.readObject();
                    a((Closeable) objectInputStreamA);
                    a((Closeable) Exists);
                    return object;
                } catch (IOException e4) {
                    e = e4;
                    boolean z = u.a;
                    t.b("FileUtility", "IOException: " + e.getMessage());
                    closeable3 = Exists;
                    a((Closeable) objectInputStreamA);
                    a(closeable3);
                    try {
                        a(file, (Set) null);
                    } catch (IOException unused) {
                    }
                    return null;
                } catch (ClassNotFoundException e5) {
                    e = e5;
                    boolean z2 = u.a;
                    t.b("FileUtility", "ClassNotFoundException: " + e.getMessage());
                    closeable3 = Exists;
                    a((Closeable) objectInputStreamA);
                    a(closeable3);
                    a(file, (Set) null);
                    return null;
                } catch (Exception e6) {
                    e = e6;
                    boolean z3 = u.a;
                    t.b("FileUtility", "cannot read serializable " + e.getMessage());
                    closeable3 = Exists;
                    a((Closeable) objectInputStreamA);
                    a(closeable3);
                    a(file, (Set) null);
                    return null;
                }
            } catch (IOException e7) {
                e = e7;
                objectInputStreamA = null;
            } catch (ClassNotFoundException e8) {
                e = e8;
                objectInputStreamA = null;
            } catch (Exception e9) {
                e = e9;
                objectInputStreamA = null;
            } catch (Throwable th2) {
                th = th2;
                closeable2 = closeable4;
                closeable4 = Exists;
                a(closeable2);
                a(closeable4);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            closeable4 = closeable;
        }
    }

    public static String d(File file) {
        file.getClass();
        if (!file.exists()) {
            return null;
        }
        try {
            return mg0.k(file, (Charset) null, 1, (Object) null);
        } catch (IOException e) {
            boolean z = u.a;
            StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("IOException: ");
            sbA.append(e.getMessage());
            t.b("FileUtility", sbA.toString());
            return null;
        } catch (Exception e2) {
            boolean z2 = u.a;
            StringBuilder sbA2 = com.iab.omid.library.vungle.internal.l.a("cannot read string ");
            sbA2.append(e2.getMessage());
            t.b("FileUtility", sbA2.toString());
            return null;
        }
    }

    public static final ObjectInputStream a(InputStream inputStream) {
        return new x(inputStream, b);
    }

    public static void a(Closeable closeable) throws IOException {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13, types: [java.io.ObjectOutputStream] */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    public static final void a(File file, Serializable serializable) throws Throwable {
        Throwable th;
        ?? objectOutputStream;
        IOException e;
        FileOutputStream fileOutputStream;
        Closeable closeable;
        file.getClass();
        if (file.exists()) {
            b(file);
        }
        if (serializable == null) {
            return;
        }
        FileOutputStream fileOutputStream2 = null;
        try {
            fileOutputStream = new FileOutputStream(file);
        } catch (IOException e2) {
            e = e2;
            objectOutputStream = 0;
        } catch (Throwable th2) {
            th = th2;
            objectOutputStream = 0;
            fileOutputStream = fileOutputStream2;
            fileOutputStream2 = objectOutputStream;
            a(fileOutputStream2);
            a(fileOutputStream);
            throw th;
        }
        try {
            objectOutputStream = new ObjectOutputStream(fileOutputStream);
            try {
                objectOutputStream.writeObject(serializable);
                objectOutputStream.reset();
                closeable = objectOutputStream;
            } catch (IOException e3) {
                e = e3;
                fileOutputStream2 = fileOutputStream;
                objectOutputStream = objectOutputStream;
                try {
                    boolean z = u.a;
                    t.b("FileUtility", String.valueOf(e.getMessage()));
                    fileOutputStream = fileOutputStream2;
                    closeable = objectOutputStream;
                    a(closeable);
                    a(fileOutputStream);
                } catch (Throwable th3) {
                    th = th3;
                    fileOutputStream = fileOutputStream2;
                    fileOutputStream2 = objectOutputStream;
                    a(fileOutputStream2);
                    a(fileOutputStream);
                    throw th;
                }
            } catch (Throwable th4) {
                th = th4;
                fileOutputStream2 = objectOutputStream;
                a(fileOutputStream2);
                a(fileOutputStream);
                throw th;
            }
        } catch (IOException e4) {
            e = e4;
            objectOutputStream = 0;
        } catch (Throwable th5) {
            th = th5;
            a(fileOutputStream2);
            a(fileOutputStream);
            throw th;
        }
        a(closeable);
        a(fileOutputStream);
    }

    public static void a(File file, String str) {
        file.getClass();
        if (str == null) {
            return;
        }
        try {
            mg0.l(file, str, zs.b);
        } catch (IOException e) {
            boolean z = u.a;
            t.b("FileUtility", String.valueOf(e.getMessage()));
        }
    }

    public static boolean a(String str) {
        if (str == null) {
            return false;
        }
        try {
            if (es2.f0(str)) {
                return false;
            }
            return ex0.k.f(str) != null;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static String a(String str, String str2) {
        str.getClass();
        String strGuessFileName = URLUtil.guessFileName(str, null, str2);
        strGuessFileName.getClass();
        return strGuessFileName;
    }
}
