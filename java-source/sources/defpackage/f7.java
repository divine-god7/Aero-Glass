package defpackage;

import android.app.Service;
import android.content.Context;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class f7 implements bq4 {
    public final Context o;

    public f7(Service service) {
        Context applicationContext = service.getApplicationContext();
        o35.t(applicationContext);
        this.o = applicationContext;
    }

    @Override // defpackage.bq4
    public /* synthetic */ Object get() {
        Object obj = ex6.a;
        return ew6.c(this.o);
    }

    public /* synthetic */ f7(Context context) {
        this.o = context;
    }
}
