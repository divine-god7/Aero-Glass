package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ld2 {
    public final yj4 a;
    public md2 b;
    public kc1 c;

    public ld2(yj4 yj4Var) {
        this.a = yj4Var;
    }

    public final md2 a() {
        md2 md2Var = this.b;
        if (md2Var != null) {
            return md2Var;
        }
        x92.g0("keyboardActions");
        throw null;
    }

    public final boolean b(int i) {
        bg1 bg1Var;
        yj4 yj4Var;
        if (i == 7) {
            bg1Var = a().a;
        } else {
            if (i == 2) {
                a();
            } else if (i == 6) {
                a();
            } else if (i == 5) {
                a();
            } else if (i == 3) {
                bg1Var = a().b;
            } else if (i == 4) {
                a();
            } else if (i != 1 && i != 0) {
                kp.w("invalid ImeAction");
                return false;
            }
            bg1Var = null;
        }
        if (bg1Var != null) {
            bg1Var.k(this);
            return true;
        }
        if (i == 6) {
            kc1 kc1Var = this.c;
            if (kc1Var != null) {
                ((mc1) kc1Var).g(1, true);
                return true;
            }
            x92.g0("focusManager");
            throw null;
        }
        if (i != 5) {
            if (i != 7 || (yj4Var = this.a) == null) {
                return false;
            }
            ((qr0) yj4Var).a();
            return true;
        }
        kc1 kc1Var2 = this.c;
        if (kc1Var2 != null) {
            ((mc1) kc1Var2).g(2, true);
            return true;
        }
        x92.g0("focusManager");
        throw null;
    }
}
