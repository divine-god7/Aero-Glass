package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class s4 extends rq4 implements pg1 {
    public final /* synthetic */ byte s;
    public boolean t;
    public Object u;
    public Object v;
    public final /* synthetic */ Object w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s4(tl3 tl3Var, w83 w83Var, w83 w83Var2, ne0 ne0Var) {
        super(2, ne0Var);
        this.s = (byte) 7;
        this.u = tl3Var;
        this.w = w83Var;
        this.v = w83Var2;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.s;
        t45 t45Var = t45.a;
        switch (b) {
            case u42.s /* 0 */:
                ((s4) r((ne0) obj2, (ai0) obj)).t(t45Var);
                return bi0.o;
            case 1:
                return ((s4) r((ne0) obj2, (ai0) obj)).t(t45Var);
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                return ((s4) r((ne0) obj2, (a84) obj)).t(t45Var);
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                return ((s4) r((ne0) obj2, (ai0) obj)).t(t45Var);
            case su3.LONG_FIELD_NUMBER /* 4 */:
                return ((s4) r((ne0) obj2, (ai0) obj)).t(t45Var);
            case 5:
                return ((s4) r((ne0) obj2, (ai0) obj)).t(t45Var);
            case 6:
                return ((s4) r((ne0) obj2, (ai0) obj)).t(t45Var);
            default:
                return ((s4) r((ne0) obj2, (ai0) obj)).t(t45Var);
        }
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        byte b = this.s;
        Object obj2 = this.w;
        switch (b) {
            case u42.s /* 0 */:
                return new s4((or2) this.u, (el1) this.v, (w83) obj2, ne0Var, (byte) 0);
            case 1:
                s4 s4Var = new s4(this.v, obj2, ne0Var, (byte) 1);
                s4Var.u = obj;
                return s4Var;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                s4 s4Var2 = new s4(this.v, obj2, ne0Var, (byte) 2);
                s4Var2.u = obj;
                return s4Var2;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                return new s4((pq0) this.u, (b93) this.v, (pg1) obj2, ne0Var, (byte) 3);
            case su3.LONG_FIELD_NUMBER /* 4 */:
                s4 s4Var3 = new s4(this.v, obj2, ne0Var, (byte) 4);
                s4Var3.u = obj;
                return s4Var3;
            case 5:
                return new s4((i10) obj2, ne0Var);
            case 6:
                s4 s4Var4 = new s4(this.v, obj2, ne0Var, (byte) 6);
                s4Var4.u = obj;
                return s4Var4;
            default:
                return new s4((tl3) this.u, (w83) obj2, (w83) this.v, ne0Var);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00bf A[Catch: all -> 0x0092, TryCatch #1 {all -> 0x0092, blocks: (B:32:0x008e, B:33:0x00b7, B:35:0x00bf, B:36:0x00cd, B:43:0x00db, B:45:0x00a9, B:49:0x00de, B:53:0x00e4, B:54:0x00e5, B:61:0x00a3, B:38:0x00ce, B:40:0x00d4), top: B:28:0x0082, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00e6  */
    /* JADX WARN: Type inference failed for: r4v17, types: [v40] */
    /* JADX WARN: Type inference failed for: r6v4, types: [b0, v40, zv3] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:42:0x00b3 -> B:29:0x00b7). Please report as a decompilation issue!!! */
    @Override // defpackage.ax
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object t(java.lang.Object r14) {
        /*
            Method dump skipped, instructions count: 678
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s4.t(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s4(i10 i10Var, ne0 ne0Var) {
        super(2, ne0Var);
        this.s = (byte) 5;
        this.w = i10Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ s4(Object obj, Object obj2, ne0 ne0Var, byte b) {
        super(2, ne0Var);
        this.s = b;
        this.v = obj;
        this.w = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ s4(Object obj, Object obj2, Object obj3, ne0 ne0Var, byte b) {
        super(2, ne0Var);
        this.s = b;
        this.u = obj;
        this.v = obj2;
        this.w = obj3;
    }
}
