package defpackage;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class w53 implements v53 {
    public final Context o;
    public me0 p;
    public final pm3 q = new pm3(1.0f);
    public zm4 r;

    public w53(Context context) {
        this.o = context;
    }

    @Override // defpackage.rh0
    public final rh0 l(rh0 rh0Var) {
        return w70.Z(this, rh0Var);
    }

    @Override // defpackage.rh0
    public final ph0 q(qh0 qh0Var) {
        return w70.C(this, qh0Var);
    }

    @Override // defpackage.rh0
    public final Object t(pg1 pg1Var, Object obj) {
        return pg1Var.f(obj, this);
    }

    @Override // defpackage.rh0
    public final rh0 x(qh0 qh0Var) {
        return w70.V(this, qh0Var);
    }

    @Override // defpackage.v53
    public final float y() {
        ne0 ne0Var;
        in4 in4Var;
        if (this.r == null) {
            Context context = this.o;
            q83 q83Var = cg5.a;
            synchronized (q83Var) {
                try {
                    Object g = q83Var.g(context);
                    ne0Var = null;
                    if (g == null) {
                        ContentResolver contentResolver = context.getContentResolver();
                        Uri uriFor = Settings.Global.getUriFor("animator_duration_scale");
                        i10 g2 = e44.g(-1, 6, null);
                        g = or4.d0(new po0(new bg5(contentResolver, uriFor, new uk0(g2, Handler.createAsync(Looper.getMainLooper())), g2, context, null), (byte) 3), n63.e(), new fn4(0L, Long.MAX_VALUE), Float.valueOf(Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f)));
                        q83Var.m(context, g);
                    }
                    in4Var = (in4) g;
                } catch (Throwable th) {
                    throw th;
                }
            }
            this.q.i(((Number) in4Var.getValue()).floatValue());
            me0 me0Var = this.p;
            if (me0Var == null) {
                kp.w("MotionDurationScale scale factor requested before recomposer loop start");
                return 0.0f;
            }
            this.r = kp0.M(me0Var, null, new gy1((Object) in4Var, (Object) this, ne0Var, (byte) 15), 3);
        }
        return this.q.h();
    }
}
