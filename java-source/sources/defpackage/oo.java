package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class oo extends rq4 implements pg1 {
    public final /* synthetic */ byte s = 0;
    public boolean t;
    public final /* synthetic */ re u;
    public final /* synthetic */ w83 v;
    public final /* synthetic */ w83 w;
    public final /* synthetic */ boolean x;
    public final /* synthetic */ Object y;
    public final /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oo(lz2 lz2Var, String str, re reVar, w83 w83Var, w83 w83Var2, boolean z, ne0 ne0Var) {
        super(2, ne0Var);
        this.y = lz2Var;
        this.z = str;
        this.u = reVar;
        this.v = w83Var;
        this.w = w83Var2;
        this.x = z;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.s;
        t45 t45Var = t45.a;
        ai0 ai0Var = (ai0) obj;
        ne0 ne0Var = (ne0) obj2;
        switch (b) {
        }
        return ((oo) r(ne0Var, ai0Var)).t(t45Var);
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        byte b = this.s;
        Object obj2 = this.z;
        switch (b) {
            case u42.s /* 0 */:
                w83 w83Var = this.v;
                w83 w83Var2 = this.w;
                return new oo(this.y, this.u, this.x, (re) obj2, w83Var, w83Var2, ne0Var);
            default:
                return new oo((lz2) this.y, (String) obj2, this.u, this.v, this.w, this.x, ne0Var);
        }
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        byte b = this.s;
        t45 t45Var = t45.a;
        Object obj2 = this.z;
        bi0 bi0Var = bi0.o;
        switch (b) {
            case u42.s /* 0 */:
                boolean z = this.t;
                if (!z) {
                    u42.R(obj);
                    w83 w83Var = this.w;
                    no noVar = new no(this.y, this.u, this.x, (re) obj2, this.v, w83Var, null);
                    this.t = true;
                    if (n63.o(noVar, this) == bi0Var) {
                        break;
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
                    if (!x92.j(((lz2) this.y).a(), (String) obj2) && !((Boolean) this.v.getValue()).booleanValue() && !i47.d(this.w)) {
                        re reVar = this.u;
                        if (((Number) reVar.d()).floatValue() != 0.0f) {
                            this.t = true;
                            if (i47.g(this.x, reVar, 0.0f, 0.0f, this) == bi0Var) {
                                break;
                            }
                        }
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oo(Object obj, re reVar, boolean z, re reVar2, w83 w83Var, w83 w83Var2, ne0 ne0Var) {
        super(2, ne0Var);
        this.y = obj;
        this.u = reVar;
        this.x = z;
        this.z = reVar2;
        this.v = w83Var;
        this.w = w83Var2;
    }
}
