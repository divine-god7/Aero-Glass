package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class pl3 extends rq4 implements pg1 {
    public boolean s;
    public /* synthetic */ Object t;
    public final /* synthetic */ tl3 u;
    public final /* synthetic */ int v;
    public final /* synthetic */ float w;
    public final /* synthetic */ fg x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pl3(tl3 tl3Var, int i, float f, fg fgVar, ne0 ne0Var) {
        super(2, ne0Var);
        this.u = tl3Var;
        this.v = i;
        this.w = f;
        this.x = fgVar;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        return ((pl3) r((ne0) obj2, (a84) obj)).t(t45.a);
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        pl3 pl3Var = new pl3(this.u, this.v, this.w, this.x, ne0Var);
        pl3Var.t = obj;
        return pl3Var;
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        int i;
        boolean z = this.s;
        t45 t45Var = t45.a;
        if (z) {
            if (z) {
                u42.R(obj);
                return t45Var;
            }
            kp.w("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        u42.R(obj);
        a84 a84Var = (a84) this.t;
        tl3 tl3Var = this.u;
        xo2 xo2Var = new xo2(a84Var, tl3Var, (byte) 1);
        this.s = true;
        vl3 vl3Var = wl3.a;
        int i2 = this.v;
        tl3Var.q.i(tl3Var.j(new Integer(i2).intValue()));
        boolean z2 = i2 > tl3Var.e;
        int e = (xo2Var.e() - tl3Var.e) + 1;
        if (((z2 && i2 > xo2Var.e()) || (!z2 && i2 < tl3Var.e)) && Math.abs(i2 - tl3Var.e) >= 3) {
            if (z2) {
                i = i2 - e;
                int i3 = tl3Var.e;
                if (i < i3) {
                    i = i3;
                }
            } else {
                int i4 = e + i2;
                i = tl3Var.e;
                if (i4 <= i) {
                    i = i4;
                }
            }
            xo2Var.f(i);
        }
        Object c = ig6.c(0.0f, xo2Var.b(i2) + this.w, this.x, new dm2(new bz3(), xo2Var, (byte) 7), this, 4);
        bi0 bi0Var = bi0.o;
        if (c != bi0Var) {
            c = t45Var;
        }
        return c == bi0Var ? bi0Var : t45Var;
    }
}
