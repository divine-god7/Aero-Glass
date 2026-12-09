package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class yu4 {
    public pk2 a;
    public tu0 b;
    public od1 c;
    public iw4 d;
    public Object e;
    public final tm3 f = ux5.x(Boolean.TRUE);
    public long g = 0;

    public yu4(pk2 pk2Var, tu0 tu0Var, od1 od1Var, iw4 iw4Var, Object obj) {
        this.a = pk2Var;
        this.b = tu0Var;
        this.c = od1Var;
        this.d = iw4Var;
        this.e = obj;
    }

    public static void a(yu4 yu4Var, pk2 pk2Var, tu0 tu0Var, iw4 iw4Var, int i) {
        if ((i & 1) != 0) {
            pk2Var = yu4Var.a;
        }
        if ((i & 2) != 0) {
            tu0Var = yu4Var.b;
        }
        od1 od1Var = yu4Var.c;
        if ((i & 8) != 0) {
            iw4Var = yu4Var.d;
        }
        Object obj = yu4Var.e;
        pk2 pk2Var2 = yu4Var.a;
        tm3 tm3Var = yu4Var.f;
        if (pk2Var == pk2Var2 && x92.j(tu0Var, yu4Var.b) && x92.j(od1Var, yu4Var.c) && x92.j(iw4Var, yu4Var.d)) {
            if (x92.j(obj, yu4Var.e)) {
                return;
            }
            yu4Var.e = obj;
            tm3Var.setValue(Boolean.TRUE);
            return;
        }
        yu4Var.a = pk2Var;
        yu4Var.b = tu0Var;
        yu4Var.c = od1Var;
        yu4Var.d = iw4Var;
        tm3Var.setValue(Boolean.TRUE);
    }
}
