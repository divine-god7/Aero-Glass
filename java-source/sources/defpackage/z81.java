package defpackage;

import android.app.Application;
import android.content.Context;
import android.util.Log;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class z81 {
    public final n81 a;
    public final gd4 b;

    public z81(n81 n81Var, gd4 gd4Var, rh0 rh0Var, ed4 ed4Var) {
        n81Var.getClass();
        gd4Var.getClass();
        rh0Var.getClass();
        ed4Var.getClass();
        this.a = n81Var;
        this.b = gd4Var;
        Log.d("FirebaseSessions", "Initializing Firebase Sessions 4.0.1.");
        n81Var.a();
        Context applicationContext = n81Var.a.getApplicationContext();
        if (applicationContext instanceof Application) {
            ((Application) applicationContext).registerActivityLifecycleCallbacks(ed4Var);
            kp0.M(n63.c(rh0Var), null, new x7(this, ed4Var, null, (byte) 4), 3);
        } else {
            Log.e("FirebaseSessions", "Failed to register lifecycle callbacks, unexpected context " + applicationContext.getClass() + '.');
        }
    }
}
