package defpackage;

import android.app.Activity;
import android.os.Bundle;
import android.os.Handler;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class sv3 extends n31 {
    final /* synthetic */ tv3 this$0;

    /* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
    public static final class a extends n31 {
        final /* synthetic */ tv3 this$0;

        public a(tv3 tv3Var) {
            this.this$0 = tv3Var;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostResumed(Activity activity) {
            activity.getClass();
            tv3 tv3Var = this.this$0;
            int i = tv3Var.p + 1;
            tv3Var.p = i;
            if (i == 1) {
                if (tv3Var.q) {
                    tv3Var.t.d(qq2.ON_RESUME);
                    tv3Var.q = false;
                } else {
                    Handler handler = tv3Var.s;
                    handler.getClass();
                    handler.removeCallbacks(tv3Var.u);
                }
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostStarted(Activity activity) {
            activity.getClass();
            tv3 tv3Var = this.this$0;
            int i = tv3Var.o + 1;
            tv3Var.o = i;
            if (i == 1 && tv3Var.r) {
                tv3Var.t.d(qq2.ON_START);
                tv3Var.r = false;
            }
        }
    }

    public sv3(tv3 tv3Var) {
        this.this$0 = tv3Var;
    }

    @Override // defpackage.n31, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        activity.getClass();
    }

    @Override // defpackage.n31, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        activity.getClass();
        tv3 tv3Var = this.this$0;
        int i = tv3Var.p - 1;
        tv3Var.p = i;
        if (i == 0) {
            Handler handler = tv3Var.s;
            handler.getClass();
            handler.postDelayed(tv3Var.u, 700L);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPreCreated(Activity activity, Bundle bundle) {
        activity.getClass();
        activity.registerActivityLifecycleCallbacks(new a(this.this$0));
    }

    @Override // defpackage.n31, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        activity.getClass();
        tv3 tv3Var = this.this$0;
        int i = tv3Var.o - 1;
        tv3Var.o = i;
        if (i == 0 && tv3Var.q) {
            tv3Var.t.d(qq2.ON_STOP);
            tv3Var.r = true;
        }
    }
}
