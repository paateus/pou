package ads_mobile_sdk;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.common.base.StandardSystemProperty;
import com.google.common.io.PatternFilenameFilter;
import defpackage.dd4;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.HashSet;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zn {
    public static final Pattern c = Pattern.compile(".*\\.so$", 2);
    public final Context a;
    public final dd4 b;

    public zn(Context context, dd4 dd4Var) {
        this.a = context;
        this.b = dd4Var;
    }

    public final yn a() throws IOException {
        yn ynVar;
        FileInputStream fileInputStream;
        byte[] bArr;
        String[] strArr;
        File file = new File(new File(this.a.getApplicationInfo().dataDir), "lib");
        if (file.exists()) {
            File[] fileArrListFiles = file.listFiles(new PatternFilenameFilter(c));
            if (fileArrListFiles == null || fileArrListFiles.length == 0) {
                dd4 dd4Var = this.b;
                if (dd4Var != null) {
                    ((st1) ((y9) dd4Var).a).a(5017, -1L, null, "No .so");
                    TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
                    taskCompletionSource.c(Boolean.TRUE);
                    taskCompletionSource.a();
                }
                ynVar = yn.UNKNOWN;
            } else {
                try {
                    fileInputStream = new FileInputStream(fileArrListFiles[0]);
                    try {
                        bArr = new byte[20];
                    } finally {
                    }
                } catch (IOException e) {
                    a(e.toString(), null);
                }
                if (fileInputStream.read(bArr) == 20) {
                    byte[] bArr2 = {0, 0};
                    if (bArr[5] == 2) {
                        a(null, bArr);
                        ynVar = yn.UNSUPPORTED;
                    } else {
                        bArr2[0] = bArr[19];
                        bArr2[1] = bArr[18];
                        short s = ByteBuffer.wrap(bArr2).getShort();
                        if (s == 3) {
                            ynVar = yn.X86;
                        } else if (s == 40) {
                            ynVar = yn.ARM7;
                        } else if (s == 62) {
                            ynVar = yn.X86_64;
                        } else if (s == 183) {
                            ynVar = yn.ARM64;
                        } else if (s != 243) {
                            a(null, bArr);
                            ynVar = yn.UNSUPPORTED;
                        } else {
                            ynVar = yn.RISCV64;
                        }
                    }
                    fileInputStream.close();
                } else {
                    fileInputStream.close();
                    ynVar = yn.UNSUPPORTED;
                }
            }
        } else {
            dd4 dd4Var2 = this.b;
            if (dd4Var2 != null) {
                ((st1) ((y9) dd4Var2).a).a(5017, -1L, null, "No lib/");
                TaskCompletionSource taskCompletionSource2 = new TaskCompletionSource();
                taskCompletionSource2.c(Boolean.TRUE);
                taskCompletionSource2.a();
            }
            ynVar = yn.UNKNOWN;
        }
        if (ynVar == yn.UNKNOWN) {
            HashSet hashSet = new HashSet(Arrays.asList("i686", "armv71"));
            String strF = StandardSystemProperty.OS_ARCH.f();
            if (TextUtils.isEmpty(strF) || !hashSet.contains(strF)) {
                try {
                    strArr = (String[]) Build.class.getField("SUPPORTED_ABIS").get(null);
                } catch (IllegalAccessException e2) {
                    dd4 dd4Var3 = this.b;
                    if (dd4Var3 != null) {
                        dd4Var3.a(2024, 0L, e2);
                    }
                } catch (NoSuchFieldException e3) {
                    dd4 dd4Var4 = this.b;
                    if (dd4Var4 != null) {
                        dd4Var4.a(2024, 0L, e3);
                    }
                }
                if (strArr == null || strArr.length <= 0) {
                    strF = Build.CPU_ABI;
                    if (strF == null) {
                        strF = Build.CPU_ABI2;
                    }
                } else {
                    strF = strArr[0];
                }
            }
            if (TextUtils.isEmpty(strF)) {
                a("Empty dev arch", null);
                ynVar = yn.UNSUPPORTED;
            } else if (strF.equalsIgnoreCase("i686") || strF.equalsIgnoreCase("x86")) {
                ynVar = yn.X86;
            } else if (strF.equalsIgnoreCase("x86_64")) {
                ynVar = yn.X86_64;
            } else if (strF.equalsIgnoreCase("arm64-v8a")) {
                ynVar = yn.ARM64;
            } else if (strF.equalsIgnoreCase("armeabi-v7a") || strF.equalsIgnoreCase("armv71")) {
                ynVar = yn.ARM7;
            } else if (strF.equalsIgnoreCase("riscv64")) {
                ynVar = yn.RISCV64;
            } else {
                a(strF, null);
                ynVar = yn.UNSUPPORTED;
            }
        }
        dd4 dd4Var5 = this.b;
        if (dd4Var5 != null) {
            ((st1) ((y9) dd4Var5).a).a(5018, -1L, null, ynVar.name());
            TaskCompletionSource taskCompletionSource3 = new TaskCompletionSource();
            taskCompletionSource3.c(Boolean.TRUE);
            taskCompletionSource3.a();
        }
        return ynVar;
    }

    public final void a(String str, byte[] bArr) {
        if (this.b == null) {
            return;
        }
        StringBuilder sb = new StringBuilder("os.arch:");
        sb.append(StandardSystemProperty.OS_ARCH.f());
        sb.append(";");
        try {
            String[] strArr = (String[]) Build.class.getField("SUPPORTED_ABIS").get(null);
            if (strArr != null) {
                sb.append("supported_abis:");
                sb.append(Arrays.toString(strArr));
                sb.append(";");
            }
        } catch (IllegalAccessException | NoSuchFieldException unused) {
        }
        sb.append("CPU_ABI:");
        sb.append(Build.CPU_ABI);
        sb.append(";CPU_ABI2:");
        sb.append(Build.CPU_ABI2);
        sb.append(";");
        if (bArr != null) {
            sb.append("ELF:");
            sb.append(Arrays.toString(bArr));
            sb.append(";");
        }
        if (str != null) {
            sb.append("dbg:");
            sb.append(str);
            sb.append(";");
        }
        dd4 dd4Var = this.b;
        ((st1) ((y9) dd4Var).a).a(4007, -1L, null, sb.toString());
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        taskCompletionSource.c(Boolean.TRUE);
        taskCompletionSource.a();
    }
}
