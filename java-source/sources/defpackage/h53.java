package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class h53 {
    public final n6 a;
    public h83 b;
    public h83 c;
    public h83 d;
    public h83 e;
    public boolean f;

    public h53(n6 n6Var) {
        this.a = n6Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [f53] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [f53] */
    /* JADX WARN: Type inference failed for: r4v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [z83] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [z83] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    public static void b(f53 f53Var, xw3 xw3Var) {
        if (!f53Var.o.B) {
            h72.b("visitSubtreeIf called on an unattached node");
        }
        z83 z83Var = new z83(new f53[16]);
        f53 f53Var2 = f53Var.o;
        f53 f53Var3 = f53Var2.t;
        if (f53Var3 == null) {
            x92.h(z83Var, f53Var2);
        } else {
            z83Var.b(f53Var3);
        }
        while (true) {
            int i = z83Var.q;
            if (i == 0) {
                return;
            }
            f53 f53Var4 = (f53) z83Var.k(i - 1);
            if ((f53Var4.r & 32) != 0) {
                for (f53 f53Var5 = f53Var4; f53Var5 != null && f53Var5.B; f53Var5 = f53Var5.t) {
                    if ((f53Var5.q & 32) != 0) {
                        gr0 gr0Var = f53Var5;
                        ?? r5 = 0;
                        while (gr0Var != 0) {
                            if (gr0Var instanceof i53) {
                                if (((i53) gr0Var).j().a(xw3Var)) {
                                    break;
                                }
                            } else if ((gr0Var.q & 32) != 0 && (gr0Var instanceof gr0)) {
                                f53 f53Var6 = gr0Var.D;
                                int i2 = 0;
                                gr0Var = gr0Var;
                                r5 = r5;
                                while (f53Var6 != null) {
                                    if ((f53Var6.q & 32) != 0) {
                                        i2++;
                                        r5 = r5;
                                        if (i2 == 1) {
                                            gr0Var = f53Var6;
                                        } else {
                                            if (r5 == 0) {
                                                r5 = new z83(new f53[16]);
                                            }
                                            if (gr0Var != 0) {
                                                r5.b(gr0Var);
                                                gr0Var = 0;
                                            }
                                            r5.b(f53Var6);
                                        }
                                    }
                                    f53Var6 = f53Var6.t;
                                    gr0Var = gr0Var;
                                    r5 = r5;
                                }
                                if (i2 == 1) {
                                }
                            }
                            gr0Var = x92.O(r5);
                        }
                    }
                }
            }
            x92.h(z83Var, f53Var4);
        }
    }

    public final void a() {
        if (this.f) {
            return;
        }
        this.f = true;
        la laVar = new la(this, (byte) 27);
        h83 h83Var = this.a.E0;
        if (h83Var.e(laVar)) {
            return;
        }
        h83Var.a(laVar);
    }
}
