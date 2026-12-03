package com.fyber.inneractive.sdk.config;

import android.text.TextUtils;
import com.fyber.inneractive.sdk.config.enums.Orientation;
import com.fyber.inneractive.sdk.config.enums.Skip;
import com.fyber.inneractive.sdk.config.enums.TapAction;
import com.fyber.inneractive.sdk.config.enums.UnitDisplayType;
import com.fyber.inneractive.sdk.config.enums.Vendor;
import com.fyber.inneractive.sdk.external.InvalidAppIdException;
import com.fyber.inneractive.sdk.util.IAlog;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import org.json.JSONObject;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class f implements com.fyber.inneractive.sdk.cache.a {
    public boolean a = false;

    /* JADX WARN: Multi-variable type inference failed */
    public static m0 a(com.fyber.inneractive.sdk.config.remote.e eVar) {
        boolean z;
        m0 m0Var;
        Iterator it;
        HashMap map;
        String str;
        HashMap map2;
        v0 v0Var;
        ArrayList arrayList;
        UnitDisplayType unitDisplayType;
        Integer num;
        Boolean bool;
        UnitDisplayType unitDisplayType2;
        String strB;
        com.fyber.inneractive.sdk.config.remote.e eVar2 = eVar;
        char c = 1;
        int i = 0;
        m0 m0Var2 = new m0();
        m0Var2.c = eVar2.c;
        com.fyber.inneractive.sdk.config.remote.a aVar = eVar2.a;
        m0Var2.b = aVar.b;
        m0Var2.a = aVar.a;
        Iterator it2 = eVar2.b.iterator();
        while (it2.hasNext()) {
            com.fyber.inneractive.sdk.config.remote.h hVar = (com.fyber.inneractive.sdk.config.remote.h) it2.next();
            HashMap map3 = m0Var2.d;
            String str2 = hVar.a;
            com.fyber.inneractive.sdk.config.remote.a aVar2 = eVar2.a;
            HashMap map4 = m0Var2.e;
            o0 o0Var = m0Var2.f;
            v0 v0Var2 = new v0();
            int i2 = 2;
            int i3 = i;
            com.fyber.inneractive.sdk.config.remote.c[] cVarArr = new com.fyber.inneractive.sdk.config.remote.c[2];
            cVarArr[i3] = aVar2;
            cVarArr[c] = hVar;
            int i4 = i3;
            while (true) {
                if (i4 >= i2) {
                    z = 1;
                    break;
                }
                com.fyber.inneractive.sdk.config.remote.c cVar = cVarArr[i4];
                if (cVar != null && (strB = cVar.b()) != null && strB.equals("false")) {
                    z = i3;
                    break;
                }
                i4++;
                i2 = 2;
            }
            v0Var2.b = z;
            Iterator it3 = hVar.g.iterator();
            while (it3.hasNext()) {
                com.fyber.inneractive.sdk.config.remote.i iVar = (com.fyber.inneractive.sdk.config.remote.i) it3.next();
                w0 w0Var = new w0();
                String str3 = iVar.a;
                if (str3 != null) {
                    Iterator it4 = it3;
                    String str4 = iVar.b;
                    if (str4 == null) {
                        it3 = it4;
                    } else {
                        w0Var.a = str3;
                        w0Var.b = str4;
                        com.fyber.inneractive.sdk.config.remote.b bVar = iVar.c;
                        if (bVar != null) {
                            com.fyber.inneractive.sdk.config.remote.b bVar2 = hVar.c;
                            m0Var = m0Var2;
                            com.fyber.inneractive.sdk.config.remote.b bVar3 = aVar2.e;
                            it = it2;
                            q0 q0Var = new q0();
                            map = map3;
                            UnitDisplayType unitDisplayType3 = bVar.a;
                            str = str2;
                            if (unitDisplayType3 == UnitDisplayType.BANNER || unitDisplayType3 == UnitDisplayType.MRECT || unitDisplayType3.isFullscreenUnit()) {
                                q0Var.b = bVar.a;
                                Integer num2 = bVar.c;
                                Integer num3 = bVar2 != null ? bVar2.c : null;
                                if (bVar3 != null) {
                                    map2 = map4;
                                    num = bVar3.c;
                                } else {
                                    map2 = map4;
                                    num = null;
                                }
                                Integer num4 = (Integer) a((Object) null, num2, num3, num);
                                if (num4 != null && num4.intValue() >= 5 && num4.intValue() <= 60) {
                                    q0Var.a = num4;
                                }
                                Boolean bool2 = Boolean.TRUE;
                                Boolean bool3 = bVar.b;
                                Boolean bool4 = bVar2 != null ? bVar2.b : null;
                                if (bVar3 != null) {
                                    v0Var = v0Var2;
                                    bool = bVar3.b;
                                } else {
                                    v0Var = v0Var2;
                                    bool = null;
                                }
                                Boolean bool5 = (Boolean) a(bool2, bool3, bool4, bool);
                                bool5.getClass();
                                q0Var.c = bool5;
                                Integer num5 = (Integer) a((Object) null, bVar.d, bVar2 != null ? bVar2.d : null, bVar3 != null ? bVar3.d : null);
                                if (num5 != null && num5.intValue() >= 5 && num5.intValue() <= 60) {
                                    q0Var.d = num5;
                                }
                                if (q0Var.d == null && !q0Var.c.booleanValue() && ((unitDisplayType2 = bVar.a) == UnitDisplayType.INTERSTITIAL || unitDisplayType2 == UnitDisplayType.REWARDED)) {
                                    q0Var.c = bool2;
                                }
                                w0Var.c = q0Var;
                            } else {
                                it3 = it4;
                                m0Var2 = m0Var;
                                it2 = it;
                                map3 = map;
                                str2 = str;
                            }
                        } else {
                            m0Var = m0Var2;
                            it = it2;
                            map = map3;
                            str = str2;
                            map2 = map4;
                            v0Var = v0Var2;
                        }
                        com.fyber.inneractive.sdk.config.remote.j jVar = iVar.f;
                        if (jVar != null || iVar.e != null) {
                            if (jVar != null) {
                                UnitDisplayType unitDisplayType4 = jVar.j;
                                UnitDisplayType unitDisplayType5 = UnitDisplayType.REWARDED;
                                if (unitDisplayType4 == unitDisplayType5 && iVar.c == null) {
                                    q0 q0Var2 = new q0();
                                    w0Var.c = q0Var2;
                                    q0Var2.c = Boolean.FALSE;
                                    q0Var2.d = -1;
                                    q0 q0Var3 = w0Var.c;
                                    q0Var3.b = unitDisplayType5;
                                    q0Var3.a = -1;
                                }
                            }
                            y0 y0Var = new y0();
                            com.fyber.inneractive.sdk.config.remote.j jVar2 = iVar.f;
                            com.fyber.inneractive.sdk.config.remote.j jVar3 = hVar.e;
                            com.fyber.inneractive.sdk.config.remote.j jVar4 = aVar2.d;
                            if (jVar2 != null && ((unitDisplayType = jVar2.j) == UnitDisplayType.LANDSCAPE || unitDisplayType == UnitDisplayType.SQUARE || unitDisplayType == UnitDisplayType.INTERSTITIAL || unitDisplayType == UnitDisplayType.VERTICAL || unitDisplayType == UnitDisplayType.REWARDED || unitDisplayType == UnitDisplayType.MRECT)) {
                                y0Var.j = unitDisplayType;
                            } else if (iVar.e != null) {
                                y0Var.j = UnitDisplayType.NATIVE;
                                w0Var.e = new u0();
                            } else {
                                it3 = it4;
                                m0Var2 = m0Var;
                                it2 = it;
                                map3 = map;
                                str2 = str;
                                map4 = map2;
                                v0Var2 = v0Var;
                            }
                            Object objA = a((Object) null, jVar2 != null ? jVar2.a : null, jVar3 != null ? jVar3.a : null, jVar4 != null ? jVar4.a : null);
                            if (objA != null) {
                                y0Var.a = (Boolean) objA;
                                y0Var.b = (Integer) a((Object) 5000, jVar2 != null ? jVar2.b : null, jVar3 != null ? jVar3.b : null, jVar4 != null ? jVar4.b : null);
                                Integer num6 = (Integer) a((Object) 0, jVar2 != null ? jVar2.c : null, jVar3 != null ? jVar3.c : null, jVar4 != null ? jVar4.c : null);
                                y0Var.c = Integer.valueOf(num6.intValue() < 0 ? i3 : num6.intValue());
                                y0Var.d = (Boolean) a(Boolean.TRUE, jVar2 != null ? jVar2.e : null, jVar3 != null ? jVar3.e : null, jVar4 != null ? jVar4.e : null);
                                y0Var.e = (Orientation) a(Orientation.USER, jVar2 != null ? jVar2.g : null, jVar3 != null ? jVar3.g : null, jVar4 != null ? jVar4.g : null);
                                Integer num7 = (Integer) a((Object) 0, jVar2 != null ? jVar2.i : null, jVar3 != null ? jVar3.i : null, jVar4 != null ? jVar4.i : null);
                                y0Var.f = Integer.valueOf(num7.intValue() < 0 ? i3 : num7.intValue());
                                Integer num8 = (Integer) a((Object) 2048, jVar2 != null ? jVar2.h : null, jVar3 != null ? jVar3.h : null, jVar4 != null ? jVar4.h : null);
                                if (num8.intValue() > y0Var.b.intValue()) {
                                    num8 = y0Var.b;
                                }
                                y0Var.g = num8;
                                y0Var.h = (Skip) a(Skip._0, jVar2 != null ? jVar2.d : null, jVar3 != null ? jVar3.d : null, jVar4 != null ? jVar4.d : null);
                                y0Var.i = (TapAction) a(TapAction.DO_NOTHING, jVar2 != null ? jVar2.f : null, jVar3 != null ? jVar3.f : null, jVar4 != null ? jVar4.f : null);
                                ArrayList arrayList2 = new ArrayList();
                                com.fyber.inneractive.sdk.config.remote.d[] dVarArr = new com.fyber.inneractive.sdk.config.remote.d[1];
                                dVarArr[i3] = iVar;
                                com.fyber.inneractive.sdk.config.remote.j jVarA = dVarArr[i3].a();
                                if (jVarA != null && (arrayList = jVarA.k) != null && arrayList.size() > 0) {
                                    arrayList2 = jVarA.k;
                                }
                                y0Var.k = arrayList2;
                                w0Var.f = y0Var;
                            } else {
                                it3 = it4;
                                m0Var2 = m0Var;
                                it2 = it;
                                map3 = map;
                                str2 = str;
                                map4 = map2;
                                v0Var2 = v0Var;
                            }
                        }
                        t0 t0Var = new t0();
                        HashSet hashSet = new HashSet();
                        com.fyber.inneractive.sdk.config.remote.f fVar = iVar.d;
                        Set set = fVar != null ? fVar.a : null;
                        com.fyber.inneractive.sdk.config.remote.f fVar2 = hVar.d;
                        Set set2 = fVar2 != null ? fVar2.a : null;
                        com.fyber.inneractive.sdk.config.remote.f fVar3 = aVar2.c;
                        t0Var.a = (Set) a(hashSet, set, set2, fVar3 != null ? fVar3.a : null);
                        w0Var.d = t0Var;
                        z0 z0Var = new z0();
                        com.fyber.inneractive.sdk.config.remote.k kVar = iVar.g;
                        com.fyber.inneractive.sdk.config.remote.k kVar2 = hVar.f;
                        com.fyber.inneractive.sdk.config.remote.k kVar3 = aVar2.f;
                        Integer num9 = (Integer) a((Object) 1, kVar != null ? kVar.a : null, kVar2 != null ? kVar2.a : null, kVar3 != null ? kVar3.a : null);
                        if (num9.intValue() > 0 || num9.intValue() <= 100) {
                            z0Var.a = num9;
                        } else {
                            z0Var.a = 1;
                        }
                        Integer num10 = (Integer) a((Object) 0, kVar != null ? kVar.b : null, kVar2 != null ? kVar2.b : null, kVar3 != null ? kVar3.b : null);
                        if (num10.intValue() >= 0 || num10.intValue() <= 100) {
                            z0Var.b = num10;
                        } else {
                            z0Var.b = 0;
                        }
                        Set<Vendor> set3 = (Set) a(new HashSet(), kVar != null ? kVar.c : null, kVar2 != null ? kVar2.c : null, kVar3 != null ? kVar3.c : null);
                        z0Var.c = set3;
                        w0Var.g = z0Var;
                        if (o0Var != null && set3 != null) {
                            for (Vendor vendor : set3) {
                                if (vendor != null && !o0Var.a.contains(vendor)) {
                                    o0Var.a.add(vendor);
                                }
                            }
                        }
                        v0 v0Var3 = v0Var;
                        v0Var3.a.add(w0Var);
                        HashMap map5 = map2;
                        map5.put(w0Var.a, w0Var);
                        v0Var2 = v0Var3;
                        map4 = map5;
                        it3 = it4;
                        m0Var2 = m0Var;
                        it2 = it;
                        map3 = map;
                        str2 = str;
                    }
                }
            }
            map3.put(str2, v0Var2);
            eVar2 = eVar;
            c = 1;
            i = i3;
            it2 = it2;
        }
        return m0Var2;
    }

    @Override // com.fyber.inneractive.sdk.cache.a
    public final String b() {
        return "IALastModifiedFromHeader";
    }

    @Override // com.fyber.inneractive.sdk.cache.a
    public final String c() {
        return "inneractive.config";
    }

    @Override // com.fyber.inneractive.sdk.cache.a
    public final boolean d() {
        String string = com.fyber.inneractive.sdk.util.o.a.getSharedPreferences("IAConfigurationPreferences", 0).getString("cached.config.appid", null);
        return string != null && string.equalsIgnoreCase(IAConfigManager.Q.c);
    }

    @Override // com.fyber.inneractive.sdk.cache.a
    public final void a(Object obj) {
        m0 m0Var = (m0) obj;
        if (m0Var == null || m0Var.a == null) {
            return;
        }
        com.fyber.inneractive.sdk.util.o.a.getSharedPreferences("IAConfigurationPreferences", 0).edit().putString("cached.config.appid", m0Var.a).apply();
    }

    public final void a(String str, Throwable th) {
        String strSubstring;
        String name;
        String localizedMessage;
        if (this.a) {
            return;
        }
        this.a = true;
        if (!TextUtils.isEmpty(str)) {
            strSubstring = str.substring(0, str.length() > 501 ? 500 : str.length() - 1);
        } else {
            strSubstring = "Empty Json Data";
        }
        String str2 = strSubstring;
        if (th != null) {
            name = th.getClass().getName();
            localizedMessage = th.getLocalizedMessage();
        } else {
            name = "Bad remote configuration";
            localizedMessage = "Internal error";
        }
        String str3 = name;
        String str4 = IAConfigManager.Q.c;
        com.fyber.inneractive.sdk.network.w wVar = new com.fyber.inneractive.sdk.network.w(com.fyber.inneractive.sdk.network.t.FATAL_CONFIGURATION_ERROR);
        if (localizedMessage == null) {
            localizedMessage = "No message";
        }
        String str5 = localizedMessage;
        if (TextUtils.isEmpty(str4)) {
            str4 = "EMPTY_APP_ID";
        }
        wVar.a("exception", str3, "message", str5, "data", str2, "appId", str4).a((String) null);
    }

    @Override // com.fyber.inneractive.sdk.cache.a
    public final String a() {
        String str = IAConfigManager.Q.c;
        StringBuilder sb = new StringBuilder("https://");
        int i = n.a;
        String property = System.getProperty("ia.testEnvironmentConfiguration.baseConfigUrl");
        if (TextUtils.isEmpty(property)) {
            sb.append("cdn2.inner-active.mobi/ia-sdk-config/apps/");
        } else {
            sb.append(property);
        }
        sb.append(str);
        sb.append('/');
        sb.append(str);
        sb.append(".json");
        String string = sb.toString();
        IAlog.d("%s: %s", "APP_CONFIG_REQUEST", string);
        return string;
    }

    public static Object a(Object obj, Object... objArr) {
        for (Object obj2 : objArr) {
            if (obj2 != null) {
                return obj2;
            }
        }
        return obj;
    }

    @Override // com.fyber.inneractive.sdk.cache.a
    public final Object a(String str) {
        try {
            IAConfigManager iAConfigManager = IAConfigManager.Q;
            h hVar = iAConfigManager.E;
            if (hVar != null) {
                hVar.j();
            }
            com.fyber.inneractive.sdk.config.remote.e eVarA = com.fyber.inneractive.sdk.config.remote.e.a(new JSONObject(str));
            String str2 = iAConfigManager.c;
            if (eVarA != null && str2.equals(eVarA.a.a)) {
                return a(eVarA);
            }
            IAlog.b("internal error while parsing local configuration", new Object[0]);
            if (eVarA != null && !str2.equals(eVarA.a.a)) {
                throw new InvalidAppIdException();
            }
            a(str, (Throwable) null);
            return null;
        } catch (Throwable th) {
            a(str, th);
            IAlog.b("Exception Error while parsing local configuration", new Object[0]);
            throw th;
        }
    }
}
