package defpackage;

import android.graphics.Rect;
import android.view.FocusFinder;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public abstract class hc1 {
    public static final int[] a = new int[2];
    public static final Rect b = new Rect();

    public static final vy3 a(View view, View view2) {
        int[] iArr = a;
        view.getLocationInWindow(iArr);
        int i = iArr[0];
        int i2 = iArr[1];
        view2.getLocationInWindow(iArr);
        int i3 = iArr[0];
        float f = i2 - iArr[1];
        view.getFocusedRect(b);
        float f2 = (i - i3) + r1.left;
        return new vy3(f2, r1.top + f, r1.width() + f2, f + r1.top + r1.height());
    }

    public static final boolean b(View view, Integer num, Rect rect) {
        if (num == null) {
            return view.requestFocus();
        }
        if (!(view instanceof ViewGroup)) {
            return view.requestFocus(num.intValue(), rect);
        }
        ViewGroup viewGroup = (ViewGroup) view;
        if (viewGroup.isFocused()) {
            return true;
        }
        if (viewGroup.isFocusable() && !viewGroup.hasFocus()) {
            return viewGroup.requestFocus(num.intValue(), rect);
        }
        if (view instanceof n6) {
            return ((n6) view).requestFocus(num.intValue(), rect);
        }
        if (rect != null) {
            View findNextFocusFromRect = FocusFinder.getInstance().findNextFocusFromRect(viewGroup, rect, num.intValue());
            return findNextFocusFromRect != null ? findNextFocusFromRect.requestFocus(num.intValue(), rect) : viewGroup.requestFocus(num.intValue(), rect);
        }
        View findNextFocus = FocusFinder.getInstance().findNextFocus(viewGroup, viewGroup.hasFocus() ? viewGroup.findFocus() : null, num.intValue());
        return findNextFocus != null ? findNextFocus.requestFocus(num.intValue()) : view.requestFocus(num.intValue());
    }

    public static final Integer c(int i) {
        if (ac1.b(i, 5)) {
            return 33;
        }
        if (ac1.b(i, 6)) {
            return 130;
        }
        if (ac1.b(i, 3)) {
            return 17;
        }
        if (ac1.b(i, 4)) {
            return 66;
        }
        if (ac1.b(i, 1)) {
            return 2;
        }
        return ac1.b(i, 2) ? 1 : null;
    }

    public static final ac1 d(int i) {
        if (i == 1) {
            return ac1.a(2);
        }
        if (i == 2) {
            return ac1.a(1);
        }
        if (i == 17) {
            return ac1.a(3);
        }
        if (i == 33) {
            return ac1.a(5);
        }
        if (i == 66) {
            return ac1.a(4);
        }
        if (i != 130) {
            return null;
        }
        return ac1.a(6);
    }
}
