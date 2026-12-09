package defpackage;

import android.view.View;
import android.view.accessibility.AccessibilityNodeProvider;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public abstract class u1 {
    public static final View.AccessibilityDelegate q = new View.AccessibilityDelegate();
    public final View.AccessibilityDelegate o = q;
    public final t1 p = new t1(this);

    public m04 a(View view) {
        AccessibilityNodeProvider accessibilityNodeProvider = this.o.getAccessibilityNodeProvider(view);
        if (accessibilityNodeProvider != null) {
            return new m04((Object) accessibilityNodeProvider, (byte) 2);
        }
        return null;
    }

    public void b(View view, m2 m2Var) {
        this.o.onInitializeAccessibilityNodeInfo(view, m2Var.a);
    }
}
