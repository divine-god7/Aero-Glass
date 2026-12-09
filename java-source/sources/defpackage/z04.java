package defpackage;

import android.app.Activity;
import android.app.FragmentManager;
import defpackage.b14;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public abstract class z04 {
    /* JADX WARN: Multi-variable type inference failed */
    public static void a(Activity activity, qq2 qq2Var) {
        qq2Var.getClass();
        if (activity instanceof br2) {
            er2 h = ((br2) activity).h();
            if (h instanceof er2) {
                h.d(qq2Var);
            }
        }
    }

    public static void b(Activity activity) {
        b14.a.Companion.getClass();
        activity.registerActivityLifecycleCallbacks(new b14.a());
        FragmentManager fragmentManager = activity.getFragmentManager();
        if (fragmentManager.findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag") == null) {
            fragmentManager.beginTransaction().add(new b14(), "androidx.lifecycle.LifecycleDispatcher.report_fragment_tag").commit();
            fragmentManager.executePendingTransactions();
        }
    }
}
