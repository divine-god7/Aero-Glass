package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ko2 implements io2 {
    public final ov0 a;
    public final /* synthetic */ bp2 b;

    public ko2(bp2 bp2Var) {
        this.b = bp2Var;
        this.a = mj4.b(new bp1(bp2Var, (byte) 1));
    }

    @Override // defpackage.io2
    public final int a() {
        bp2 bp2Var = this.b;
        return (int) (bp2Var.h().p == li3.o ? bp2Var.h().i() & 4294967295L : bp2Var.h().i() >> 32);
    }

    @Override // defpackage.io2
    public final float b() {
        bp2 bp2Var = this.b;
        return (bp2Var.e.b.h() * 500) + bp2Var.e.c.h();
    }

    @Override // defpackage.io2
    public final u70 c() {
        return new u70(((Number) this.a.getValue()).intValue(), 1);
    }

    @Override // defpackage.io2
    public final Object d(int i, py1 py1Var) {
        Object j = bp2.j(this.b, i, py1Var);
        return j == bi0.o ? j : t45.a;
    }

    @Override // defpackage.io2
    public final int e() {
        bp2 bp2Var = this.b;
        return (-bp2Var.h().m) + bp2Var.h().q;
    }

    @Override // defpackage.io2
    public final float f() {
        bp2 bp2Var = this.b;
        int h = bp2Var.e.b.h();
        int h2 = bp2Var.e.c.h();
        return bp2Var.c() ? (h * 500) + h2 + 100.0f : (h * 500) + h2;
    }
}
