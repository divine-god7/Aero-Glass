package defpackage;

import java.io.Serializable;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class br4 extends f53 implements g01, lc0 {
    public Serializable C;
    public final zq4 D;
    public final re E;
    public zm4 F;

    public br4(Serializable serializable, zq4 zq4Var) {
        this.C = serializable;
        this.D = zq4Var;
        this.E = u42.a(zq4Var.o);
    }

    @Override // defpackage.g01
    public final void Y(il2 il2Var) {
        d40 d40Var = il2Var.o;
        float floatValue = ((Number) this.E.d()).floatValue();
        zq4 zq4Var = this.D;
        if (floatValue >= zq4Var.o) {
            il2Var.a();
            return;
        }
        int ordinal = zq4Var.ordinal();
        if (ordinal != 0) {
            if (ordinal != 1) {
                g24.c();
                return;
            }
            float intBitsToFloat = Float.intBitsToFloat((int) (d40Var.d() >> 32)) * cr4.b.h(floatValue);
            ((m04) d40Var.p.o).s(intBitsToFloat, 0.0f);
            try {
                il2Var.a();
                return;
            } finally {
                ((m04) d40Var.p.o).s(-intBitsToFloat, -0.0f);
            }
        }
        float h = cr4.a.h(floatValue);
        long o0 = d40Var.o0();
        sk skVar = d40Var.p;
        long t = skVar.t();
        skVar.i().o();
        try {
            ((m04) skVar.o).q(h, h, o0);
            il2Var.a();
        } finally {
            ru3.w(skVar, t);
        }
    }
}
