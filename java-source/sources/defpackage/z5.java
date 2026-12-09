package defpackage;

import android.os.Trace;
import android.view.MotionEvent;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final /* synthetic */ class z5 implements Runnable {
    public final /* synthetic */ byte o;
    public final /* synthetic */ n6 p;

    public /* synthetic */ z5(n6 n6Var, byte b) {
        this.o = b;
        this.p = n6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.o;
        n6 n6Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                rp rpVar = n6Var.w;
                Trace.beginSection("AndroidOwner:outOfFrameExecutor");
                while (!rpVar.isEmpty()) {
                    try {
                        ((zf1) rpVar.removeLast()).a();
                    } finally {
                        Trace.endSection();
                    }
                }
                return;
            default:
                n6Var.L0 = false;
                MotionEvent motionEvent = n6Var.B0;
                motionEvent.getClass();
                if (motionEvent.getActionMasked() == 10) {
                    n6Var.J(motionEvent);
                    return;
                } else {
                    kp.w("The ACTION_HOVER_EXIT event was not cleared.");
                    return;
                }
        }
    }
}
