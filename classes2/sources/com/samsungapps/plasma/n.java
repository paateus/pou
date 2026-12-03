package com.samsungapps.plasma;

import android.util.Xml;
import com.unity3d.ads.metadata.MediationMetaData;
import java.io.IOException;
import java.io.StringReader;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.HashMap;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;
import org.xmlpull.v1.XmlSerializer;

/* loaded from: /content/classes2.dex */
final class n {
    public static p a(String str) {
        p pVar;
        Exception e;
        ArrayList<HashMap<String, String>> arrayList = new ArrayList<>();
        StringReader stringReader = new StringReader(str);
        try {
            try {
                XmlPullParserFactory xmlPullParserFactoryNewInstance = XmlPullParserFactory.newInstance();
                xmlPullParserFactoryNewInstance.setNamespaceAware(false);
                XmlPullParser xmlPullParserNewPullParser = xmlPullParserFactoryNewInstance.newPullParser();
                xmlPullParserNewPullParser.setInput(stringReader);
                pVar = null;
                HashMap<String, String> map = null;
                String name = "";
                String attributeValue = name;
                String text = attributeValue;
                for (int eventType = xmlPullParserNewPullParser.getEventType(); eventType != 1; eventType = xmlPullParserNewPullParser.next()) {
                    if (eventType == 2) {
                        name = xmlPullParserNewPullParser.getName();
                        if (name.equals("SamsungProtocol")) {
                            pVar = new p();
                        } else if (name.equals("response")) {
                            if (pVar != null) {
                                pVar.b(k.c(xmlPullParserNewPullParser.getAttributeValue("", "id")));
                                pVar.a(xmlPullParserNewPullParser.getAttributeValue("", MediationMetaData.KEY_NAME));
                                pVar.a(k.c(xmlPullParserNewPullParser.getAttributeValue("", "transactionId")));
                                pVar.c(k.c(xmlPullParserNewPullParser.getAttributeValue("", "totalCount")));
                                pVar.d(k.c(xmlPullParserNewPullParser.getAttributeValue("", "startNum")));
                                pVar.e(k.c(xmlPullParserNewPullParser.getAttributeValue("", "endNum")));
                                pVar.f(k.c(xmlPullParserNewPullParser.getAttributeValue("", "returnCode")));
                            }
                        } else if (name.equals("errorString")) {
                            if (pVar != null) {
                                pVar.g(k.c(xmlPullParserNewPullParser.getAttributeValue("", "errorCode")));
                            }
                        } else if (name.equals("list")) {
                            map = new HashMap<>();
                        } else if (name.equals("value")) {
                            attributeValue = xmlPullParserNewPullParser.getAttributeValue("", MediationMetaData.KEY_NAME);
                        }
                    } else if (eventType == 3) {
                        String name2 = xmlPullParserNewPullParser.getName();
                        if (name2.equals("SamsungProtocol")) {
                            if (pVar != null) {
                                pVar.a(arrayList);
                            }
                        } else if (name2.equals("list")) {
                            arrayList.add(map);
                            map = null;
                        } else if (name2.equals("value")) {
                            map.put(attributeValue, text);
                            attributeValue = "";
                            text = attributeValue;
                        }
                        name = "";
                    } else if (eventType != 4) {
                        continue;
                    } else {
                        try {
                            if (name.equals("value")) {
                                text = xmlPullParserNewPullParser.getText();
                            } else if (name.equals("errorString") && pVar != null) {
                                pVar.b(xmlPullParserNewPullParser.getText());
                            }
                        } catch (IOException e2) {
                            e = e2;
                            a.a(e);
                            stringReader.close();
                            return pVar;
                        } catch (XmlPullParserException e3) {
                            e = e3;
                            a.a(e);
                            stringReader.close();
                            return pVar;
                        }
                    }
                }
                stringReader.close();
                return pVar;
            } catch (Throwable th) {
                stringReader.close();
                throw th;
            }
        } catch (IOException e4) {
            pVar = null;
            e = e4;
        } catch (XmlPullParserException e5) {
            pVar = null;
            e = e5;
        }
    }

    public static String a(o oVar, b bVar) {
        HashMap<String, String> mapD = oVar.d();
        int size = mapD != null ? mapD.size() : 0;
        XmlSerializer xmlSerializerNewSerializer = Xml.newSerializer();
        StringWriter stringWriter = new StringWriter();
        try {
            try {
                try {
                    xmlSerializerNewSerializer.setOutput(stringWriter);
                    xmlSerializerNewSerializer.startDocument("UTF-8", Boolean.TRUE);
                    xmlSerializerNewSerializer.startTag("", "SamsungProtocol");
                    xmlSerializerNewSerializer.attribute("", "deviceModel", bVar.f());
                    xmlSerializerNewSerializer.attribute("", "networkType", bVar.d());
                    xmlSerializerNewSerializer.attribute("", "mcc", d.b ? "000" : String.format("%d", Integer.valueOf(bVar.b())));
                    xmlSerializerNewSerializer.attribute("", "mnc", String.format("%02d", Integer.valueOf(bVar.c())));
                    xmlSerializerNewSerializer.attribute("", "csc", bVar.e());
                    xmlSerializerNewSerializer.attribute("", "lang", "EN");
                    xmlSerializerNewSerializer.attribute("", "version", "1.0");
                    xmlSerializerNewSerializer.startTag("", "request");
                    xmlSerializerNewSerializer.attribute("", "id", String.valueOf(oVar.c()));
                    xmlSerializerNewSerializer.attribute("", MediationMetaData.KEY_NAME, oVar.b());
                    xmlSerializerNewSerializer.attribute("", "numParam", String.valueOf(size));
                    xmlSerializerNewSerializer.attribute("", "transactionId", String.valueOf(oVar.a()));
                    if (mapD != null) {
                        for (String str : mapD.keySet()) {
                            xmlSerializerNewSerializer.startTag("", "param");
                            xmlSerializerNewSerializer.attribute("", MediationMetaData.KEY_NAME, str);
                            try {
                                xmlSerializerNewSerializer.text(mapD.get(str));
                            } catch (Exception unused) {
                            }
                            xmlSerializerNewSerializer.endTag("", "param");
                        }
                    }
                    xmlSerializerNewSerializer.endTag("", "request");
                    xmlSerializerNewSerializer.endTag("", "SamsungProtocol");
                    xmlSerializerNewSerializer.endDocument();
                    stringWriter.flush();
                } catch (IOException e) {
                    a.a(e);
                }
            } catch (Exception e2) {
                a.a(e2);
                stringWriter.flush();
            }
            stringWriter.close();
            return stringWriter.toString();
        } catch (Throwable th) {
            try {
                stringWriter.flush();
                stringWriter.close();
            } catch (IOException e3) {
                a.a(e3);
            }
            throw th;
        }
    }
}
