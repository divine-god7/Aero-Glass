package defpackage;

import android.view.textclassifier.TextClassifier;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class fg2 extends rq4 implements pg1 {
    public final /* synthetic */ byte s = 1;
    public boolean t;
    public /* synthetic */ Object u;
    public final /* synthetic */ long v;
    public final /* synthetic */ Object w;
    public final /* synthetic */ Object x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fg2(ku1 ku1Var, gk2 gk2Var, boolean z, long j, ne0 ne0Var) {
        super(2, ne0Var);
        this.w = ku1Var;
        this.x = gk2Var;
        this.t = z;
        this.v = j;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.s;
        t45 t45Var = t45.a;
        switch (b) {
            case u42.s /* 0 */:
                ((fg2) r((ne0) obj2, (m83) obj)).t(t45Var);
                return t45Var;
            case 1:
                return ((fg2) r((ne0) obj2, (TextClassifier) obj)).t(t45Var);
            default:
                return ((fg2) r((ne0) obj2, (v84) obj)).t(t45Var);
        }
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        byte b = this.s;
        Object obj2 = this.x;
        Object obj3 = this.w;
        switch (b) {
            case u42.s /* 0 */:
                fg2 fg2Var = new fg2((ku1) obj3, (gk2) obj2, this.t, this.v, ne0Var);
                fg2Var.u = obj;
                return fg2Var;
            case 1:
                fg2 fg2Var2 = new fg2(this.v, ne0Var, (rr3) obj3, (CharSequence) obj2);
                fg2Var2.u = obj;
                return fg2Var2;
            default:
                fg2 fg2Var3 = new fg2((x84) obj3, this.v, (bz3) obj2, ne0Var);
                fg2Var3.u = obj;
                return fg2Var3;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x00c7, code lost:
    
        if ((r10.a() & (r4 != null ? r4.intValue() : 0)) != 0) goto L41;
     */
    @Override // defpackage.ax
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object t(java.lang.Object r13) {
        /*
            Method dump skipped, instructions count: 226
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fg2.t(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fg2(long j, ne0 ne0Var, rr3 rr3Var, CharSequence charSequence) {
        super(2, ne0Var);
        this.w = rr3Var;
        this.x = charSequence;
        this.v = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fg2(x84 x84Var, long j, bz3 bz3Var, ne0 ne0Var) {
        super(2, ne0Var);
        this.w = x84Var;
        this.v = j;
        this.x = bz3Var;
    }
}
