package defpackage;

import android.hardware.display.DisplayManager;
import android.os.SystemClock;
import android.view.Display;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class zw2 implements DisplayManager.DisplayListener {
    public Integer a;
    public final /* synthetic */ gx2 b;

    public zw2(gx2 gx2Var) {
        Display display;
        this.b = gx2Var;
        DisplayManager displayManager = (DisplayManager) gx2Var.a.getSystemService(DisplayManager.class);
        this.a = (displayManager == null || (display = displayManager.getDisplay(0)) == null) ? null : Integer.valueOf(display.getState());
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayChanged(int i) {
        Display display;
        if (i != 0) {
            return;
        }
        DisplayManager displayManager = (DisplayManager) this.b.a.getSystemService(DisplayManager.class);
        Integer valueOf = (displayManager == null || (display = displayManager.getDisplay(i)) == null) ? null : Integer.valueOf(display.getState());
        Integer num = this.a;
        boolean z = (num == null || num.intValue() != 2 || valueOf == null || valueOf.intValue() == 2 || valueOf.intValue() == 0) ? false : true;
        Integer num2 = this.a;
        if ((num2 == null || num2.intValue() != 2) && valueOf != null && valueOf.intValue() == 2) {
            this.b.n = Long.valueOf(SystemClock.elapsedRealtime());
        }
        this.a = valueOf;
        if (z) {
            this.b.c("android.intent.action.SCREEN_OFF", " (the display)");
        }
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayAdded(int i) {
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayRemoved(int i) {
    }
}
