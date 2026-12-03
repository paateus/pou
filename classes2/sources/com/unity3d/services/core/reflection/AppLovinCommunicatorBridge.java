package com.unity3d.services.core.reflection;

import android.content.Context;
import defpackage.d50;
import defpackage.dc1;
import defpackage.xx2;
import java.lang.reflect.InvocationTargetException;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class AppLovinCommunicatorBridge extends GenericBridge {
    private static final String CLASS_NAME = "com.applovin.communicator.AppLovinCommunicator";
    public static final Companion Companion = new Companion(null);
    private static final String GET_INSTANCE = "getInstance";
    private static final String SUBSCRIBE = "subscribe";
    private static final String UNSUBSCRIBE = "unsubscribe";
    private final Context context;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppLovinCommunicatorBridge(Context context) {
        super(Companion.buildFunctionMap(), false);
        context.getClass();
        this.context = context;
    }

    private final Object getCommunicatorInstance() {
        return callNonVoidMethod("getInstance", null, this.context);
    }

    @Override // com.unity3d.services.core.reflection.GenericBridge
    public String getClassName() {
        return CLASS_NAME;
    }

    public final Object subscribe(CommunicatorSubscriberProxy communicatorSubscriberProxy, String str) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        communicatorSubscriberProxy.getClass();
        str.getClass();
        Object communicatorInstance = getCommunicatorInstance();
        if (communicatorInstance == null) {
            return null;
        }
        try {
            Object proxyInstance = communicatorSubscriberProxy.getProxyInstance();
            callVoidMethod(SUBSCRIBE, communicatorInstance, proxyInstance, str);
            return proxyInstance;
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }

    public final void unsubscribe(Object obj, String str) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        obj.getClass();
        str.getClass();
        Object communicatorInstance = getCommunicatorInstance();
        if (communicatorInstance == null) {
            return;
        }
        callVoidMethod(UNSUBSCRIBE, communicatorInstance, obj, str);
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class Companion {
        public /* synthetic */ Companion(d50 d50Var) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Map<String, Class<?>[]> buildFunctionMap() throws ClassNotFoundException {
            Map<String, Class<?>[]> mapN = dc1.n(xx2.a("getInstance", new Class[]{Context.class}));
            try {
                Class<?> cls = Class.forName("com.applovin.communicator.AppLovinCommunicatorSubscriber");
                mapN.put(AppLovinCommunicatorBridge.SUBSCRIBE, new Class[]{cls, String.class});
                mapN.put(AppLovinCommunicatorBridge.UNSUBSCRIBE, new Class[]{cls, String.class});
            } catch (ClassNotFoundException unused) {
            }
            return mapN;
        }

        private Companion() {
        }
    }
}
