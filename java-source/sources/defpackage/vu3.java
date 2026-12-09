package defpackage;

import android.os.Trace;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class vu3 implements do2 {
    public final int a;
    public final sk b;
    public final bg1 c;
    public od0 d;
    public fp4 e;
    public ep4 f;
    public boolean g;
    public boolean h;
    public boolean i;
    public Object j;
    public boolean k;
    public uu3 l;
    public boolean m;
    public long n;
    public long o;
    public long p = q53.a();
    public boolean q;
    public final /* synthetic */ zd2 r;

    public vu3(zd2 zd2Var, int i, sk skVar, bg1 bg1Var) {
        this.r = zd2Var;
        this.a = i;
        this.b = skVar;
        this.c = bg1Var;
    }

    @Override // defpackage.do2
    public final void a() {
        this.m = true;
    }

    public final void b() {
        ep4 ep4Var = this.f;
        if (ep4Var != null) {
            ep4Var.cancel();
        }
        this.f = null;
        fp4 fp4Var = this.e;
        if (fp4Var != null) {
            fp4Var.a();
        }
        this.e = null;
        this.l = null;
    }

    public final boolean c(db dbVar) {
        boolean d;
        if (!this.r.a) {
            return false;
        }
        if (this.m) {
            Trace.beginSection("compose:lazy:prefetch:execute:urgent");
            try {
                d = d(dbVar);
            } finally {
                Trace.endSection();
            }
        } else {
            d = d(dbVar);
        }
        Trace.setCounter("compose:lazy:prefetch:execute:item", -1L);
        return d;
    }

    @Override // defpackage.do2
    public final void cancel() {
        if (this.h) {
            return;
        }
        this.h = true;
        b();
    }

    public final boolean d(db dbVar) {
        long j;
        int i = this.a;
        long j2 = i;
        Trace.setCounter("compose:lazy:prefetch:execute:item", j2);
        nn2 nn2Var = (nn2) ((mn2) this.r.b).b.a();
        if (!this.h) {
            int a = nn2Var.a();
            if (i >= 0 && i < a) {
                Object b = nn2Var.b(i);
                Object obj = this.j;
                if (obj != null && !b.equals(obj)) {
                    b();
                    return false;
                }
                Object c = nn2Var.c(i);
                sk skVar = this.b;
                vv vvVar = (vv) skVar.q;
                if (skVar.p != c || vvVar == null) {
                    q83 q83Var = (q83) skVar.o;
                    Object g = q83Var.g(c);
                    Object obj2 = g;
                    if (g == null) {
                        vv vvVar2 = new vv();
                        vvVar2.e = -1;
                        q83Var.m(c, vvVar2);
                        obj2 = vvVar2;
                    }
                    vvVar = (vv) obj2;
                    skVar.p = c;
                    skVar.q = vvVar;
                }
                e();
                long a2 = dbVar.a();
                this.n = a2;
                this.p = q53.a();
                this.o = 0L;
                Trace.setCounter("compose:lazy:prefetch:available_time_nanos", a2);
                if (e()) {
                    j = 0;
                } else {
                    j = 0;
                    if (g(this.n, vvVar.a + vvVar.b)) {
                        Trace.beginSection("compose:lazy:prefetch:compose");
                        try {
                            f(b, c, vvVar);
                        } finally {
                        }
                    }
                    if (!e()) {
                        return true;
                    }
                }
                if (this.f != null) {
                    if (!g(this.n, vvVar.c)) {
                        return true;
                    }
                    Trace.beginSection("compose:lazy:prefetch:apply");
                    try {
                        ep4 ep4Var = this.f;
                        if (ep4Var == null) {
                            throw new IllegalArgumentException("Nothing to apply!");
                        }
                        this.e = ep4Var.apply();
                        this.f = null;
                        this.i = true;
                        Trace.endSection();
                        h();
                        vvVar.c = vv.a(this.o, vvVar.c);
                    } finally {
                    }
                }
                if (!this.k) {
                    if (this.n <= j) {
                        return true;
                    }
                    Trace.beginSection("compose:lazy:prefetch:resolve-nested");
                    try {
                        fp4 fp4Var = this.e;
                        if (fp4Var == null) {
                            throw ru3.A("Should precompose before resolving nested prefetch states");
                        }
                        ez3 ez3Var = new ez3();
                        fp4Var.b(new e6(ez3Var, (byte) 18));
                        List list = (List) ez3Var.o;
                        this.l = list != null ? new uu3(this, list) : null;
                        this.k = true;
                    } finally {
                    }
                }
                uu3 uu3Var = this.l;
                if (uu3Var != null ? uu3Var.c(dbVar, vvVar.e, this.m) : false) {
                    return true;
                }
                uu3 uu3Var2 = this.l;
                if (uu3Var2 != null && uu3Var2.d()) {
                    h();
                    Trace.setCounter("compose:lazy:prefetch:execute:item", j2);
                    uu3 uu3Var3 = this.l;
                    if (uu3Var3 != null) {
                        uu3Var3.e();
                    }
                }
                od0 od0Var = this.d;
                if (!this.g && od0Var != null) {
                    if (!g(this.n, vvVar.d)) {
                        return true;
                    }
                    Trace.beginSection("compose:lazy:prefetch:measure");
                    try {
                        long j3 = od0Var.a;
                        if (this.h) {
                            k72.a("Callers should check whether the request is still valid before calling performMeasure()");
                        }
                        if (this.g) {
                            k72.a("Request was already measured!");
                        }
                        this.g = true;
                        fp4 fp4Var2 = this.e;
                        if (fp4Var2 == null) {
                            throw ru3.A("performComposition() must be called before performMeasure()");
                        }
                        int d = fp4Var2.d();
                        for (int i2 = 0; i2 < d; i2++) {
                            fp4Var2.e(i2, j3);
                        }
                        Trace.endSection();
                        h();
                        vvVar.d = vv.a(this.o, vvVar.d);
                        bg1 bg1Var = this.c;
                        if (bg1Var != null) {
                            bg1Var.k(this);
                        }
                    } finally {
                    }
                }
                uu3 uu3Var4 = this.l;
                if (this.g && this.k && uu3Var4 != null) {
                    int a3 = uu3Var4.a();
                    int i3 = vvVar.e;
                    vvVar.e = i3 == -1 ? a3 : ((i3 * 3) + a3) / 4;
                    if (uu3Var4.b() < a3) {
                        vvVar.d = j;
                    }
                }
                return false;
            }
        }
        b();
        return false;
    }

    public final boolean e() {
        ep4 ep4Var;
        return this.i || ((ep4Var = this.f) != null && ep4Var.e());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v5, types: [tu3] */
    public final void f(Object obj, Object obj2, final vv vvVar) {
        ep4 f44Var;
        ep4 ep4Var = this.f;
        ep4 ep4Var2 = ep4Var;
        if (ep4Var == null) {
            zd2 zd2Var = this.r;
            pg1 a = ((mn2) zd2Var.b).a(this.a, obj, obj2);
            ul2 a2 = ((gp4) zd2Var.c).a();
            if (a2.o.I()) {
                a2.k(obj, a, true);
                f44Var = new f44(a2, obj, (byte) 6);
            } else {
                f44Var = new c23(a2, obj, (byte) 12);
            }
            ep4 ep4Var3 = f44Var;
            this.f = ep4Var3;
            this.j = obj;
            ep4Var2 = ep4Var3;
        }
        this.q = false;
        while (!ep4Var2.e() && !this.q) {
            ep4Var2.f(new ch4() { // from class: tu3
                @Override // defpackage.ch4
                public final boolean a() {
                    vu3 vu3Var = vu3.this;
                    boolean z = vu3Var.q;
                    if (z) {
                        return z;
                    }
                    vu3Var.h();
                    long j = vu3Var.o;
                    vv vvVar2 = vvVar;
                    long a3 = vv.a(j, vvVar2.a);
                    vvVar2.a = a3;
                    boolean z2 = !vu3Var.g(vu3Var.n, a3 + vvVar2.b);
                    vu3Var.q = z2;
                    return z2;
                }
            });
        }
        h();
        boolean z = this.q;
        long j = this.o;
        if (z) {
            vvVar.b = vv.a(j, vvVar.b);
        } else {
            vvVar.a = vv.a(j, vvVar.a);
        }
    }

    public final boolean g(long j, long j2) {
        if (this.m) {
            j2 = 0;
        }
        return j > j2;
    }

    public final void h() {
        long B;
        long a = q53.a();
        long j = this.p;
        long j2 = Long.MAX_VALUE;
        if (((j - 1) | 1) != Long.MAX_VALUE) {
            B = (1 | (a - 1)) == Long.MAX_VALUE ? d7.B(a) : d7.K(a, j);
        } else if (a == j) {
            g70 g70Var = q11.p;
            B = 0;
        } else {
            B = q11.g(d7.B(j));
        }
        long j3 = B >> 1;
        g70 g70Var2 = q11.p;
        if ((((int) B) & 1) == 0) {
            j2 = j3;
        } else if (j3 <= 9223372036854L) {
            j2 = j3 < -9223372036854L ? Long.MIN_VALUE : j3 * 1000000;
        }
        this.o = j2;
        long j4 = this.n - j2;
        this.n = j4;
        this.p = a;
        Trace.setCounter("compose:lazy:prefetch:available_time_nanos", j4);
    }

    public final String toString() {
        od0 od0Var = this.d;
        boolean e = e();
        boolean z = this.g;
        boolean z2 = this.h;
        StringBuilder sb = new StringBuilder("HandleAndRequestImpl { index = ");
        sb.append(this.a);
        sb.append(", constraints = ");
        sb.append(od0Var);
        sb.append(", isComposed = ");
        yk2.p(sb, e, ", isMeasured = ", z, ", isCanceled = ");
        return yk2.g(sb, z2, " }");
    }
}
