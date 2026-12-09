package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class gp1 extends rq4 implements pg1 {
    public final /* synthetic */ byte s;
    public boolean t;
    public final /* synthetic */ bp2 u;
    public final /* synthetic */ float v;
    public final /* synthetic */ byte w;
    public final /* synthetic */ int x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ gp1(bp2 bp2Var, float f, int i, int i2, ne0 ne0Var, byte b) {
        super(2, ne0Var);
        this.s = b;
        this.u = bp2Var;
        this.v = f;
        this.w = i;
        this.x = i2;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.s;
        t45 t45Var = t45.a;
        ai0 ai0Var = (ai0) obj;
        ne0 ne0Var = (ne0) obj2;
        switch (b) {
        }
        return ((gp1) r(ne0Var, ai0Var)).t(t45Var);
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        switch (this.s) {
            case u42.s /* 0 */:
                return new gp1(this.u, this.v, this.w, this.x, ne0Var, (byte) 0);
            default:
                return new gp1(this.u, this.v, this.w, this.x, ne0Var, (byte) 1);
        }
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        int i;
        byte b = this.s;
        t45 t45Var = t45.a;
        int i2 = this.x;
        byte b2 = this.w;
        float f = this.v;
        bi0 bi0Var = bi0.o;
        bp2 bp2Var = this.u;
        switch (b) {
            case u42.s /* 0 */:
                boolean z = this.t;
                if (!z) {
                    u42.R(obj);
                    int c = hp1.c(bp2Var, f);
                    if (!bp2Var.j.b() && (i = c % b2) != i2) {
                        this.t = true;
                        if (bp2.j(bp2Var, (c - i) + i2, this) == bi0Var) {
                            break;
                        }
                    }
                } else if (!z) {
                    kp.w("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    u42.R(obj);
                    break;
                }
                break;
            default:
                boolean z2 = this.t;
                if (!z2) {
                    u42.R(obj);
                    int c2 = hp1.c(bp2Var, f);
                    this.t = true;
                    if (bp2Var.f((c2 - (c2 % b2)) + i2, this) == bi0Var) {
                        break;
                    }
                } else if (!z2) {
                    kp.w("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    u42.R(obj);
                    break;
                }
                break;
        }
        return bi0Var;
    }
}
