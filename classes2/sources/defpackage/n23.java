package defpackage;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorMatrix;
import android.net.DhcpInfo;
import android.net.wifi.WifiManager;
import com.fyber.inneractive.sdk.external.InneractiveMediationDefs;
import com.unity3d.services.UnityAdsConstants;
import com.vungle.ads.internal.protos.Sdk;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.math.BigInteger;
import java.net.InetAddress;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.regex.Pattern;
import me.pou.app.App;
import org.apache.http.impl.cookie.BasicClientCookie;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class n23 {
    public static float[] b;
    public static float[] c;
    public static final float[] a = new float[20];
    public static StringBuilder d = new StringBuilder();

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a implements bm {
        public final /* synthetic */ float a;
        public final /* synthetic */ Bitmap b;

        public a(float f, Bitmap bitmap) {
            this.a = f;
            this.b = bitmap;
        }

        @Override // defpackage.bm
        public void a(Canvas canvas) {
            float f = this.a;
            canvas.scale(f, f);
            new ez2(this.b).o().f(canvas);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class b implements bm {
        public final /* synthetic */ float a;
        public final /* synthetic */ Bitmap b;

        public b(float f, Bitmap bitmap) {
            this.a = f;
            this.b = bitmap;
        }

        @Override // defpackage.bm
        public void a(Canvas canvas) {
            float f = this.a;
            canvas.scale(f, f);
            new ez2(this.b).o().f(canvas);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class c extends Thread {
        public final /* synthetic */ m32 a;

        public c(m32 m32Var) {
            this.a = m32Var;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            this.a.q0();
        }
    }

    public static BasicClientCookie A(String str) throws Exception {
        String[] strArrSplit = str.split(";");
        String[] strArrSplit2 = strArrSplit[0].split("=");
        if (strArrSplit2.length != 2) {
            throw new Exception("Invalid cookie: missing name and value.");
        }
        BasicClientCookie basicClientCookie = new BasicClientCookie(strArrSplit2[0].trim(), strArrSplit2[1].trim());
        for (int i = 1; i < strArrSplit.length; i++) {
            String[] strArrSplit3 = strArrSplit[i].trim().split("=");
            String strTrim = strArrSplit3[0].trim();
            if (strTrim.equalsIgnoreCase("secure")) {
                basicClientCookie.setSecure(true);
            } else {
                if (strArrSplit3.length != 2) {
                    throw new Exception("Invalid cookie: attribute not a flag or missing value.");
                }
                String strTrim2 = strArrSplit3[1].trim();
                if (strTrim.equalsIgnoreCase("expires")) {
                    basicClientCookie.setExpiryDate(new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss zzz").parse(strTrim2));
                } else if (strTrim.equalsIgnoreCase("max-age")) {
                    basicClientCookie.setExpiryDate(new Date(System.currentTimeMillis() + Long.parseLong(strTrim2)));
                } else if (strTrim.equalsIgnoreCase("domain")) {
                    basicClientCookie.setDomain(strTrim2);
                } else if (strTrim.equalsIgnoreCase("path")) {
                    basicClientCookie.setPath(strTrim2);
                } else {
                    if (!strTrim.equalsIgnoreCase("comment")) {
                        throw new Exception("Invalid cookie: invalid attribute name.");
                    }
                    basicClientCookie.setPath(strTrim2);
                }
            }
        }
        return basicClientCookie;
    }

    public static boolean B() {
        return Math.random() <= 0.5d;
    }

    public static boolean C(float f) {
        return f != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT && Math.random() <= ((double) f);
    }

    public static String D(File file) throws IOException {
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(fileInputStream));
            StringBuilder sb = new StringBuilder();
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    fileInputStream.close();
                    bufferedReader.close();
                    return sb.toString();
                }
                sb.append(line);
                sb.append("\n");
            }
        } catch (Exception unused) {
            return "";
        }
    }

    public static ArrayList E(App app, int i) throws Resources.NotFoundException, IOException {
        ArrayList arrayList = new ArrayList();
        try {
            InputStream inputStreamOpenRawResource = app.getResources().openRawResource(i);
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpenRawResource));
            for (String line = bufferedReader.readLine(); line != null; line = bufferedReader.readLine()) {
                arrayList.add(line);
            }
            inputStreamOpenRawResource.close();
        } catch (Exception unused) {
        }
        return arrayList;
    }

    public static long F() {
        return y() / 1000;
    }

    public static int G(String str) {
        int length = str.length();
        boolean z = length > 1 && str.charAt(length + (-1)) == '~';
        if (z) {
            length--;
        }
        int iCharAt = 0;
        for (int i = 0; i < length; i++) {
            iCharAt += ('~' - str.charAt(i)) * ((int) Math.pow(94.0d, i));
        }
        return z ? -iCharAt : iCharAt;
    }

    public static void H(m32 m32Var) {
        new c(m32Var).start();
    }

    public static String I(String str) {
        if (str == null) {
            return "";
        }
        String strReplace = str.replace(String.valueOf('\u00a0'), " ");
        while (strReplace.contains("  ")) {
            strReplace = strReplace.replace("  ", " ");
        }
        return strReplace.trim();
    }

    public static void a(ColorMatrix colorMatrix, int i, float f) {
        int i2 = i % 360;
        if (i2 < 0) {
            i2 += 360;
        }
        if (b == null) {
            b = new float[360];
            c = new float[360];
            for (int i3 = 0; i3 < 360; i3++) {
                double radians = Math.toRadians(i3);
                b[i3] = (float) Math.cos(radians);
                c[i3] = (float) Math.sin(radians);
            }
        }
        float f2 = b[i2];
        float f3 = c[i2];
        float f4 = (f * (1.0f - f2) * 0.55f) + 1.0f;
        float[] fArr = a;
        fArr[0] = ((0.787f * f2) + 0.213f + (f3 * (-0.213f))) * f4;
        float f5 = (f2 * (-0.715f)) + 0.715f;
        fArr[1] = (((-0.715f) * f3) + f5) * f4;
        float f6 = ((-0.072f) * f2) + 0.072f;
        fArr[2] = ((0.928f * f3) + f6) * f4;
        fArr[3] = 0.0f;
        fArr[4] = 0.0f;
        float f7 = ((-0.213f) * f2) + 0.213f;
        fArr[5] = ((0.143f * f3) + f7) * f4;
        fArr[6] = ((f2 * 0.28500003f) + 0.715f + (0.14f * f3)) * f4;
        fArr[7] = (f6 + ((-0.283f) * f3)) * f4;
        fArr[8] = 0.0f;
        fArr[9] = 0.0f;
        fArr[10] = (f7 + ((-0.787f) * f3)) * f4;
        fArr[11] = (f5 + (0.715f * f3)) * f4;
        fArr[12] = ((f3 * 0.072f) + 1.0f) * f4;
        fArr[13] = 0.0f;
        fArr[14] = 0.0f;
        fArr[15] = 0.0f;
        fArr[16] = 0.0f;
        fArr[17] = 0.0f;
        fArr[18] = 1.0f;
        fArr[19] = 0.0f;
        colorMatrix.set(fArr);
    }

    public static Bitmap b(String str, int i, boolean z) {
        if (i == 6) {
            return t(str + ".png");
        }
        String str2 = "" + i;
        Bitmap bitmapW1 = App.W1(str, str2);
        if (bitmapW1 != null) {
            return bitmapW1;
        }
        Bitmap bitmapB = mw.b(t(str + ".png"), i, z);
        if (bitmapB != null) {
            App.C3(bitmapB, str, str2);
        }
        return bitmapB;
    }

    public static Bitmap c(Bitmap bitmap, float f) {
        if (bitmap == null) {
            return null;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int i = width * height;
        int[] iArr = new int[i];
        bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        float[] fArr = new float[3];
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = iArr[i2];
            int iAlpha = Color.alpha(i3);
            if (iAlpha != 0) {
                Color.colorToHSV(i3, fArr);
                fArr[2] = fArr[2] * f;
                iArr[i2] = Color.HSVToColor(iAlpha, fArr);
            }
        }
        bitmapCreateBitmap.setPixels(iArr, 0, width, 0, 0, width, height);
        return bitmapCreateBitmap;
    }

    public static Bitmap d(Bitmap bitmap, int i, float f) {
        return e(bitmap, i, f, false);
    }

    public static Bitmap e(Bitmap bitmap, int i, float f, boolean z) {
        if (bitmap == null) {
            return null;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int i2 = width * height;
        int[] iArr = new int[i2];
        bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        float[] fArr = new float[3];
        for (int i3 = 0; i3 < i2; i3++) {
            int i4 = iArr[i3];
            int iAlpha = Color.alpha(i4);
            if (iAlpha != 0) {
                Color.colorToHSV(i4, fArr);
                if (!z || fArr[0] < 5.0f) {
                    fArr[0] = i;
                    float f2 = fArr[2];
                    fArr[2] = f2 - (((1.0f - f) * f2) * fArr[1]);
                    iArr[i3] = Color.HSVToColor(iAlpha, fArr);
                }
            }
        }
        bitmapCreateBitmap.setPixels(iArr, 0, width, 0, 0, width, height);
        return bitmapCreateBitmap;
    }

    public static final Bitmap f(Bitmap bitmap, float f, float f2) {
        float f3;
        if (bitmap == null) {
            return null;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        float f4 = width;
        if (f4 > f || height > f2) {
            float f5 = height;
            f3 = f4 / f5 > f / f2 ? f / f4 : f2 / f5;
        } else {
            f3 = 1.0f;
        }
        return j((int) Math.ceil(f4 * f3), (int) Math.ceil(height * f3), new a(f3, bitmap));
    }

    public static Bitmap g(Bitmap bitmap, float f, float f2) {
        if (bitmap == null) {
            return null;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int i = width * height;
        int[] iArr = new int[i];
        bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        float[] fArr = new float[3];
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = iArr[i2];
            int iAlpha = Color.alpha(i3);
            if (iAlpha != 0) {
                Color.colorToHSV(i3, fArr);
                float f3 = fArr[2];
                float f4 = fArr[1];
                fArr[2] = f3 - (((1.0f - f2) * f3) * f4);
                fArr[1] = f4 * f;
                iArr[i2] = Color.HSVToColor(iAlpha, fArr);
            }
        }
        bitmapCreateBitmap.setPixels(iArr, 0, width, 0, 0, width, height);
        return bitmapCreateBitmap;
    }

    public static final Bitmap h(Bitmap bitmap, float f) {
        if (bitmap == null) {
            return null;
        }
        return j((int) Math.ceil(bitmap.getWidth() * f), (int) Math.ceil(bitmap.getHeight() * f), new b(f, bitmap));
    }

    public static boolean i(File file, File file2) {
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file2);
                try {
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int i = fileInputStream.read(bArr);
                        if (i <= 0) {
                            return true;
                        }
                        fileOutputStream.write(bArr, 0, i);
                    }
                } finally {
                    fileOutputStream.close();
                }
            } finally {
                fileInputStream.close();
            }
        } catch (Exception unused) {
            return false;
        }
    }

    public static Bitmap j(int i, int i2, bm bmVar) {
        if (i <= 0 || i2 <= 0) {
            return null;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
        bmVar.a(new Canvas(bitmapCreateBitmap));
        return bitmapCreateBitmap;
    }

    public static Bitmap k(zp2 zp2Var, int i, int i2, float f, float f2, float f3) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        zp2 zp2VarK = zp2Var.K();
        zp2VarK.v = 80.0d;
        zp2VarK.y = false;
        zp2VarK.z = false;
        zp2VarK.q = false;
        zp2VarK.t = false;
        zp2VarK.m = false;
        zp2VarK.w = true;
        ut1 ut1Var = new ut1(App.n2(), zp2VarK);
        ut1Var.g0(f / 2.25f);
        ut1Var.b(f2, f3);
        ut1Var.d(canvas);
        return bitmapCreateBitmap;
    }

    public static Bitmap l(ut1 ut1Var, int i, int i2) {
        float f = i;
        float fU = f / ((int) (ut1.u() * 1.5f));
        float f2 = i2;
        float fV = f2 / ((int) (ut1.v() * 1.5f));
        if (fU >= fV) {
            fU = fV;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        ut1Var.g0(fU / 2.25f);
        ut1Var.b(f / 2.0f, f2 - ((i2 * 35) / 100.0f));
        ut1Var.d(canvas);
        return bitmapCreateBitmap;
    }

    public static Bitmap m(zp2 zp2Var, int i, int i2) {
        zp2 zp2VarK = zp2Var.K();
        zp2VarK.v = 80.0d;
        zp2VarK.y = false;
        zp2VarK.z = false;
        zp2VarK.q = false;
        zp2VarK.t = false;
        zp2VarK.m = false;
        zp2VarK.w = true;
        return l(new ut1(App.n2(), zp2VarK), i, i2);
    }

    public static final int n(int i, float f) {
        float[] fArr = new float[3];
        Color.colorToHSV(i, fArr);
        fArr[2] = fArr[2] * f;
        return Color.HSVToColor(fArr);
    }

    public static long o() {
        return y() / 86400000;
    }

    public static String p(String str) {
        if (str == null) {
            return "";
        }
        return str.split("/")[r1.length - 1];
    }

    public static String q(int i) {
        String str;
        int i2 = i / 60;
        int i3 = i % 60;
        StringBuilder sb = new StringBuilder();
        if (i2 > 0) {
            str = i2 + InneractiveMediationDefs.GENDER_MALE;
        } else {
            str = "";
        }
        sb.append(str);
        sb.append(i3);
        sb.append("s");
        return sb.toString();
    }

    public static final InetAddress r(App app) {
        try {
            DhcpInfo dhcpInfo = ((WifiManager) app.getApplicationContext().getSystemService("wifi")).getDhcpInfo();
            int i = dhcpInfo.ipAddress;
            int i2 = dhcpInfo.netmask;
            int i3 = (~i2) | (i & i2);
            byte[] bArr = new byte[4];
            for (int i4 = 0; i4 < 4; i4++) {
                bArr[i4] = (byte) ((i3 >> (i4 * 8)) & 255);
            }
            return InetAddress.getByAddress(bArr);
        } catch (Exception unused) {
            return null;
        }
    }

    public static final InetAddress s(App app) {
        try {
            DhcpInfo dhcpInfo = ((WifiManager) app.getApplicationContext().getSystemService("wifi")).getDhcpInfo();
            byte[] bArr = new byte[4];
            for (int i = 0; i < 4; i++) {
                bArr[i] = (byte) ((dhcpInfo.ipAddress >> (i * 8)) & 255);
            }
            return InetAddress.getByAddress(bArr);
        } catch (Exception unused) {
            return null;
        }
    }

    public static Bitmap t(String str) {
        try {
            return BitmapFactory.decodeStream(App.P0.open("images/" + str));
        } catch (IOException unused) {
            return null;
        }
    }

    public static String u(int i) {
        if (i == 0) {
            return "~";
        }
        int i2 = i < 0 ? -i : i;
        d.ensureCapacity((i < 0 ? 2 : 1) + ((int) (Math.log(i2) / Math.log(94.0d))));
        d.setLength(0);
        while (i2 > 0) {
            d.append((char) (Sdk.SDKError.Reason.ASSET_FAILED_INSUFFICIENT_SPACE_VALUE - (i2 % 94)));
            i2 /= 94;
        }
        if (i < 0) {
            d.append('~');
        }
        return d.toString();
    }

    public static boolean v(String str) {
        return Pattern.compile("^[_A-Za-z0-9-]+(\\.[_A-Za-z0-9-]+)*@[A-Za-z0-9-]+(\\.[A-Za-z0-9-]+)*(\\.[A-Za-z]{2,4})$").matcher(str).matches();
    }

    public static final int w(int i, float f) {
        float[] fArr = new float[3];
        Color.colorToHSV(i, fArr);
        fArr[1] = fArr[1] * f;
        return Color.HSVToColor(fArr);
    }

    public static String x(String str) throws NoSuchAlgorithmException {
        MessageDigest messageDigest;
        try {
            messageDigest = MessageDigest.getInstance("MD5");
        } catch (NoSuchAlgorithmException unused) {
            messageDigest = null;
        }
        messageDigest.reset();
        messageDigest.update(str.getBytes());
        String string = new BigInteger(1, messageDigest.digest()).toString(16);
        while (string.length() < 32) {
            string = "0".concat(string);
        }
        return string;
    }

    public static long y() {
        return System.currentTimeMillis() - new GregorianCalendar(2025, 0, 1).getTimeInMillis();
    }

    public static Bitmap z(Bitmap bitmap, Bitmap bitmap2) {
        if (bitmap == null || bitmap2 == null) {
            return null;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int i = width * height;
        int[] iArr = new int[i];
        int[] iArr2 = new int[i];
        bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
        bitmap2.getPixels(iArr2, 0, width, 0, 0, width, height);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = iArr[i2];
            int i4 = iArr2[i2];
            float fAlpha = Color.alpha(i4) / 255.0f;
            if (fAlpha > 0.5f) {
                iArr[i2] = Color.argb(Color.alpha(i3), (int) ((Color.red(i3) / 255.0f) * (fAlpha == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT ? 1.0f : Color.red(i4) / 255.0f) * 255.0f), (int) ((Color.green(i3) / 255.0f) * (fAlpha == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT ? 1.0f : Color.green(i4) / 255.0f) * 255.0f), (int) ((Color.blue(i3) / 255.0f) * (fAlpha != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT ? Color.blue(i4) / 255.0f : 1.0f) * 255.0f));
            } else {
                float f = fAlpha * 0.5f;
                float f2 = 1.0f - f;
                iArr[i2] = Color.argb(Color.alpha(i3), (int) ((Color.red(i3) * f2) + (Color.red(i4) * f)), (int) ((Color.green(i3) * f2) + (Color.green(i4) * f)), (int) ((Color.blue(i3) * f2) + (Color.blue(i4) * f)));
            }
        }
        bitmapCreateBitmap.setPixels(iArr, 0, width, 0, 0, width, height);
        return bitmapCreateBitmap;
    }
}
