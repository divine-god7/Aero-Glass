package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class i24 extends ax {
    public i24(ne0 ne0Var) {
        super(ne0Var);
        if (ne0Var == null || ne0Var.g() == p31.o) {
            return;
        }
        kp.q("Coroutines with restricted suspension must have EmptyCoroutineContext");
        throw null;
    }

    @Override // defpackage.ne0
    public final rh0 g() {
        return p31.o;
    }
}
