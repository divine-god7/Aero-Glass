package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class cc2 extends x30 {
    public final q90 x;

    public cc2(ne0 ne0Var, q90 q90Var) {
        super(1, ne0Var);
        this.x = q90Var;
    }

    @Override // defpackage.x30
    public final String A() {
        return "AwaitContinuation";
    }

    @Override // defpackage.x30
    public final Throwable s(fc2 fc2Var) {
        Throwable c;
        Object R = this.x.R();
        return (!(R instanceof ec2) || (c = ((ec2) R).c()) == null) ? R instanceof t90 ? ((t90) R).a : fc2Var.s() : c;
    }
}
