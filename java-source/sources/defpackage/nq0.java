package defpackage;

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class nq0 implements dx3 {
    public final dx3 a;
    public final dx3 b;
    public final y64 c;
    public final dx3 d;
    public final dx3 e;

    public nq0(dx3 dx3Var, dx3 dx3Var2, y64 y64Var, dx3 dx3Var3, dx3 dx3Var4) {
        this.a = dx3Var;
        this.b = dx3Var2;
        this.c = y64Var;
        this.d = dx3Var3;
        this.e = dx3Var4;
    }

    @Override // defpackage.cx3
    public final Object get() {
        return new mq0((Executor) this.a.get(), (k43) this.b.get(), (ki0) this.c.get(), (h54) this.d.get(), (h54) this.e.get());
    }
}
