package defpackage;

import java.time.ZonedDateTime;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class fs1 extends rq4 implements pg1 {
    public final /* synthetic */ byte s;
    public yv3 t;
    public boolean u;
    public /* synthetic */ Object v;
    public final /* synthetic */ k8 w;
    public final /* synthetic */ ZonedDateTime x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fs1(k8 k8Var, ZonedDateTime zonedDateTime, ne0 ne0Var, byte b) {
        super(2, ne0Var);
        this.s = b;
        this.w = k8Var;
        this.x = zonedDateTime;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.s;
        t45 t45Var = t45.a;
        yv3 yv3Var = (yv3) obj;
        ne0 ne0Var = (ne0) obj2;
        switch (b) {
        }
        return ((fs1) r(ne0Var, yv3Var)).t(t45Var);
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        byte b = this.s;
        ZonedDateTime zonedDateTime = this.x;
        k8 k8Var = this.w;
        switch (b) {
            case u42.s /* 0 */:
                fs1 fs1Var = new fs1(k8Var, zonedDateTime, ne0Var, (byte) 0);
                fs1Var.v = obj;
                return fs1Var;
            case 1:
                fs1 fs1Var2 = new fs1(k8Var, zonedDateTime, ne0Var, (byte) 1);
                fs1Var2.v = obj;
                return fs1Var2;
            default:
                fs1 fs1Var3 = new fs1(k8Var, zonedDateTime, ne0Var, (byte) 2);
                fs1Var3.v = obj;
                return fs1Var3;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00d3  */
    @Override // defpackage.ax
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object t(java.lang.Object r11) {
        /*
            Method dump skipped, instructions count: 224
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fs1.t(java.lang.Object):java.lang.Object");
    }
}
