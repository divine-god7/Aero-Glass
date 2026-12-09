package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class j83 extends j24 implements pg1 {
    public k83 q;
    public l83 r;
    public long[] s;
    public int t;
    public boolean u;
    public /* synthetic */ Object v;
    public final /* synthetic */ l83 w;
    public final /* synthetic */ k83 x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j83(l83 l83Var, k83 k83Var, ne0 ne0Var) {
        super(2, ne0Var);
        this.w = l83Var;
        this.x = k83Var;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        return ((j83) r((ne0) obj2, (sb4) obj)).t(t45.a);
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        j83 j83Var = new j83(this.w, this.x, ne0Var);
        j83Var.v = obj;
        return j83Var;
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        sb4 sb4Var;
        l83 l83Var;
        long[] jArr;
        int i;
        k83 k83Var;
        boolean z = this.u;
        if (!z) {
            u42.R(obj);
            sb4Var = (sb4) this.v;
            l83Var = this.w;
            i83 i83Var = l83Var.p;
            jArr = i83Var.c;
            i = i83Var.e;
            k83Var = this.x;
        } else {
            if (!z) {
                kp.w("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i = this.t;
            jArr = this.s;
            l83Var = this.r;
            k83Var = this.q;
            sb4Var = (sb4) this.v;
            u42.R(obj);
        }
        if (i == Integer.MAX_VALUE) {
            return t45.a;
        }
        int i2 = (int) ((jArr[i] >> 31) & 2147483647L);
        k83Var.p = i;
        Object obj2 = l83Var.p.b[i];
        this.v = sb4Var;
        this.q = k83Var;
        this.r = l83Var;
        this.s = jArr;
        this.t = i2;
        this.u = true;
        sb4Var.c(this, obj2);
        return bi0.o;
    }
}
