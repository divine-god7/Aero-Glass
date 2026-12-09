package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class l70 extends IllegalStateException {
    public l70(String str) {
        super(str);
    }

    public static IllegalStateException a(t67 t67Var) {
        if (!t67Var.i()) {
            return new IllegalStateException("DuplicateTaskCompletionException can only be created from completed Task.");
        }
        Exception g = t67Var.g();
        return new l70("Complete with: ".concat(g != null ? "failure" : t67Var.j() ? "result ".concat(String.valueOf(t67Var.h())) : t67Var.d ? "cancellation" : "unknown issue"), g);
    }
}
