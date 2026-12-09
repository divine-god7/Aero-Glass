package defpackage;

import android.content.Intent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.inputmethod.CursorAnchorInfo;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class h2 {
    public static Object a(Intent intent, String str, Class cls) {
        return intent.getParcelableExtra(str, cls);
    }

    public static String b(AccessibilityNodeInfo accessibilityNodeInfo) {
        return accessibilityNodeInfo.getUniqueId();
    }

    public static boolean c(AccessibilityNodeInfo accessibilityNodeInfo) {
        return accessibilityNodeInfo.isTextSelectable();
    }

    public static final void d(xt3 xt3Var, Object obj) {
        OnBackInvokedDispatcher findOnBackInvokedDispatcher;
        if (!(obj instanceof OnBackInvokedCallback) || (findOnBackInvokedDispatcher = xt3Var.findOnBackInvokedDispatcher()) == null) {
            return;
        }
        findOnBackInvokedDispatcher.registerOnBackInvokedCallback(1000000, (OnBackInvokedCallback) obj);
    }

    public static final void e(xt3 xt3Var, eh ehVar) {
        OnBackInvokedDispatcher findOnBackInvokedDispatcher;
        if (ehVar == null || (findOnBackInvokedDispatcher = xt3Var.findOnBackInvokedDispatcher()) == null) {
            return;
        }
        findOnBackInvokedDispatcher.unregisterOnBackInvokedCallback(ehVar);
    }

    public static final void f(CursorAnchorInfo.Builder builder, vy3 vy3Var) {
        builder.setEditorBoundsInfo(e3.k().setEditorBounds(i16.c(vy3Var)).setHandwritingBounds(i16.c(vy3Var)).build());
    }

    public static final void g(CursorAnchorInfo.Builder builder, vy3 vy3Var) {
        builder.setEditorBoundsInfo(e3.k().setEditorBounds(i16.c(vy3Var)).setHandwritingBounds(i16.c(vy3Var)).build());
    }
}
