package defpackage;

import android.content.Context;
import android.os.Bundle;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class zm6 {
    public final Context a;
    public final Boolean b;
    public final long c;
    public final n36 d;
    public final boolean e;
    public final Long f;
    public final Long g;
    public final String h;

    public zm6(Context context, n36 n36Var, Long l, Long l2) {
        this.e = true;
        o35.t(context);
        Context applicationContext = context.getApplicationContext();
        o35.t(applicationContext);
        this.a = applicationContext;
        this.f = l;
        this.g = l2;
        if (n36Var != null) {
            this.d = n36Var;
            this.e = n36Var.q;
            this.c = n36Var.p;
            this.h = n36Var.s;
            Bundle bundle = n36Var.r;
            if (bundle != null) {
                this.b = Boolean.valueOf(bundle.getBoolean("dataCollectionDefaultEnabled", true));
            }
        }
    }
}
