package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class w84 extends rq4 implements pg1 {
    public long s;
    public byte t;
    public /* synthetic */ long u;
    public final /* synthetic */ x84 v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w84(x84 x84Var, ne0 ne0Var) {
        super(2, ne0Var);
        this.v = x84Var;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        long j = ((z65) obj).a;
        w84 w84Var = new w84(this.v, (ne0) obj2);
        w84Var.u = j;
        return w84Var.t(t45.a);
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        w84 w84Var = new w84(this.v, ne0Var);
        w84Var.u = ((z65) obj).a;
        return w84Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x003d, code lost:
    
        if (r15 == r5) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x006e  */
    @Override // defpackage.ax
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object t(java.lang.Object r15) {
        /*
            r14 = this;
            byte r0 = r14.t
            r1 = 3
            r2 = 2
            r3 = 1
            x84 r4 = r14.v
            bi0 r5 = defpackage.bi0.o
            if (r0 == 0) goto L2e
            if (r0 == r3) goto L28
            if (r0 == r2) goto L20
            if (r0 != r1) goto L19
            long r0 = r14.s
            long r2 = r14.u
            defpackage.u42.R(r15)
            goto L70
        L19:
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.kp.w(r14)
            r14 = 0
            return r14
        L20:
            long r2 = r14.s
            long r6 = r14.u
            defpackage.u42.R(r15)
            goto L56
        L28:
            long r6 = r14.u
            defpackage.u42.R(r15)
            goto L40
        L2e:
            defpackage.u42.R(r15)
            long r6 = r14.u
            da3 r15 = r4.f
            r14.u = r6
            r14.t = r3
            java.lang.Object r15 = r15.b(r6, r14)
            if (r15 != r5) goto L40
            goto L6d
        L40:
            z65 r15 = (defpackage.z65) r15
            long r8 = r15.a
            long r8 = defpackage.z65.f(r6, r8)
            r14.u = r6
            r14.s = r8
            r14.t = r2
            java.lang.Object r15 = r4.a(r8, r14)
            if (r15 != r5) goto L55
            goto L6d
        L55:
            r2 = r8
        L56:
            z65 r15 = (defpackage.z65) r15
            long r11 = r15.a
            da3 r8 = r4.f
            long r9 = defpackage.z65.f(r2, r11)
            r14.u = r6
            r14.s = r11
            r14.t = r1
            r13 = r14
            java.lang.Object r15 = r8.a(r9, r11, r13)
            if (r15 != r5) goto L6e
        L6d:
            return r5
        L6e:
            r2 = r6
            r0 = r11
        L70:
            z65 r15 = (defpackage.z65) r15
            long r14 = r15.a
            long r14 = defpackage.z65.f(r0, r14)
            long r14 = defpackage.z65.f(r2, r14)
            z65 r0 = new z65
            r0.<init>(r14)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w84.t(java.lang.Object):java.lang.Object");
    }
}
