package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class b62 extends f53 implements g01, ss1 {
    public gv0 C;
    public iv0 D;
    public vy3 E;
    public zm4 F;
    public zm4 G;

    @Override // defpackage.g01
    public final void Y(il2 il2Var) {
        il2Var.a();
        byte b = 1;
        if (this.B) {
            vy3 b2 = hv0.b(x92.W(this));
            if (!b2.equals(this.E)) {
                this.E = b2;
                this.D.a = true;
            }
        }
        vy3 vy3Var = this.E;
        if (vy3Var.c - vy3Var.a <= 0.0f || vy3Var.d - vy3Var.b <= 0.0f) {
            return;
        }
        ((m95) this.C).a(il2Var, vy3Var, this.D);
        Float f = this.D.g;
        ne0 ne0Var = null;
        if (f != null) {
            float floatValue = f.floatValue();
            this.D.g = null;
            zm4 zm4Var = this.G;
            if (zm4Var != null) {
                zm4Var.e(null);
            }
            this.G = kp0.M(S0(), null, new nb0(this, floatValue, ne0Var, b), 3);
        }
        if (this.D.a) {
            zm4 zm4Var2 = this.F;
            if (zm4Var2 != null) {
                zm4Var2.e(null);
            }
            this.F = kp0.M(S0(), null, new ej((Object) this, ne0Var, (byte) 8), 3);
        }
    }

    @Override // defpackage.ss1
    public final void x(cb3 cb3Var) {
        vy3 b = hv0.b(cb3Var);
        if (b.equals(this.E)) {
            return;
        }
        this.E = b;
        this.D.a = true;
        o35.P(this);
    }
}
