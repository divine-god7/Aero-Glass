package defpackage;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class zs3 {
    public final long a;
    public final long b;
    public final long c;
    public final long d;
    public final boolean e;
    public final float f;
    public final int g;
    public final boolean h;
    public final ArrayList i;
    public final long j;
    public final float k;
    public final long l;
    public final long m;

    public zs3(long j, long j2, long j3, long j4, boolean z, float f, int i, boolean z2, ArrayList arrayList, long j5, float f2, long j6, long j7) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
        this.e = z;
        this.f = f;
        this.g = i;
        this.h = z2;
        this.i = arrayList;
        this.j = j5;
        this.k = f2;
        this.l = j6;
        this.m = j7;
    }

    public final boolean a() {
        return this.e;
    }

    public final List b() {
        return this.i;
    }

    public final long c() {
        return this.a;
    }

    public final long d() {
        return this.m;
    }

    public final long e() {
        return this.l;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zs3)) {
            return false;
        }
        zs3 zs3Var = (zs3) obj;
        return e44.z(this.a, zs3Var.a) && this.b == zs3Var.b && qc3.c(this.c, zs3Var.c) && qc3.c(this.d, zs3Var.d) && this.e == zs3Var.e && Float.compare(this.f, zs3Var.f) == 0 && this.g == zs3Var.g && this.h == zs3Var.h && this.i.equals(zs3Var.i) && qc3.c(this.j, zs3Var.j) && Float.compare(this.k, zs3Var.k) == 0 && qc3.c(this.l, zs3Var.l) && qc3.c(this.m, zs3Var.m);
    }

    public final long f() {
        return this.d;
    }

    public final long g() {
        return this.c;
    }

    public final float h() {
        return this.f;
    }

    public final int hashCode() {
        return Long.hashCode(this.m) + yk2.b(ge.c(this.k, yk2.b((this.i.hashCode() + yk2.c(ru3.c(this.g, ge.c(this.f, yk2.c(yk2.b(yk2.b(yk2.b(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e), 31), 31), 31, this.h)) * 31, 31, this.j), 31), 31, this.l);
    }

    public final float i() {
        return this.k;
    }

    public final long j() {
        return this.j;
    }

    public final int k() {
        return this.g;
    }

    public final long l() {
        return this.b;
    }

    public final String toString() {
        String Y = e44.Y(this.a);
        String h = qc3.h(this.c);
        String h2 = qc3.h(this.d);
        String c = gt3.c(this.g);
        String h3 = qc3.h(this.j);
        String h4 = qc3.h(this.l);
        String h5 = qc3.h(this.m);
        StringBuilder sb = new StringBuilder("PointerInputEventData(id=");
        sb.append(Y);
        sb.append(", uptime=");
        sb.append(this.b);
        ru3.y(sb, ", positionOnScreen=", h, ", position=", h2);
        sb.append(", down=");
        sb.append(this.e);
        sb.append(", pressure=");
        sb.append(this.f);
        sb.append(", type=");
        sb.append(c);
        sb.append(", activeHover=");
        sb.append(this.h);
        sb.append(", historical=");
        sb.append(this.i);
        sb.append(", scrollDelta=");
        sb.append(h3);
        sb.append(", scaleGestureFactor=");
        sb.append(this.k);
        sb.append(", panGestureOffset=");
        sb.append(h4);
        return yk2.f(sb, ", originalEventPosition=", h5, ")");
    }
}
