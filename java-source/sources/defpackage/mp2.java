package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class mp2 implements be5 {
    public zf1 a;
    public tm3 b;
    public final tm3 c = ux5.x(Boolean.FALSE);

    public final long a() {
        lv0 lv0Var;
        tm3 tm3Var = this.b;
        if (tm3Var == null) {
            zf1 zf1Var = this.a;
            if (zf1Var == null || (lv0Var = (lv0) zf1Var.a()) == null) {
                lv0Var = lv0.c;
            }
            tm3Var = ux5.x(lv0Var);
            this.b = tm3Var;
            this.a = null;
        }
        return ((lv0) tm3Var.getValue()).a();
    }

    public final boolean b() {
        return ((Boolean) this.c.getValue()).booleanValue();
    }
}
