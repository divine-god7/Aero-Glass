package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class ep implements ia1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ gp p;

    public /* synthetic */ ep(gp gpVar, byte b) {
        this.o = b;
        this.p = gpVar;
    }

    @Override // defpackage.ia1
    public final Object m(Object obj, ne0 ne0Var) {
        byte b = this.o;
        t45 t45Var = t45.a;
        gp gpVar = this.p;
        switch (b) {
            case u42.s /* 0 */:
                gpVar.f.j((nh) obj);
                return t45Var;
            default:
                Object a = gpVar.a(ne0Var);
                return a == bi0.o ? a : t45Var;
        }
    }
}
