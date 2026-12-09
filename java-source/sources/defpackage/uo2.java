package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class uo2 extends ur5 {
    public final so2 p;
    public final sn2 q;
    public final long r;
    public final /* synthetic */ sn2 s;
    public final /* synthetic */ int t;
    public final /* synthetic */ int u;
    public final /* synthetic */ fy v;
    public final /* synthetic */ int w;
    public final /* synthetic */ int x;
    public final /* synthetic */ long y;
    public final /* synthetic */ bp2 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uo2(long j, so2 so2Var, sn2 sn2Var, int i, int i2, fy fyVar, int i3, int i4, long j2, bp2 bp2Var) {
        super((byte) 2);
        this.s = sn2Var;
        this.t = i;
        this.u = i2;
        this.v = fyVar;
        this.w = i3;
        this.x = i4;
        this.y = j2;
        this.z = bp2Var;
        this.p = so2Var;
        this.q = sn2Var;
        this.r = pd0.b(0, od0.h(j), 0, Integer.MAX_VALUE, 5);
    }

    public final wo2 S(int i, long j) {
        so2 so2Var = this.p;
        Object b = so2Var.b(i);
        Object I = so2Var.b.I(i);
        return new wo2(i, i(this.q, i, j), this.v, this.s.p.getLayoutDirection(), this.w, this.x, i == this.t + (-1) ? 0 : this.u, this.y, b, I, this.z.o, j);
    }
}
