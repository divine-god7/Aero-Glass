package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class am implements pg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ bk p;
    public final /* synthetic */ s32 q;
    public final /* synthetic */ float r;
    public final /* synthetic */ pg1 s;

    public /* synthetic */ am(bk bkVar, s32 s32Var, float f, pg1 pg1Var, int i, byte b) {
        this.o = b;
        this.p = bkVar;
        this.q = s32Var;
        this.r = f;
        this.s = pg1Var;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.o;
        t45 t45Var = t45.a;
        switch (b) {
            case u42.s /* 0 */:
                ((Integer) obj2).getClass();
                int Z = e44.Z(1);
                qm.j(this.p, this.q, this.r, this.s, (ih1) obj, Z);
                break;
            default:
                ((Integer) obj2).getClass();
                int Z2 = e44.Z(1);
                ps1.L(this.p, this.q, this.r, this.s, (ih1) obj, Z2);
                break;
        }
        return t45Var;
    }
}
