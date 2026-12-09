package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class my0 implements bg1 {
    public final /* synthetic */ ez3 o;
    public final /* synthetic */ ny0 p;
    public final /* synthetic */ k44 q;

    public my0(ez3 ez3Var, ny0 ny0Var, k44 k44Var) {
        this.o = ez3Var;
        this.p = ny0Var;
        this.q = k44Var;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        l25 l25Var = (l25) obj;
        ny0 ny0Var = (ny0) l25Var;
        if (!((c8) ((n6) x92.Y(this.p)).m17getDragAndDropManager()).b.contains(ny0Var) || !ku6.d(ny0Var, lu6.a(this.q))) {
            return k25.o;
        }
        this.o.o = l25Var;
        return k25.q;
    }
}
