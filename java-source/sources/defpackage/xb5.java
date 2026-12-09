package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class xb5 extends rq4 implements pg1 {
    public final /* synthetic */ boolean A;
    public Object B;
    public final /* synthetic */ Object C;
    public final /* synthetic */ byte s = 0;
    public sg3 t;
    public Iterator u;
    public pb5 v;
    public boolean w;
    public byte x;
    public final /* synthetic */ sg3 y;
    public final /* synthetic */ ob5 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xb5(sg3 sg3Var, ob5 ob5Var, er2 er2Var, boolean z, ne0 ne0Var) {
        super(2, ne0Var);
        this.y = sg3Var;
        this.z = ob5Var;
        this.C = er2Var;
        this.A = z;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.s;
        t45 t45Var = t45.a;
        switch (b) {
            case u42.s /* 0 */:
                ((xb5) r((ne0) obj2, (ai0) obj)).t(t45Var);
                return bi0.o;
            default:
                return ((xb5) r((ne0) obj2, (yv3) obj)).t(t45Var);
        }
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        byte b = this.s;
        Object obj2 = this.C;
        switch (b) {
            case u42.s /* 0 */:
                return new xb5(this.z, this.y, this.A, (yv3) obj2, ne0Var);
            default:
                boolean z = this.A;
                xb5 xb5Var = new xb5(this.y, this.z, (er2) obj2, z, ne0Var);
                xb5Var.B = obj;
                return xb5Var;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x015d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x00ad -> B:13:0x00b0). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:43:0x015b -> B:44:0x0137). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:49:0x0194 -> B:50:0x0126). Please report as a decompilation issue!!! */
    @Override // defpackage.ax
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object t(java.lang.Object r20) {
        /*
            Method dump skipped, instructions count: 414
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xb5.t(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xb5(ob5 ob5Var, sg3 sg3Var, boolean z, yv3 yv3Var, ne0 ne0Var) {
        super(2, ne0Var);
        this.z = ob5Var;
        this.y = sg3Var;
        this.A = z;
        this.C = yv3Var;
    }
}
