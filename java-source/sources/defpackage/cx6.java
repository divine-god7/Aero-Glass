package defpackage;

import android.view.View;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class cx6 {
    public static final View a(f53 f53Var) {
        y75 y75Var = x92.X(f53Var.o).C;
        View interopView = y75Var != null ? y75Var.getInteropView() : null;
        if (interopView != null) {
            return interopView;
        }
        kp.w("Could not fetch interop view");
        return null;
    }
}
