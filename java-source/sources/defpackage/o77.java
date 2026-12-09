package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class o77 extends p77 {
    public static final p77 e;

    static {
        p77 a = new o77(null, new gh4(0)).a();
        e = a;
        o77 o77Var = new o77(a, new gh4(0));
        boolean z = !o77Var.c;
        Boolean bool = Boolean.TRUE;
        uy5.h("Can't mutate after handing to trace", z);
        uy5.h("Key already present", !o77Var.b());
        o77Var.b.put(p77.d, bool);
        o77Var.a();
    }
}
