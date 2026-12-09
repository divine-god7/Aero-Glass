package defpackage;

import android.content.Context;
import android.view.PointerIcon;
import android.view.View;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class b7 {
    public static final b7 a = new b7();

    public static PointerIcon b(Context context, vs3 vs3Var) {
        return vs3Var instanceof pa ? PointerIcon.getSystemIcon(context, ((pa) vs3Var).b) : PointerIcon.getSystemIcon(context, 1000);
    }

    public final void a(View view, vs3 vs3Var) {
        PointerIcon b = b(view.getContext(), vs3Var);
        if (x92.j(view.getPointerIcon(), b)) {
            return;
        }
        view.setPointerIcon(b);
    }
}
