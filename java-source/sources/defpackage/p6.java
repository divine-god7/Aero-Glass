package defpackage;

import android.app.Notification;
import android.view.accessibility.AccessibilityEvent;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class p6 {
    public static void a(Notification.Action.Builder builder) {
        builder.setEmphasisHint(0);
    }

    public static final void b(ya4 ya4Var, AccessibilityEvent accessibilityEvent) {
        ta4 ta4Var = ya4Var.d;
        Object g = ta4Var.o.g(db4.K);
        if (g == null) {
            g = null;
        }
        if (g != null) {
            kp.x();
        } else {
            Object g2 = ta4Var.o.g(db4.G);
            accessibilityEvent.setTextChangeTypes((((aw4) (g2 != null ? g2 : null)) != null ? 1 : 0) | accessibilityEvent.getTextChangeTypes());
        }
    }

    public static void c(Notification.Action.Builder builder) {
        builder.setStyleHint(0);
    }
}
