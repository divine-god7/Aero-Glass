package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class gg implements hn4 {
    public final n35 o;
    public final tm3 p;
    public lg q;
    public long r;
    public long s;
    public boolean t;

    public gg(n35 n35Var, Object obj, lg lgVar, long j, long j2, boolean z) {
        lg lgVar2;
        this.o = n35Var;
        this.p = ux5.x(obj);
        if (lgVar != null) {
            lgVar2 = ux5.m(lgVar);
        } else {
            lgVar2 = (lg) n35Var.a.k(obj);
            lgVar2.d();
        }
        this.q = lgVar2;
        this.r = j;
        this.s = j2;
        this.t = z;
    }

    public final Object b() {
        return this.o.b.k(this.q);
    }

    @Override // defpackage.hn4
    public final Object getValue() {
        return this.p.getValue();
    }

    public final String toString() {
        return "AnimationState(value=" + this.p.getValue() + ", velocity=" + b() + ", isRunning=" + this.t + ", lastFrameTimeNanos=" + this.r + ", finishedTimeNanos=" + this.s + ")";
    }

    public /* synthetic */ gg(n35 n35Var, Object obj, lg lgVar, int i) {
        this(n35Var, obj, (i & 4) != 0 ? null : lgVar, Long.MIN_VALUE, Long.MIN_VALUE, false);
    }
}
