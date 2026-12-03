package com.fyber.inneractive.sdk.flow.nativead;

import android.net.Uri;
import android.text.TextUtils;
import com.fyber.inneractive.sdk.config.x0;
import com.fyber.inneractive.sdk.external.InneractiveAdRequest;
import com.fyber.inneractive.sdk.external.InneractiveErrorCode;
import com.fyber.inneractive.sdk.external.InneractiveInfrastructureError;
import com.fyber.inneractive.sdk.external.NativeAdContent;
import com.fyber.inneractive.sdk.flow.v0;
import com.fyber.inneractive.sdk.flow.y0;
import com.fyber.inneractive.sdk.util.IAlog;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class f implements com.fyber.inneractive.sdk.flow.nativead.mainasset.c {
    public static final String m = IAlog.a(f.class);
    public static final Object n = new Object();
    public final com.fyber.inneractive.sdk.response.nativead.i c;
    public v0 e;
    public d f;
    public final InneractiveAdRequest h;
    public final com.fyber.inneractive.sdk.config.global.r i;
    public final String j;
    public final com.fyber.inneractive.sdk.response.nativead.j k;
    public final CopyOnWriteArrayList a = new CopyOnWriteArrayList();
    public final AtomicBoolean b = new AtomicBoolean(false);
    public final ArrayList d = new ArrayList();
    public final AtomicBoolean g = new AtomicBoolean(false);
    public final e l = new e(this);

    public f(com.fyber.inneractive.sdk.config.global.r rVar, InneractiveAdRequest inneractiveAdRequest, com.fyber.inneractive.sdk.response.nativead.j jVar, com.fyber.inneractive.sdk.response.nativead.i iVar, d dVar, String str) {
        this.i = rVar;
        this.k = jVar;
        this.h = inneractiveAdRequest;
        this.c = iVar;
        this.f = dVar;
        this.j = str;
    }

    /* JADX WARN: Code restructure failed: missing block: B:146:0x0252, code lost:
    
        r9 = r19;
        r3 = r20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x0258, code lost:
    
        r11 = r11;
        r12 = r22;
        r8 = r24;
     */
    /* JADX WARN: Removed duplicated region for block: B:127:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0207  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a() throws NumberFormatException, IOException {
        boolean z;
        String str;
        String str2;
        int i;
        i iVar;
        ArrayList arrayList;
        String str3;
        float f;
        String strB;
        String strB2;
        synchronized (n) {
            try {
                if (!this.a.isEmpty()) {
                    Iterator it = this.a.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (((c) it.next()).a()) {
                                break;
                            }
                        } else if (this.b.get() || this.g.get()) {
                            break;
                        } else {
                            z = false;
                        }
                    }
                }
                z = true;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z) {
            return;
        }
        IAlog.c("%s : onResourceFinished", m);
        InneractiveAdRequest inneractiveAdRequest = this.h;
        x0 selectedUnitConfig = inneractiveAdRequest != null ? inneractiveAdRequest.getSelectedUnitConfig() : com.fyber.inneractive.sdk.config.a.a(this.k.m);
        com.fyber.inneractive.sdk.config.global.r rVar = this.i;
        HashMap map = new HashMap();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        com.fyber.inneractive.sdk.response.nativead.i iVar2 = this.c;
        String str4 = q.a;
        ArrayList arrayList4 = new ArrayList();
        if (q.a(iVar2.d) && (strB2 = q.b(iVar2.d)) != null) {
            arrayList4.add(strB2);
        }
        ArrayList arrayList5 = iVar2.e;
        if (arrayList5 != null) {
            ArrayList arrayList6 = new ArrayList();
            int size = arrayList5.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList5.get(i2);
                i2++;
                com.fyber.inneractive.sdk.response.nativead.g gVar = (com.fyber.inneractive.sdk.response.nativead.g) obj;
                if (gVar != null && gVar.a == 1 && gVar.b == 2) {
                    arrayList6.add(gVar.c);
                }
            }
            int size2 = arrayList6.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj2 = arrayList6.get(i3);
                i3++;
                String str5 = (String) obj2;
                if (q.a(str5) && (strB = q.b(str5)) != null) {
                    arrayList4.add(strB);
                }
            }
        }
        arrayList3.addAll(arrayList4);
        ArrayList arrayList7 = new ArrayList();
        ArrayList arrayList8 = iVar2.c;
        if (arrayList8 != null && !arrayList8.isEmpty()) {
            arrayList7.addAll(iVar2.c);
        }
        ArrayList arrayList9 = iVar2.e;
        if (arrayList9 != null) {
            ArrayList arrayList10 = new ArrayList();
            int size3 = arrayList9.size();
            int i4 = 0;
            while (i4 < size3) {
                Object obj3 = arrayList9.get(i4);
                i4++;
                com.fyber.inneractive.sdk.response.nativead.g gVar2 = (com.fyber.inneractive.sdk.response.nativead.g) obj3;
                if (gVar2 != null && gVar2.a == 1 && gVar2.b == 1) {
                    arrayList10.add(gVar2.c);
                }
            }
            arrayList7.addAll(arrayList10);
        }
        arrayList2.addAll(arrayList7);
        v0 v0Var = this.e;
        ArrayList arrayList11 = this.d;
        com.fyber.inneractive.sdk.response.nativead.h hVar = this.c.b;
        i iVar3 = (hVar == null || (TextUtils.isEmpty(hVar.a) && TextUtils.isEmpty(hVar.c) && hVar.b.isEmpty())) ? null : new i(hVar.a, hVar.c, hVar.b);
        if (iVar3 != null) {
            map.put(NativeAdContent.ViewTag.ROOT, iVar3);
        }
        ArrayList arrayList12 = this.c.a;
        int size4 = arrayList12.size();
        Uri uri = null;
        String str6 = null;
        int i5 = 0;
        v0 v0Var2 = null;
        Float fA = null;
        Float f2 = null;
        Uri uri2 = null;
        String str7 = null;
        String str8 = null;
        while (i5 < size4) {
            Object obj4 = arrayList12.get(i5);
            int i6 = i5 + 1;
            v0 v0Var3 = v0Var;
            com.fyber.inneractive.sdk.response.nativead.f fVar = (com.fyber.inneractive.sdk.response.nativead.f) obj4;
            ArrayList arrayList13 = arrayList12;
            com.fyber.inneractive.sdk.response.nativead.h hVar2 = fVar.f;
            if (hVar2 == null || (TextUtils.isEmpty(hVar2.a) && TextUtils.isEmpty(hVar2.c) && hVar2.b.isEmpty())) {
                i = size4;
                iVar = null;
            } else {
                i = size4;
                iVar = new i(hVar2.a, hVar2.c, hVar2.b);
            }
            com.fyber.inneractive.sdk.response.nativead.d dVar = fVar.b;
            if (dVar == null || TextUtils.isEmpty(dVar.a)) {
                com.fyber.inneractive.sdk.response.nativead.b bVar = fVar.e;
                if (bVar == null || TextUtils.isEmpty(bVar.a)) {
                    int size5 = arrayList11.size();
                    int i7 = 0;
                    while (true) {
                        if (i7 < size5) {
                            Object obj5 = arrayList11.get(i7);
                            i7++;
                            g gVar3 = (g) obj5;
                            if (gVar3 != null) {
                                int i8 = size5;
                                int i9 = gVar3.a;
                                arrayList = arrayList11;
                                if (i9 == fVar.a) {
                                    if (i9 == 2) {
                                        uri = gVar3.b;
                                        fA = com.fyber.inneractive.sdk.util.u.a(uri);
                                        if (iVar != null) {
                                            map.put(NativeAdContent.ViewTag.MEDIA_VIEW, iVar);
                                        }
                                    } else if (i9 == 4) {
                                        Uri uri3 = gVar3.b;
                                        if (iVar != null) {
                                            map.put(NativeAdContent.ViewTag.AD_ICON, iVar);
                                        }
                                        uri2 = uri3;
                                        arrayList12 = arrayList13;
                                        v0Var = v0Var3;
                                        i5 = i6;
                                        size4 = i;
                                        arrayList11 = arrayList;
                                    }
                                }
                                size5 = i8;
                                arrayList11 = arrayList;
                            }
                        } else {
                            arrayList = arrayList11;
                            com.fyber.inneractive.sdk.response.nativead.e eVar = fVar.c;
                            if (eVar == null || TextUtils.isEmpty(eVar.a) || v0Var3 == null) {
                                IAlog.c("%s : handleAsset failed: %d: ", m, Integer.valueOf(fVar.a));
                            } else {
                                if (iVar != null) {
                                    map.put(NativeAdContent.ViewTag.MEDIA_VIEW, iVar);
                                }
                                arrayList12 = arrayList13;
                                v0Var = v0Var3;
                                v0Var2 = v0Var;
                            }
                        }
                    }
                } else {
                    String str9 = fVar.e.a;
                    int i10 = fVar.a;
                    if (i10 == 5) {
                        str3 = NativeAdContent.ViewTag.AD_DESCRIPTION;
                        str7 = str9;
                    } else if (i10 != 6) {
                        if (i10 != 7) {
                            str3 = null;
                        } else {
                            str3 = NativeAdContent.ViewTag.CTA;
                            str6 = str9;
                        }
                    } else if (TextUtils.isEmpty(str9)) {
                        f = -1.0f;
                        if (f < 0.0f) {
                        }
                    } else {
                        try {
                            f = Float.parseFloat(str9);
                        } catch (NumberFormatException unused) {
                        }
                        if (f < 0.0f) {
                            Float fValueOf = Float.valueOf(f);
                            str3 = NativeAdContent.ViewTag.RATING;
                            f2 = fValueOf;
                        }
                    }
                    if (!TextUtils.isEmpty(str3)) {
                        map.put(str3, iVar);
                    }
                    arrayList12 = arrayList13;
                    v0Var = v0Var3;
                    i5 = i6;
                    size4 = i;
                }
            } else {
                String str10 = fVar.b.a;
                if (iVar != null) {
                    map.put(NativeAdContent.ViewTag.AD_TITLE, iVar);
                }
                str8 = str10;
                arrayList12 = arrayList13;
                v0Var = v0Var3;
                i5 = i6;
                size4 = i;
            }
        }
        y0 y0Var = new y0(selectedUnitConfig, rVar);
        y0Var.h = str8;
        y0Var.i = str7;
        y0Var.j = str6;
        y0Var.k = null;
        y0Var.l = null;
        y0Var.m = uri2;
        y0Var.n = uri;
        y0Var.p = f2;
        y0Var.q = fA;
        y0Var.t = v0Var2;
        y0Var.u.putAll(map);
        y0Var.v = new j((i) map.get(NativeAdContent.ViewTag.ROOT));
        y0Var.x.addAll(arrayList2);
        y0Var.y.addAll(arrayList3);
        map.clear();
        this.b.set(true);
        y0Var.b = this.k;
        d dVar2 = this.f;
        dVar2.c = y0Var;
        dVar2.k.a();
        InneractiveAdRequest inneractiveAdRequest2 = dVar2.a;
        if (inneractiveAdRequest2 != null) {
            str = inneractiveAdRequest2.b;
        } else {
            com.fyber.inneractive.sdk.response.e eVar2 = dVar2.b;
            str = (eVar2 == null || (str2 = eVar2.y) == null) ? null : str2;
        }
        com.fyber.inneractive.sdk.metrics.d.d.a(str).i();
        com.fyber.inneractive.sdk.interfaces.a aVar = dVar2.d;
        if (aVar != null) {
            aVar.a(dVar2.a);
        }
    }

    public final void a(InneractiveInfrastructureError inneractiveInfrastructureError, String str) throws JSONException {
        String strConcat;
        if (str != null) {
            strConcat = "Failed to load native main media with message ".concat(str);
        } else {
            strConcat = "Failed to load native main media";
        }
        IAlog.f("%sonMainAssetLoadFailed: %s", m, strConcat);
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            c cVar = (c) it.next();
            if (cVar.a()) {
                cVar.destroy();
            }
        }
        String strDescription = inneractiveInfrastructureError.description();
        if (this.g.compareAndSet(false, true)) {
            InneractiveInfrastructureError inneractiveInfrastructureError2 = new InneractiveInfrastructureError(InneractiveErrorCode.NATIVE_AD_FAILED_TO_LOAD, com.fyber.inneractive.sdk.flow.k.NATIVE_AD_EMPTY_CONTENT);
            inneractiveInfrastructureError2.setCause(new com.fyber.inneractive.sdk.flow.nativead.mainasset.a(strDescription));
            d dVar = this.f;
            dVar.getClass();
            com.fyber.inneractive.sdk.util.r.a.execute(new com.fyber.inneractive.sdk.flow.g(new com.fyber.inneractive.sdk.flow.h(dVar.b, dVar.a, "send_failed_native_creatives", dVar.g.b()), inneractiveInfrastructureError2));
            dVar.b(inneractiveInfrastructureError2);
        }
    }
}
