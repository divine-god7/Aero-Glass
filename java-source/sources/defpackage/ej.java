package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ej extends rq4 implements pg1 {
    public final /* synthetic */ byte s;
    public boolean t;
    public final /* synthetic */ Object u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ej(boolean z, i52 i52Var, ne0 ne0Var) {
        super(2, ne0Var);
        this.s = (byte) 0;
        this.t = z;
        this.u = i52Var;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.s;
        t45 t45Var = t45.a;
        ai0 ai0Var = (ai0) obj;
        ne0 ne0Var = (ne0) obj2;
        switch (b) {
            case u42.s /* 0 */:
                ((ej) r(ne0Var, ai0Var)).t(t45Var);
                break;
            case 1:
                ((ej) r(ne0Var, ai0Var)).t(t45Var);
                break;
        }
        return ((ej) r(ne0Var, ai0Var)).t(t45Var);
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        byte b = this.s;
        Object obj2 = this.u;
        switch (b) {
            case u42.s /* 0 */:
                return new ej(this.t, (i52) obj2, ne0Var);
            case 1:
                return new ej(obj2, ne0Var, (byte) 1);
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                return new ej(obj2, ne0Var, (byte) 2);
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                return new ej(obj2, ne0Var, (byte) 3);
            case su3.LONG_FIELD_NUMBER /* 4 */:
                return new ej(obj2, ne0Var, (byte) 4);
            case 5:
                return new ej(obj2, ne0Var, (byte) 5);
            case 6:
                return new ej(obj2, ne0Var, (byte) 6);
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                return new ej(obj2, ne0Var, (byte) 7);
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                return new ej(obj2, ne0Var, (byte) 8);
            case 9:
                return new ej(obj2, ne0Var, (byte) 9);
            case 10:
                return new ej(obj2, ne0Var, (byte) 10);
            case 11:
                return new ej(obj2, ne0Var, (byte) 11);
            case w17.c /* 12 */:
                return new ej(obj2, ne0Var, (byte) 12);
            case 13:
                return new ej(obj2, ne0Var, (byte) 13);
            case 14:
                return new ej(obj2, ne0Var, (byte) 14);
            case ho4.e /* 15 */:
                return new ej(obj2, ne0Var, (byte) 15);
            case 16:
                return new ej(obj2, ne0Var, (byte) 16);
            case 17:
                return new ej(obj2, ne0Var, (byte) 17);
            case 18:
                return new ej(obj2, ne0Var, (byte) 18);
            case 19:
                return new ej(obj2, ne0Var, (byte) 19);
            case 20:
                return new ej(obj2, ne0Var, (byte) 20);
            case 21:
                return new ej(obj2, ne0Var, (byte) 21);
            default:
                return new ej(obj2, ne0Var, (byte) 22);
        }
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:279:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r11v0, types: [ne0] */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:217:0x0405 -> B:215:0x0408). Please report as a decompilation issue!!! */
    @Override // defpackage.ax
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object t(java.lang.Object r20) {
        /*
            Method dump skipped, instructions count: 1150
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ej.t(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ej(Object obj, ne0 ne0Var, byte b) {
        super(2, ne0Var);
        this.s = b;
        this.u = obj;
    }
}
