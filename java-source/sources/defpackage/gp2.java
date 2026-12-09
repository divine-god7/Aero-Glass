package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class gp2 implements io2 {
    public final /* synthetic */ ym2 a;

    public gp2(ym2 ym2Var) {
        this.a = ym2Var;
    }

    @Override // defpackage.io2
    public final int a() {
        ym2 ym2Var = this.a;
        return (int) (ym2Var.g().r == li3.o ? ym2Var.g().i() & 4294967295L : ym2Var.g().i() >> 32);
    }

    @Override // defpackage.io2
    public final float b() {
        ym2 ym2Var = this.a;
        return (ym2Var.d.b.h() * 500) + ym2Var.d.c.h();
    }

    @Override // defpackage.io2
    public final u70 c() {
        return new u70(-1, -1);
    }

    @Override // defpackage.io2
    public final Object d(int i, py1 py1Var) {
        Object i2 = ym2.i(this.a, i, py1Var);
        return i2 == bi0.o ? i2 : t45.a;
    }

    @Override // defpackage.io2
    public final int e() {
        ym2 ym2Var = this.a;
        return (-ym2Var.g().o) + ym2Var.g().s;
    }

    @Override // defpackage.io2
    public final float f() {
        ym2 ym2Var = this.a;
        int h = ym2Var.d.b.h();
        int h2 = ym2Var.d.c.h();
        return ym2Var.c() ? (h * 500) + h2 + 100.0f : (h * 500) + h2;
    }
}
