package com.fyber.inneractive.sdk.model.vast;

import android.text.TextUtils;
import com.fyber.inneractive.sdk.util.IAlog;
import com.fyber.inneractive.sdk.util.y1;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class g {
    public String a;
    public o e;
    public v g;
    public final ArrayList d = new ArrayList();
    public int f = 0;
    public final ArrayList h = new ArrayList(1);
    public final ArrayList b = new ArrayList();
    public final ArrayList c = new ArrayList();

    public final void a(Node node) {
        w wVar;
        Node nodeD = y1.d(node, "AdVerifications");
        if (nodeD != null) {
            ArrayList arrayListC = y1.c(nodeD, "Verification");
            int size = arrayListC.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayListC.get(i);
                i++;
                Node node2 = (Node) obj;
                com.fyber.inneractive.sdk.measurement.h hVar = null;
                if (node2 != null) {
                    com.fyber.inneractive.sdk.measurement.h hVar2 = new com.fyber.inneractive.sdk.measurement.h();
                    hVar2.e = y1.b(node2, "vendor");
                    Node nodeD2 = y1.d(node2, "JavaScriptResource");
                    if (nodeD2 != null) {
                        hVar2.g = true;
                        try {
                            hVar2.f = y1.a(nodeD2);
                            hVar2.b = y1.b(nodeD2, "apiFramework");
                            hVar2.a = new URL(hVar2.f);
                        } catch (MalformedURLException unused) {
                        }
                    }
                    Node nodeD3 = y1.d(node2, "TrackingEvents");
                    if (nodeD3 != null) {
                        ArrayList arrayListC2 = y1.c(nodeD3, "Tracking");
                        int size2 = arrayListC2.size();
                        int i2 = 0;
                        while (i2 < size2) {
                            Object obj2 = arrayListC2.get(i2);
                            i2++;
                            Node node3 = (Node) obj2;
                            if (node3 == null) {
                                wVar = null;
                            } else {
                                wVar = new w();
                                wVar.a = y1.b(node3, "event");
                                wVar.b = y1.a(node3);
                                wVar.c = y1.b(node3, "offset");
                            }
                            if (node3 != null && wVar.a.equalsIgnoreCase("verificationNotExecuted")) {
                                hVar2.a(x.EVENT_VERIFICATION_NOT_EXECUTED, wVar.b);
                            }
                        }
                    }
                    Node nodeD4 = y1.d(node2, "VerificationParameters");
                    if (nodeD4 != null) {
                        hVar2.d = y1.a(nodeD4);
                    }
                    hVar = hVar2;
                }
                if (hVar != null) {
                    IAlog.a("Verification Found - %s", hVar.toString());
                    this.d.add(hVar);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:167:0x046d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void b(Node node) throws NumberFormatException {
        int i;
        Node nodeD;
        NodeList childNodes;
        NodeList childNodes2;
        m mVar;
        ArrayList arrayList;
        int i2;
        int i3;
        h hVar;
        ArrayList arrayList2;
        String str;
        String str2;
        ArrayList arrayList3;
        w wVar;
        int i4;
        int i5;
        w wVar2;
        int i6;
        ArrayList arrayList4;
        r rVar;
        int i7;
        g gVar = this;
        Node nodeD2 = y1.d(node, "AdSystem");
        if (nodeD2 != null) {
            y1.b(nodeD2, "version");
            y1.a(nodeD2);
        }
        Node nodeD3 = y1.d(node, "Error");
        if (nodeD3 != null) {
            String strA = y1.a(nodeD3);
            if (!TextUtils.isEmpty(strA)) {
                gVar.a = strA;
            }
        }
        ArrayList arrayListC = y1.c(node, "Impression");
        int size = arrayListC.size();
        int i8 = 0;
        while (i8 < size) {
            Object obj = arrayListC.get(i8);
            i8++;
            String strA2 = y1.a((Node) obj);
            if (!TextUtils.isEmpty(strA2)) {
                gVar.b.add(strA2);
            }
        }
        Node nodeD4 = y1.d(node, "Creatives");
        if (nodeD4 != null) {
            ArrayList arrayListC2 = y1.c(nodeD4, "Creative");
            int size2 = arrayListC2.size();
            int i9 = 0;
            while (i9 < size2) {
                Object obj2 = arrayListC2.get(i9);
                int i10 = i9 + 1;
                Node node2 = (Node) obj2;
                if (node2 == null) {
                    arrayList = arrayListC2;
                    i2 = size2;
                    i3 = i10;
                    mVar = null;
                } else {
                    mVar = new m();
                    if (TextUtils.isEmpty(y1.b(node2, "AdID"))) {
                        y1.b(node2, "adId");
                    }
                    y1.b(node2, "id");
                    y1.a(node2, "sequence");
                    Node nodeD5 = y1.d(node2, "Linear");
                    String str3 = "height";
                    arrayList = arrayListC2;
                    String str4 = "width";
                    i2 = size2;
                    if (nodeD5 != null) {
                        q qVar = new q();
                        i3 = i10;
                        Node nodeD6 = y1.d(nodeD5, "MediaFiles");
                        if (nodeD6 != null) {
                            ArrayList arrayListC3 = y1.c(nodeD6, "MediaFile");
                            if (!arrayListC3.isEmpty()) {
                                qVar.a = new ArrayList();
                                int size3 = arrayListC3.size();
                                int i11 = 0;
                                while (i11 < size3) {
                                    Object obj3 = arrayListC3.get(i11);
                                    int i12 = i11 + 1;
                                    Node node3 = (Node) obj3;
                                    if (node3 == null) {
                                        arrayList4 = arrayListC3;
                                        i7 = size3;
                                        rVar = null;
                                    } else {
                                        arrayList4 = arrayListC3;
                                        rVar = new r();
                                        i7 = size3;
                                        rVar.a = y1.b(node3, "delivery");
                                        rVar.b = y1.a(node3, "width");
                                        rVar.c = y1.a(node3, "height");
                                        rVar.d = y1.b(node3, "type");
                                        y1.b(node3, "id");
                                        rVar.f = y1.b(node3, "apiFramework");
                                        rVar.e = y1.a(node3, "bitrate");
                                        String strB = y1.b(node3, "maintainAspectRatio");
                                        if (!TextUtils.isEmpty(strB)) {
                                            try {
                                                Boolean.valueOf(strB);
                                            } catch (Exception unused) {
                                            }
                                        }
                                        String strB2 = y1.b(node3, "scalable");
                                        if (!TextUtils.isEmpty(strB2)) {
                                            try {
                                                Boolean.valueOf(strB2);
                                            } catch (Exception unused2) {
                                            }
                                        }
                                        rVar.g = y1.a(node3);
                                    }
                                    if (rVar != null) {
                                        qVar.a.add(rVar);
                                    }
                                    arrayListC3 = arrayList4;
                                    i11 = i12;
                                    size3 = i7;
                                }
                            }
                        }
                        Node nodeD7 = y1.d(nodeD5, "VideoClicks");
                        if (nodeD7 != null) {
                            qVar.c = y1.a(y1.d(nodeD7, "ClickThrough"));
                            ArrayList arrayListC4 = y1.c(nodeD7, "ClickTracking");
                            if (!arrayListC4.isEmpty()) {
                                qVar.d = new ArrayList();
                                int size4 = arrayListC4.size();
                                int i13 = 0;
                                while (i13 < size4) {
                                    Object obj4 = arrayListC4.get(i13);
                                    i13++;
                                    ArrayList arrayList5 = arrayListC4;
                                    String strA3 = y1.a((Node) obj4);
                                    if (!TextUtils.isEmpty(strA3)) {
                                        qVar.d.add(strA3);
                                        size4 = size4;
                                    }
                                    arrayListC4 = arrayList5;
                                }
                            }
                        }
                        Node nodeD8 = y1.d(nodeD5, "TrackingEvents");
                        if (nodeD8 != null) {
                            ArrayList arrayListC5 = y1.c(nodeD8, "Tracking");
                            if (!arrayListC5.isEmpty()) {
                                qVar.b = new ArrayList();
                                int size5 = arrayListC5.size();
                                int i14 = 0;
                                while (i14 < size5) {
                                    Object obj5 = arrayListC5.get(i14);
                                    int i15 = i14 + 1;
                                    ArrayList arrayList6 = arrayListC5;
                                    Node node4 = (Node) obj5;
                                    if (node4 == null) {
                                        i5 = size5;
                                        i6 = i15;
                                        wVar2 = null;
                                    } else {
                                        i5 = size5;
                                        wVar2 = new w();
                                        i6 = i15;
                                        wVar2.a = y1.b(node4, "event");
                                        wVar2.b = y1.a(node4);
                                        wVar2.c = y1.b(node4, "offset");
                                    }
                                    if (wVar2 != null) {
                                        qVar.b.add(wVar2);
                                    }
                                    size5 = i5;
                                    arrayListC5 = arrayList6;
                                    i14 = i6;
                                }
                            }
                        }
                        Node nodeD9 = y1.d(nodeD5, "Duration");
                        if (nodeD9 != null) {
                            qVar.e = y1.a(nodeD9);
                        }
                        mVar.a = qVar;
                    } else {
                        i3 = i10;
                    }
                    Node nodeD10 = y1.d(node2, "CompanionAds");
                    if (nodeD10 != null) {
                        j jVar = new j();
                        String strB3 = y1.b(nodeD10, "required");
                        if (!"all".equalsIgnoreCase(strB3)) {
                            "none".equalsIgnoreCase(strB3);
                        }
                        ArrayList arrayListC6 = y1.c(nodeD10, "Companion");
                        jVar.a.clear();
                        int size6 = arrayListC6.size();
                        int i16 = 0;
                        while (i16 < size6) {
                            Object obj6 = arrayListC6.get(i16);
                            i16++;
                            Node node5 = (Node) obj6;
                            if (node5 == null) {
                                arrayList2 = arrayListC6;
                                str = str4;
                                str2 = str3;
                                hVar = null;
                            } else {
                                hVar = new h();
                                arrayList2 = arrayListC6;
                                hVar.a = y1.a(node5, str4);
                                hVar.b = y1.a(node5, str3);
                                hVar.c = y1.b(node5, "id");
                                y1.b(node5, "apiFramework");
                                y1.a(node5, "expandedWidth");
                                y1.a(node5, "expandedHeight");
                                Node nodeD11 = y1.d(node5, "StaticResource");
                                str = str4;
                                if (nodeD11 != null) {
                                    l lVar = new l();
                                    str2 = str3;
                                    lVar.a = y1.b(nodeD11, "creativeType");
                                    lVar.b = y1.a(nodeD11);
                                    hVar.d = lVar;
                                } else {
                                    str2 = str3;
                                }
                                Node nodeD12 = y1.d(node5, "HTMLResource");
                                if (nodeD12 != null) {
                                    hVar.f = y1.a(nodeD12);
                                }
                                Node nodeD13 = y1.d(node5, "IFrameResource");
                                if (nodeD13 != null) {
                                    hVar.e = y1.a(nodeD13);
                                }
                                Node nodeD14 = y1.d(node5, "CompanionClickThrough");
                                if (nodeD14 != null) {
                                    hVar.g = y1.a(nodeD14);
                                }
                                hVar.h.clear();
                                ArrayList arrayListC7 = y1.c(node5, "CompanionClickTracking");
                                if (arrayListC7.size() > 0) {
                                    int size7 = arrayListC7.size();
                                    int i17 = 0;
                                    while (i17 < size7) {
                                        Object obj7 = arrayListC7.get(i17);
                                        i17++;
                                        ArrayList arrayList7 = arrayListC7;
                                        String strA4 = y1.a((Node) obj7);
                                        if (!TextUtils.isEmpty(strA4)) {
                                            hVar.h.add(strA4);
                                            size7 = size7;
                                        }
                                        arrayListC7 = arrayList7;
                                    }
                                }
                                hVar.j.clear();
                                Node nodeD15 = y1.d(node5, "TrackingEvents");
                                if (nodeD15 != null) {
                                    ArrayList arrayListC8 = y1.c(nodeD15, "Tracking");
                                    if (!arrayListC8.isEmpty()) {
                                        int size8 = arrayListC8.size();
                                        int i18 = 0;
                                        while (i18 < size8) {
                                            Object obj8 = arrayListC8.get(i18);
                                            i18++;
                                            Node node6 = (Node) obj8;
                                            if (node6 == null) {
                                                arrayList3 = arrayListC8;
                                                i4 = size8;
                                                wVar = null;
                                            } else {
                                                arrayList3 = arrayListC8;
                                                wVar = new w();
                                                i4 = size8;
                                                wVar.a = y1.b(node6, "event");
                                                wVar.b = y1.a(node6);
                                                wVar.c = y1.b(node6, "offset");
                                            }
                                            if (wVar != null) {
                                                hVar.j.add(wVar);
                                            }
                                            arrayListC8 = arrayList3;
                                            size8 = i4;
                                        }
                                    }
                                }
                            }
                            if (hVar != null) {
                                jVar.a.add(hVar);
                            }
                            arrayListC6 = arrayList2;
                            str4 = str;
                            str3 = str2;
                        }
                        mVar.b = jVar;
                    }
                }
                gVar = this;
                if (mVar != null) {
                    gVar.c.add(mVar);
                }
                arrayListC2 = arrayList;
                size2 = i2;
                i9 = i3;
            }
        }
        Node nodeD16 = y1.d(node, "Extensions");
        if (nodeD16 != null) {
            ArrayList arrayListC9 = y1.c(nodeD16, "Extension");
            int size9 = arrayListC9.size();
            int i19 = 0;
            while (i19 < size9) {
                Object obj9 = arrayListC9.get(i19);
                i19++;
                Node node7 = (Node) obj9;
                if ("AdVerifications".equalsIgnoreCase(y1.b(node7, "type"))) {
                    gVar.a(node7);
                }
                if ("FMPCompanionAssets".equalsIgnoreCase(y1.b(node7, "type"))) {
                    IAlog.a("parseFMPCompanionAssetsTag", new Object[0]);
                    Node nodeD17 = y1.d(node7, "FMPCompanionAssets");
                    if (nodeD17 != null) {
                        o oVar = new o();
                        String strB4 = y1.b(nodeD17, "enableMultipleCompanions");
                        if ("false".equalsIgnoreCase(strB4) || "0".equals(strB4)) {
                            i = 0;
                            oVar.d = false;
                        } else {
                            i = 0;
                        }
                        Node nodeD18 = y1.d(nodeD17, "Name");
                        if (nodeD18 != null) {
                            oVar.a = y1.a(nodeD18);
                        }
                        Node nodeD19 = y1.d(nodeD17, "Description");
                        if (nodeD19 != null) {
                            y1.a(nodeD19);
                        }
                        oVar.b.clear();
                        Node nodeD20 = y1.d(nodeD17, "Icons");
                        if (nodeD20 != null) {
                            ArrayList arrayListC10 = y1.c(nodeD20, "Icon");
                            int size10 = arrayListC10.size();
                            int i20 = i;
                            while (i20 < size10) {
                                Object obj10 = arrayListC10.get(i20);
                                i20++;
                                oVar.b.add(y1.a((Node) obj10));
                            }
                        }
                        Node nodeD21 = y1.d(nodeD17, "Rating");
                        if (nodeD21 != null) {
                            try {
                                Float.parseFloat(y1.a(nodeD21));
                            } catch (Exception unused3) {
                            }
                        }
                        Node nodeD22 = y1.d(nodeD17, "Screenshots");
                        if (nodeD22 != null) {
                            oVar.c = new ArrayList();
                            ArrayList arrayListC11 = y1.c(nodeD22, "Screenshot");
                            int size11 = arrayListC11.size();
                            int i21 = i;
                            while (i21 < size11) {
                                Object obj11 = arrayListC11.get(i21);
                                i21++;
                                String strA5 = y1.a((Node) obj11);
                                if (!TextUtils.isEmpty(strA5)) {
                                    oVar.c.add(strA5);
                                }
                            }
                        }
                        gVar.e = oVar;
                    } else {
                        i = 0;
                    }
                }
                if ("DynamicVideoControlsURL".equalsIgnoreCase(y1.b(node7, "type"))) {
                    Node nodeD23 = y1.d(node7, "DynamicVideoControlsURL");
                    n nVar = new n();
                    if (nodeD23 != null) {
                        nVar.a = y1.a(nodeD23);
                    }
                    if (!TextUtils.isEmpty(nVar.a)) {
                        gVar.h.add(nVar);
                    }
                }
                if ("StorePromoAssets".equalsIgnoreCase(y1.b(node7, "type")) && (nodeD = y1.d(node7, "DTSPR")) != null) {
                    v vVar = new v();
                    Node nodeD24 = y1.d(nodeD, "DTSPNm");
                    if (nodeD24 != null) {
                        vVar.b = y1.a(nodeD24);
                    }
                    Node nodeD25 = y1.d(nodeD, "DTSPTUrl");
                    if (nodeD25 != null) {
                        vVar.c = y1.a(nodeD25);
                    }
                    Node nodeD26 = y1.d(nodeD, "DTSPPNm");
                    if (nodeD26 != null) {
                        vVar.i = y1.a(nodeD26);
                    }
                    Node nodeD27 = y1.d(nodeD, "DTSPIap");
                    if (nodeD27 != null) {
                        vVar.d = y1.a(nodeD27);
                    }
                    Node nodeD28 = y1.d(nodeD, "DTSPCads");
                    if (nodeD28 != null) {
                        vVar.e = y1.a(nodeD28);
                    }
                    Node nodeD29 = y1.d(nodeD, "DTSPMedia");
                    if (nodeD29 != null && (childNodes2 = nodeD29.getChildNodes()) != null && childNodes2.getLength() != 0) {
                        for (int i22 = i; i22 < childNodes2.getLength(); i22++) {
                            Node nodeItem = childNodes2.item(i22);
                            if (nodeItem != null) {
                                String nodeName = nodeItem.getNodeName();
                                String strA6 = y1.a(nodeItem);
                                if (!TextUtils.isEmpty(strA6)) {
                                    if ("DTSPScrn".equalsIgnoreCase(nodeName)) {
                                        vVar.f.add(strA6);
                                    } else if ("DTSPVid".equalsIgnoreCase(nodeName)) {
                                        vVar.g.add(strA6);
                                    } else if ("DTSPIcon".equalsIgnoreCase(nodeName)) {
                                        vVar.a = strA6;
                                    }
                                }
                            }
                        }
                    }
                    Node nodeD30 = y1.d(nodeD, "DTSPMetadata");
                    if (nodeD30 != null && (childNodes = nodeD30.getChildNodes()) != null && childNodes.getLength() != 0) {
                        String strA7 = null;
                        String strA8 = null;
                        String strA9 = null;
                        for (int i23 = i; i23 < childNodes.getLength(); i23++) {
                            Node nodeItem2 = childNodes.item(i23);
                            if (nodeItem2 != null) {
                                String nodeName2 = nodeItem2.getNodeName();
                                if ("DTSPLabel".equalsIgnoreCase(nodeName2)) {
                                    strA7 = y1.a(nodeItem2);
                                } else if ("DTSPRating".equalsIgnoreCase(nodeName2)) {
                                    strA8 = y1.a(nodeItem2);
                                } else if ("DTSPSize".equalsIgnoreCase(nodeName2)) {
                                    strA9 = y1.a(nodeItem2);
                                }
                            }
                        }
                        if (!TextUtils.isEmpty(strA7) && !TextUtils.isEmpty(strA8) && !TextUtils.isEmpty(strA9)) {
                            vVar.h = new com.fyber.inneractive.sdk.flow.promo.store.model.d(strA8, strA7, strA9);
                        }
                    }
                    gVar.g = vVar;
                }
            }
        }
        a(node);
    }
}
