package defpackage;

import android.content.Context;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class wm extends rq4 implements pg1 {
    public final /* synthetic */ byte s;
    public byte t;
    public Object u;
    public Object v;
    public Object w;
    public final /* synthetic */ Object x;
    public final /* synthetic */ Object y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wm(gk2 gk2Var, sy1 sy1Var, fz1 fz1Var, w83 w83Var, w83 w83Var2, ne0 ne0Var) {
        super(2, ne0Var);
        this.s = (byte) 2;
        this.u = gk2Var;
        this.v = sy1Var;
        this.w = fz1Var;
        this.x = w83Var;
        this.y = w83Var2;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.s;
        bi0 bi0Var = bi0.o;
        t45 t45Var = t45.a;
        ai0 ai0Var = (ai0) obj;
        ne0 ne0Var = (ne0) obj2;
        switch (b) {
            case u42.s /* 0 */:
                return ((wm) r(ne0Var, ai0Var)).t(t45Var);
            case 1:
                ((wm) r(ne0Var, ai0Var)).t(t45Var);
                return bi0Var;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                return ((wm) r(ne0Var, ai0Var)).t(t45Var);
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                ((wm) r(ne0Var, ai0Var)).t(t45Var);
                return bi0Var;
            default:
                return ((wm) r(ne0Var, ai0Var)).t(t45Var);
        }
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        byte b = this.s;
        Object obj2 = this.y;
        Object obj3 = this.x;
        switch (b) {
            case u42.s /* 0 */:
                return new wm((y02) this.v, (kf2) obj3, (fn) obj2, ne0Var);
            case 1:
                wm wmVar = new wm((w83) this.w, (Context) obj3, (i10) obj2, ne0Var);
                wmVar.v = obj;
                return wmVar;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                return new wm((gk2) this.u, (sy1) this.v, (fz1) this.w, (w83) obj3, (w83) obj2, ne0Var);
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                wm wmVar2 = new wm(obj3, obj2, ne0Var, (byte) 3);
                wmVar2.w = obj;
                return wmVar2;
            default:
                return new wm(obj3, obj2, ne0Var, (byte) 4);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:107:0x0238, code lost:
    
        if (defpackage.e44.B(r2, r5, r20) == r10) goto L108;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x0243, code lost:
    
        if (defpackage.w70.y(3000, r20) == r10) goto L108;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:?, code lost:
    
        return r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x0264, code lost:
    
        if (r0 == r10) goto L108;
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x021c, code lost:
    
        if (r2 == r10) goto L108;
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x01ff, code lost:
    
        if (defpackage.e44.B(r2, r5, r20) == r10) goto L108;
     */
    /* JADX WARN: Code restructure failed: missing block: B:130:0x02c6, code lost:
    
        if (r3 == r9) goto L127;
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x02fe, code lost:
    
        if (defpackage.wk6.c(r10, r1, r20) == r9) goto L127;
     */
    /* JADX WARN: Code restructure failed: missing block: B:134:0x0301, code lost:
    
        return r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x0362, code lost:
    
        if (r3.c(r20, new defpackage.rd((java.lang.Object) r2, (java.lang.Object) r3, r4, (byte) 22)) == r1) goto L141;
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:?, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x0349, code lost:
    
        if (r4 == r1) goto L141;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0095, code lost:
    
        if (r9.intValue() != r10) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00c1, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00c2, code lost:
    
        r1 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0060, code lost:
    
        if (r3.b(r20) == r1) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x018a, code lost:
    
        if (r3 != r9) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x01a4, code lost:
    
        if (r5 == r9) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x01a7, code lost:
    
        return r9;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v46, types: [byte] */
    /* JADX WARN: Type inference failed for: r3v20, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v22 */
    /* JADX WARN: Type inference failed for: r3v24, types: [v40] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:119:0x02fe -> B:116:0x02ad). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:71:0x01a4 -> B:66:0x01a8). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:97:0x0243 -> B:92:0x0246). Please report as a decompilation issue!!! */
    @Override // defpackage.ax
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object t(java.lang.Object r21) {
        /*
            Method dump skipped, instructions count: 886
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wm.t(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wm(y02 y02Var, kf2 kf2Var, fn fnVar, ne0 ne0Var) {
        super(2, ne0Var);
        this.s = (byte) 0;
        this.v = y02Var;
        this.x = kf2Var;
        this.y = fnVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wm(w83 w83Var, Context context, i10 i10Var, ne0 ne0Var) {
        super(2, ne0Var);
        this.s = (byte) 1;
        this.w = w83Var;
        this.x = context;
        this.y = i10Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wm(Object obj, Object obj2, ne0 ne0Var, byte b) {
        super(2, ne0Var);
        this.s = b;
        this.x = obj;
        this.y = obj2;
    }
}
