package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class lr0 implements Runnable {
    public final /* synthetic */ byte o;
    public final /* synthetic */ nr0 p;
    public final /* synthetic */ Runnable q;
    public final /* synthetic */ k44 r;

    public /* synthetic */ lr0(nr0 nr0Var, Runnable runnable, k44 k44Var, byte b) {
        this.o = b;
        this.p = nr0Var;
        this.q = runnable;
        this.r = k44Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.o;
        final k44 k44Var = this.r;
        final Runnable runnable = this.q;
        nr0 nr0Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                final byte b2 = 0;
                nr0Var.o.execute(new Runnable() { // from class: jr0
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        k44 k44Var2 = k44Var;
                        Runnable runnable2 = runnable;
                        switch (b3) {
                            case u42.s /* 0 */:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e) {
                                    k44Var2.t(e);
                                    throw e;
                                }
                            case 1:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e2) {
                                    k44Var2.t(e2);
                                    return;
                                }
                            default:
                                try {
                                    runnable2.run();
                                    pr0 pr0Var = (pr0) k44Var2.o;
                                    if (f1.t.b(pr0Var, null, f1.u)) {
                                        f1.d(pr0Var);
                                        return;
                                    }
                                    return;
                                } catch (Exception e3) {
                                    k44Var2.t(e3);
                                    return;
                                }
                        }
                    }
                });
                break;
            case 1:
                final byte b3 = 2;
                nr0Var.o.execute(new Runnable() { // from class: jr0
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        k44 k44Var2 = k44Var;
                        Runnable runnable2 = runnable;
                        switch (b32) {
                            case u42.s /* 0 */:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e) {
                                    k44Var2.t(e);
                                    throw e;
                                }
                            case 1:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e2) {
                                    k44Var2.t(e2);
                                    return;
                                }
                            default:
                                try {
                                    runnable2.run();
                                    pr0 pr0Var = (pr0) k44Var2.o;
                                    if (f1.t.b(pr0Var, null, f1.u)) {
                                        f1.d(pr0Var);
                                        return;
                                    }
                                    return;
                                } catch (Exception e3) {
                                    k44Var2.t(e3);
                                    return;
                                }
                        }
                    }
                });
                break;
            default:
                final byte b4 = 1;
                nr0Var.o.execute(new Runnable() { // from class: jr0
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b4;
                        k44 k44Var2 = k44Var;
                        Runnable runnable2 = runnable;
                        switch (b32) {
                            case u42.s /* 0 */:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e) {
                                    k44Var2.t(e);
                                    throw e;
                                }
                            case 1:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e2) {
                                    k44Var2.t(e2);
                                    return;
                                }
                            default:
                                try {
                                    runnable2.run();
                                    pr0 pr0Var = (pr0) k44Var2.o;
                                    if (f1.t.b(pr0Var, null, f1.u)) {
                                        f1.d(pr0Var);
                                        return;
                                    }
                                    return;
                                } catch (Exception e3) {
                                    k44Var2.t(e3);
                                    return;
                                }
                        }
                    }
                });
                break;
        }
    }
}
