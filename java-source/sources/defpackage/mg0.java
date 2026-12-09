package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class mg0 extends rq4 implements pg1 {
    public final /* synthetic */ byte s;
    public boolean t;
    public final /* synthetic */ boolean u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mg0(Object obj, Object obj2, boolean z, ne0 ne0Var, byte b) {
        super(2, ne0Var);
        this.s = b;
        this.v = obj;
        this.w = obj2;
        this.u = z;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.s;
        t45 t45Var = t45.a;
        ai0 ai0Var = (ai0) obj;
        ne0 ne0Var = (ne0) obj2;
        switch (b) {
        }
        return ((mg0) r(ne0Var, ai0Var)).t(t45Var);
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        byte b = this.s;
        Object obj2 = this.w;
        Object obj3 = this.v;
        switch (b) {
            case u42.s /* 0 */:
                return new mg0(obj3, obj2, this.u, ne0Var, (byte) 0);
            case 1:
                return new mg0(obj3, obj2, this.u, ne0Var, (byte) 1);
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                return new mg0(obj3, obj2, this.u, ne0Var, (byte) 2);
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                return new mg0(obj3, obj2, this.u, ne0Var, (byte) 3);
            case su3.LONG_FIELD_NUMBER /* 4 */:
                return new mg0(obj3, this.u, obj2, ne0Var, (byte) 4);
            case 5:
                return new mg0(obj3, obj2, this.u, ne0Var, (byte) 5);
            case 6:
                return new mg0(obj3, this.u, obj2, ne0Var, (byte) 6);
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                return new mg0(this.u, obj3, obj2, ne0Var, (byte) 7);
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                return new mg0(this.u, obj3, obj2, ne0Var, (byte) 8);
            default:
                return new mg0(obj3, obj2, this.u, ne0Var, (byte) 9);
        }
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0099  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x0097 -> B:31:0x009b). Please report as a decompilation issue!!! */
    @Override // defpackage.ax
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object t(java.lang.Object r14) {
        /*
            Method dump skipped, instructions count: 512
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mg0.t(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mg0(Object obj, boolean z, Object obj2, ne0 ne0Var, byte b) {
        super(2, ne0Var);
        this.s = b;
        this.v = obj;
        this.u = z;
        this.w = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mg0(boolean z, Object obj, Object obj2, ne0 ne0Var, byte b) {
        super(2, ne0Var);
        this.s = b;
        this.u = z;
        this.v = obj;
        this.w = obj2;
    }
}
