package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class q46 {
    public static final StackTraceElement[] a = new StackTraceElement[0];

    public static g53 a(g53 g53Var, float f, pf4 pf4Var, long j, long j2, int i) {
        boolean z = false;
        if ((i & 4) != 0 && ey0.a(f, 0.0f) > 0) {
            z = true;
        }
        return (ey0.a(f, 0.0f) > 0 || z) ? g53Var.f(new nf4(f, pf4Var, z, (i & 8) != 0 ? wt1.a : j, (i & 16) != 0 ? wt1.a : j2)) : g53Var;
    }
}
