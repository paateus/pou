package com.unity3d.services.ads.offerwall;

import com.unity3d.ads.core.domain.offerwall.OfferwallEventData;
import com.unity3d.services.ads.offerwall.OfferwallAdapterBridge;
import com.unity3d.services.core.log.DeviceLog;
import defpackage.bn0;
import defpackage.bo;
import defpackage.d50;
import defpackage.fk2;
import defpackage.hk2;
import defpackage.i81;
import defpackage.j03;
import defpackage.kg1;
import defpackage.l32;
import defpackage.lm0;
import defpackage.lt2;
import defpackage.n32;
import defpackage.o20;
import defpackage.r10;
import defpackage.r40;
import defpackage.rh0;
import defpackage.xz0;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.HashMap;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class OfferwallAdapterBridge {
    public static final Companion Companion = new Companion(null);
    private static final String TAPJOY_CLASS_NAME = "com.tapjoy.Tapjoy";
    private static final String UNKNOWN_VERSION = "0.0.0";
    private final kg1 _offerwallEventFlow;
    private final g81 cachedVersion$delegate;
    private final fk2 offerwallEventFlow;
    private final HashMap<String, Object> placementsMap;
    private final o20 scope;
    private final g81 tapjoyClass$delegate;
    private final String tapjoyClassName;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.services.ads.offerwall.OfferwallAdapterBridge$showAd$1", f = "OfferwallAdapterBridge.kt", l = {59}, m = "invokeSuspend")
    /* renamed from: com.unity3d.services.ads.offerwall.OfferwallAdapterBridge$showAd$1, reason: invalid class name */
    public static final class AnonymousClass1 extends lt2 implements bn0 {
        final /* synthetic */ String $placementName;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, r10 r10Var) {
            super(2, r10Var);
            this.$placementName = str;
        }

        @Override // defpackage.ok
        public final r10 create(Object obj, r10 r10Var) {
            return OfferwallAdapterBridge.this.new AnonymousClass1(this.$placementName, r10Var);
        }

        @Override // defpackage.bn0
        public final Object invoke(o20 o20Var, r10 r10Var) {
            return ((AnonymousClass1) create(o20Var, r10Var)).invokeSuspend(j03.a);
        }

        @Override // defpackage.ok
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objF = xz0.f();
            int i = this.label;
            if (i == 0) {
                n32.b(obj);
                kg1 kg1Var = OfferwallAdapterBridge.this._offerwallEventFlow;
                OfferwallEventData offerwallEventData = new OfferwallEventData(OfferwallEvent.SHOW_FAILED, this.$placementName, null, null, 12, null);
                this.label = 1;
                if (kg1Var.emit(offerwallEventData, this) == objF) {
                    return objF;
                }
            } else {
                if (i != 1) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                n32.b(obj);
            }
            return j03.a;
        }
    }

    public OfferwallAdapterBridge(o20 o20Var, String str) {
        o20Var.getClass();
        str.getClass();
        this.scope = o20Var;
        this.tapjoyClassName = str;
        kg1 kg1VarB = hk2.b(0, 0, null, 7, null);
        this._offerwallEventFlow = kg1VarB;
        this.offerwallEventFlow = rh0.a(kg1VarB);
        this.placementsMap = new HashMap<>();
        this.tapjoyClass$delegate = i81.a(new lm0() { // from class: vl1
            @Override // defpackage.lm0
            public final Object invoke() {
                return OfferwallAdapterBridge.c(this.a);
            }
        });
        this.cachedVersion$delegate = i81.a(new lm0() { // from class: wl1
            @Override // defpackage.lm0
            public final Object invoke() {
                return OfferwallAdapterBridge.b(this.a);
            }
        });
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    public static Object a(OfferwallAdapterBridge offerwallAdapterBridge, Object obj, Method method, Object[] objArr) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        String name = method.getName();
        if (name != null) {
            switch (name.hashCode()) {
                case -1508301783:
                    if (name.equals("onContentReady")) {
                        Object obj2 = objArr[0];
                        obj2.getClass();
                        String placementName = offerwallAdapterBridge.getPlacementName(obj2);
                        DeviceLog.debug("Placement content ready: " + placementName);
                        bo.d(offerwallAdapterBridge.scope, null, null, new OfferwallAdapterBridge$tapjoyPlacementListener$1$3(offerwallAdapterBridge, placementName, null), 3, null);
                        break;
                    }
                    break;
                case -1482787952:
                    if (name.equals("onContentDismiss")) {
                        Object obj3 = objArr[0];
                        obj3.getClass();
                        String placementName2 = offerwallAdapterBridge.getPlacementName(obj3);
                        DeviceLog.debug("Placement content dismissed: " + placementName2);
                        bo.d(offerwallAdapterBridge.scope, null, null, new OfferwallAdapterBridge$tapjoyPlacementListener$1$5(offerwallAdapterBridge, placementName2, null), 3, null);
                        return null;
                    }
                    break;
                case 89925559:
                    if (name.equals("onContentShow")) {
                        Object obj4 = objArr[0];
                        obj4.getClass();
                        String placementName3 = offerwallAdapterBridge.getPlacementName(obj4);
                        DeviceLog.debug("Placement content shown: " + placementName3);
                        bo.d(offerwallAdapterBridge.scope, null, null, new OfferwallAdapterBridge$tapjoyPlacementListener$1$4(offerwallAdapterBridge, placementName3, null), 3, null);
                        return null;
                    }
                    break;
                case 1356881459:
                    if (name.equals("onRequestSuccess")) {
                        Object obj5 = objArr[0];
                        obj5.getClass();
                        String placementName4 = offerwallAdapterBridge.getPlacementName(obj5);
                        Boolean bool = (Boolean) obj5.getClass().getDeclaredMethod("isContentAvailable", null).invoke(obj5, null);
                        boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
                        DeviceLog.debug("Placement request succeeded: " + placementName4 + " - isContentAvailable: " + zBooleanValue);
                        bo.d(offerwallAdapterBridge.scope, null, null, new OfferwallAdapterBridge$tapjoyPlacementListener$1$1(zBooleanValue, offerwallAdapterBridge, placementName4, null), 3, null);
                        return null;
                    }
                    break;
                case 2137477050:
                    if (name.equals("onRequestFailure")) {
                        Object obj6 = objArr[0];
                        obj6.getClass();
                        String placementName5 = offerwallAdapterBridge.getPlacementName(obj6);
                        offerwallAdapterBridge.placementsMap.remove(placementName5 == null ? "" : placementName5);
                        Object obj7 = objArr[1];
                        DeviceLog.error("Placement request failed: " + placementName5 + " - errorCode: " + ((Integer) obj7.getClass().getField("code").get(obj7)) + ", errorMessage: " + ((String) obj7.getClass().getField("message").get(obj7)));
                        bo.d(offerwallAdapterBridge.scope, null, null, new OfferwallAdapterBridge$tapjoyPlacementListener$1$2(offerwallAdapterBridge, placementName5, null), 3, null);
                        return null;
                    }
                    break;
            }
        }
        return null;
    }

    public static String b(OfferwallAdapterBridge offerwallAdapterBridge) {
        Object objB;
        Method declaredMethod;
        try {
            l32.a aVar = l32.b;
            Class<?> tapjoyClass = offerwallAdapterBridge.getTapjoyClass();
            objB = l32.b((String) ((tapjoyClass == null || (declaredMethod = tapjoyClass.getDeclaredMethod("getVersion", null)) == null) ? null : declaredMethod.invoke(null, null)));
        } catch (Throwable th) {
            l32.a aVar2 = l32.b;
            objB = l32.b(n32.a(th));
        }
        String str = (String) (l32.g(objB) ? null : objB);
        return str == null ? UNKNOWN_VERSION : str;
    }

    public static Class c(OfferwallAdapterBridge offerwallAdapterBridge) {
        Object objB;
        try {
            l32.a aVar = l32.b;
            objB = l32.b(Class.forName(offerwallAdapterBridge.tapjoyClassName));
        } catch (Throwable th) {
            l32.a aVar2 = l32.b;
            objB = l32.b(n32.a(th));
        }
        if (l32.g(objB)) {
            objB = null;
        }
        return (Class) objB;
    }

    private final String getCachedVersion() {
        return (String) this.cachedVersion$delegate.getValue();
    }

    private final Object getPlacement(String str) {
        return Class.forName(this.tapjoyClassName).getDeclaredMethod("getPlacement", String.class, Class.forName("com.tapjoy.TJPlacementListener")).invoke(null, str, Proxy.newProxyInstance(Class.forName("com.tapjoy.TJPlacementListener").getClassLoader(), new Class[]{Class.forName("com.tapjoy.TJPlacementListener")}, tapjoyPlacementListener()));
    }

    private final String getPlacementName(Object obj) {
        return (String) obj.getClass().getDeclaredMethod("getName", null).invoke(obj, null);
    }

    private final Class<?> getTapjoyClass() {
        return (Class) this.tapjoyClass$delegate.getValue();
    }

    private final InvocationHandler tapjoyPlacementListener() {
        return new InvocationHandler() { // from class: xl1
            @Override // java.lang.reflect.InvocationHandler
            public final Object invoke(Object obj, Method method, Object[] objArr) {
                return OfferwallAdapterBridge.a(this.a, obj, method, objArr);
            }
        };
    }

    public final fk2 getOfferwallEventFlow() {
        return this.offerwallEventFlow;
    }

    public final String getVersion() {
        return getCachedVersion();
    }

    public final boolean isAdReady(String str) {
        str.getClass();
        Object placement = getPlacement(str);
        Method declaredMethod = placement != null ? placement.getClass().getDeclaredMethod("isContentReady", null) : null;
        Boolean bool = (Boolean) (declaredMethod != null ? declaredMethod.invoke(placement, null) : null);
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public final boolean isConnected() {
        Object objB;
        Method declaredMethod;
        try {
            l32.a aVar = l32.b;
            Class<?> tapjoyClass = getTapjoyClass();
            objB = l32.b((Boolean) ((tapjoyClass == null || (declaredMethod = tapjoyClass.getDeclaredMethod("isConnected", null)) == null) ? null : declaredMethod.invoke(null, null)));
        } catch (Throwable th) {
            l32.a aVar2 = l32.b;
            objB = l32.b(n32.a(th));
        }
        Boolean bool = (Boolean) (l32.g(objB) ? null : objB);
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public final void loadAd(String str) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        str.getClass();
        Object placement = getPlacement(str);
        this.placementsMap.put(str, placement);
        Method declaredMethod = placement != null ? placement.getClass().getDeclaredMethod("requestContent", null) : null;
        if (declaredMethod != null) {
            declaredMethod.invoke(placement, null);
        }
    }

    public final void showAd(String str) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        str.getClass();
        Object obj = this.placementsMap.get(str);
        Method declaredMethod = obj != null ? obj.getClass().getDeclaredMethod("isContentAvailable", null) : null;
        Boolean bool = (Boolean) (declaredMethod != null ? declaredMethod.invoke(obj, null) : null);
        if (bool != null ? bool.booleanValue() : false) {
            Method declaredMethod2 = obj != null ? obj.getClass().getDeclaredMethod("showContent", null) : null;
            if (declaredMethod2 != null) {
                declaredMethod2.invoke(obj, null);
            }
        } else {
            bo.d(this.scope, null, null, new AnonymousClass1(str, null), 3, null);
        }
        this.placementsMap.remove(str);
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class Companion {
        public /* synthetic */ Companion(d50 d50Var) {
            this();
        }

        private Companion() {
        }
    }

    public /* synthetic */ OfferwallAdapterBridge(o20 o20Var, String str, int i, d50 d50Var) {
        this(o20Var, (i & 2) != 0 ? TAPJOY_CLASS_NAME : str);
    }
}
