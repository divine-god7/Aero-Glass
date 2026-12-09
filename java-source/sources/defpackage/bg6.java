package defpackage;

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class bg6 {
    public static final jy0 a = new jy0();

    public static a36 a(sp4 sp4Var) {
        f06 f06Var = (f06) w43.c().a(f06.class);
        nk6 nk6Var = (nk6) f06Var.a.e(sp4Var);
        Executor executor = (Executor) f06Var.b.a.get();
        w57 b = x57.b();
        a36 a36Var = new a36(nk6Var, executor);
        q71 q71Var = new q71();
        q71Var.c = fx6.p;
        mz6 mz6Var = new mz6((byte) 1);
        mz6Var.q = sp4Var.a();
        mz6Var.p = nx6.p;
        q71Var.d = new r27(mz6Var);
        x06.a(1, new ge5(b, new h77(q71Var, 1), px6.L4, b.c(), (byte) 11));
        return a36Var;
    }
}
