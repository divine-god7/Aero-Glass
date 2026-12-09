package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class mx1 implements bg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ s85 p;

    public /* synthetic */ mx1(s85 s85Var, byte b) {
        this.o = b;
        this.p = s85Var;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        byte b = this.o;
        t45 t45Var = t45.a;
        s85 s85Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                s85Var.l(((Float) obj).floatValue(), b95.o);
                break;
            default:
                c23 c23Var = s85Var.a;
                if (c23Var != null) {
                    s85Var.b(new o85(s85Var, c23Var, (byte) 0));
                    break;
                }
                break;
        }
        return t45Var;
    }
}
