package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class dd0 implements zc0 {
    public final kt3 o;
    public final kt3 p;
    public final av1 q;
    public final ThreadLocal r;
    public volatile boolean s;
    public final long t;

    public dd0(final c23 c23Var, final String str, int i) {
        str.getClass();
        this.q = new av1((byte) 16);
        this.r = new ThreadLocal();
        g70 g70Var = q11.p;
        this.t = u42.T(30, s11.SECONDS);
        if (i <= 0) {
            kp.q("Maximum number of readers must be greater than 0");
            throw null;
        }
        final byte b = 0;
        this.o = new kt3(i, new zf1() { // from class: ad0
            @Override // defpackage.zf1
            public final Object a() {
                byte b2 = b;
                String str2 = str;
                c23 c23Var2 = c23Var;
                switch (b2) {
                    case u42.s /* 0 */:
                        b54 a = c23Var2.a(str2);
                        or4.s(a, "PRAGMA query_only = 1");
                        return a;
                    default:
                        return c23Var2.a(str2);
                }
            }
        });
        final byte b2 = 1;
        this.p = new kt3(1, new zf1() { // from class: ad0
            @Override // defpackage.zf1
            public final Object a() {
                byte b22 = b2;
                String str2 = str;
                c23 c23Var2 = c23Var;
                switch (b22) {
                    case u42.s /* 0 */:
                        b54 a = c23Var2.a(str2);
                        or4.s(a, "PRAGMA query_only = 1");
                        return a;
                    default:
                        return c23Var2.a(str2);
                }
            }
        });
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        if (this.s) {
            return;
        }
        this.s = true;
        this.o.c();
        this.p.c();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0147 A[Catch: all -> 0x01a1, TRY_LEAVE, TryCatch #0 {all -> 0x01a1, blocks: (B:55:0x0122, B:59:0x013c, B:61:0x0147, B:65:0x01a5, B:66:0x01ac), top: B:54:0x0122 }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01a5 A[Catch: all -> 0x01a1, TRY_ENTER, TryCatch #0 {all -> 0x01a1, blocks: (B:55:0x0122, B:59:0x013c, B:61:0x0147, B:65:0x01a5, B:66:0x01ac), top: B:54:0x0122 }] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0030  */
    @Override // defpackage.zc0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m(boolean r18, defpackage.pg1 r19, defpackage.pe0 r20) {
        /*
            Method dump skipped, instructions count: 488
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dd0.m(boolean, pg1, pe0):java.lang.Object");
    }

    public dd0(c23 c23Var) {
        this.q = new av1((byte) 16);
        this.r = new ThreadLocal();
        g70 g70Var = q11.p;
        this.t = u42.T(30, s11.SECONDS);
        kt3 kt3Var = new kt3(1, new la(c23Var, (byte) 10));
        this.o = kt3Var;
        this.p = kt3Var;
    }
}
