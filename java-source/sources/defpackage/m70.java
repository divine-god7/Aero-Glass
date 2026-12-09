package defpackage;

import com.siddastic.launcher.HomeActivity;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class m70 extends rq4 implements pg1 {
    public final /* synthetic */ byte s;
    public byte t;
    public /* synthetic */ Object u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public m70(int i, ne0 ne0Var) {
        super(2, ne0Var);
        this.s = (byte) 3;
        this.t = i;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.s;
        t45 t45Var = t45.a;
        switch (b) {
            case u42.s /* 0 */:
                return ((m70) r((ne0) obj2, (ai0) obj)).t(t45Var);
            case 1:
                return ((m70) r((ne0) obj2, (ai0) obj)).t(t45Var);
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                return ((m70) r((ne0) obj2, (ai0) obj)).t(t45Var);
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                ((m70) r((ne0) obj2, (m83) obj)).t(t45Var);
                return t45Var;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                return ((m70) r((ne0) obj2, (ai0) obj)).t(t45Var);
            case 5:
                ((m70) r((ne0) obj2, (ai0) obj)).t(t45Var);
                return bi0.o;
            case 6:
                return ((m70) r((ne0) obj2, (ai0) obj)).t(t45Var);
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                return ((m70) r((ne0) obj2, (ai0) obj)).t(t45Var);
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                return ((m70) r((ne0) obj2, (ai0) obj)).t(t45Var);
            default:
                return ((m70) r((ne0) obj2, (ai0) obj)).t(t45Var);
        }
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        switch (this.s) {
            case u42.s /* 0 */:
                return new m70((n70) this.u, ne0Var, (byte) 0);
            case 1:
                return new m70((sy1) this.u, ne0Var, (byte) 1);
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                return new m70((HomeActivity) this.u, ne0Var, (byte) 2);
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                m70 m70Var = new m70(this.t, ne0Var);
                m70Var.u = obj;
                return m70Var;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                return new m70((ts2) this.u, ne0Var, (byte) 4);
            case 5:
                return new m70((g13) this.u, ne0Var, (byte) 5);
            case 6:
                return new m70((re) this.u, ne0Var, (byte) 6);
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                return new m70((xq4) this.u, ne0Var, (byte) 7);
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                return new m70((br4) this.u, ne0Var, (byte) 8);
            default:
                return new m70((jk5) this.u, ne0Var, (byte) 9);
        }
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:102:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x019b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:95:0x0199 -> B:88:0x018a). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:97:0x01b7 -> B:86:0x01bb). Please report as a decompilation issue!!! */
    @Override // defpackage.ax
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object t(java.lang.Object r15) {
        /*
            Method dump skipped, instructions count: 884
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m70.t(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m70(Object obj, ne0 ne0Var, byte b) {
        super(2, ne0Var);
        this.s = b;
        this.u = obj;
    }
}
