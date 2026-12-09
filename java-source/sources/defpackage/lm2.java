package defpackage;

import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class lm2 extends ur5 {
    public final hm2 p;
    public final sn2 q;
    public final int r;
    public final /* synthetic */ sn2 s;
    public final /* synthetic */ ym2 t;
    public final /* synthetic */ int u;
    public final /* synthetic */ int v;
    public final /* synthetic */ long w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lm2(hm2 hm2Var, sn2 sn2Var, int i, ym2 ym2Var, int i2, int i3, long j) {
        super((byte) 2);
        this.s = sn2Var;
        this.t = ym2Var;
        this.u = i2;
        this.v = i3;
        this.w = j;
        this.p = hm2Var;
        this.q = sn2Var;
        this.r = i;
    }

    public final qm2 S(int i, int i2, int i3, int i4, long j) {
        int i5;
        hm2 hm2Var = this.p;
        Object b = hm2Var.b(i);
        Object I = hm2Var.b.I(i);
        List i6 = i(this.q, i, j);
        if (od0.f(j)) {
            i5 = od0.j(j);
        } else {
            if (!od0.e(j)) {
                k72.a("does not have fixed height");
            }
            i5 = od0.i(j);
        }
        pk2 layoutDirection = this.s.p.getLayoutDirection();
        fi fiVar = this.t.m;
        return new qm2(i, b, i5, i4, layoutDirection, this.u, this.v, i6, this.w, I, fiVar, j, i2, i3);
    }
}
