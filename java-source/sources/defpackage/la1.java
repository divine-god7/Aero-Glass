package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class la1 extends rq4 implements pg1 {
    public final /* synthetic */ byte s;
    public byte t;
    public /* synthetic */ Object u;
    public final /* synthetic */ Object v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ la1(Object obj, Object obj2, ne0 ne0Var, byte b) {
        super(2, ne0Var);
        this.s = b;
        this.u = obj;
        this.v = obj2;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.s;
        t45 t45Var = t45.a;
        switch (b) {
            case u42.s /* 0 */:
                return ((la1) r((ne0) obj2, (ai0) obj)).t(t45Var);
            case 1:
                return ((la1) r((ne0) obj2, (ai0) obj)).t(t45Var);
            default:
                return ((la1) r((ne0) obj2, (l15) obj)).t(t45Var);
        }
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        byte b = this.s;
        Object obj2 = this.v;
        switch (b) {
            case u42.s /* 0 */:
                return new la1((ha1) this.u, (yv3) obj2, ne0Var, (byte) 0);
            case 1:
                return new la1((y02) this.u, (ya1) obj2, ne0Var, (byte) 1);
            default:
                la1 la1Var = new la1((h35) obj2, ne0Var);
                la1Var.u = obj;
                return la1Var;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x008c, code lost:
    
        if (defpackage.e44.A(r4, r12) == r5) goto L40;
     */
    @Override // defpackage.ax
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object t(java.lang.Object r13) {
        /*
            Method dump skipped, instructions count: 250
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.la1.t(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public la1(h35 h35Var, ne0 ne0Var) {
        super(2, ne0Var);
        this.s = (byte) 2;
        this.v = h35Var;
    }
}
