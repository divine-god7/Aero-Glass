package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class qy4 extends d74 implements Runnable {
    public final long t;

    public qy4(long j, pe0 pe0Var) {
        super(pe0Var, pe0Var.g());
        this.t = j;
    }

    @Override // defpackage.b0, defpackage.fc2
    public final String Z() {
        return super.Z() + "(timeMillis=" + this.t + ')';
    }

    @Override // java.lang.Runnable
    public final void run() {
        rh0 rh0Var = this.r;
        w70.D(rh0Var);
        String str = ((wh0) rh0Var.q(wh0.p)) != null ? "Room Invalidation Tracker Refresh" : null;
        String str2 = "Timed out waiting for " + this.t + " ms";
        if (str != null) {
            StringBuilder sb = new StringBuilder("Coroutine \"");
            sb.append(str);
            sb.append("\" ");
            if (str2.length() > 0) {
                str2 = Character.toLowerCase(str2.charAt(0)) + str2.substring(1);
            }
            sb.append(str2);
            str2 = sb.toString();
        }
        E(new py4(str2, this));
    }
}
