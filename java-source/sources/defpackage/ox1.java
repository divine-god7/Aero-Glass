package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class ox1 implements zf1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ s85 p;

    public /* synthetic */ ox1(s85 s85Var, byte b) {
        this.o = b;
        this.p = s85Var;
    }

    @Override // defpackage.zf1
    public final Object a() {
        byte b = this.o;
        t45 t45Var = t45.a;
        s85 s85Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                s85Var.c(w85.q);
                break;
            case 1:
                try {
                    gc gcVar = s85Var.s;
                    if (gcVar != null) {
                        yk2.j(gcVar);
                    }
                } catch (RuntimeException unused) {
                }
                s85Var.s = null;
                break;
            default:
                s85Var.c(w85.r);
                break;
        }
        return t45Var;
    }
}
