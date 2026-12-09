package defpackage;

import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class hf3 extends rq4 implements pg1 {
    public long s;
    public byte t;
    public final /* synthetic */ List u;
    public final /* synthetic */ boolean v;
    public final /* synthetic */ w83 w;
    public final /* synthetic */ w83 x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hf3(List list, boolean z, w83 w83Var, w83 w83Var2, ne0 ne0Var) {
        super(2, ne0Var);
        this.u = list;
        this.v = z;
        this.w = w83Var;
        this.x = w83Var2;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        ((hf3) r((ne0) obj2, (ai0) obj)).t(t45.a);
        return bi0.o;
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        return new hf3(this.u, this.v, this.w, this.x, ne0Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x002d, code lost:
    
        if (r14 == r3) goto L17;
     */
    @Override // defpackage.ax
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object t(java.lang.Object r14) {
        /*
            r13 = this;
            byte r0 = r13.t
            r1 = 2
            r2 = 1
            bi0 r3 = defpackage.bi0.o
            if (r0 == 0) goto L1d
            if (r0 == r2) goto L19
            if (r0 != r1) goto L12
            long r4 = r13.s
            defpackage.u42.R(r14)
            goto L36
        L12:
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.kp.w(r13)
            r13 = 0
            return r13
        L19:
            defpackage.u42.R(r14)
            goto L30
        L1d:
            defpackage.u42.R(r14)
            zd3 r14 = new zd3
            r0 = 10
            r14.<init>(r0)
            r13.t = r2
            java.lang.Object r14 = defpackage.w07.a(r14, r13)
            if (r14 != r3) goto L30
            goto L4e
        L30:
            java.lang.Number r14 = (java.lang.Number) r14
            long r4 = r14.longValue()
        L36:
            r7 = r4
        L37:
            gf3 r6 = new gf3
            java.util.List r9 = r13.u
            boolean r10 = r13.v
            w83 r11 = r13.w
            w83 r12 = r13.x
            r6.<init>(r7, r9, r10, r11, r12)
            r13.s = r7
            r13.t = r1
            java.lang.Object r14 = defpackage.w07.a(r6, r13)
            if (r14 != r3) goto L37
        L4e:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hf3.t(java.lang.Object):java.lang.Object");
    }
}
