package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class zv extends f53 {
    public ay4 C;
    public final /* synthetic */ aw D;

    public zv(aw awVar) {
        this.D = awVar;
    }

    @Override // defpackage.f53
    public final void W0() {
        aw awVar = this.D;
        awVar.a = this;
        if (awVar.b != null) {
            this.C = nm3.c(this, new m(this, awVar, (byte) 8));
        }
    }

    @Override // defpackage.f53
    public final void X0() {
        aw awVar = this.D;
        if (awVar.a == this) {
            awVar.a = null;
        }
        ay4 ay4Var = this.C;
        if (ay4Var != null) {
            ay4Var.b();
        }
        this.C = null;
    }
}
