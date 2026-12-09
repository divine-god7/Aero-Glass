package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
final class zy0 extends m53 {
    public final yy0 a;

    public zy0(yy0 yy0Var) {
        yy0Var.getClass();
        this.a = yy0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof zy0) && x92.j(this.a, ((zy0) obj).a);
    }

    @Override // defpackage.m53
    public final f53 h() {
        yy0 yy0Var = this.a;
        yy0Var.getClass();
        bz0 bz0Var = new bz0();
        bz0Var.E = yy0Var;
        f8 f8Var = new f8(bz0Var, (byte) 1);
        qs3 qs3Var = tq4.a;
        bz0Var.e1(new xq4(null, null, null, f8Var));
        return bz0Var;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    @Override // defpackage.m53
    public final void i(f53 f53Var) {
        bz0 bz0Var = (bz0) f53Var;
        bz0Var.getClass();
        yy0 yy0Var = this.a;
        yy0Var.getClass();
        bz0Var.E = yy0Var;
    }

    public final String toString() {
        return "DragFingerElement(finger=" + this.a + ")";
    }
}
