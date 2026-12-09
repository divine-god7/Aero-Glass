package defpackage;

import android.view.DisplayCutout;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class eu6 {
    public static List a(DisplayCutout displayCutout) {
        return displayCutout.getBoundingRects();
    }

    public static int b(DisplayCutout displayCutout) {
        return displayCutout.getSafeInsetBottom();
    }

    public static int c(DisplayCutout displayCutout) {
        return displayCutout.getSafeInsetLeft();
    }

    public static int d(DisplayCutout displayCutout) {
        return displayCutout.getSafeInsetRight();
    }

    public static int e(DisplayCutout displayCutout) {
        return displayCutout.getSafeInsetTop();
    }
}
