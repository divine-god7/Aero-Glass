package defpackage;

import java.util.HashMap;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class h25 {
    public final pv a;
    public final String b;
    public final b41 c;
    public final q15 d;
    public final i25 e;

    public h25(pv pvVar, String str, b41 b41Var, q15 q15Var, i25 i25Var) {
        this.a = pvVar;
        this.b = str;
        this.c = b41Var;
        this.d = q15Var;
        this.e = i25Var;
    }

    public final void a(mu muVar, j25 j25Var) {
        q15 q15Var = this.d;
        if (q15Var == null) {
            kp.t("Null transformer");
            return;
        }
        i25 i25Var = this.e;
        mq0 mq0Var = i25Var.c;
        pv b = this.a.b(muVar.b);
        nu nuVar = new nu();
        nuVar.i = new HashMap();
        nuVar.g = Long.valueOf(i25Var.a.j());
        nuVar.h = Long.valueOf(i25Var.b.j());
        nuVar.a = this.b;
        nuVar.f = new y31(this.c, (byte[]) q15Var.apply(muVar.a));
        nuVar.d = null;
        mq0Var.b.execute(new kq0(mq0Var, b, j25Var, nuVar.b(), (byte) 0));
    }
}
