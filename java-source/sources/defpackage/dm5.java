package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class dm5 implements rw {
    public final /* synthetic */ mt1 a;

    public dm5(mt1 mt1Var) {
        this.a = mt1Var;
    }

    @Override // defpackage.rw
    public final void a(boolean z) {
        jn5 jn5Var = this.a.m;
        jn5Var.sendMessage(jn5Var.obtainMessage(1, Boolean.valueOf(z)));
    }
}
