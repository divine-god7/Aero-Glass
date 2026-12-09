package defpackage;

import android.os.Build;
import android.view.Window;
import android.view.WindowManager;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class zd5 {
    public final Window a;
    public final tm3 b = ux5.x(Boolean.FALSE);
    public int c;

    public zd5(Window window) {
        this.a = window;
    }

    public final boolean a() {
        return ((Boolean) this.b.getValue()).booleanValue();
    }

    public final void b(int i) {
        Window window = this.a;
        if (window == null || Build.VERSION.SDK_INT < 31 || i == this.c) {
            return;
        }
        this.c = i;
        if (i > 0) {
            window.addFlags(4);
        } else {
            window.clearFlags(4);
        }
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.setBlurBehindRadius(i);
        window.setAttributes(attributes);
    }
}
