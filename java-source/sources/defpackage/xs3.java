package defpackage;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class xs3 {
    public final long a;
    public final long b;
    public final long c;
    public final boolean d;
    public final float e;
    public final long f;
    public final long g;
    public final boolean h;
    public final int i;
    public final long j;
    public final float k;
    public final long l;
    public final List m;
    public final long n;
    public boolean o;
    public boolean p;
    public xs3 q;

    public xs3(long j, long j2, long j3, boolean z, float f, long j4, long j5, boolean z2, boolean z3, int i, long j6, float f2, long j7) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = z;
        this.e = f;
        this.f = j4;
        this.g = j5;
        this.h = z2;
        this.i = i;
        this.j = j6;
        this.k = f2;
        this.l = j7;
        this.n = 0L;
        this.o = z3;
        this.p = z3;
    }

    public static xs3 b(xs3 xs3Var, long j, long j2, ArrayList arrayList) {
        xs3 xs3Var2 = xs3Var;
        xs3 xs3Var3 = new xs3(xs3Var2.a, xs3Var2.b, j, xs3Var2.d, xs3Var2.e, xs3Var2.f, j2, xs3Var2.h, xs3Var2.i, arrayList, xs3Var2.j, xs3Var2.k, xs3Var2.l, xs3Var2.n);
        xs3 xs3Var4 = xs3Var2.q;
        if (xs3Var4 == null) {
            xs3Var4 = xs3Var2;
        }
        xs3Var3.q = xs3Var4;
        xs3 xs3Var5 = xs3Var2.q;
        if (xs3Var5 != null) {
            xs3Var2 = xs3Var5;
        }
        xs3Var3.q = xs3Var2;
        return xs3Var3;
    }

    public final void a() {
        xs3 xs3Var = this.q;
        if (xs3Var == null) {
            this.o = true;
            this.p = true;
        } else if (xs3Var != null) {
            xs3Var.a();
        }
    }

    public final List c() {
        List list = this.m;
        return list == null ? s31.o : list;
    }

    public final long d() {
        return this.a;
    }

    public final long e() {
        return this.c;
    }

    public final boolean f() {
        return this.d;
    }

    public final float g() {
        return this.e;
    }

    public final long h() {
        return this.g;
    }

    public final boolean i() {
        return this.h;
    }

    public final int j() {
        return this.i;
    }

    public final long k() {
        return this.b;
    }

    public final boolean l() {
        xs3 xs3Var = this.q;
        return xs3Var != null ? xs3Var.l() : this.o || this.p;
    }

    public final String toString() {
        String Y = e44.Y(this.a);
        String h = qc3.h(this.c);
        String h2 = qc3.h(this.g);
        boolean l = l();
        String c = gt3.c(this.i);
        List c2 = c();
        String h3 = qc3.h(this.j);
        String h4 = qc3.h(this.l);
        StringBuilder sb = new StringBuilder("PointerInputChange(id=");
        sb.append(Y);
        sb.append(", uptimeMillis=");
        sb.append(this.b);
        sb.append(", position=");
        sb.append(h);
        sb.append(", pressed=");
        sb.append(this.d);
        sb.append(", pressure=");
        sb.append(this.e);
        sb.append(", previousUptimeMillis=");
        sb.append(this.f);
        sb.append(", previousPosition=");
        sb.append(h2);
        sb.append(", previousPressed=");
        sb.append(this.h);
        sb.append(", isConsumed=");
        sb.append(l);
        sb.append(", type=");
        sb.append(c);
        sb.append(", historical=");
        sb.append(c2);
        sb.append(", scrollDelta=");
        sb.append(h3);
        sb.append(", scaleFactor=");
        sb.append(this.k);
        return yk2.f(sb, ", panOffset=", h4, ")");
    }

    public xs3(long j, long j2, long j3, boolean z, float f, long j4, long j5, boolean z2, int i, List list, long j6, float f2, long j7, long j8) {
        this(j, j2, j3, z, f, j4, j5, z2, false, i, j6, f2, j7);
        this.m = list;
        this.n = j8;
    }

    public /* synthetic */ xs3(long j, long j2, long j3, boolean z, float f, long j4, long j5, boolean z2, int i, List list, long j6, float f2, long j7, long j8, int i2) {
        this(j, j2, j3, z, f, j4, j5, z2, i, list, j6, f2, j7, j8);
    }

    public xs3(long j, long j2, long j3, float f, long j4, long j5, boolean z, boolean z2, int i) {
        this(j, j2, j3, false, f, j4, j5, z, z2, i, 0L, 1.0f, 0L);
    }
}
