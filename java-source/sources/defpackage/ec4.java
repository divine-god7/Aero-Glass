package defpackage;

import android.app.Application;
import android.app.Service;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ec4 implements qh1 {
    public final Service o;
    public mn0 p;

    public ec4(Service service) {
        this.o = service;
    }

    @Override // defpackage.qh1
    public final Object d() {
        mn0 mn0Var = this.p;
        if (mn0Var != null) {
            return mn0Var;
        }
        Application application = this.o.getApplication();
        boolean z = application instanceof qh1;
        Class<?> cls = application.getClass();
        if (!z) {
            kp.e(cls, "Hilt service must be attached to an @HiltAndroidApp Application. Found: ");
            return null;
        }
        mn0 mn0Var2 = new mn0(((on0) ((dc4) n63.u(application, dc4.class))).b);
        this.p = mn0Var2;
        return mn0Var2;
    }
}
