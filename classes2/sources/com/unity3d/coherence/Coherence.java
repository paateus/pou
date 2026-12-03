package com.unity3d.coherence;

import android.app.ActivityManager;
import android.content.BroadcastReceiver;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.media.AudioManager;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.os.Build;
import android.os.Environment;
import android.os.LocaleList;
import android.os.PowerManager;
import android.os.StatFs;
import android.os.SystemClock;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.util.DisplayMetrics;
import android.view.inputmethod.InputMethodInfo;
import android.view.inputmethod.InputMethodManager;
import android.view.inputmethod.InputMethodSubtype;
import com.unity3d.ads.core.data.datasource.AndroidDynamicDeviceInfoDataSource;
import com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource;
import com.unity3d.services.UnityAdsConstants;
import com.unity3d.services.core.properties.MadeWithUnityDetector;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.RandomAccessFile;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import java.util.UUID;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
final class Coherence {
    private static final String BLOB_SUBDIR = "unity_coherence_blobs";
    private static final int BLOB_TIER_CACHE = 0;
    private static final int BLOB_TIER_DURABLE = 1;
    static final int MAX_EXPR_BYTES = 4096;
    static final int MAX_LETS = 16;
    static final int MAX_LISTING_BYTES = 32768;
    static final int MAX_PATH_SEGMENTS = 32;
    private static final Set<String> SETTINGS_GETTERS;
    private static final Set<String> SETTINGS_ROOTS;
    private static volatile String sGpuModel;
    private final ApplicationInfo applicationInfo;
    private volatile Intent batteryIntent;
    private final Object blobLock = new Object();
    private final Context context;
    private final String installerPackage;
    private final PackageInfo packageInfo;
    private final SharedPreferences prefs;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a extends BroadcastReceiver {
        public a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            Coherence.this.batteryIntent = intent;
        }
    }

    static {
        HashSet hashSet = new HashSet();
        hashSet.add("android.provider.Settings$Global");
        hashSet.add("android.provider.Settings$Secure");
        hashSet.add("android.provider.Settings$System");
        SETTINGS_ROOTS = Collections.unmodifiableSet(hashSet);
        HashSet hashSet2 = new HashSet();
        hashSet2.addAll(Arrays.asList("getInt", "getString", "getFloat", "getLong"));
        SETTINGS_GETTERS = Collections.unmodifiableSet(hashSet2);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:20:0x003a
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1178)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    public Coherence(android.content.Context r7, android.content.SharedPreferences r8) {
        /*
            r6 = this;
            r6.<init>()
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            r6.blobLock = r0
            r6.context = r7
            r6.prefs = r8
            r8 = 0
            android.content.pm.PackageManager r0 = r7.getPackageManager()     // Catch: java.lang.Exception -> L38
            java.lang.String r1 = r7.getPackageName()     // Catch: java.lang.Exception -> L38
            r2 = 0
            android.content.pm.PackageInfo r3 = r0.getPackageInfo(r1, r2)     // Catch: java.lang.Exception -> L38
            android.content.pm.ApplicationInfo r2 = r0.getApplicationInfo(r1, r2)     // Catch: java.lang.Exception -> L36
            int r4 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Exception -> L3a
            r5 = 30
            if (r4 < r5) goto L31
            android.content.pm.InstallSourceInfo r0 = cg4.a(r0, r1)     // Catch: java.lang.Exception -> L3a
            if (r0 == 0) goto L3a
            java.lang.String r0 = dg4.a(r0)     // Catch: java.lang.Exception -> L3a
            goto L3b
        L31:
            java.lang.String r0 = r0.getInstallerPackageName(r1)     // Catch: java.lang.Exception -> L3a
            goto L3b
        L36:
            r2 = r8
            goto L3a
        L38:
            r2 = r8
            r3 = r2
        L3a:
            r0 = r8
        L3b:
            r6.packageInfo = r3
            r6.applicationInfo = r2
            r6.installerPackage = r0
            com.unity3d.coherence.Coherence$a r0 = new com.unity3d.coherence.Coherence$a     // Catch: java.lang.Exception -> L51
            r0.<init>()     // Catch: java.lang.Exception -> L51
            android.content.IntentFilter r1 = new android.content.IntentFilter     // Catch: java.lang.Exception -> L51
            java.lang.String r2 = "android.intent.action.BATTERY_CHANGED"
            r1.<init>(r2)     // Catch: java.lang.Exception -> L51
            android.content.Intent r8 = r7.registerReceiver(r0, r1)     // Catch: java.lang.Exception -> L51
        L51:
            r6.batteryIntent = r8
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unity3d.coherence.Coherence.<init>(android.content.Context, android.content.SharedPreferences):void");
    }

    private static void appendVarint(ByteArrayOutputStream byteArrayOutputStream, long j) {
        while (((-128) & j) != 0) {
            byteArrayOutputStream.write((int) ((j & 127) | 128));
            j >>>= 7;
        }
        byteArrayOutputStream.write((int) (j & 127));
    }

    private static int assignabilityScore(Class<?> cls, Object obj) {
        if (obj == null) {
            return cls.isPrimitive() ? -1 : 1;
        }
        if (obj instanceof String) {
            if (cls == String.class) {
                return 100;
            }
            if (cls == CharSequence.class) {
                return 60;
            }
            return cls == Object.class ? 40 : -1;
        }
        if (!(obj instanceof Long)) {
            if (!(obj instanceof Boolean)) {
                if (cls.isInstance(obj)) {
                    return cls == obj.getClass() ? 100 : 50;
                }
                return -1;
            }
            if (cls == Boolean.TYPE || cls == Boolean.class) {
                return 100;
            }
            return cls == Object.class ? 40 : -1;
        }
        long jLongValue = ((Long) obj).longValue();
        if (cls == Long.TYPE || cls == Long.class) {
            return 100;
        }
        if (cls == Integer.TYPE || cls == Integer.class) {
            return (jLongValue < -2147483648L || jLongValue > 2147483647L) ? -1 : 90;
        }
        if (cls == Short.TYPE || cls == Short.class) {
            return (jLongValue < -32768 || jLongValue > 32767) ? -1 : 80;
        }
        if (cls == Byte.TYPE || cls == Byte.class) {
            return (jLongValue < -128 || jLongValue > 127) ? -1 : 70;
        }
        if (cls == Double.TYPE || cls == Double.class) {
            return 60;
        }
        if (cls == Float.TYPE || cls == Float.class) {
            return 55;
        }
        if (cls == Number.class) {
            return 50;
        }
        return cls == Object.class ? 40 : -1;
    }

    private static boolean atomicReplace(File file, File file2) throws IOException {
        if (Build.VERSION.SDK_INT >= 26) {
            try {
                Files.move(file.toPath(), file2.toPath(), StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
                return true;
            } catch (IOException | UnsupportedOperationException unused) {
            }
        }
        if (file.renameTo(file2)) {
            return true;
        }
        if (file2.exists() && file2.delete()) {
            return file.renameTo(file2);
        }
        return false;
    }

    private File blobBaseDir(int i) {
        File cacheDir;
        if (i == 0) {
            cacheDir = this.context.getCacheDir();
        } else {
            if (i != 1) {
                return null;
            }
            cacheDir = this.context.getFilesDir();
        }
        if (cacheDir == null) {
            return null;
        }
        File file = new File(cacheDir, BLOB_SUBDIR);
        if (file.isDirectory() || file.mkdirs()) {
            return file;
        }
        return null;
    }

    private File blobFile(int i, String str) {
        File fileBlobBaseDir = blobBaseDir(i);
        if (fileBlobBaseDir == null || str == null || str.isEmpty()) {
            return null;
        }
        return new File(fileBlobBaseDir, blobFilenameForKey(str));
    }

    private static String blobFilenameForKey(String str) {
        try {
            byte[] bArrDigest = MessageDigest.getInstance("SHA-256").digest(str.getBytes(StandardCharsets.UTF_8));
            StringBuilder sb = new StringBuilder(bArrDigest.length * 2);
            for (byte b : bArrDigest) {
                sb.append(String.format("%02x", Integer.valueOf(b & 255)));
            }
            return sb.toString();
        } catch (NoSuchAlgorithmException e) {
            en3.a("SHA-256 unavailable", e);
            return null;
        }
    }

    private static Object[] coerceArgs(Class<?>[] clsArr, List<Object> list) {
        Object[] objArr = new Object[clsArr.length];
        for (int i = 0; i < clsArr.length; i++) {
            Object obj = list.get(i);
            Class<?> cls = clsArr[i];
            if (obj == null) {
                if (cls.isPrimitive()) {
                    return null;
                }
                objArr[i] = null;
            } else if (obj instanceof Long) {
                long jLongValue = ((Long) obj).longValue();
                if (cls == Integer.TYPE || cls == Integer.class) {
                    objArr[i] = Integer.valueOf((int) jLongValue);
                } else if (cls == Short.TYPE || cls == Short.class) {
                    objArr[i] = Short.valueOf((short) jLongValue);
                } else if (cls == Byte.TYPE || cls == Byte.class) {
                    objArr[i] = Byte.valueOf((byte) jLongValue);
                } else if (cls == Float.TYPE || cls == Float.class) {
                    objArr[i] = Float.valueOf(jLongValue);
                } else if (cls == Double.TYPE || cls == Double.class) {
                    objArr[i] = Double.valueOf(jLongValue);
                } else {
                    objArr[i] = obj;
                }
            } else {
                objArr[i] = obj;
            }
        }
        return objArr;
    }

    private Object dispatchSegment(Object obj, String str) {
        int iIndexOf = str.indexOf(40);
        if (iIndexOf == -1) {
            return resolveFieldOrZeroArgMethod(obj, str);
        }
        String strSubstring = str.substring(0, iIndexOf);
        String strExtractStringArg = extractStringArg(str);
        if (strExtractStringArg == null) {
            return null;
        }
        return resolveMethodWithStringArg(obj, strSubstring, strExtractStringArg);
    }

    private Object dispatchSegmentV2(Object obj, String str, Map<String, Object> map) {
        List<Object> andEvalArgs;
        int iIndexOf = str.indexOf(40);
        if (iIndexOf == -1) {
            return resolveFieldOrZeroArgMethod(obj, str);
        }
        String strSubstring = str.substring(0, iIndexOf);
        int iLastIndexOf = str.lastIndexOf(41);
        if (iLastIndexOf >= iIndexOf && (andEvalArgs = parseAndEvalArgs(str.substring(iIndexOf + 1, iLastIndexOf), map)) != null) {
            return resolveMethodWithArgs(obj, strSubstring, andEvalArgs);
        }
        return null;
    }

    private static byte[] encodeRepeatedInt32(int i, List<Integer> list) {
        if (list.isEmpty()) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        Iterator<Integer> it = list.iterator();
        while (it.hasNext()) {
            appendVarint(byteArrayOutputStream, it.next().intValue() & 4294967295L);
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        if (byteArray.length == 0) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
        appendVarint(byteArrayOutputStream2, (i << 3) | 2);
        appendVarint(byteArrayOutputStream2, byteArray.length);
        byteArrayOutputStream2.write(byteArray, 0, byteArray.length);
        return byteArrayOutputStream2.toByteArray();
    }

    private static byte[] encodeRepeatedString(int i, List<String> list) {
        if (list.isEmpty()) {
            return null;
        }
        long j = (i << 3) | 2;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            byte[] bytes = it.next().getBytes(StandardCharsets.UTF_8);
            appendVarint(byteArrayOutputStream, j);
            appendVarint(byteArrayOutputStream, bytes.length);
            byteArrayOutputStream.write(bytes, 0, bytes.length);
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        if (byteArray.length > 0) {
            return byteArray;
        }
        return null;
    }

    private Object evalSingleArgInside(String str, Map<String, Object> map) {
        int iIndexOf = str.indexOf(40);
        int iLastIndexOf = str.lastIndexOf(41);
        if (iIndexOf == -1 || iLastIndexOf < iIndexOf) {
            return null;
        }
        return evaluateExpr(str.substring(iIndexOf + 1, iLastIndexOf), map);
    }

    /* JADX WARN: Code restructure failed: missing block: B:59:0x00dc, code lost:
    
        if (r1 == null) goto L60;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private Object evaluateExpr(String str, Map<String, Object> map) throws ClassNotFoundException {
        Object cls;
        if (str == null) {
            return null;
        }
        String strTrim = str.trim();
        if (strTrim.isEmpty()) {
            return null;
        }
        int i = 1;
        if (strTrim.length() >= 2 && strTrim.charAt(0) == '\"' && strTrim.charAt(strTrim.length() - 1) == '\"') {
            return parseStringLiteral(strTrim);
        }
        if ("true".equals(strTrim)) {
            return Boolean.TRUE;
        }
        if ("false".equals(strTrim)) {
            return Boolean.FALSE;
        }
        if ("null".equals(strTrim)) {
            return null;
        }
        if (looksLikeInt(strTrim)) {
            try {
                return Long.valueOf(Long.parseLong(strTrim));
            } catch (NumberFormatException unused) {
                return null;
            }
        }
        int i2 = 40;
        if (strTrim.charAt(0) == '(' && strTrim.charAt(strTrim.length() - 1) == ')' && isBalancedOuterParen(strTrim)) {
            return evaluateExpr(strTrim.substring(1, strTrim.length() - 1), map);
        }
        List<String> list = tokenize(strTrim);
        if (list.isEmpty() || list.size() > 32) {
            return null;
        }
        String str2 = list.get(0);
        if (isValidIdent(str2) && map.containsKey(str2)) {
            cls = map.get(str2);
        } else if ("context".equals(str2)) {
            cls = this.context;
        } else if (str2.startsWith("stickyIntent(")) {
            Object objEvalSingleArgInside = evalSingleArgInside(str2, map);
            if (!(objEvalSingleArgInside instanceof String)) {
                return null;
            }
            try {
                cls = this.context.registerReceiver(null, new IntentFilter((String) objEvalSingleArgInside));
            } catch (Throwable unused2) {
            }
        } else {
            int size = list.size();
            while (true) {
                if (size < 1) {
                    cls = null;
                    i = -1;
                    break;
                }
                if (list.get(size - 1).indexOf(i2) == -1) {
                    try {
                        i = size;
                        cls = Class.forName(join(list, 0, size));
                        break;
                    } catch (ClassNotFoundException unused3) {
                        continue;
                    }
                }
                size--;
            }
            if (cls == null) {
                return null;
            }
        }
        while (i < list.size()) {
            if (cls == null) {
                return null;
            }
            cls = dispatchSegmentV2(cls, list.get(i), map);
            i++;
        }
        return cls;
        return null;
    }

    public static String extractStringArg(String str) {
        int i;
        char cCharAt;
        int iIndexOf = str.indexOf(40);
        int iLastIndexOf = str.lastIndexOf(41);
        if (iIndexOf != -1 && iLastIndexOf != -1 && iLastIndexOf >= iIndexOf) {
            String strTrim = str.substring(iIndexOf + 1, iLastIndexOf).trim();
            if (strTrim.length() >= 2 && strTrim.startsWith("\"") && strTrim.endsWith("\"")) {
                String strSubstring = strTrim.substring(1, strTrim.length() - 1);
                StringBuilder sb = new StringBuilder(strSubstring.length());
                int i2 = 0;
                while (i2 < strSubstring.length()) {
                    char cCharAt2 = strSubstring.charAt(i2);
                    if (cCharAt2 == '\\' && (i = i2 + 1) < strSubstring.length() && ((cCharAt = strSubstring.charAt(i)) == '\"' || cCharAt == '\\')) {
                        sb.append(cCharAt);
                        i2 = i;
                    } else {
                        sb.append(cCharAt2);
                    }
                    i2++;
                }
                return sb.toString();
            }
        }
        return null;
    }

    /* JADX WARN: Finally extract failed */
    private HttpResult httpExecute(String str, String str2, String str3, byte[] bArr) throws Throwable {
        HttpURLConnection httpURLConnection;
        Throwable th;
        try {
            httpURLConnection = (HttpURLConnection) new URL(str2).openConnection();
            try {
                httpURLConnection.setRequestMethod(str);
                httpURLConnection.setConnectTimeout(30000);
                httpURLConnection.setReadTimeout(30000);
                if (str3 != null) {
                    for (String str4 : str3.split("\r\n")) {
                        int iIndexOf = str4.indexOf(58);
                        if (iIndexOf > 0) {
                            httpURLConnection.setRequestProperty(str4.substring(0, iIndexOf).trim(), str4.substring(iIndexOf + 1).trim());
                        }
                    }
                }
                if (bArr != null && bArr.length > 0) {
                    httpURLConnection.setDoOutput(true);
                    OutputStream outputStream = httpURLConnection.getOutputStream();
                    try {
                        outputStream.write(bArr);
                        outputStream.close();
                    } finally {
                    }
                }
                HttpResult httpResult = new HttpResult();
                int responseCode = httpURLConnection.getResponseCode();
                httpResult.status = responseCode;
                InputStream errorStream = responseCode >= 400 ? httpURLConnection.getErrorStream() : httpURLConnection.getInputStream();
                if (errorStream != null) {
                    try {
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        try {
                            byte[] bArr2 = new byte[4096];
                            while (true) {
                                int i = errorStream.read(bArr2);
                                if (i == -1) {
                                    break;
                                }
                                byteArrayOutputStream.write(bArr2, 0, i);
                            }
                            httpResult.body = byteArrayOutputStream.toByteArray();
                            byteArrayOutputStream.close();
                        } catch (Throwable th2) {
                            try {
                                byteArrayOutputStream.close();
                            } catch (Throwable th3) {
                                th2.addSuppressed(th3);
                            }
                            throw th2;
                        }
                    } finally {
                        errorStream.close();
                    }
                }
                httpURLConnection.disconnect();
                return httpResult;
            } catch (IOException unused) {
                if (httpURLConnection != null) {
                    httpURLConnection.disconnect();
                }
                return null;
            } catch (Throwable th4) {
                th = th4;
                if (httpURLConnection != null) {
                    httpURLConnection.disconnect();
                }
                throw th;
            }
        } catch (IOException unused2) {
            httpURLConnection = null;
        } catch (Throwable th5) {
            httpURLConnection = null;
            th = th5;
        }
    }

    private static Object invokeBestOverload(Class<?> cls, String str, List<Object> list, Object obj) throws SecurityException {
        int iMatchSpecificity;
        int i = Integer.MIN_VALUE;
        Method method = null;
        boolean z = false;
        for (Method method2 : cls.getMethods()) {
            if (method2.getName().equals(str)) {
                Class<?>[] parameterTypes = method2.getParameterTypes();
                if (parameterTypes.length == list.size() && (iMatchSpecificity = matchSpecificity(parameterTypes, list)) >= 0) {
                    if (iMatchSpecificity > i) {
                        z = false;
                        method = method2;
                        i = iMatchSpecificity;
                    } else if (iMatchSpecificity == i) {
                        z = true;
                    }
                }
            }
        }
        if (method != null && !z) {
            try {
                Object[] objArrCoerceArgs = coerceArgs(method.getParameterTypes(), list);
                if (objArrCoerceArgs == null) {
                    return null;
                }
                return method.invoke(obj, objArrCoerceArgs);
            } catch (IllegalAccessException | InvocationTargetException unused) {
            }
        }
        return null;
    }

    private static boolean isBalancedOuterParen(String str) {
        if (str.length() < 2) {
            return false;
        }
        int i = 0;
        boolean z = false;
        boolean z2 = false;
        for (int i2 = 0; i2 < str.length(); i2++) {
            char cCharAt = str.charAt(i2);
            if (z) {
                z = false;
            } else if (z2) {
                if (cCharAt == '\\') {
                    z = true;
                } else if (cCharAt == '\"') {
                    z2 = false;
                }
            } else if (cCharAt == '\"') {
                z2 = true;
            } else if (cCharAt == '(') {
                i++;
            } else if (cCharAt == ')' && i - 1 == 0 && i2 < str.length() - 1) {
                return false;
            }
        }
        return i == 0;
    }

    private static boolean isValidIdent(String str) {
        if (str == null || str.isEmpty()) {
            return false;
        }
        char cCharAt = str.charAt(0);
        if (!Character.isLetter(cCharAt) && cCharAt != '_') {
            return false;
        }
        for (int i = 1; i < str.length(); i++) {
            char cCharAt2 = str.charAt(i);
            if (!Character.isLetterOrDigit(cCharAt2) && cCharAt2 != '_' && cCharAt2 != '$') {
                return false;
            }
        }
        return true;
    }

    private static String join(List<String> list, int i, int i2) {
        StringBuilder sb = new StringBuilder();
        for (int i3 = i; i3 < i2; i3++) {
            if (i3 > i) {
                sb.append('.');
            }
            sb.append(list.get(i3));
        }
        return sb.toString();
    }

    private static boolean looksLikeInt(String str) {
        if (str == null || str.isEmpty()) {
            return false;
        }
        int i = str.charAt(0) == '-' ? 1 : 0;
        if (i >= str.length()) {
            return false;
        }
        while (i < str.length()) {
            if (!Character.isDigit(str.charAt(i))) {
                return false;
            }
            i++;
        }
        return true;
    }

    private static int matchSpecificity(Class<?>[] clsArr, List<Object> list) {
        int i = 0;
        for (int i2 = 0; i2 < clsArr.length; i2++) {
            int iAssignabilityScore = assignabilityScore(clsArr[i2], list.get(i2));
            if (iAssignabilityScore < 0) {
                return -1;
            }
            i += iAssignabilityScore;
        }
        return i;
    }

    private static String methodDescriptor(Method method) {
        StringBuilder sb = new StringBuilder();
        sb.append(method.getName());
        sb.append('(');
        Class<?>[] parameterTypes = method.getParameterTypes();
        for (int i = 0; i < parameterTypes.length; i++) {
            if (i > 0) {
                sb.append(',');
            }
            sb.append(parameterTypes[i].getName());
        }
        sb.append("):");
        sb.append(method.getReturnType().getName());
        return sb.toString();
    }

    private List<Object> parseAndEvalArgs(String str, Map<String, Object> map) {
        String strTrim = str.trim();
        if (strTrim.isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        List<String> listSplitOnTopLevel = splitOnTopLevel(',', strTrim, false);
        ArrayList arrayList = new ArrayList(listSplitOnTopLevel.size());
        Iterator<String> it = listSplitOnTopLevel.iterator();
        while (it.hasNext()) {
            String strTrim2 = it.next().trim();
            int i = topLevelLabelColonIdx(strTrim2);
            if (i > 0 && isValidIdent(strTrim2.substring(0, i).trim())) {
                strTrim2 = strTrim2.substring(i + 1).trim();
            }
            arrayList.add(evaluateExpr(strTrim2, map));
        }
        return arrayList;
    }

    public static String parseStringLiteral(String str) {
        int i;
        StringBuilder sb = new StringBuilder(str.length() - 2);
        int length = str.length() - 1;
        int i2 = 1;
        while (i2 < length) {
            char cCharAt = str.charAt(i2);
            if (cCharAt != '\\' || (i = i2 + 1) >= length) {
                sb.append(cCharAt);
            } else {
                char cCharAt2 = str.charAt(i);
                if (cCharAt2 == '\"') {
                    sb.append('\"');
                } else if (cCharAt2 == '0') {
                    sb.append((char) 0);
                } else if (cCharAt2 == '\\') {
                    sb.append('\\');
                } else if (cCharAt2 == 'n') {
                    sb.append('\n');
                } else if (cCharAt2 != 'r') {
                    if (cCharAt2 == 't') {
                        sb.append('\t');
                    }
                    sb.append(cCharAt);
                } else {
                    sb.append('\r');
                }
                i2 = i;
            }
            i2++;
        }
        return sb.toString();
    }

    /* JADX WARN: Finally extract failed */
    private static String queryGlRenderer() {
        EGLContext eGLContextEglGetCurrentContext = EGL14.eglGetCurrentContext();
        EGLDisplay eGLDisplayEglGetCurrentDisplay = EGL14.eglGetCurrentDisplay();
        EGLSurface eGLSurfaceEglGetCurrentSurface = EGL14.eglGetCurrentSurface(12377);
        EGLSurface eGLSurfaceEglGetCurrentSurface2 = EGL14.eglGetCurrentSurface(12378);
        EGLDisplay eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
        if (eGLDisplayEglGetDisplay == EGL14.EGL_NO_DISPLAY) {
            return "";
        }
        int[] iArr = new int[2];
        if (!EGL14.eglInitialize(eGLDisplayEglGetDisplay, iArr, 0, iArr, 1)) {
            return "";
        }
        try {
            EGLConfig[] eGLConfigArr = new EGLConfig[1];
            int[] iArr2 = new int[1];
            if (EGL14.eglChooseConfig(eGLDisplayEglGetDisplay, new int[]{12352, 4, 12339, 1, 12344}, 0, eGLConfigArr, 0, 1, iArr2, 0) && iArr2[0] != 0) {
                EGLContext eGLContextEglCreateContext = EGL14.eglCreateContext(eGLDisplayEglGetDisplay, eGLConfigArr[0], EGL14.EGL_NO_CONTEXT, new int[]{12440, 2, 12344}, 0);
                if (eGLContextEglCreateContext == EGL14.EGL_NO_CONTEXT) {
                    return "";
                }
                try {
                    EGLSurface eGLSurfaceEglCreatePbufferSurface = EGL14.eglCreatePbufferSurface(eGLDisplayEglGetDisplay, eGLConfigArr[0], new int[]{12375, 1, 12374, 1, 12344}, 0);
                    if (eGLSurfaceEglCreatePbufferSurface == EGL14.EGL_NO_SURFACE) {
                        EGL14.eglDestroyContext(eGLDisplayEglGetDisplay, eGLContextEglCreateContext);
                        return "";
                    }
                    try {
                        EGL14.eglMakeCurrent(eGLDisplayEglGetDisplay, eGLSurfaceEglCreatePbufferSurface, eGLSurfaceEglCreatePbufferSurface, eGLContextEglCreateContext);
                        String strGlGetString = GLES20.glGetString(7937);
                        String str = strGlGetString != null ? strGlGetString : "";
                        if (eGLContextEglGetCurrentContext == EGL14.EGL_NO_CONTEXT || eGLDisplayEglGetCurrentDisplay == EGL14.EGL_NO_DISPLAY) {
                            EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
                            EGL14.eglMakeCurrent(eGLDisplayEglGetDisplay, eGLSurface, eGLSurface, EGL14.EGL_NO_CONTEXT);
                        } else {
                            EGL14.eglMakeCurrent(eGLDisplayEglGetCurrentDisplay, eGLSurfaceEglGetCurrentSurface, eGLSurfaceEglGetCurrentSurface2, eGLContextEglGetCurrentContext);
                        }
                        EGL14.eglDestroySurface(eGLDisplayEglGetDisplay, eGLSurfaceEglCreatePbufferSurface);
                        EGL14.eglDestroyContext(eGLDisplayEglGetDisplay, eGLContextEglCreateContext);
                        return str;
                    } catch (Throwable th) {
                        if (eGLContextEglGetCurrentContext == EGL14.EGL_NO_CONTEXT || eGLDisplayEglGetCurrentDisplay == EGL14.EGL_NO_DISPLAY) {
                            EGLSurface eGLSurface2 = EGL14.EGL_NO_SURFACE;
                            EGL14.eglMakeCurrent(eGLDisplayEglGetDisplay, eGLSurface2, eGLSurface2, EGL14.EGL_NO_CONTEXT);
                        } else {
                            EGL14.eglMakeCurrent(eGLDisplayEglGetCurrentDisplay, eGLSurfaceEglGetCurrentSurface, eGLSurfaceEglGetCurrentSurface2, eGLContextEglGetCurrentContext);
                        }
                        EGL14.eglDestroySurface(eGLDisplayEglGetDisplay, eGLSurfaceEglCreatePbufferSurface);
                        throw th;
                    }
                } catch (Throwable th2) {
                    EGL14.eglDestroyContext(eGLDisplayEglGetDisplay, eGLContextEglCreateContext);
                    throw th2;
                }
            }
            return "";
        } finally {
            EGL14.eglTerminate(eGLDisplayEglGetDisplay);
        }
    }

    private static Object resolveFieldOrZeroArgMethod(Object obj, String str) {
        boolean z = obj instanceof Class;
        Class<?> cls = z ? (Class) obj : obj.getClass();
        if (z) {
            obj = null;
        }
        try {
            try {
                return cls.getField(str).get(obj);
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
                return null;
            }
        } catch (IllegalAccessException unused2) {
            return null;
        } catch (NoSuchFieldException unused3) {
            return cls.getMethod(str, null).invoke(obj, null);
        }
    }

    private Object resolveMethodWithArgs(Object obj, String str, List<Object> list) throws SecurityException {
        boolean z = obj instanceof Class;
        Class<?> cls = z ? (Class) obj : obj.getClass();
        if (z) {
            obj = null;
        }
        if (obj == null && SETTINGS_ROOTS.contains(cls.getName()) && SETTINGS_GETTERS.contains(str) && (list.isEmpty() || !(list.get(0) instanceof ContentResolver))) {
            ArrayList arrayList = new ArrayList(list.size() + 1);
            arrayList.add(this.context.getContentResolver());
            arrayList.addAll(list);
            Object objInvokeBestOverload = invokeBestOverload(cls, str, arrayList, null);
            if (objInvokeBestOverload != null) {
                return objInvokeBestOverload;
            }
        }
        return invokeBestOverload(cls, str, list, obj);
    }

    private Object resolveMethodWithStringArg(Object obj, String str, String str2) {
        boolean z = obj instanceof Class;
        Class<?> cls = z ? (Class) obj : obj.getClass();
        if (z) {
            obj = null;
        }
        if (obj == null && SETTINGS_ROOTS.contains(cls.getName()) && SETTINGS_GETTERS.contains(str)) {
            try {
                return cls.getMethod(str, ContentResolver.class, String.class).invoke(null, this.context.getContentResolver(), str2);
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
                return null;
            }
        }
        try {
            return cls.getMethod(str, String.class).invoke(obj, str2);
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused2) {
            return null;
        }
    }

    public static List<String> splitOnTopLevel(char c, String str, boolean z) {
        ArrayList arrayList = new ArrayList();
        StringBuilder sb = new StringBuilder();
        boolean z2 = false;
        boolean z3 = false;
        int i = 0;
        for (int i2 = 0; i2 < str.length(); i2++) {
            char cCharAt = str.charAt(i2);
            if (z2) {
                sb.append(cCharAt);
                z2 = false;
            } else if (z3) {
                if (cCharAt == '\\') {
                    z2 = true;
                } else if (cCharAt == '\"') {
                    z3 = false;
                }
                sb.append(cCharAt);
            } else if (cCharAt == '\"') {
                sb.append(cCharAt);
                z3 = true;
            } else if (cCharAt == '(') {
                i++;
                sb.append(cCharAt);
            } else if (cCharAt == ')') {
                if (i > 0) {
                    i--;
                }
                sb.append(cCharAt);
            } else if (cCharAt == c && i == 0) {
                if (z || sb.length() > 0) {
                    arrayList.add(sb.toString());
                }
                sb.setLength(0);
            } else {
                sb.append(cCharAt);
            }
        }
        if (!z && sb.length() <= 0) {
            return arrayList;
        }
        arrayList.add(sb.toString());
        return arrayList;
    }

    public static List<String> tokenize(String str) {
        return splitOnTopLevel('.', str, false);
    }

    private static int topLevelEqualsIdx(String str) {
        boolean z = false;
        boolean z2 = false;
        int i = 0;
        for (int i2 = 0; i2 < str.length(); i2++) {
            char cCharAt = str.charAt(i2);
            if (z) {
                z = false;
            } else if (z2) {
                if (cCharAt == '\\') {
                    z = true;
                } else if (cCharAt == '\"') {
                    z2 = false;
                }
            } else if (cCharAt == '\"') {
                z2 = true;
            } else if (cCharAt == '(') {
                i++;
            } else if (cCharAt != ')') {
                if (cCharAt == '=' && i == 0) {
                    return i2;
                }
            } else if (i > 0) {
                i--;
            }
        }
        return -1;
    }

    private static int topLevelLabelColonIdx(String str) {
        boolean z = false;
        boolean z2 = false;
        int i = 0;
        for (int i2 = 0; i2 < str.length(); i2++) {
            char cCharAt = str.charAt(i2);
            if (z) {
                z = false;
            } else if (z2) {
                if (cCharAt == '\\') {
                    z = true;
                } else if (cCharAt == '\"') {
                    z2 = false;
                }
            } else if (cCharAt == '\"') {
                z2 = true;
            } else if (cCharAt == '(') {
                i++;
            } else if (cCharAt == ')') {
                if (i > 0) {
                    i--;
                }
            } else if (i != 0) {
                continue;
            } else {
                if (cCharAt == ':') {
                    return i2;
                }
                if (cCharAt == '.' || cCharAt == ',') {
                    return -1;
                }
            }
        }
        return -1;
    }

    public boolean blobDelete(int i, String str) {
        File fileBlobFile = blobFile(i, str);
        if (fileBlobFile == null) {
            return false;
        }
        if (fileBlobFile.delete()) {
            return true;
        }
        return !fileBlobFile.exists();
    }

    public byte[] blobGet(int i, String str) throws IOException {
        File fileBlobFile = blobFile(i, str);
        if (fileBlobFile != null && fileBlobFile.exists()) {
            try {
                RandomAccessFile randomAccessFile = new RandomAccessFile(fileBlobFile, AndroidDynamicDeviceInfoDataSource.DIRECTORY_MODE_READ);
                try {
                    long length = randomAccessFile.length();
                    if (length > 2147483647L) {
                        randomAccessFile.close();
                        return null;
                    }
                    byte[] bArr = new byte[(int) length];
                    randomAccessFile.readFully(bArr);
                    randomAccessFile.close();
                    return bArr;
                } finally {
                }
            } catch (IOException unused) {
            }
        }
        return null;
    }

    public boolean blobSet(int i, String str, byte[] bArr) {
        File fileBlobFile = blobFile(i, str);
        if (fileBlobFile == null) {
            return false;
        }
        if (bArr == null) {
            bArr = new byte[0];
        }
        File file = new File(fileBlobFile.getParentFile(), fileBlobFile.getName() + ".tmp");
        synchronized (this.blobLock) {
            try {
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    try {
                        if (bArr.length > 0) {
                            fileOutputStream.write(bArr);
                        }
                        fileOutputStream.getFD().sync();
                        fileOutputStream.close();
                        if (atomicReplace(file, fileBlobFile)) {
                            return true;
                        }
                        file.delete();
                        return false;
                    } finally {
                        try {
                            fileOutputStream.close();
                        } catch (Throwable th) {
                            th.addSuppressed(th);
                        }
                    }
                } finally {
                }
            } catch (IOException unused) {
                file.delete();
                return false;
            }
        }
    }

    public Object evaluateJvmExpression(String str) {
        if (str == null || str.isEmpty() || str.length() > 4096) {
            return null;
        }
        try {
            List<String> listSplitOnTopLevel = splitOnTopLevel(';', str, true);
            if (!listSplitOnTopLevel.isEmpty() && listSplitOnTopLevel.size() <= 17) {
                HashMap map = new HashMap();
                Iterator<String> it = listSplitOnTopLevel.iterator();
                Object objEvaluateExpr = null;
                while (it.hasNext()) {
                    String strTrim = it.next().trim();
                    if (!strTrim.isEmpty()) {
                        if (strTrim.startsWith("let ") || strTrim.startsWith("let\t")) {
                            int i = topLevelEqualsIdx(strTrim);
                            if (i < 0) {
                                return null;
                            }
                            String strTrim2 = strTrim.substring(3, i).trim();
                            if (!isValidIdent(strTrim2)) {
                                return null;
                            }
                            map.put(strTrim2, evaluateExpr(strTrim.substring(i + 1).trim(), map));
                        } else {
                            objEvaluateExpr = evaluateExpr(strTrim, map);
                        }
                    }
                }
                return objEvaluateExpr;
            }
        } catch (Exception unused) {
        }
        return null;
    }

    public String generateUuid() {
        return UUID.randomUUID().toString();
    }

    /* JADX WARN: Finally extract failed */
    public int httpDownloadToBlob(String str, String str2, int i, String str3) throws Throwable {
        HttpURLConnection httpURLConnection;
        File fileBlobFile = blobFile(i, str3);
        if (fileBlobFile == null) {
            return -1;
        }
        File file = new File(fileBlobFile.getParentFile(), fileBlobFile.getName() + ".tmp");
        HttpURLConnection httpURLConnection2 = null;
        try {
            try {
                httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
            } catch (IOException unused) {
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            httpURLConnection.setRequestMethod("GET");
            httpURLConnection.setConnectTimeout(30000);
            httpURLConnection.setReadTimeout(30000);
            if (str2 != null) {
                for (String str4 : str2.split("\r\n")) {
                    int iIndexOf = str4.indexOf(58);
                    if (iIndexOf > 0) {
                        httpURLConnection.setRequestProperty(str4.substring(0, iIndexOf).trim(), str4.substring(iIndexOf + 1).trim());
                    }
                }
            }
            int responseCode = httpURLConnection.getResponseCode();
            if (responseCode >= 200 && responseCode < 300) {
                InputStream inputStream = httpURLConnection.getInputStream();
                if (inputStream == null) {
                    httpURLConnection.disconnect();
                    return -1;
                }
                synchronized (this.blobLock) {
                    try {
                        FileOutputStream fileOutputStream = new FileOutputStream(file);
                        try {
                            byte[] bArr = new byte[8192];
                            while (true) {
                                int i2 = inputStream.read(bArr);
                                if (i2 == -1) {
                                    break;
                                }
                                fileOutputStream.write(bArr, 0, i2);
                            }
                            fileOutputStream.getFD().sync();
                            fileOutputStream.close();
                            inputStream.close();
                            if (atomicReplace(file, fileBlobFile)) {
                                httpURLConnection.disconnect();
                                return responseCode;
                            }
                            file.delete();
                            httpURLConnection.disconnect();
                            return -1;
                        } catch (Throwable th2) {
                            try {
                                fileOutputStream.close();
                            } catch (Throwable th3) {
                                th2.addSuppressed(th3);
                            }
                            throw th2;
                        }
                    } catch (Throwable th4) {
                        inputStream.close();
                        throw th4;
                    }
                }
            }
            InputStream errorStream = httpURLConnection.getErrorStream();
            if (errorStream != null) {
                try {
                    do {
                    } while (errorStream.read(new byte[4096]) != -1);
                    errorStream.close();
                } catch (Throwable th5) {
                    errorStream.close();
                    throw th5;
                }
            }
            httpURLConnection.disconnect();
            return responseCode;
        } catch (IOException unused2) {
            httpURLConnection2 = httpURLConnection;
            file.delete();
            if (httpURLConnection2 != null) {
                httpURLConnection2.disconnect();
            }
            return -1;
        } catch (Throwable th6) {
            th = th6;
            httpURLConnection2 = httpURLConnection;
            if (httpURLConnection2 != null) {
                httpURLConnection2.disconnect();
            }
            throw th;
        }
    }

    public HttpResult httpGet(String str, String str2) {
        return httpExecute("GET", str, str2, null);
    }

    public HttpResult httpPost(String str, String str2, byte[] bArr) {
        return httpExecute("POST", str, str2, bArr);
    }

    public String kvGet(String str) {
        return this.prefs.getString(str, null);
    }

    public boolean kvSet(String str, String str2) {
        this.prefs.edit().putString(str, str2).apply();
        return true;
    }

    public byte[] platformQueryBytes(int i) {
        Network activeNetwork;
        NetworkCapabilities networkCapabilities;
        int i2 = 0;
        try {
            if (i == 107) {
                ConnectivityManager connectivityManager = (ConnectivityManager) this.context.getSystemService("connectivity");
                if (connectivityManager == null || (activeNetwork = connectivityManager.getActiveNetwork()) == null || (networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork)) == null) {
                    return null;
                }
                ArrayList arrayList = new ArrayList();
                while (i2 <= 6) {
                    try {
                        if (networkCapabilities.hasTransport(i2)) {
                            arrayList.add(Integer.valueOf(i2));
                        }
                    } catch (Exception unused) {
                    }
                    i2++;
                }
                return encodeRepeatedInt32(63, arrayList);
            }
            if (i != 111) {
                if (i != 112) {
                    return null;
                }
                LocaleList locales = this.context.getResources().getConfiguration().getLocales();
                ArrayList arrayList2 = new ArrayList(locales.size());
                while (i2 < locales.size()) {
                    arrayList2.add(locales.get(i2).toString());
                    i2++;
                }
                return encodeRepeatedString(87, arrayList2);
            }
            InputMethodManager inputMethodManager = (InputMethodManager) this.context.getSystemService("input_method");
            if (inputMethodManager == null) {
                return null;
            }
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Iterator<InputMethodInfo> it = inputMethodManager.getInputMethodList().iterator();
            while (it.hasNext()) {
                Iterator<InputMethodSubtype> it2 = inputMethodManager.getEnabledInputMethodSubtypeList(it.next(), true).iterator();
                while (it2.hasNext()) {
                    String locale = it2.next().getLocale();
                    if (!locale.isEmpty()) {
                        linkedHashSet.add(locale);
                    }
                }
            }
            return encodeRepeatedString(86, new ArrayList(linkedHashSet));
        } catch (Exception unused2) {
            return null;
        }
    }

    public Long platformQueryInt(int i) throws ClassNotFoundException {
        Network activeNetwork;
        NetworkCapabilities networkCapabilities;
        try {
            switch (i) {
                case 100:
                    ApplicationInfo applicationInfo = this.applicationInfo;
                    if (applicationInfo == null) {
                        return null;
                    }
                    return Long.valueOf((applicationInfo.flags & 2) != 0 ? 1L : 0L);
                case 101:
                    try {
                        Class.forName(MadeWithUnityDetector.UNITY_PLAYER_CLASS_NAME);
                        return 1L;
                    } catch (ClassNotFoundException unused) {
                        return 0L;
                    }
                case API_RESPONSE_DATA_ERROR_VALUE:
                case ASSET_REQUEST_ERROR_VALUE:
                case ASSET_RESPONSE_DATA_ERROR_VALUE:
                case INVALID_INDEX_URL_VALUE:
                case 120:
                case 140:
                case 141:
                case 142:
                case 149:
                default:
                    return null;
                case API_RESPONSE_DECODE_ERROR_VALUE:
                    PackageInfo packageInfo = this.packageInfo;
                    if (packageInfo == null) {
                        return null;
                    }
                    return Build.VERSION.SDK_INT >= 28 ? Long.valueOf(ws3.a(packageInfo)) : Long.valueOf(packageInfo.versionCode);
                case API_FAILED_STATUS_CODE_VALUE:
                    return Long.valueOf(Build.VERSION.SDK_INT);
                case INVALID_TEMPLATE_URL_VALUE:
                    return Long.valueOf(Runtime.getRuntime().availableProcessors());
                case INVALID_REQUEST_BUILDER_ERROR_VALUE:
                    return Long.valueOf(((TelephonyManager) this.context.getSystemService("phone")) != null ? r0.getPhoneType() : 0L);
                case 107:
                    String str = System.getenv(AndroidStaticDeviceInfoDataSource.ENVIRONMENT_VARIABLE_PATH);
                    if (str != null) {
                        for (String str2 : str.split(":")) {
                            if (new File(str2, AndroidStaticDeviceInfoDataSource.BINARY_SU).exists()) {
                                return 1L;
                            }
                        }
                    }
                    return 0L;
                case 108:
                    return Long.valueOf(Settings.Global.getInt(this.context.getContentResolver(), "adb_enabled", 0));
                case TEMPLATE_UNZIP_ERROR_VALUE:
                    Intent intent = this.batteryIntent;
                    if (intent == null) {
                        return 0L;
                    }
                    return Long.valueOf(intent.getIntExtra("plugged", -1) == 2 ? 1L : 0L);
                case INVALID_CTA_URL_VALUE:
                    return Long.valueOf(Settings.Global.getInt(this.context.getContentResolver(), "stay_on_while_plugged_in", 0) != 0 ? 1L : 0L);
                case INVALID_ASSET_URL_VALUE:
                    String externalStorageState = Environment.getExternalStorageState();
                    return Long.valueOf(("mounted".equals(externalStorageState) || "mounted_ro".equals(externalStorageState)) ? 1L : 0L);
                case ASSET_WRITE_ERROR_VALUE:
                    return 0L;
                case GZIP_ENCODE_ERROR_VALUE:
                    return Long.valueOf(this.context.getResources().getDisplayMetrics().densityDpi);
                case ASSET_FAILED_STATUS_CODE_VALUE:
                    return Long.valueOf(this.context.getResources().getDisplayMetrics().widthPixels);
                case PROTOBUF_SERIALIZATION_ERROR_VALUE:
                    return Long.valueOf(this.context.getResources().getDisplayMetrics().heightPixels);
                case JSON_ENCODE_ERROR_VALUE:
                    int i2 = this.context.getResources().getConfiguration().uiMode & 48;
                    if (i2 == 32) {
                        return 2L;
                    }
                    return i2 == 16 ? 1L : 0L;
                case TPAT_ERROR_VALUE:
                    ConnectivityManager connectivityManager = (ConnectivityManager) this.context.getSystemService("connectivity");
                    if (connectivityManager == null) {
                        return 0L;
                    }
                    return Long.valueOf(connectivityManager.getActiveNetwork() != null ? 1L : 0L);
                case INVALID_ADS_ENDPOINT_VALUE:
                    ConnectivityManager connectivityManager2 = (ConnectivityManager) this.context.getSystemService("connectivity");
                    if (connectivityManager2 == null || (activeNetwork = connectivityManager2.getActiveNetwork()) == null || (networkCapabilities = connectivityManager2.getNetworkCapabilities(activeNetwork)) == null) {
                        return 0L;
                    }
                    if (networkCapabilities.hasTransport(1)) {
                        return 1L;
                    }
                    networkCapabilities.hasTransport(0);
                    return 0L;
                case INVALID_RI_ENDPOINT_VALUE:
                    ConnectivityManager connectivityManager3 = (ConnectivityManager) this.context.getSystemService("connectivity");
                    if (connectivityManager3 == null) {
                        return 0L;
                    }
                    return Long.valueOf(connectivityManager3.isActiveNetworkMetered() ? 1L : 0L);
                case INVALID_LOG_ERROR_ENDPOINT_VALUE:
                    return Long.valueOf(Settings.Global.getInt(this.context.getContentResolver(), "airplane_mode_on", 0));
                case INVALID_METRICS_ENDPOINT_VALUE:
                    return Long.valueOf(new StatFs(Environment.getDataDirectory().getPath()).getTotalBytes());
                case ASSET_FAILED_INSUFFICIENT_SPACE_VALUE:
                    return Long.valueOf(new StatFs(Environment.getDataDirectory().getPath()).getAvailableBytes());
                case ASSET_FAILED_MAX_SPACE_EXCEEDED_VALUE:
                    ActivityManager activityManager = (ActivityManager) this.context.getSystemService("activity");
                    if (activityManager == null) {
                        return null;
                    }
                    ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                    activityManager.getMemoryInfo(memoryInfo);
                    return Long.valueOf(memoryInfo.totalMem);
                case INVALID_TPAT_KEY_VALUE:
                    ActivityManager activityManager2 = (ActivityManager) this.context.getSystemService("activity");
                    if (activityManager2 == null) {
                        return null;
                    }
                    ActivityManager.MemoryInfo memoryInfo2 = new ActivityManager.MemoryInfo();
                    activityManager2.getMemoryInfo(memoryInfo2);
                    return Long.valueOf(memoryInfo2.availMem);
                case EMPTY_TPAT_ERROR_VALUE:
                    return Long.valueOf(Runtime.getRuntime().freeMemory());
                case MRAID_DOWNLOAD_JS_ERROR_VALUE:
                    return Long.valueOf(Runtime.getRuntime().totalMemory());
                case MRAID_JS_WRITE_FAILED_VALUE:
                    return Long.valueOf(SystemClock.uptimeMillis());
                case OMSDK_DOWNLOAD_JS_ERROR_VALUE:
                    return Long.valueOf(SystemClock.elapsedRealtime());
                case OMSDK_JS_WRITE_FAILED_VALUE:
                    AudioManager audioManager = (AudioManager) this.context.getSystemService("audio");
                    if (audioManager == null) {
                        return null;
                    }
                    int streamVolume = audioManager.getStreamVolume(3);
                    int streamMaxVolume = audioManager.getStreamMaxVolume(3);
                    return Long.valueOf(streamMaxVolume > 0 ? (streamVolume * 100) / streamMaxVolume : 0L);
                case STORE_REGION_CODE_ERROR_VALUE:
                    if (this.batteryIntent == null) {
                        return null;
                    }
                    return Long.valueOf(r0.getIntExtra("status", -1));
                case INVALID_CONFIG_RESPONSE_VALUE:
                    PowerManager powerManager = (PowerManager) this.context.getSystemService("power");
                    return Long.valueOf((powerManager == null || !powerManager.isPowerSaveMode()) ? 0L : 1L);
                case PRIVACY_URL_ERROR_VALUE:
                    if (this.batteryIntent == null) {
                        return null;
                    }
                    return Long.valueOf(r0.getIntExtra("plugged", -1));
                case TPAT_RETRY_FAILED_VALUE:
                    ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
                    ActivityManager.getMyMemoryState(runningAppProcessInfo);
                    return Long.valueOf(runningAppProcessInfo.importance <= 100 ? 1L : 0L);
                case CONFIG_REFRESH_FAILED_VALUE:
                    AudioManager audioManager2 = (AudioManager) this.context.getSystemService("audio");
                    return Long.valueOf((audioManager2 == null || !audioManager2.isWiredHeadsetOn()) ? 0L : 1L);
                case 139:
                    return Long.valueOf(TimeZone.getDefault().getOffset(System.currentTimeMillis()) / UnityAdsConstants.SafeGuards.InitRequestTimeoutPolicy.MIN_TIMEOUT);
                case 143:
                    try {
                        return Long.valueOf(Settings.Secure.getInt(this.context.getContentResolver(), AndroidDynamicDeviceInfoDataSource.SETTING_ACCESSIBILITY_DISPLAY_INVERSION_ENABLED, 0));
                    } catch (Exception unused2) {
                        return 0L;
                    }
                case 144:
                    return Long.valueOf((long) (this.context.getResources().getConfiguration().fontScale * 1000.0f));
                case 145:
                    try {
                        return Long.valueOf((long) (Settings.Global.getFloat(this.context.getContentResolver(), "animator_duration_scale", 1.0f) * 1000.0f));
                    } catch (Exception unused3) {
                        return 1000L;
                    }
                case 146:
                    DisplayMetrics displayMetrics = this.context.getResources().getDisplayMetrics();
                    float f = displayMetrics.xdpi;
                    if (f > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                        float f2 = displayMetrics.ydpi;
                        if (f2 > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                            double d = displayMetrics.widthPixels / f;
                            double d2 = displayMetrics.heightPixels / f2;
                            return Long.valueOf((long) (Math.sqrt((d * d) + (d2 * d2)) * 1000.0d));
                        }
                    }
                    return null;
                case 147:
                    int i3 = Settings.System.getInt(this.context.getContentResolver(), "screen_brightness", -1);
                    if (i3 < 0) {
                        return null;
                    }
                    return Long.valueOf((i3 * 1000) / 255);
                case 148:
                    Intent intent2 = this.batteryIntent;
                    if (intent2 == null) {
                        return null;
                    }
                    int intExtra = intent2.getIntExtra("level", -1);
                    int intExtra2 = intent2.getIntExtra("scale", -1);
                    if (intExtra >= 0 && intExtra2 > 0) {
                        return Long.valueOf((intExtra * 1000) / intExtra2);
                    }
                    return null;
                case 150:
                    if (Build.VERSION.SDK_INT >= 30) {
                        try {
                            return Long.valueOf(((Number) Class.forName("android.os.ext.SdkExtensions").getMethod("getExtensionVersion", Integer.TYPE).invoke(null, 30)).longValue());
                        } catch (Exception unused4) {
                        }
                    }
                    return 0L;
                case 151:
                    return Long.valueOf(Runtime.getRuntime().maxMemory());
                case 152:
                    try {
                        return Long.valueOf(Settings.Secure.getInt(this.context.getContentResolver(), AndroidDynamicDeviceInfoDataSource.SETTING_ACCESSIBILITY_DISPLAY_DALTONIZER_ENABLED, 0) != 0 ? 1L : 0L);
                    } catch (Exception unused5) {
                        return 0L;
                    }
            }
        } catch (SecurityException | Exception unused6) {
            return null;
        }
    }

    /* JADX WARN: Finally extract failed */
    public String platformQueryString(int i) throws IOException {
        int iIndexOf;
        Network activeNetwork;
        NetworkCapabilities networkCapabilities;
        String networkOperator;
        String networkOperatorName;
        try {
            switch (i) {
                case 100:
                    return this.installerPackage;
                case 101:
                case INVALID_TEMPLATE_URL_VALUE:
                case INVALID_REQUEST_BUILDER_ERROR_VALUE:
                case 107:
                case INVALID_ASSET_URL_VALUE:
                case ASSET_REQUEST_ERROR_VALUE:
                case ASSET_WRITE_ERROR_VALUE:
                case INVALID_INDEX_URL_VALUE:
                case GZIP_ENCODE_ERROR_VALUE:
                default:
                    return null;
                case API_RESPONSE_DATA_ERROR_VALUE:
                    if (Build.VERSION.SDK_INT < 31) {
                        try {
                            BufferedReader bufferedReader = new BufferedReader(new FileReader("/proc/cpuinfo"));
                            while (true) {
                                try {
                                    String line = bufferedReader.readLine();
                                    if (line == null) {
                                        bufferedReader.close();
                                        break;
                                    } else if (line.startsWith("Hardware") && (iIndexOf = line.indexOf(58)) >= 0) {
                                        String strTrim = line.substring(iIndexOf + 1).trim();
                                        bufferedReader.close();
                                        return strTrim;
                                    }
                                } catch (Throwable th) {
                                    try {
                                        bufferedReader.close();
                                    } catch (Throwable th2) {
                                        th.addSuppressed(th2);
                                    }
                                    throw th;
                                }
                            }
                        } catch (Exception unused) {
                            break;
                        }
                    } else {
                        return Build.SOC_MODEL;
                    }
                    break;
                case API_RESPONSE_DECODE_ERROR_VALUE:
                    if (sGpuModel == null) {
                        synchronized (Coherence.class) {
                            try {
                                if (sGpuModel == null) {
                                    sGpuModel = queryGlRenderer();
                                }
                            } finally {
                            }
                        }
                    }
                    if (sGpuModel.isEmpty()) {
                        return null;
                    }
                    return sGpuModel;
                case API_FAILED_STATUS_CODE_VALUE:
                    ConnectivityManager connectivityManager = (ConnectivityManager) this.context.getSystemService("connectivity");
                    return (connectivityManager == null || (activeNetwork = connectivityManager.getActiveNetwork()) == null || (networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork)) == null) ? "none" : networkCapabilities.hasTransport(1) ? "wifi" : networkCapabilities.hasTransport(0) ? "cellular" : networkCapabilities.hasTransport(3) ? "ethernet" : "other";
                case 108:
                    TelephonyManager telephonyManager = (TelephonyManager) this.context.getSystemService("phone");
                    if (telephonyManager == null || (networkOperator = telephonyManager.getNetworkOperator()) == null || networkOperator.isEmpty()) {
                        return null;
                    }
                    return networkOperator;
                case TEMPLATE_UNZIP_ERROR_VALUE:
                    TelephonyManager telephonyManager2 = (TelephonyManager) this.context.getSystemService("phone");
                    if (telephonyManager2 == null || (networkOperatorName = telephonyManager2.getNetworkOperatorName()) == null || networkOperatorName.isEmpty()) {
                        return null;
                    }
                    return networkOperatorName;
                case INVALID_CTA_URL_VALUE:
                    return Locale.getDefault().toLanguageTag();
                case ASSET_RESPONSE_DATA_ERROR_VALUE:
                    return TimeZone.getDefault().getID();
                case ASSET_FAILED_STATUS_CODE_VALUE:
                    return this.context.getPackageName();
                case PROTOBUF_SERIALIZATION_ERROR_VALUE:
                    PackageInfo packageInfo = this.packageInfo;
                    if (packageInfo != null) {
                        return packageInfo.versionName;
                    }
                    return null;
                case JSON_ENCODE_ERROR_VALUE:
                    return Build.VERSION.RELEASE;
            }
            return null;
        } catch (SecurityException | Exception unused2) {
            return null;
        }
    }

    public Boolean reflectBool(String str) throws ClassNotFoundException {
        Object objResolvePath = resolvePath(str);
        if (objResolvePath instanceof Boolean) {
            return (Boolean) objResolvePath;
        }
        return null;
    }

    public Double reflectDouble(String str) throws ClassNotFoundException {
        Object objResolvePath = resolvePath(str);
        if (objResolvePath instanceof Number) {
            return Double.valueOf(((Number) objResolvePath).doubleValue());
        }
        return null;
    }

    public Boolean reflectEvalBool(String str) {
        Object objEvaluateJvmExpression = evaluateJvmExpression(str);
        if (objEvaluateJvmExpression instanceof Boolean) {
            return (Boolean) objEvaluateJvmExpression;
        }
        return null;
    }

    public Long reflectEvalInt(String str) {
        Object objEvaluateJvmExpression = evaluateJvmExpression(str);
        if (objEvaluateJvmExpression instanceof Number) {
            return Long.valueOf(((Number) objEvaluateJvmExpression).longValue());
        }
        return null;
    }

    public String reflectEvalString(String str) {
        Object objEvaluateJvmExpression = evaluateJvmExpression(str);
        if (objEvaluateJvmExpression instanceof String) {
            return (String) objEvaluateJvmExpression;
        }
        return null;
    }

    public Long reflectInt(String str) throws ClassNotFoundException {
        Object objResolvePath = resolvePath(str);
        if (objResolvePath instanceof Number) {
            return Long.valueOf(((Number) objResolvePath).longValue());
        }
        return null;
    }

    public String reflectListJvm(String str) throws SecurityException {
        boolean z;
        boolean z2;
        Object objEvaluateJvmExpression = evaluateJvmExpression(str);
        if (objEvaluateJvmExpression == null) {
            return null;
        }
        Class<?> cls = objEvaluateJvmExpression instanceof Class ? (Class) objEvaluateJvmExpression : objEvaluateJvmExpression.getClass();
        StringBuilder sb = new StringBuilder();
        Field[] fields = cls.getFields();
        int length = fields.length;
        int i = 0;
        while (true) {
            z = true;
            if (i >= length) {
                z2 = false;
                break;
            }
            String str2 = "F\t" + fields[i].getName() + "\n";
            if (sb.length() + str2.length() > MAX_LISTING_BYTES) {
                z2 = true;
                break;
            }
            sb.append(str2);
            i++;
        }
        if (z2) {
            z = z2;
        } else {
            for (Method method : cls.getMethods()) {
                String str3 = "M\t" + methodDescriptor(method) + "\n";
                if (sb.length() + str3.length() > MAX_LISTING_BYTES) {
                    break;
                }
                sb.append(str3);
            }
            z = z2;
        }
        if (z) {
            sb.append("...\n");
        }
        return sb.toString();
    }

    public String reflectString(String str) throws ClassNotFoundException {
        Object objResolvePath = resolvePath(str);
        if (objResolvePath instanceof String) {
            return (String) objResolvePath;
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x004c, code lost:
    
        if (r1 == null) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object resolvePath(String str) throws ClassNotFoundException {
        Object cls;
        if (str != null && !str.isEmpty()) {
            List<String> list = tokenize(str);
            if (!list.isEmpty() && list.size() <= 32) {
                int i = 0;
                String str2 = list.get(0);
                int i2 = 1;
                if ("context".equals(str2)) {
                    cls = this.context;
                } else if (str2.startsWith("stickyIntent(")) {
                    String strExtractStringArg = extractStringArg(str2);
                    if (strExtractStringArg == null) {
                        return null;
                    }
                    try {
                        cls = this.context.registerReceiver(null, new IntentFilter(strExtractStringArg));
                    } catch (Throwable unused) {
                    }
                } else {
                    int size = list.size();
                    while (true) {
                        if (size < 1) {
                            cls = null;
                            i2 = -1;
                            break;
                        }
                        if (list.get(size - 1).indexOf(40) == -1) {
                            try {
                                cls = Class.forName(join(list, i, size));
                                i2 = size;
                                break;
                            } catch (ClassNotFoundException unused2) {
                                continue;
                            }
                        }
                        size--;
                    }
                    if (cls == null) {
                        return null;
                    }
                }
                while (i2 < list.size()) {
                    if (cls == null) {
                        return null;
                    }
                    cls = dispatchSegment(cls, list.get(i2));
                    i2++;
                }
                return cls;
            }
        }
        return null;
        return null;
    }
}
