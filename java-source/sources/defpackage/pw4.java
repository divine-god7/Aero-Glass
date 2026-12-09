package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class pw4 {
    public static final iz3 a = new iz3("[a-z0-9][a-z0-9-]{0,31}");
    public static final iz3 b = new iz3("[A-Za-z0-9._/-]+");
    public static final iz3 c = new iz3("[0-9a-f]{64}");
    public static final iz3 d = new iz3("[A-Za-z0-9._]+(/[A-Za-z0-9._$]+)?");

    public static final boolean a(l40 l40Var) {
        int i;
        int size;
        ArrayList arrayList = l40Var.g;
        String str = l40Var.c;
        ArrayList G0 = v70.G0(arrayList, l40Var.f);
        if (a.a(l40Var.a) && 1 <= (i = l40Var.b) && i < 10000 && b(str) && str.endsWith("/") && l40Var.d.containsKey("en") && 1 <= (size = arrayList.size()) && size < 301) {
            ArrayList arrayList2 = new ArrayList(w70.s(arrayList, 10));
            int size2 = arrayList.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj = arrayList.get(i2);
                i2++;
                arrayList2.add(((sw4) obj).a);
            }
            if (v70.Q0(arrayList2).size() == arrayList.size()) {
                if (!G0.isEmpty()) {
                    int size3 = G0.size();
                    int i3 = 0;
                    while (i3 < size3) {
                        Object obj2 = G0.get(i3);
                        i3++;
                        sw4 sw4Var = (sw4) obj2;
                        if (!b(sw4Var.a) || sw4Var.a.endsWith("/") || !c.a(sw4Var.b)) {
                            break;
                        }
                    }
                }
                if (!G0.isEmpty()) {
                    int size4 = G0.size();
                    int i4 = 0;
                    while (i4 < size4) {
                        Object obj3 = G0.get(i4);
                        i4++;
                        long j = ((sw4) obj3).c;
                        if (1 > j || j >= 4194305) {
                            break;
                        }
                    }
                }
                if (l40Var.a() <= 12582912 && !arrayList.isEmpty()) {
                    int size5 = arrayList.size();
                    int i5 = 0;
                    while (i5 < size5) {
                        Object obj4 = arrayList.get(i5);
                        i5++;
                        if (((sw4) obj4).a.equals("theme.json")) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public static final boolean b(String str) {
        int length = str.length();
        if (1 <= length && length < 129 && b.a(str) && !str.startsWith("/")) {
            List<String> K = ko4.K(ko4.H(str, "/"), new char[]{'/'}, 6);
            if (!(K instanceof Collection) || !K.isEmpty()) {
                for (String str2 : K) {
                    if (str2.length() != 0 && !str2.equals(".") && !str2.equals("..")) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    public static final ow4 c(String str) {
        JSONObject jSONObject;
        try {
            jSONObject = new JSONObject(str);
        } catch (JSONException unused) {
        }
        if (jSONObject.optInt("format") != 1) {
            return null;
        }
        JSONArray optJSONArray = jSONObject.optJSONArray("themes");
        if (optJSONArray == null) {
            optJSONArray = new JSONArray();
        }
        int i = 0;
        w82 g0 = b33.g0(0, optJSONArray.length());
        ArrayList arrayList = new ArrayList();
        Iterator it = g0.iterator();
        while (((v82) it).q) {
            JSONObject optJSONObject = optJSONArray.optJSONObject(((v82) it).nextInt());
            l40 g = optJSONObject != null ? g(optJSONObject) : null;
            if (g != null) {
                arrayList.add(g);
            }
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (hashSet.add(((l40) obj).a)) {
                arrayList2.add(obj);
            }
        }
        String string = jSONObject.getString("updated");
        string.getClass();
        return new ow4(string, arrayList2);
    }

    public static final Integer d(String str) {
        String G = ko4.G(str, "#");
        Long s = so4.s(16, G);
        if (s == null) {
            return null;
        }
        long longValue = s.longValue();
        int length = G.length();
        if (length == 6) {
            return Integer.valueOf((int) (longValue | 4278190080L));
        }
        if (length != 8) {
            return null;
        }
        return Integer.valueOf((int) longValue);
    }

    public static final sw4 e(JSONObject jSONObject) {
        String string = jSONObject.getString("path");
        string.getClass();
        String string2 = jSONObject.getString("sha256");
        string2.getClass();
        Locale locale = Locale.ROOT;
        locale.getClass();
        String lowerCase = string2.toLowerCase(locale);
        lowerCase.getClass();
        return new sw4(jSONObject.getLong("bytes"), string, lowerCase);
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00da A[Catch: JSONException -> 0x014d, TryCatch #0 {JSONException -> 0x014d, blocks: (B:3:0x0001, B:6:0x001e, B:8:0x0026, B:9:0x003c, B:11:0x0042, B:14:0x0054, B:15:0x0056, B:16:0x006f, B:18:0x0075, B:21:0x0087, B:27:0x0095, B:29:0x009d, B:30:0x00a3, B:32:0x00a9, B:36:0x00bc, B:41:0x00c8, B:43:0x00d0, B:47:0x00da, B:48:0x00e1, B:52:0x00f4, B:53:0x00fa, B:55:0x0100, B:59:0x0113, B:60:0x0118, B:65:0x0136, B:67:0x013d, B:84:0x00c3), top: B:2:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00f4 A[Catch: JSONException -> 0x014d, TryCatch #0 {JSONException -> 0x014d, blocks: (B:3:0x0001, B:6:0x001e, B:8:0x0026, B:9:0x003c, B:11:0x0042, B:14:0x0054, B:15:0x0056, B:16:0x006f, B:18:0x0075, B:21:0x0087, B:27:0x0095, B:29:0x009d, B:30:0x00a3, B:32:0x00a9, B:36:0x00bc, B:41:0x00c8, B:43:0x00d0, B:47:0x00da, B:48:0x00e1, B:52:0x00f4, B:53:0x00fa, B:55:0x0100, B:59:0x0113, B:60:0x0118, B:65:0x0136, B:67:0x013d, B:84:0x00c3), top: B:2:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0136 A[Catch: JSONException -> 0x014d, TryCatch #0 {JSONException -> 0x014d, blocks: (B:3:0x0001, B:6:0x001e, B:8:0x0026, B:9:0x003c, B:11:0x0042, B:14:0x0054, B:15:0x0056, B:16:0x006f, B:18:0x0075, B:21:0x0087, B:27:0x0095, B:29:0x009d, B:30:0x00a3, B:32:0x00a9, B:36:0x00bc, B:41:0x00c8, B:43:0x00d0, B:47:0x00da, B:48:0x00e1, B:52:0x00f4, B:53:0x00fa, B:55:0x0100, B:59:0x0113, B:60:0x0118, B:65:0x0136, B:67:0x013d, B:84:0x00c3), top: B:2:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final defpackage.vw4 f(java.lang.String r9, java.util.Set r10) {
        /*
            Method dump skipped, instructions count: 334
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pw4.f(java.lang.String, java.util.Set):vw4");
    }

    public static final l40 g(JSONObject jSONObject) {
        l40 l40Var;
        try {
            String string = jSONObject.getString("id");
            int i = jSONObject.getInt("version");
            String string2 = jSONObject.getString("base");
            JSONObject jSONObject2 = jSONObject.getJSONObject("name");
            Iterator<String> keys = jSONObject2.keys();
            keys.getClass();
            rb4 c0 = tb4.c0(keys);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Iterator it = ((nd0) c0).iterator();
            while (it.hasNext()) {
                Object next = it.next();
                String string3 = jSONObject2.getString((String) next);
                string3.getClass();
                linkedHashMap.put(next, ko4.S(string3).toString());
            }
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                if (((String) entry.getValue()).length() > 0) {
                    linkedHashMap2.put(entry.getKey(), entry.getValue());
                }
            }
            JSONArray jSONArray = jSONObject.getJSONArray("files");
            w82 g0 = b33.g0(0, jSONArray.length());
            ArrayList arrayList = new ArrayList(w70.s(g0, 10));
            Iterator it2 = g0.iterator();
            while (((v82) it2).q) {
                JSONObject jSONObject3 = jSONArray.getJSONObject(((v82) it2).nextInt());
                jSONObject3.getClass();
                arrayList.add(e(jSONObject3));
            }
            JSONObject jSONObject4 = jSONObject.getJSONObject("preview");
            jSONObject4.getClass();
            sw4 e = e(jSONObject4);
            string.getClass();
            string2.getClass();
            String optString = jSONObject.optString("accent");
            optString.getClass();
            if (optString.length() <= 0) {
                optString = null;
            }
            l40Var = new l40(string, i, string2, linkedHashMap2, optString != null ? d(optString) : null, e, arrayList);
        } catch (JSONException unused) {
        }
        if (a(l40Var)) {
            return l40Var;
        }
        return null;
    }
}
