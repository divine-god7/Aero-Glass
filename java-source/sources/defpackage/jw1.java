package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class jw1 extends rq4 implements pg1 {
    public final /* synthetic */ Object A;
    public final /* synthetic */ byte s = 0;
    public byte t;
    public final /* synthetic */ boolean u;
    public final /* synthetic */ boolean v;
    public final /* synthetic */ w83 w;
    public /* synthetic */ Object x;
    public final /* synthetic */ Object y;
    public final /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jw1(boolean z, bg1 bg1Var, ef4 ef4Var, zf3 zf3Var, boolean z2, zf1 zf1Var, w83 w83Var, ne0 ne0Var) {
        super(2, ne0Var);
        this.u = z;
        this.x = bg1Var;
        this.y = ef4Var;
        this.z = zf3Var;
        this.v = z2;
        this.A = zf1Var;
        this.w = w83Var;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.s;
        t45 t45Var = t45.a;
        ai0 ai0Var = (ai0) obj;
        ne0 ne0Var = (ne0) obj2;
        switch (b) {
        }
        return ((jw1) r(ne0Var, ai0Var)).t(t45Var);
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        byte b = this.s;
        Object obj2 = this.A;
        Object obj3 = this.z;
        Object obj4 = this.y;
        switch (b) {
            case u42.s /* 0 */:
                jw1 jw1Var = new jw1((sy1) obj4, this.u, this.v, this.w, (w83) obj3, (be5) obj2, ne0Var);
                jw1Var.x = obj;
                return jw1Var;
            default:
                w83 w83Var = this.w;
                return new jw1(this.u, (bg1) this.x, (ef4) obj4, (zf3) obj3, this.v, (zf1) obj2, w83Var, ne0Var);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0152  */
    @Override // defpackage.ax
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object t(java.lang.Object r17) {
        /*
            Method dump skipped, instructions count: 392
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jw1.t(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jw1(sy1 sy1Var, boolean z, boolean z2, w83 w83Var, w83 w83Var2, be5 be5Var, ne0 ne0Var) {
        super(2, ne0Var);
        this.y = sy1Var;
        this.u = z;
        this.v = z2;
        this.w = w83Var;
        this.z = w83Var2;
        this.A = be5Var;
    }
}
