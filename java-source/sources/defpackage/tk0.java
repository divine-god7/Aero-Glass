package defpackage;

import android.content.Context;
import java.io.File;
import org.json.JSONObject;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class tk0 {
    public final Context a;
    public final u55 b;
    public final th0 c;
    public final ai0 d;
    public final gr4 e;
    public final kn4 f;
    public final m93 g;
    public volatile long h;
    public final ay3 i;

    public tk0(Context context, u55 u55Var, th0 th0Var, ai0 ai0Var) {
        ai0Var.getClass();
        this.a = context;
        this.b = u55Var;
        this.c = th0Var;
        this.d = ai0Var;
        this.e = new gr4(new la(this, (byte) 14));
        kn4 f = o35.f(null);
        this.f = f;
        this.g = new m93();
        this.i = or4.e(f);
        kp0.M(ai0Var, th0Var, new p((Object) this, (ne0) null, (byte) 5), 2);
    }

    public final void a() {
        Object k24Var;
        String jSONObject;
        try {
            k24Var = new JSONObject(a81.R((File) this.e.getValue()));
        } catch (Throwable th) {
            k24Var = new k24(th);
        }
        l51 l51Var = null;
        if (k24Var instanceof k24) {
            k24Var = null;
        }
        JSONObject jSONObject2 = (JSONObject) k24Var;
        if (jSONObject2 == null) {
            return;
        }
        this.h = jSONObject2.optLong("fetchedAt");
        kn4 kn4Var = this.f;
        JSONObject optJSONObject = jSONObject2.optJSONObject("table");
        if (optJSONObject != null && (jSONObject = optJSONObject.toString()) != null) {
            l51Var = mt6.a(jSONObject);
        }
        kn4Var.j(l51Var);
    }
}
