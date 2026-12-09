package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class fp1 extends rq4 implements pg1 {
    public boolean s;
    public final /* synthetic */ bp2 t;
    public final /* synthetic */ float u;
    public final /* synthetic */ byte v;
    public final /* synthetic */ w83 w;
    public final /* synthetic */ w83 x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public fp1(bp2 bp2Var, float f, int i, w83 w83Var, w83 w83Var2, ne0 ne0Var) {
        super(2, ne0Var);
        this.t = bp2Var;
        this.u = f;
        this.v = i;
        this.w = w83Var;
        this.x = w83Var2;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        return ((fp1) r((ne0) obj2, (ai0) obj)).t(t45.a);
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        return new fp1(this.t, this.u, this.v, this.w, this.x, ne0Var);
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        boolean z = this.s;
        if (!z) {
            u42.R(obj);
            zm zmVar = new zm(o35.W(new bp1(this.t, (byte) 0)), (byte) 3);
            cp1 cp1Var = new cp1(this.t, this.u, this.v, this.w, this.x);
            this.s = true;
            Object b = zmVar.b(cp1Var, this);
            bi0 bi0Var = bi0.o;
            if (b == bi0Var) {
                return bi0Var;
            }
        } else {
            if (!z) {
                kp.w("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            u42.R(obj);
        }
        return t45.a;
    }
}
