package defpackage;

import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.regex.Matcher;
import org.xmlpull.v1.XmlPullParser;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class ck {
    public static final iz3 a = new iz3("ComponentInfo\\{([^/}]+)/([^}]+)\\}");

    public static dm3 a(XmlPullParser xmlPullParser) {
        xmlPullParser.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int eventType = xmlPullParser.getEventType();
        while (eventType != 1) {
            if (eventType == 2 && x92.j(xmlPullParser.getName(), "item")) {
                String attributeValue = xmlPullParser.getAttributeValue(null, "drawable");
                String obj = attributeValue != null ? ko4.S(attributeValue).toString() : null;
                if (obj == null) {
                    obj = "";
                }
                String attributeValue2 = xmlPullParser.getAttributeValue(null, "component");
                String str = attributeValue2 != null ? attributeValue2 : "";
                Matcher matcher = a.o.matcher(str);
                matcher.getClass();
                x23 a2 = n16.a(matcher, str);
                if (obj.length() > 0) {
                    linkedHashSet.add(obj);
                    if (a2 != null) {
                        String str2 = (String) ((w23) a2.a()).get(1);
                        String str3 = (String) ((w23) a2.a()).get(2);
                        str2.getClass();
                        str3.getClass();
                        if (str3.startsWith(".")) {
                            str3 = str2.concat(str3);
                        }
                        linkedHashMap.putIfAbsent(str2 + "/" + str3, obj);
                    }
                }
            }
            eventType = xmlPullParser.next();
        }
        return new dm3(linkedHashMap, v70.N0(linkedHashSet));
    }
}
