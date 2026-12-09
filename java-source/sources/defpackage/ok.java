package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class ok extends rq4 implements pg1 {
    public yv3 s;
    public boolean t;
    public /* synthetic */ Object u;
    public final /* synthetic */ int v;
    public final /* synthetic */ s32 w;
    public final /* synthetic */ bk x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ok(int i, s32 s32Var, bk bkVar, ne0 ne0Var) {
        super(2, ne0Var);
        this.v = i;
        this.w = s32Var;
        this.x = bkVar;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        return ((ok) r((ne0) obj2, (yv3) obj)).t(t45.a);
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        ok okVar = new ok(this.v, this.w, this.x, ne0Var);
        okVar.u = obj;
        return okVar;
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        z8 o;
        yv3 yv3Var = (yv3) this.u;
        boolean z = this.t;
        if (!z) {
            u42.R(obj);
            int i = this.v;
            if (i > 0) {
                s32 s32Var = this.w;
                bk bkVar = this.x;
                o = s32Var.o(bkVar, i);
                if (o == null) {
                    this.u = null;
                    this.s = yv3Var;
                    this.t = true;
                    obj = s32Var.m(bkVar, i, this);
                    bi0 bi0Var = bi0.o;
                    if (obj == bi0Var) {
                        return bi0Var;
                    }
                }
                yv3Var.setValue(o);
            }
            return t45.a;
        }
        if (!z) {
            kp.w("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        yv3Var = this.s;
        u42.R(obj);
        o = (z8) obj;
        yv3Var.setValue(o);
        return t45.a;
    }
}
