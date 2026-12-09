package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class po2 implements in2 {
    public final bp2 a;

    public po2(bp2 bp2Var) {
        this.a = bp2Var;
    }

    @Override // defpackage.in2
    public final int a() {
        return this.a.h().o;
    }

    @Override // defpackage.in2
    public final int b() {
        return Math.min(a() - 1, ((wo2) v70.C0(this.a.h().l)).a);
    }

    @Override // defpackage.in2
    public final boolean c() {
        return !this.a.h().l.isEmpty();
    }

    @Override // defpackage.in2
    public final int d() {
        int i;
        bp2 bp2Var = this.a;
        if (bp2Var.h().l.isEmpty()) {
            return 0;
        }
        vo2 h = bp2Var.h();
        int i2 = (int) (h.p == li3.o ? h.i() & 4294967295L : h.i() >> 32);
        int a = f37.a(bp2Var.h());
        if (a != 0 && (i = i2 / a) >= 1) {
            return i;
        }
        return 1;
    }

    @Override // defpackage.in2
    public final int e() {
        return Math.max(0, this.a.e.b.h());
    }
}
