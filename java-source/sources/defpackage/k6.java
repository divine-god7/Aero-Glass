package defpackage;

import android.view.MotionEvent;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class k6 implements Runnable {
    public final /* synthetic */ n6 o;

    public k6(n6 n6Var) {
        this.o = n6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int actionMasked;
        n6 n6Var = this.o;
        n6Var.removeCallbacks(this);
        MotionEvent motionEvent = n6Var.B0;
        if (motionEvent == null || (actionMasked = motionEvent.getActionMasked()) == 10 || actionMasked == 1) {
            return;
        }
        int i = 7;
        if (actionMasked != 7) {
            if (actionMasked == 8) {
                i = 9;
            } else if (actionMasked != 9) {
                i = 2;
            }
        }
        n6Var.K(motionEvent, i, n6Var.C0, false);
    }
}
