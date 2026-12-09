package defpackage;

import java.util.Set;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class kg0 {
    public final tg0 a;
    public final zb3 b;
    public final boolean c;
    public final Set d;
    public final boolean e;

    public /* synthetic */ kg0(tg0 tg0Var, zb3 zb3Var, boolean z, int i) {
        this((i & 1) != 0 ? new tg0() : tg0Var, (i & 2) != 0 ? null : zb3Var, (i & 4) != 0 ? false : z, x31.o, false);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kg0)) {
            return false;
        }
        kg0 kg0Var = (kg0) obj;
        return x92.j(this.a, kg0Var.a) && x92.j(this.b, kg0Var.b) && this.c == kg0Var.c && x92.j(this.d, kg0Var.d) && this.e == kg0Var.e;
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        zb3 zb3Var = this.b;
        return Boolean.hashCode(this.e) + ((this.d.hashCode() + yk2.c((hashCode + (zb3Var == null ? 0 : zb3Var.hashCode())) * 31, 31, this.c)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ControlCenterState(controls=");
        sb.append(this.a);
        sb.append(", nowPlaying=");
        sb.append(this.b);
        sb.append(", recording=");
        sb.append(this.c);
        sb.append(", hidden=");
        sb.append(this.d);
        sb.append(", overlays=");
        return yk2.g(sb, this.e, ")");
    }

    public kg0(tg0 tg0Var, zb3 zb3Var, boolean z, Set set, boolean z2) {
        tg0Var.getClass();
        this.a = tg0Var;
        this.b = zb3Var;
        this.c = z;
        this.d = set;
        this.e = z2;
    }
}
