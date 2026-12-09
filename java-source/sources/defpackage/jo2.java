package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class jo2 implements io2 {
    public final /* synthetic */ tl3 a;
    public final /* synthetic */ boolean b;

    public jo2(tl3 tl3Var, boolean z) {
        this.a = tl3Var;
        this.b = z;
    }

    @Override // defpackage.io2
    public final int a() {
        tl3 tl3Var = this.a;
        return (int) (tl3Var.k().e == li3.o ? tl3Var.k().i() & 4294967295L : tl3Var.k().i() >> 32);
    }

    @Override // defpackage.io2
    public final float b() {
        return kp0.z(this.a);
    }

    @Override // defpackage.io2
    public final u70 c() {
        boolean z = this.b;
        tl3 tl3Var = this.a;
        return z ? new u70(tl3Var.l(), 1) : new u70(1, tl3Var.l());
    }

    @Override // defpackage.io2
    public final Object d(int i, py1 py1Var) {
        Object s = tl3.s(this.a, i, py1Var);
        return s == bi0.o ? s : t45.a;
    }

    @Override // defpackage.io2
    public final int e() {
        tl3 tl3Var = this.a;
        return (-tl3Var.k().f) + tl3Var.k().d;
    }

    @Override // defpackage.io2
    public final float f() {
        tl3 tl3Var = this.a;
        return wl3.a(tl3Var.k(), tl3Var.l());
    }
}
