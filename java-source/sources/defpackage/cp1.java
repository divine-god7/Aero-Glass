package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class cp1 implements ia1 {
    public final /* synthetic */ bp2 o;
    public final /* synthetic */ float p;
    public final /* synthetic */ byte q;
    public final /* synthetic */ w83 r;
    public final /* synthetic */ w83 s;

    /* JADX WARN: Multi-variable type inference failed */
    public cp1(bp2 bp2Var, float f, int i, w83 w83Var, w83 w83Var2) {
        this.o = bp2Var;
        this.p = f;
        this.q = i;
        this.r = w83Var;
        this.s = w83Var2;
    }

    @Override // defpackage.ia1
    public final Object m(Object obj, ne0 ne0Var) {
        ((Boolean) obj).getClass();
        int c = hp1.c(this.o, this.p) % this.q;
        if (c != ((Number) this.r.getValue()).intValue()) {
            ((bg1) this.s.getValue()).k(new Integer(c));
        }
        return t45.a;
    }
}
