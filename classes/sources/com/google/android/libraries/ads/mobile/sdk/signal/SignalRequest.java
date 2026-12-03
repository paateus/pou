package com.google.android.libraries.ads.mobile.sdk.signal;

import ads_mobile_sdk.x11;
import android.os.Bundle;
import com.google.android.libraries.ads.mobile.sdk.common.BaseRequest;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class SignalRequest extends BaseRequest {
    public final String m;
    public final x11 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00b0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public SignalRequest(String str, String str2, Set set, String str3, Map map, Bundle bundle, Set set2, Set set3, Map map2, String str4, String str5) {
        x11 x11Var;
        super(str2, set, str3, map, bundle, set2, set3, map2, str4, str5, 0L, false, 2048, null);
        str.getClass();
        set.getClass();
        map.getClass();
        bundle.getClass();
        set2.getClass();
        set3.getClass();
        map2.getClass();
        this.m = str;
        int iHashCode = str.hashCode();
        if (iHashCode != -376111084) {
            switch (iHashCode) {
                case 1743582862:
                    if (!str.equals("requester_type_0")) {
                        x11Var = x11.SCAR_REQUEST_TYPE_UNSPECIFIED;
                        break;
                    } else {
                        x11Var = x11.SCAR_REQUEST_TYPE_ADMOB;
                        break;
                    }
                case 1743582863:
                    if (str.equals("requester_type_1")) {
                        x11Var = x11.SCAR_REQUEST_TYPE_INBOUND_MEDIATION;
                        break;
                    }
                    break;
                case 1743582864:
                    if (str.equals("requester_type_2")) {
                        x11Var = x11.SCAR_REQUEST_TYPE_GBID;
                        break;
                    }
                    break;
                case 1743582865:
                    if (str.equals("requester_type_3")) {
                        x11Var = x11.SCAR_REQUEST_TYPE_GOLDENEYE;
                        break;
                    }
                    break;
                case 1743582866:
                    if (str.equals("requester_type_4")) {
                        x11Var = x11.SCAR_REQUEST_TYPE_YAVIN;
                        break;
                    }
                    break;
                case 1743582867:
                    if (str.equals("requester_type_5")) {
                        x11Var = x11.SCAR_REQUEST_TYPE_UNITY;
                        break;
                    }
                    break;
                case 1743582868:
                    if (str.equals("requester_type_6")) {
                        x11Var = x11.SCAR_REQUEST_TYPE_PAW;
                        break;
                    }
                    break;
                case 1743582869:
                    if (str.equals("requester_type_7")) {
                        x11Var = x11.SCAR_REQUEST_TYPE_GUILDER;
                        break;
                    }
                    break;
            }
        } else if (str.equals("signal_type_ad_manager_s2s")) {
            x11Var = x11.SCAR_REQUEST_TYPE_GAM_S2S;
        }
        this.n = x11Var;
    }

    public final x11 D() {
        return this.n;
    }

    public final String E() {
        return this.m;
    }
}
