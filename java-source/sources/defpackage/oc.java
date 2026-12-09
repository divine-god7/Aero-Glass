package defpackage;

import android.view.ActionMode;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.concurrent.CountDownLatch;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class oc implements Runnable {
    public final /* synthetic */ byte o;
    public final /* synthetic */ Object p;
    public final /* synthetic */ Object q;
    public final /* synthetic */ Object r;

    public /* synthetic */ oc(Object obj, Object obj2, Object obj3, byte b) {
        this.o = b;
        this.p = obj;
        this.q = obj2;
        this.r = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.o;
        Object obj = this.r;
        Object obj2 = this.q;
        Object obj3 = this.p;
        switch (b) {
            case u42.s /* 0 */:
                rc rcVar = (rc) obj3;
                nc ncVar = (nc) obj;
                ActionMode startActionMode = rcVar.a.startActionMode(new ga1((mc) obj2), 1);
                rcVar.h = startActionMode;
                if (startActionMode == null) {
                    ncVar.close();
                    return;
                }
                return;
            case 1:
                v55 v55Var = (v55) obj2;
                String str = (String) obj;
                FirebaseAnalytics firebaseAnalytics = (FirebaseAnalytics) ((l91) obj3).d.getValue();
                if (firebaseAnalytics != null) {
                    try {
                        String str2 = v55Var.o;
                        a86 a86Var = firebaseAnalytics.a;
                        a86Var.getClass();
                        a86Var.a(new x36(a86Var, str2, str));
                        return;
                    } catch (RuntimeException unused) {
                        return;
                    }
                }
                return;
            default:
                ez3 ez3Var = (ez3) obj2;
                CountDownLatch countDownLatch = (CountDownLatch) obj;
                try {
                    try {
                        ((je) obj3).a();
                    } catch (RuntimeException e) {
                        ez3Var.o = e;
                    }
                    return;
                } finally {
                    countDownLatch.countDown();
                }
        }
    }
}
