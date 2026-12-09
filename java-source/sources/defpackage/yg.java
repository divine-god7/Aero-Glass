package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class yg extends Thread {
    public final iz1 o;
    public final zw1 p;
    public final short q;
    public final zf1 r;
    public final jq1 s;
    public volatile long t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yg(iz1 iz1Var, zw1 zw1Var, jq1 jq1Var) {
        super("AnrWatchdog");
        ze2 ze2Var = ze2.v;
        this.o = iz1Var;
        this.p = zw1Var;
        this.q = (short) 5000;
        this.r = ze2Var;
        this.s = jq1Var;
        setDaemon(true);
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        while (!isInterrupted()) {
            long j = this.t;
            this.o.k(new pc(this, (byte) 1));
            try {
                Thread.sleep(this.q);
                if (this.t == j && !((Boolean) this.r.a()).booleanValue()) {
                    jq1 jq1Var = this.s;
                    long j2 = this.q;
                    StackTraceElement[] stackTraceElementArr = (StackTraceElement[]) this.p.a();
                    xg xgVar = new xg("The main thread didn't answer for " + j2 + " ms");
                    xgVar.setStackTrace(stackTraceElementArr);
                    jq1Var.k(xgVar);
                    throw null;
                }
            } catch (InterruptedException unused) {
                return;
            }
        }
    }
}
