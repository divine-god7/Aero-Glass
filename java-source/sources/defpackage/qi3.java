package defpackage;

import android.view.KeyEvent;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class qi3 extends FrameLayout {
    public zf1 o;

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        keyEvent.getClass();
        zf1 zf1Var = this.o;
        if (zf1Var == null || keyEvent.getKeyCode() != 4) {
            return super.dispatchKeyEvent(keyEvent);
        }
        if (keyEvent.getAction() != 1 || keyEvent.isCanceled()) {
            return true;
        }
        return ((Boolean) zf1Var.a()).booleanValue();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final CharSequence getAccessibilityClassName() {
        return "com.siddastic.launcher.overlay.OverlayWindow";
    }
}
