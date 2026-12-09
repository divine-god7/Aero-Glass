package defpackage;

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class lg5 implements dx3 {
    public final dx3 a;
    public final dx3 b;
    public final y64 c;
    public final dx3 d;

    public lg5(dx3 dx3Var, dx3 dx3Var2, y64 y64Var, dx3 dx3Var3) {
        this.a = dx3Var;
        this.b = dx3Var2;
        this.c = y64Var;
        this.d = dx3Var3;
    }

    @Override // defpackage.cx3
    public final Object get() {
        Executor executor = (Executor) this.a.get();
        h54 h54Var = (h54) this.b.get();
        ki0 ki0Var = (ki0) this.c.get();
        h54 h54Var2 = (h54) this.d.get();
        m40 m40Var = new m40();
        m40Var.p = executor;
        m40Var.q = h54Var;
        m40Var.o = ki0Var;
        m40Var.r = h54Var2;
        return m40Var;
    }
}
