package defpackage;

import android.graphics.RectF;
import android.text.GraphemeClusterSegmentFinder;
import android.text.Layout;
import android.view.accessibility.AccessibilityEvent;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class v1 {
    public static int[] a(ov4 ov4Var, RectF rectF, int i, final pw2 pw2Var) {
        return ov4Var.f.getRangeForRect(rectF, i == 1 ? new gh(new c23(ov4Var.f.getText(), ov4Var.k(), (byte) 24)) : new GraphemeClusterSegmentFinder(ov4Var.f.getText(), ov4Var.a), new Layout.TextInclusionStrategy() { // from class: k9
            @Override // android.text.Layout.TextInclusionStrategy
            public final boolean isSegmentInside(RectF rectF2, RectF rectF3) {
                return ((Boolean) pw2.this.f(rectF2, rectF3)).booleanValue();
            }
        });
    }

    public static void b(AccessibilityEvent accessibilityEvent, boolean z) {
        accessibilityEvent.setAccessibilityDataSensitive(z);
    }
}
