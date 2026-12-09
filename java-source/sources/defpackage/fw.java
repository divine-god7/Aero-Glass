package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class fw {
    public final y8 a;
    public final fd3 b;

    /* JADX WARN: Multi-variable type inference failed */
    public fw(y8 y8Var, fd3 fd3Var) {
        this.a = y8Var;
        this.b = fd3Var;
        if ((y8Var == null ? fd3Var : y8Var) != null) {
            return;
        }
        kp.q("At least one dispatcher (NavigationEventDispatcher or OnBackPressedDispatcher) must be non-null.");
        throw null;
    }
}
