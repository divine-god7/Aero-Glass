package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class wd0 {
    public final ly1 a;
    public final x30 b;

    public wd0(ly1 ly1Var, x30 x30Var) {
        this.a = ly1Var;
        this.b = x30Var;
    }

    public final String toString() {
        x30 x30Var = this.b;
        String str = ((wh0) x30Var.s.q(wh0.p)) != null ? "Room Invalidation Tracker Refresh" : null;
        int hashCode = hashCode();
        or4.i(16);
        String num = Integer.toString(hashCode, 16);
        num.getClass();
        return "Request@" + num + (str != null ? ru3.o("[", str, "](") : "(") + "currentBounds()=" + this.a.a() + ", continuation=" + x30Var + ")";
    }
}
