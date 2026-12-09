package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class rr2 implements Runnable {
    public final /* synthetic */ byte o;
    public Object p;
    public final /* synthetic */ Object q;

    public /* synthetic */ rr2(Object obj, Object obj2, byte b) {
        this.o = b;
        this.q = obj;
        this.p = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.o) {
            case u42.s /* 0 */:
                int i = 0;
                while (true) {
                    try {
                        ((Runnable) this.p).run();
                    } catch (Throwable th) {
                        b33.J(p31.o, th);
                    }
                    Runnable J = ((sr2) this.q).J();
                    if (J == null) {
                        return;
                    }
                    try {
                        this.p = J;
                        i++;
                        if (i >= 16) {
                            sr2 sr2Var = (sr2) this.q;
                            if (e44.T(sr2Var.r, sr2Var)) {
                                sr2 sr2Var2 = (sr2) this.q;
                                e44.S(sr2Var2.r, sr2Var2, this);
                                return;
                            }
                        }
                    } catch (Throwable th2) {
                        sr2 sr2Var3 = (sr2) this.q;
                        synchronized (sr2Var3.u) {
                            sr2.v.decrementAndGet(sr2Var3);
                            throw th2;
                        }
                    }
                }
            case 1:
                pk6 pk6Var = (pk6) this.q;
                synchronized (pk6Var.q) {
                    ((id3) pk6Var.r).j((t67) this.p);
                }
                return;
            default:
                pk6 pk6Var2 = (pk6) this.q;
                synchronized (pk6Var2.q) {
                    kd3 kd3Var = (kd3) pk6Var2.r;
                    Exception g = ((t67) this.p).g();
                    o35.t(g);
                    kd3Var.t(g);
                }
                return;
        }
    }
}
