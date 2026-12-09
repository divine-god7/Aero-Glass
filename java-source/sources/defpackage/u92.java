package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
final class u92 extends m53 {
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof u92 ? (u92) obj : null) != null;
    }

    @Override // defpackage.m53
    public final f53 h() {
        w92 w92Var = new w92((byte) 0);
        w92Var.D = s92.p;
        w92Var.E = true;
        return w92Var;
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + (s92.p.hashCode() * 31);
    }

    @Override // defpackage.m53
    public final void i(f53 f53Var) {
        w92 w92Var = (w92) f53Var;
        w92Var.D = s92.p;
        w92Var.E = true;
    }
}
