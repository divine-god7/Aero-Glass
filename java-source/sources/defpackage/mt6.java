package defpackage;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class mt6 {
    public static final l51 a(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (!x92.j(jSONObject.optString("base"), "EUR")) {
                return null;
            }
            JSONObject jSONObject2 = jSONObject.getJSONObject("rates");
            Iterator<String> keys = jSONObject2.keys();
            keys.getClass();
            rb4 c0 = tb4.c0(keys);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Iterator it = ((nd0) c0).iterator();
            while (it.hasNext()) {
                Object next = it.next();
                linkedHashMap.put(next, Double.valueOf(jSONObject2.getDouble((String) next)));
            }
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                if (((Number) entry.getValue()).doubleValue() > 0.0d) {
                    linkedHashMap2.put(entry.getKey(), entry.getValue());
                }
            }
            String string = jSONObject.getString("date");
            string.getClass();
            l51 l51Var = new l51(string, linkedHashMap2);
            if (linkedHashMap2.isEmpty()) {
                return null;
            }
            return l51Var;
        } catch (JSONException unused) {
            return null;
        }
    }
}
