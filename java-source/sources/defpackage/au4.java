package defpackage;

import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class au4 {
    public final rg a;
    public final iw4 b;
    public final boolean e;
    public final tu0 g;
    public final od1 h;
    public final List i;
    public sk2 j;
    public pk2 k;
    public final int c = Integer.MAX_VALUE;
    public final boolean d = true;
    public final boolean f = true;

    public au4(rg rgVar, tu0 tu0Var, od1 od1Var, iw4 iw4Var, List list, boolean z) {
        this.a = rgVar;
        this.b = iw4Var;
        this.e = z;
        this.g = tu0Var;
        this.h = od1Var;
        this.i = list;
    }

    public final void a(pk2 pk2Var) {
        sk2 sk2Var = this.j;
        if (sk2Var == null || pk2Var != this.k || sk2Var.b()) {
            this.k = pk2Var;
            sk2Var = new sk2(this.a, this.g, this.h, tn4.f(this.b, pk2Var), this.i, this.e);
        }
        this.j = sk2Var;
    }
}
