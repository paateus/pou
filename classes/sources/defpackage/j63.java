package defpackage;

import android.os.Build;
import android.webkit.WebView;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class j63 {

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class a {
        public static final b73 a = new b73(j63.d().getWebkitToCompatConverter());
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class b {
        public static final p63 a = j63.a();
    }

    public static p63 a() {
        try {
            return new q63((WebViewProviderFactoryBoundaryInterface) dn.a(WebViewProviderFactoryBoundaryInterface.class, b()));
        } catch (ClassNotFoundException unused) {
            return new hy0();
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException e) {
            cx0.a(e);
            return null;
        }
    }

    public static InvocationHandler b() {
        return (InvocationHandler) Class.forName("org.chromium.support_lib_glue.SupportLibReflectionUtil", false, e()).getDeclaredMethod("createWebViewProviderFactory", null).invoke(null, null);
    }

    public static b73 c() {
        return a.a;
    }

    public static p63 d() {
        return b.a;
    }

    public static ClassLoader e() {
        return Build.VERSION.SDK_INT >= 28 ? xd.a() : f().getClass().getClassLoader();
    }

    public static Object f() throws NoSuchMethodException, SecurityException {
        try {
            Method declaredMethod = WebView.class.getDeclaredMethod("getFactory", null);
            declaredMethod.setAccessible(true);
            return declaredMethod.invoke(null, null);
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException e) {
            cx0.a(e);
            return null;
        }
    }
}
