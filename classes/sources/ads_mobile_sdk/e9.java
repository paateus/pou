package ads_mobile_sdk;

import android.content.Context;
import defpackage.ja4;
import defpackage.la4;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.List;
import java.util.WeakHashMap;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class e9 {
    public final File a;
    public volatile boolean b;

    public e9(Context context) {
        context.getClass();
        this.a = new File(context.getCacheDir(), "gma_ad_responses");
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x007e A[Catch: all -> 0x002c, TRY_LEAVE, TryCatch #3 {all -> 0x002c, blocks: (B:3:0x0010, B:11:0x002e, B:13:0x0034, B:28:0x007a, B:30:0x007e, B:14:0x003e, B:16:0x0044, B:18:0x004e, B:20:0x0054, B:22:0x005e, B:25:0x006a, B:27:0x0071, B:6:0x0016, B:8:0x0022), top: B:64:0x0010, inners: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ja4 a(String str, String str2) {
        ja4 m01Var;
        ja4 j01Var;
        String strK;
        str.getClass();
        s11 s11Var = s11.CUI_NAME_PERSISTENT_CACHE_FILE_READ;
        WeakHashMap weakHashMap = hs3.a;
        rr3 rr3VarA = hs3.a(s11Var, tv.l(), true);
        try {
            if (!this.b) {
                this.b = this.a.exists();
                if (!this.b) {
                    m01Var = new m01("Cache directory not found", kk1.a);
                }
                if (m01Var instanceof i01) {
                    xs3.a((i01) m01Var, false);
                }
                fu.a(rr3VarA, (Throwable) null);
                return m01Var;
            }
            File fileB = b(str);
            if (fileB == null) {
                m01Var = new m01("Invalid filename", kk1.a);
            } else if (fileB.exists()) {
                try {
                    strK = defpackage.mg0.k(fileB, null, 1, null);
                } catch (Exception e) {
                    j01Var = new j01(e, null, "Failed to read file", 2);
                }
                if (str2 == null || vz0.a(a(strK), str2)) {
                    j01Var = new q01(strK);
                    m01Var = j01Var;
                } else {
                    m01Var = new m01("Checksum mismatch for file", kk1.a);
                }
            } else {
                m01Var = new m01("File not found", kk1.a);
            }
            if (m01Var instanceof i01) {
            }
            fu.a(rr3VarA, (Throwable) null);
            return m01Var;
        } catch (Throwable th) {
            try {
                rr3VarA.b(th);
                if (th instanceof la4) {
                    throw th;
                }
                if (!(th instanceof dw2) && !(th instanceof CancellationException)) {
                    rr3VarA.a(th);
                }
                if (th instanceof dw2) {
                    throw new i21((dw2) th);
                }
                if (th instanceof CancellationException) {
                    throw new wz0(th);
                }
                if (th instanceof w01) {
                    throw th;
                }
                throw new b01(th);
            } finally {
            }
        }
    }

    public final ja4 b(String str, String str2) {
        ja4 m01Var;
        File fileB;
        ja4 j01Var;
        str.getClass();
        str2.getClass();
        s11 s11Var = s11.CUI_NAME_PERSISTENT_CACHE_FILE_WRITE;
        WeakHashMap weakHashMap = hs3.a;
        rr3 rr3VarA = hs3.a(s11Var, tv.l(), true);
        try {
            if (this.b) {
                m01Var = new q01(j03.a);
            } else {
                if (!this.b) {
                    this.b = this.a.exists();
                    if (!this.b && !this.a.mkdirs()) {
                        m01Var = new m01("Failed to create cache directory");
                    }
                }
                this.b = true;
                m01Var = new q01(j03.a);
            }
            if (m01Var instanceof i01) {
                j01Var = (i01) m01Var;
            } else {
                String strA = a(str2);
                if (strA == null) {
                    j01Var = new m01("Failed to calculate checksum");
                } else {
                    File fileB2 = b(str + ".tmp");
                    if (fileB2 == null || (fileB = b(str)) == null) {
                        j01Var = new m01("Invalid filename");
                    } else {
                        try {
                            FileOutputStream fileOutputStream = new FileOutputStream(fileB2);
                            try {
                                byte[] bytes = str2.getBytes(defpackage.zs.b);
                                bytes.getClass();
                                fileOutputStream.write(bytes);
                                j03 j03Var = j03.a;
                                fu.a(fileOutputStream, (Throwable) null);
                                if (fileB2.renameTo(fileB)) {
                                    j01Var = new q01(strA);
                                } else {
                                    fileB2.delete();
                                    j01Var = new m01("Failed to rename temp file");
                                }
                            } finally {
                            }
                        } catch (IOException e) {
                            fileB2.delete();
                            j01Var = new j01(e, null, "Failed to write to temp file", 2);
                        }
                    }
                }
            }
            if (j01Var instanceof i01) {
                xs3.a((i01) j01Var, false);
            }
            fu.a(rr3VarA, (Throwable) null);
            return j01Var;
        } catch (Throwable th) {
            try {
                rr3VarA.b(th);
                if (th instanceof la4) {
                    throw th;
                }
                if (!(th instanceof dw2) && !(th instanceof CancellationException)) {
                    rr3VarA.a(th);
                }
                if (th instanceof dw2) {
                    throw new i21((dw2) th);
                }
                if (th instanceof CancellationException) {
                    throw new wz0(th);
                }
                if (th instanceof w01) {
                    throw th;
                }
                throw new b01(th);
            } finally {
            }
        }
    }

    public final List a() {
        List listK0;
        if (!this.b) {
            this.b = this.a.exists();
            if (!this.b) {
                return tv.l();
            }
        }
        File[] fileArrListFiles = this.a.listFiles();
        return (fileArrListFiles == null || (listK0 = oj.k0(fileArrListFiles)) == null) ? tv.l() : listK0;
    }

    public static String a(String str) throws NoSuchAlgorithmException {
        str.getClass();
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            byte[] bytes = str.getBytes(defpackage.zs.b);
            bytes.getClass();
            messageDigest.update(bytes);
            byte[] bArrDigest = messageDigest.digest();
            StringBuilder sb = new StringBuilder(bArrDigest.length * 2);
            for (byte b : bArrDigest) {
                jr2 jr2Var = jr2.a;
                sb.append(String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b)}, 1)));
            }
            return sb.toString();
        } catch (Exception e) {
            xs3.a("Failed to calculate checksum", e, 4);
            return null;
        }
    }

    public final File b(String str) throws IOException {
        File file = new File(this.a, str);
        try {
            String canonicalPath = file.getCanonicalPath();
            canonicalPath.getClass();
            String canonicalPath2 = this.a.getCanonicalPath();
            canonicalPath2.getClass();
            if (as2.L(canonicalPath, canonicalPath2, false, 2, (Object) null)) {
                return file;
            }
            xs3.a("Path traversal detected: " + str, null, 6);
            return null;
        } catch (IOException e) {
            xs3.a("Failed to resolve canonical path for " + str, e, 4);
            return null;
        }
    }
}
