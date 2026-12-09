package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class b34 implements kd3, id3 {
    public final /* synthetic */ x30 o;

    @Override // defpackage.id3
    public void j(t67 t67Var) {
        Exception g = t67Var.g();
        if (g != null) {
            this.o.h(new k24(g));
            return;
        }
        boolean z = t67Var.d;
        x30 x30Var = this.o;
        if (z) {
            x30Var.p(null);
        } else {
            x30Var.h(t67Var.h());
        }
    }

    @Override // defpackage.kd3
    public void t(Exception exc) {
        this.o.h(new k24(exc));
    }
}
