package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class xd extends rq4 implements pg1 {
    public byte s;
    public final /* synthetic */ boolean t;
    public final /* synthetic */ zd u;
    public final /* synthetic */ long v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xd(boolean z, zd zdVar, long j, ne0 ne0Var) {
        super(2, ne0Var);
        this.t = z;
        this.u = zdVar;
        this.v = j;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        return ((xd) r((ne0) obj2, (ai0) obj)).t(t45.a);
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        return new xd(this.t, this.u, this.v, ne0Var);
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        byte b = this.s;
        if (b == 0) {
            u42.R(obj);
            da3 da3Var = this.u.o;
            bi0 bi0Var = bi0.o;
            if (this.t) {
                this.s = (byte) 2;
                Object a = da3Var.a(this.v, 0L, this);
                if (a != bi0Var) {
                    obj = a;
                    long j = ((z65) obj).a;
                }
            } else {
                this.s = (byte) 1;
                Object a2 = da3Var.a(0L, this.v, this);
                if (a2 != bi0Var) {
                    obj = a2;
                    long j2 = ((z65) obj).a;
                }
            }
            return bi0Var;
        }
        if (b == 1) {
            u42.R(obj);
            long j22 = ((z65) obj).a;
        } else {
            if (b != 2) {
                kp.w("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            u42.R(obj);
            long j3 = ((z65) obj).a;
        }
        return t45.a;
    }
}
