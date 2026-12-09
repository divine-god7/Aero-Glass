package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class v94 {
    public final Object a;
    public final qg1 b;
    public final qg1 c;
    public final Object d;
    public final rq4 e;
    public final qg1 f;
    public Object g;
    public int h = -1;
    public final /* synthetic */ x94 i;

    public v94(x94 x94Var, Object obj, qg1 qg1Var, qg1 qg1Var2, Object obj2, rq4 rq4Var, qg1 qg1Var3) {
        this.i = x94Var;
        this.a = obj;
        this.b = qg1Var;
        this.c = qg1Var2;
        this.d = obj2;
        this.e = rq4Var;
        this.f = qg1Var3;
    }

    public final void a() {
        Object obj = this.g;
        if (obj instanceof u94) {
            ((u94) obj).h(this.h, this.i.o);
            return;
        }
        gx0 gx0Var = obj instanceof gx0 ? (gx0) obj : null;
        if (gx0Var != null) {
            gx0Var.a();
        }
    }
}
