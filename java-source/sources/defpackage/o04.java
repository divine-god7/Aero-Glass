package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class o04 implements yd4 {
    public static final int g;
    public static final iz3 h;
    public final ny4 a;
    public final v81 b;
    public final wo c;
    public final p04 d;
    public final ud4 e;
    public final m93 f;

    static {
        g70 g70Var = q11.p;
        g = (int) q11.f(u42.T(24, s11.HOURS), s11.SECONDS);
        h = new iz3("com/google/firebase/sessions//");
    }

    public o04(ny4 ny4Var, v81 v81Var, wo woVar, p04 p04Var, ud4 ud4Var) {
        ny4Var.getClass();
        v81Var.getClass();
        woVar.getClass();
        p04Var.getClass();
        ud4Var.getClass();
        this.a = ny4Var;
        this.b = v81Var;
        this.c = woVar;
        this.d = p04Var;
        this.e = ud4Var;
        this.f = new m93();
    }

    @Override // defpackage.yd4
    public final Boolean a() {
        return this.e.a().a;
    }

    @Override // defpackage.yd4
    public final Double b() {
        return this.e.a().b;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:0|1|(2:3|(6:5|6|(1:(3:(1:(5:11|12|13|14|15)(2:21|22))(5:23|24|25|26|(3:28|29|30)(4:31|(1:33)|(3:36|14|15)|35))|19|20)(1:39))(2:51|(1:56)(1:55))|40|41|(3:43|44|45)(3:46|(3:48|26|(0)(0))|35)))|58|6|(0)(0)|40|41|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0086, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0087, code lost:
    
        r2 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0073, code lost:
    
        if (r1.b(r3) == r12) goto L55;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00a9 A[Catch: all -> 0x004e, TRY_LEAVE, TryCatch #1 {all -> 0x004e, blocks: (B:25:0x004a, B:26:0x009f, B:28:0x00a9, B:31:0x00b2), top: B:24:0x004a }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00b2 A[Catch: all -> 0x004e, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x004e, blocks: (B:25:0x004a, B:26:0x009f, B:28:0x00a9, B:31:0x00b2), top: B:24:0x004a }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x007d A[Catch: all -> 0x0086, TRY_LEAVE, TryCatch #0 {all -> 0x0086, blocks: (B:41:0x0077, B:43:0x007d, B:46:0x008a), top: B:40:0x0077 }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x008a A[Catch: all -> 0x0086, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0086, blocks: (B:41:0x0077, B:43:0x007d, B:46:0x008a), top: B:40:0x0077 }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0032  */
    /* JADX WARN: Type inference failed for: r4v9, types: [k93] */
    @Override // defpackage.yd4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(defpackage.ne0 r22) {
        /*
            Method dump skipped, instructions count: 331
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o04.c(ne0):java.lang.Object");
    }

    @Override // defpackage.yd4
    public final q11 d() {
        Integer num = this.e.a().c;
        if (num == null) {
            return null;
        }
        g70 g70Var = q11.p;
        return new q11(u42.T(num.intValue(), s11.SECONDS));
    }
}
