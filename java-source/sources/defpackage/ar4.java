package defpackage;

import java.io.Serializable;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
final class ar4 extends m53 {
    public final Serializable a;
    public final zq4 b;

    public ar4(Serializable serializable, zq4 zq4Var) {
        this.a = serializable;
        this.b = zq4Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ar4)) {
            return false;
        }
        ar4 ar4Var = (ar4) obj;
        return this.a.equals(ar4Var.a) && this.b == ar4Var.b;
    }

    @Override // defpackage.m53
    public final f53 h() {
        return new br4(this.a, this.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    @Override // defpackage.m53
    public final void i(f53 f53Var) {
        br4 br4Var = (br4) f53Var;
        br4Var.getClass();
        Serializable serializable = br4Var.C;
        Serializable serializable2 = this.a;
        if (serializable2.equals(serializable)) {
            return;
        }
        br4Var.C = serializable2;
        if (!br4Var.B || ((Boolean) x92.s(br4Var, zy3.a)).booleanValue()) {
            return;
        }
        zm4 zm4Var = br4Var.F;
        if (zm4Var != null) {
            zm4Var.e(null);
        }
        br4Var.F = kp0.M(br4Var.S0(), null, new m70(br4Var, null, (byte) 8), 3);
    }

    public final String toString() {
        return "SymbolEffectElement(trigger=" + this.a + ", effect=" + this.b + ")";
    }
}
