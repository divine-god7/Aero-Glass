package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class ab3 implements bb3 {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3, types: [z83] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6, types: [z83] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r7v0, types: [f53] */
    /* JADX WARN: Type inference failed for: r7v1, types: [f53] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4, types: [f53] */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    @Override // defpackage.bb3
    public final boolean d(f53 f53Var) {
        ?? r0 = 0;
        while (true) {
            int i = 0;
            if (f53Var == 0) {
                return false;
            }
            if (f53Var instanceof bt3) {
                ((bt3) f53Var).J0();
            } else if ((f53Var.q & 16) != 0 && (f53Var instanceof gr0)) {
                f53 f53Var2 = f53Var.D;
                r0 = r0;
                f53Var = f53Var;
                while (f53Var2 != null) {
                    if ((f53Var2.q & 16) != 0) {
                        i++;
                        r0 = r0;
                        if (i == 1) {
                            f53Var = f53Var2;
                        } else {
                            if (r0 == 0) {
                                r0 = new z83(new f53[16]);
                            }
                            if (f53Var != 0) {
                                r0.b(f53Var);
                                f53Var = 0;
                            }
                            r0.b(f53Var2);
                        }
                    }
                    f53Var2 = f53Var2.t;
                    r0 = r0;
                    f53Var = f53Var;
                }
                if (i == 1) {
                }
            }
            f53Var = x92.O(r0);
        }
    }

    @Override // defpackage.bb3
    public final int f() {
        return 16;
    }

    @Override // defpackage.bb3
    public final void h(gl2 gl2Var, long j, tv1 tv1Var, int i, boolean z) {
        gl2Var.A(j, tv1Var, i, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [f53] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5, types: [f53] */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [z83] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6, types: [z83] */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    @Override // defpackage.bb3
    public final boolean m(tv1 tv1Var, gl2 gl2Var) {
        cb3 cb3Var = gl2Var.T.d;
        cb3Var.getClass();
        f53 n1 = cb3Var.n1(db3.g(16));
        if (n1 != null && n1.B) {
            if (!n1.o.B) {
                h72.b("visitLocalDescendants called on an unattached node");
            }
            f53 f53Var = n1.o;
            if ((f53Var.r & 16) != 0) {
                while (f53Var != null) {
                    if ((f53Var.q & 16) != 0) {
                        gr0 gr0Var = f53Var;
                        ?? r3 = 0;
                        while (gr0Var != 0) {
                            if (gr0Var instanceof bt3) {
                                if (((bt3) gr0Var).r0()) {
                                    tv1Var.q = tv1Var.o.b - 1;
                                    return true;
                                }
                            } else if ((gr0Var.q & 16) != 0 && (gr0Var instanceof gr0)) {
                                f53 f53Var2 = gr0Var.D;
                                int i = 0;
                                gr0Var = gr0Var;
                                r3 = r3;
                                while (f53Var2 != null) {
                                    if ((f53Var2.q & 16) != 0) {
                                        i++;
                                        r3 = r3;
                                        if (i == 1) {
                                            gr0Var = f53Var2;
                                        } else {
                                            if (r3 == 0) {
                                                r3 = new z83(new f53[16]);
                                            }
                                            if (gr0Var != 0) {
                                                r3.b(gr0Var);
                                                gr0Var = 0;
                                            }
                                            r3.b(f53Var2);
                                        }
                                    }
                                    f53Var2 = f53Var2.t;
                                    gr0Var = gr0Var;
                                    r3 = r3;
                                }
                                if (i == 1) {
                                }
                            }
                            gr0Var = x92.O(r3);
                        }
                    }
                    f53Var = f53Var.t;
                }
            }
        }
        return false;
    }

    @Override // defpackage.bb3
    public final boolean n(gl2 gl2Var) {
        return true;
    }
}
