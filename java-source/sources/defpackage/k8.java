package defpackage;

import android.content.Context;
import java.time.Duration;
import java.time.Instant;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class k8 {
    public final Context a;
    public final th0 b;

    public /* synthetic */ k8(Context context, th0 th0Var) {
        this.a = context;
        this.b = th0Var;
    }

    public boolean a() {
        return o35.y(this.a, "android.permission.READ_CALENDAR") == 0;
    }

    public Object b(Instant instant, Duration duration, int i, rq4 rq4Var) {
        if (!a()) {
            return s31.o;
        }
        return kp0.Z(this.b, new nd(this, instant, duration, i, null, (byte) 0), rq4Var);
    }
}
