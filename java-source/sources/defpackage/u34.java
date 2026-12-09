package defpackage;

import org.json.JSONObject;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class u34 {
    public static final k44 a;

    static {
        mc2 mc2Var = new mc2();
        is isVar = is.a;
        mc2Var.a(u34.class, isVar);
        mc2Var.a(gv.class, isVar);
        a = new k44(mc2Var);
    }

    public static gv a(String str) {
        JSONObject jSONObject = new JSONObject(str);
        String string = jSONObject.getString("rolloutId");
        String string2 = jSONObject.getString("parameterKey");
        String string3 = jSONObject.getString("parameterValue");
        String string4 = jSONObject.getString("variantId");
        long j = jSONObject.getLong("templateVersion");
        if (string3.length() > 256) {
            string3 = string3.substring(0, 256);
        }
        return new gv(j, string, string2, string3, string4);
    }
}
