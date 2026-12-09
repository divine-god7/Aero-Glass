package defpackage;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class eb6 {
    public final u27 a;
    public final a06 b;
    public final Context c;

    public eb6(u27 u27Var, a06 a06Var, Context context) {
        new Handler(Looper.getMainLooper());
        this.a = u27Var;
        this.b = a06Var;
        this.c = context;
    }

    public final t67 a() {
        String packageName = this.c.getPackageName();
        u27 u27Var = this.a;
        y67 y67Var = u27Var.a;
        if (y67Var != null) {
            u27.e.t("completeUpdate(%s)", packageName);
            ms4 ms4Var = new ms4();
            y67Var.a().post(new it6(y67Var, ms4Var, ms4Var, new ov6(ms4Var, ms4Var, packageName, u27Var)));
            return ms4Var.a;
        }
        n13 n13Var = u27.e;
        Object[] objArr = {-9};
        n13Var.getClass();
        if (Log.isLoggable("PlayCore", 6)) {
            Log.e("PlayCore", n13.u((String) n13Var.o, "onError(%d)", objArr));
        }
        return dh6.g(new g82(-9));
    }
}
