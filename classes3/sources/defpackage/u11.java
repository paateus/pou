package defpackage;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.Arrays;
import java.util.List;
import javax.net.ssl.SSLSocket;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public final class u11 extends ds1 {
    public static final b i = new b(null);
    public final Method d;
    public final Method e;
    public final Method f;
    public final Class g;
    public final Class h;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a implements InvocationHandler {
        public final List a;
        public boolean b;
        public String c;

        public a(List list) {
            list.getClass();
            this.a = list;
        }

        public final String a() {
            return this.c;
        }

        public final boolean b() {
            return this.b;
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) {
            obj.getClass();
            method.getClass();
            if (objArr == null) {
                objArr = new Object[0];
            }
            String name = method.getName();
            Class<?> returnType = method.getReturnType();
            if (vz0.a(name, "supports") && vz0.a(Boolean.TYPE, returnType)) {
                return Boolean.TRUE;
            }
            if (vz0.a(name, "unsupported") && vz0.a(Void.TYPE, returnType)) {
                this.b = true;
                return null;
            }
            if (vz0.a(name, "protocols") && objArr.length == 0) {
                return this.a;
            }
            if ((vz0.a(name, "selectProtocol") || vz0.a(name, "select")) && vz0.a(String.class, returnType) && objArr.length == 1) {
                Object obj2 = objArr[0];
                if (obj2 instanceof List) {
                    if (obj2 == null) {
                        vo.a("null cannot be cast to non-null type kotlin.collections.List<*>");
                        return null;
                    }
                    List list = (List) obj2;
                    int size = list.size();
                    if (size >= 0) {
                        int i = 0;
                        while (true) {
                            int i2 = i + 1;
                            Object obj3 = list.get(i);
                            if (obj3 == null) {
                                vo.a("null cannot be cast to non-null type kotlin.String");
                                return null;
                            }
                            String str = (String) obj3;
                            if (this.a.contains(str)) {
                                this.c = str;
                                return str;
                            }
                            if (i == size) {
                                break;
                            }
                            i = i2;
                        }
                    }
                    String str2 = (String) this.a.get(0);
                    this.c = str2;
                    return str2;
                }
            }
            if ((!vz0.a(name, "protocolSelected") && !vz0.a(name, "selected")) || objArr.length != 1) {
                return method.invoke(this, Arrays.copyOf(objArr, objArr.length));
            }
            Object obj4 = objArr[0];
            if (obj4 != null) {
                this.c = (String) obj4;
                return null;
            }
            vo.a("null cannot be cast to non-null type kotlin.String");
            return null;
        }
    }

    public u11(Method method, Method method2, Method method3, Class cls, Class cls2) {
        method.getClass();
        method2.getClass();
        method3.getClass();
        cls.getClass();
        cls2.getClass();
        this.d = method;
        this.e = method2;
        this.f = method3;
        this.g = cls;
        this.h = cls2;
    }

    @Override // defpackage.ds1
    public void b(SSLSocket sSLSocket) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        sSLSocket.getClass();
        try {
            this.f.invoke(null, sSLSocket);
        } catch (IllegalAccessException e) {
            ll3.a("failed to remove ALPN", e);
        } catch (InvocationTargetException e2) {
            ll3.a("failed to remove ALPN", e2);
        }
    }

    @Override // defpackage.ds1
    public void e(SSLSocket sSLSocket, String str, List list) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        sSLSocket.getClass();
        list.getClass();
        try {
            this.d.invoke(null, sSLSocket, Proxy.newProxyInstance(ds1.class.getClassLoader(), new Class[]{this.g, this.h}, new a(ds1.a.b(list))));
        } catch (IllegalAccessException e) {
            ll3.a("failed to set ALPN", e);
        } catch (InvocationTargetException e2) {
            ll3.a("failed to set ALPN", e2);
        }
    }

    @Override // defpackage.ds1
    public String h(SSLSocket sSLSocket) throws IllegalArgumentException {
        sSLSocket.getClass();
        try {
            InvocationHandler invocationHandler = Proxy.getInvocationHandler(this.e.invoke(null, sSLSocket));
            if (invocationHandler == null) {
                throw new NullPointerException("null cannot be cast to non-null type okhttp3.internal.platform.Jdk8WithJettyBootPlatform.AlpnProvider");
            }
            a aVar = (a) invocationHandler;
            if (!aVar.b() && aVar.a() == null) {
                ds1.l(this, "ALPN callback dropped: HTTP/2 is disabled. Is alpn-boot on the boot class path?", 0, null, 6, null);
                return null;
            }
            if (aVar.b()) {
                return null;
            }
            return aVar.a();
        } catch (IllegalAccessException e) {
            ll3.a("failed to get ALPN selected protocol", e);
            return null;
        } catch (InvocationTargetException e2) {
            ll3.a("failed to get ALPN selected protocol", e2);
            return null;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class b {
        public /* synthetic */ b(d50 d50Var) {
            this();
        }

        public final ds1 a() {
            String property = System.getProperty("java.specification.version", "unknown");
            try {
                property.getClass();
                if (Integer.parseInt(property) >= 9) {
                    return null;
                }
            } catch (NumberFormatException unused) {
            }
            try {
                Class<?> cls = Class.forName("org.eclipse.jetty.alpn.ALPN", true, null);
                Class<?> cls2 = Class.forName(vz0.h("org.eclipse.jetty.alpn.ALPN", "$Provider"), true, null);
                Class<?> cls3 = Class.forName(vz0.h("org.eclipse.jetty.alpn.ALPN", "$ClientProvider"), true, null);
                Class<?> cls4 = Class.forName(vz0.h("org.eclipse.jetty.alpn.ALPN", "$ServerProvider"), true, null);
                Method method = cls.getMethod("put", SSLSocket.class, cls2);
                Method method2 = cls.getMethod("get", SSLSocket.class);
                Method method3 = cls.getMethod("remove", SSLSocket.class);
                method.getClass();
                method2.getClass();
                method3.getClass();
                cls3.getClass();
                cls4.getClass();
                return new u11(method, method2, method3, cls3, cls4);
            } catch (ClassNotFoundException | NoSuchMethodException unused2) {
                return null;
            }
        }

        public b() {
        }
    }
}
