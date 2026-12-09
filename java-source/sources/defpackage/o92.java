package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
final class o92 extends m53 {
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof o92 ? (o92) obj : null) != null;
    }

    @Override // defpackage.m53
    public final f53 h() {
        p92 p92Var = new p92((byte) 0);
        p92Var.D = s92.o;
        p92Var.E = true;
        return p92Var;
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + (s92.o.hashCode() * 31);
    }

    @Override // defpackage.m53
    public final void i(f53 f53Var) {
        p92 p92Var = (p92) f53Var;
        p92Var.D = s92.o;
        p92Var.E = true;
    }
}
