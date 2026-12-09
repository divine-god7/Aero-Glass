package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class iz extends rq4 implements pg1 {
    public boolean s;
    public /* synthetic */ Object t;
    public final /* synthetic */ kz u;
    public final /* synthetic */ long v;
    public final /* synthetic */ w84 w;
    public final /* synthetic */ float x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iz(kz kzVar, long j, w84 w84Var, float f, ne0 ne0Var) {
        super(2, ne0Var);
        this.u = kzVar;
        this.v = j;
        this.w = w84Var;
        this.x = f;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        return ((iz) r((ne0) obj2, (ai0) obj)).t(t45.a);
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        iz izVar = new iz(this.u, this.v, this.w, this.x, ne0Var);
        izVar.t = obj;
        return izVar;
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        boolean z;
        long j;
        boolean z2;
        boolean z3;
        Object t;
        kz kzVar;
        long j2;
        kz kzVar2 = this.u;
        fz fzVar = kzVar2.c;
        fz fzVar2 = kzVar2.b;
        ai0 ai0Var = (ai0) this.t;
        boolean z4 = this.s;
        t45 t45Var = t45.a;
        if (!z4) {
            u42.R(obj);
            float h = fzVar2.a.h();
            boolean z5 = false;
            long j3 = this.v;
            if (h != 0.0f && Math.signum(z65.d(j3)) == Math.signum(fzVar2.a.h())) {
                z = false;
                z5 = true;
            } else {
                z = false;
            }
            boolean z6 = (fzVar.a.h() != 0.0f && Math.signum(z65.e(j3)) == Math.signum(fzVar.a.h())) ? true : z;
            if (fzVar2.a.h() == 0.0f) {
                z2 = z5;
                j = j3;
            } else {
                j = j3;
                z2 = z5;
                kp0.M(ai0Var, null, new gz(kzVar2, z5, this.v, this.x, null, (byte) 0), 3);
            }
            if (fzVar.a.h() == 0.0f) {
                z3 = z6;
            } else {
                z3 = z6;
                kp0.M(ai0Var, null, new gz(kzVar2, z3, this.v, this.x, null, (byte) 1), 3);
            }
            long a = dm6.a(z2 ? 0.0f : z65.d(j), z3 ? 0.0f : z65.e(j));
            this.t = ai0Var;
            this.s = true;
            w84 w84Var = new w84(this.w.v, this);
            w84Var.u = a;
            t = w84Var.t(t45Var);
            bi0 bi0Var = bi0.o;
            if (t == bi0Var) {
                return bi0Var;
            }
        } else {
            if (!z4) {
                kp.w("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            u42.R(obj);
            t = obj;
        }
        long j4 = ((z65) t).a;
        if (!fzVar2.b || z65.d(j4) == 0.0f) {
            kzVar = kzVar2;
            j2 = j4;
        } else {
            hz hzVar = new hz(kzVar2, j4, this.x, null, (byte) 0);
            kzVar = kzVar2;
            j2 = j4;
            kp0.M(ai0Var, null, hzVar, 3);
        }
        if (fzVar.b && z65.e(j2) != 0.0f) {
            kp0.M(ai0Var, null, new hz(kzVar, j2, this.x, null, (byte) 1), 3);
        }
        return t45Var;
    }
}
