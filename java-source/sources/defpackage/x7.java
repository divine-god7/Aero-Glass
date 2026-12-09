package defpackage;

import com.siddastic.launcher.HomeActivity;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class x7 extends rq4 implements pg1 {
    public final /* synthetic */ byte s;
    public byte t;
    public Object u;
    public final /* synthetic */ Object v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ x7(Object obj, Object obj2, ne0 ne0Var, byte b) {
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
                return ((x7) r((ne0) obj2, (ia1) obj)).t(t45Var);
            case 1:
                return ((x7) r((ne0) obj2, (ai0) obj)).t(t45Var);
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                ((x7) r((ne0) obj2, (ai0) obj)).t(t45Var);
                return bi0.o;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                return ((x7) r((ne0) obj2, (ai0) obj)).t(t45Var);
            case su3.LONG_FIELD_NUMBER /* 4 */:
                return ((x7) r((ne0) obj2, (ai0) obj)).t(t45Var);
            case 5:
                return ((x7) r((ne0) obj2, (ai0) obj)).t(t45Var);
            case 6:
                return ((x7) r((ne0) obj2, (ai0) obj)).t(t45Var);
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                return ((x7) r((ne0) obj2, (ai0) obj)).t(t45Var);
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                return ((x7) r((ne0) obj2, (ai0) obj)).t(t45Var);
            case 9:
                return ((x7) r((ne0) obj2, (ai0) obj)).t(t45Var);
            case 10:
                return ((x7) r((ne0) obj2, (ai0) obj)).t(t45Var);
            case 11:
                return ((x7) r((ne0) obj2, (ai0) obj)).t(t45Var);
            case w17.c /* 12 */:
                return ((x7) r((ne0) obj2, (ai0) obj)).t(t45Var);
            case 13:
                return ((x7) r((ne0) obj2, (ai0) obj)).t(t45Var);
            default:
                return ((x7) r((ne0) obj2, (ai0) obj)).t(t45Var);
        }
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        byte b = this.s;
        Object obj2 = this.v;
        switch (b) {
            case u42.s /* 0 */:
                x7 x7Var = new x7((c23) obj2, ne0Var, (byte) 0);
                x7Var.u = obj;
                return x7Var;
            case 1:
                return new x7((p9) this.u, (q72) obj2, ne0Var, (byte) 1);
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                return new x7((yb2) this.u, (zk0) obj2, ne0Var, (byte) 2);
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                return new x7((ep0) this.u, (d43) obj2, ne0Var, (byte) 3);
            case su3.LONG_FIELD_NUMBER /* 4 */:
                return new x7((z81) this.u, (ed4) obj2, ne0Var, (byte) 4);
            case 5:
                return new x7((gk2) this.u, (jp1) obj2, ne0Var, (byte) 5);
            case 6:
                return new x7((al1) this.u, (re) obj2, ne0Var, (byte) 6);
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                return new x7((ud5) this.u, (HomeActivity) obj2, ne0Var, (byte) 7);
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                return new x7((gx2) obj2, ne0Var, (byte) 8);
            case 9:
                x7 x7Var2 = new x7((h63) obj2, ne0Var, (byte) 9);
                x7Var2.u = obj;
                return x7Var2;
            case 10:
                return new x7((zf3) this.u, (ef4) obj2, ne0Var, (byte) 10);
            case 11:
                return new x7((og4) this.u, (kc4) obj2, ne0Var, (byte) 11);
            case w17.c /* 12 */:
                return new x7((y8) obj2, ne0Var, (byte) 12);
            case 13:
                return new x7((yb2) this.u, (bv3) obj2, ne0Var, (byte) 13);
            default:
                return new x7((tl3) this.u, (a05) obj2, ne0Var, (byte) 14);
        }
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:334:0x05b8  */
    /* JADX WARN: Removed duplicated region for block: B:338:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v69, types: [lg4] */
    /* JADX WARN: Type inference failed for: r1v70 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:107:0x0222 -> B:94:0x0226). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:180:0x03bc -> B:170:0x03c0). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:291:0x05c5 -> B:285:0x05c8). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:44:0x00ed -> B:39:0x00f1). Please report as a decompilation issue!!! */
    @Override // defpackage.ax
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object t(java.lang.Object r23) {
        /*
            Method dump skipped, instructions count: 1736
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x7.t(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ x7(Object obj, ne0 ne0Var, byte b) {
        super(2, ne0Var);
        this.s = b;
        this.v = obj;
    }
}
