package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class u84 extends rq4 implements pg1 {
    public x84 s;
    public dz3 t;
    public long u;
    public boolean v;
    public /* synthetic */ Object w;
    public final /* synthetic */ x84 x;
    public final /* synthetic */ dz3 y;
    public final /* synthetic */ long z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u84(x84 x84Var, dz3 dz3Var, long j, ne0 ne0Var) {
        super(2, ne0Var);
        this.x = x84Var;
        this.y = dz3Var;
        this.z = j;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        return ((u84) r((ne0) obj2, (v84) obj)).t(t45.a);
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        u84 u84Var = new u84(this.x, this.y, this.z, ne0Var);
        u84Var.w = obj;
        return u84Var;
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        x84 x84Var;
        dz3 dz3Var;
        x84 x84Var2;
        long j;
        boolean z = this.v;
        li3 li3Var = li3.p;
        if (!z) {
            u42.R(obj);
            v84 v84Var = (v84) this.w;
            x84Var = this.x;
            t84 t84Var = new t84(x84Var, v84Var);
            u91 u91Var = x84Var.c;
            dz3 dz3Var2 = this.y;
            long j2 = dz3Var2.o;
            li3 li3Var2 = x84Var.d;
            long j3 = this.z;
            float e = x84Var.e(li3Var2 == li3Var ? z65.d(j3) : z65.e(j3));
            this.w = x84Var;
            this.s = x84Var;
            this.t = dz3Var2;
            this.u = j2;
            this.v = true;
            obj = u91Var.a(t84Var, e, this);
            bi0 bi0Var = bi0.o;
            if (obj == bi0Var) {
                return bi0Var;
            }
            dz3Var = dz3Var2;
            x84Var2 = x84Var;
            j = j2;
        } else {
            if (!z) {
                kp.w("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j = this.u;
            dz3Var = this.t;
            x84Var = this.s;
            x84Var2 = (x84) this.w;
            u42.R(obj);
        }
        float e2 = x84Var2.e(((Number) obj).floatValue());
        dz3Var.o = x84Var.d == li3Var ? z65.b(j, e2, 0.0f, 2) : z65.b(j, 0.0f, e2, 1);
        return t45.a;
    }
}
