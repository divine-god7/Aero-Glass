package defpackage;

import java.util.HashSet;
import java.util.Set;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class v10 extends rq4 implements pg1 {
    public final /* synthetic */ byte s;
    public /* synthetic */ Object t;
    public final /* synthetic */ Object u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ v10(Object obj, Object obj2, ne0 ne0Var, byte b) {
        super(2, ne0Var);
        this.s = b;
        this.t = obj;
        this.u = obj2;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.s;
        t45 t45Var = t45.a;
        switch (b) {
            case u42.s /* 0 */:
                ((v10) r((ne0) obj2, (ai0) obj)).t(t45Var);
                return t45Var;
            case 1:
                return ((v10) r((ne0) obj2, (j15) obj)).t(t45Var);
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                return ((v10) r((ne0) obj2, (gn4) obj)).t(t45Var);
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                ((v10) r((ne0) obj2, (ai0) obj)).t(t45Var);
                return t45Var;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                return ((v10) r((ne0) obj2, (ai0) obj)).t(t45Var);
            case 5:
                ((v10) r((ne0) obj2, (ai0) obj)).t(t45Var);
                return t45Var;
            case 6:
                return ((v10) r((ne0) obj2, (m83) obj)).t(t45Var);
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                return ((v10) r((ne0) obj2, (ai0) obj)).t(t45Var);
            default:
                ((v10) r((ne0) obj2, (ai0) obj)).t(t45Var);
                return t45Var;
        }
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        byte b = this.s;
        Object obj2 = this.u;
        switch (b) {
            case u42.s /* 0 */:
                v10 v10Var = new v10((x10) obj2, ne0Var, (byte) 0);
                v10Var.t = obj;
                return v10Var;
            case 1:
                v10 v10Var2 = new v10(ne0Var, (bg1) obj2);
                v10Var2.t = obj;
                return v10Var2;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                v10 v10Var3 = new v10((gn4) obj2, ne0Var, (byte) 2);
                v10Var3.t = obj;
                return v10Var3;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                return new v10((y02) this.t, (HashSet) obj2, ne0Var, (byte) 3);
            case su3.LONG_FIELD_NUMBER /* 4 */:
                return new v10((jz1) this.t, (y02) obj2, ne0Var, (byte) 4);
            case 5:
                v10 v10Var4 = new v10((sq2) obj2, ne0Var, (byte) 5);
                v10Var4.t = obj;
                return v10Var4;
            case 6:
                v10 v10Var5 = new v10((Set) obj2, ne0Var, (byte) 6);
                v10Var5.t = obj;
                return v10Var5;
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                return new v10((kc5) this.t, (Set) obj2, ne0Var, (byte) 7);
            default:
                return new v10((Long) this.t, (vu1) obj2, ne0Var, (byte) 8);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:95:0x01df, code lost:
    
        if (new java.io.File(r10, "crashed").exists() != false) goto L78;
     */
    @Override // defpackage.ax
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object t(java.lang.Object r11) {
        /*
            Method dump skipped, instructions count: 512
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v10.t(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ v10(Object obj, ne0 ne0Var, byte b) {
        super(2, ne0Var);
        this.s = b;
        this.u = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v10(ne0 ne0Var, bg1 bg1Var) {
        super(2, ne0Var);
        this.s = (byte) 1;
        this.u = bg1Var;
    }
}
