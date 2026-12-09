package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class a36 extends b53 implements rp4 {
    @Override // defpackage.gi3
    public final j61[] b() {
        return new j61[]{hi3.a};
    }

    public final t67 j(p72 p72Var) {
        synchronized (this) {
            if (this.o.get()) {
                return dh6.g(new x43(14, "This detector is already closed!"));
            }
            if (p72Var.b < 32 || p72Var.c < 32) {
                return dh6.g(new x43(3, "InputImage width and height should be at least 32!"));
            }
            return this.p.a(this.r, new rn5(this, p72Var, (byte) 0), (tz5) this.q.p);
        }
    }
}
