package defpackage;

import android.content.Context;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class r55 implements dx3 {
    public final dx3 a;
    public final dx3 b;
    public final dx3 c;
    public final y64 d;
    public final dx3 e;
    public final dx3 f;
    public final dx3 g;

    public r55(dx3 dx3Var, dx3 dx3Var2, dx3 dx3Var3, y64 y64Var, dx3 dx3Var4, dx3 dx3Var5, dx3 dx3Var6) {
        this.a = dx3Var;
        this.b = dx3Var2;
        this.c = dx3Var3;
        this.d = y64Var;
        this.e = dx3Var4;
        this.f = dx3Var5;
        this.g = dx3Var6;
    }

    @Override // defpackage.cx3
    public final Object get() {
        Context context = (Context) this.a.get();
        k43 k43Var = (k43) this.b.get();
        h54 h54Var = (h54) this.c.get();
        ki0 ki0Var = (ki0) this.d.get();
        Executor executor = (Executor) this.e.get();
        h54 h54Var2 = (h54) this.f.get();
        av1 av1Var = new av1((byte) 26);
        av6 av6Var = new av6((byte) 25);
        h54 h54Var3 = (h54) this.g.get();
        yu yuVar = new yu();
        yuVar.a = context;
        yuVar.b = k43Var;
        yuVar.c = h54Var;
        yuVar.d = ki0Var;
        yuVar.e = executor;
        yuVar.f = h54Var2;
        yuVar.g = av1Var;
        yuVar.h = av6Var;
        yuVar.i = h54Var3;
        return yuVar;
    }
}
