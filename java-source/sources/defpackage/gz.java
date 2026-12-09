package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class gz extends rq4 implements pg1 {
    public final /* synthetic */ byte s;
    public boolean t;
    public final /* synthetic */ kz u;
    public final /* synthetic */ boolean v;
    public final /* synthetic */ long w;
    public final /* synthetic */ float x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gz(kz kzVar, boolean z, long j, float f, ne0 ne0Var, byte b) {
        super(2, ne0Var);
        this.s = b;
        this.u = kzVar;
        this.v = z;
        this.w = j;
        this.x = f;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.s;
        t45 t45Var = t45.a;
        ai0 ai0Var = (ai0) obj;
        ne0 ne0Var = (ne0) obj2;
        switch (b) {
        }
        return ((gz) r(ne0Var, ai0Var)).t(t45Var);
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        switch (this.s) {
            case u42.s /* 0 */:
                return new gz(this.u, this.v, this.w, this.x, ne0Var, (byte) 0);
            default:
                return new gz(this.u, this.v, this.w, this.x, ne0Var, (byte) 1);
        }
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        float x;
        byte b = this.s;
        t45 t45Var = t45.a;
        float f = this.x;
        long j = this.w;
        boolean z = this.v;
        kz kzVar = this.u;
        bi0 bi0Var = bi0.o;
        switch (b) {
            case u42.s /* 0 */:
                boolean z2 = this.t;
                if (!z2) {
                    u42.R(obj);
                    fz fzVar = kzVar.b;
                    x = z ? b33.x(z65.d(j), -f, f) : 0.0f;
                    this.t = true;
                    if (fzVar.b(x, this) == bi0Var) {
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
            default:
                boolean z3 = this.t;
                if (!z3) {
                    u42.R(obj);
                    fz fzVar2 = kzVar.c;
                    x = z ? b33.x(z65.e(j), -f, f) : 0.0f;
                    this.t = true;
                    if (fzVar2.b(x, this) == bi0Var) {
                        break;
                    }
                } else if (!z3) {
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
