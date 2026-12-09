package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class kj4 extends sn4 {
    public Object c;

    public kj4(long j, Object obj) {
        super(j);
        this.c = obj;
    }

    @Override // defpackage.sn4
    public final void a(sn4 sn4Var) {
        sn4Var.getClass();
        this.c = ((kj4) sn4Var).c;
    }

    @Override // defpackage.sn4
    public final sn4 b(long j) {
        return new kj4(j, this.c);
    }
}
