package defpackage;

import android.view.View;
import android.view.accessibility.AccessibilityEvent;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final /* synthetic */ class o6 implements bg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ u6 p;

    public /* synthetic */ o6(u6 u6Var, byte b) {
        this.o = b;
        this.p = u6Var;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        byte b = this.o;
        u6 u6Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                View view = u6Var.r;
                return Boolean.valueOf(view.getParent().requestSendAccessibilityEvent(view, (AccessibilityEvent) obj));
            default:
                z74 z74Var = (z74) obj;
                if (z74Var.F()) {
                    yj3 snapshotObserver = u6Var.r.getSnapshotObserver();
                    snapshotObserver.a.d(z74Var, u6Var.a0, new v5(z74Var, u6Var, (byte) 2));
                }
                return t45.a;
        }
    }
}
