package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ku4 implements q84 {
    public final /* synthetic */ q84 a;
    public final ov0 b;
    public final ov0 c;

    public ku4(q84 q84Var, final lu4 lu4Var) {
        this.a = q84Var;
        final byte b = 0;
        this.b = mj4.b(new zf1() { // from class: ju4
            @Override // defpackage.zf1
            public final Object a() {
                byte b2 = b;
                lu4 lu4Var2 = lu4Var;
                switch (b2) {
                    case u42.s /* 0 */:
                        return Boolean.valueOf(lu4Var2.a.h() < lu4Var2.b.h());
                    default:
                        return Boolean.valueOf(lu4Var2.a.h() > 0.0f);
                }
            }
        });
        final byte b2 = 1;
        this.c = mj4.b(new zf1() { // from class: ju4
            @Override // defpackage.zf1
            public final Object a() {
                byte b22 = b2;
                lu4 lu4Var2 = lu4Var;
                switch (b22) {
                    case u42.s /* 0 */:
                        return Boolean.valueOf(lu4Var2.a.h() < lu4Var2.b.h());
                    default:
                        return Boolean.valueOf(lu4Var2.a.h() > 0.0f);
                }
            }
        });
    }

    @Override // defpackage.q84
    public final boolean a() {
        return ((Boolean) this.c.getValue()).booleanValue();
    }

    @Override // defpackage.q84
    public final boolean b() {
        return this.a.b();
    }

    @Override // defpackage.q84
    public final boolean c() {
        return ((Boolean) this.b.getValue()).booleanValue();
    }

    @Override // defpackage.q84
    public final Object d(b93 b93Var, pg1 pg1Var, pe0 pe0Var) {
        return this.a.d(b93Var, pg1Var, pe0Var);
    }

    @Override // defpackage.q84
    public final float e(float f) {
        return this.a.e(f);
    }
}
