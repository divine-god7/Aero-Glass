package defpackage;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class gh1 extends fc0 {
    public final long a;
    public final boolean b;
    public final boolean c;
    public HashSet d;
    public final r83 e;
    public final tm3 f;
    public final /* synthetic */ ih1 g;

    public gh1(ih1 ih1Var, long j, boolean z, boolean z2, m04 m04Var) {
        this.g = ih1Var;
        this.a = j;
        this.b = z;
        this.c = z2;
        r83 r83Var = v64.a;
        this.e = new r83();
        this.f = new tm3(to3.r, za6.t);
    }

    @Override // defpackage.fc0
    public final void a(kc0 kc0Var, pg1 pg1Var) {
        this.g.b.a(kc0Var, pg1Var);
    }

    @Override // defpackage.fc0
    public final r83 b(kc0 kc0Var, ch4 ch4Var, pg1 pg1Var) {
        return this.g.b.b(kc0Var, ch4Var, pg1Var);
    }

    @Override // defpackage.fc0
    public final void c(k63 k63Var) {
        this.g.b.c(k63Var);
    }

    @Override // defpackage.fc0
    public final void d() {
        ih1 ih1Var = this.g;
        ih1Var.A--;
    }

    @Override // defpackage.fc0
    public final boolean e() {
        return this.g.b.e();
    }

    @Override // defpackage.fc0
    public final boolean f() {
        return this.b;
    }

    @Override // defpackage.fc0
    public final boolean g() {
        return this.c;
    }

    @Override // defpackage.fc0
    public final long h() {
        return this.a;
    }

    @Override // defpackage.fc0
    public final ec0 i() {
        return this.g.h;
    }

    @Override // defpackage.fc0
    public final to3 j() {
        return (to3) this.f.getValue();
    }

    @Override // defpackage.fc0
    public final rh0 k() {
        return this.g.b.k();
    }

    @Override // defpackage.fc0
    public final boolean l() {
        return this.g.b.l();
    }

    @Override // defpackage.fc0
    public final void m(k63 k63Var) {
        this.g.b.m(k63Var);
    }

    @Override // defpackage.fc0
    public final void n(kc0 kc0Var) {
        ih1 ih1Var = this.g;
        fc0 fc0Var = ih1Var.b;
        fc0Var.n(ih1Var.h);
        fc0Var.n(kc0Var);
    }

    @Override // defpackage.fc0
    public final void o(k63 k63Var, j63 j63Var, xo xoVar) {
        this.g.b.o(k63Var, j63Var, xoVar);
    }

    @Override // defpackage.fc0
    public final j63 p(k63 k63Var) {
        return this.g.b.p(k63Var);
    }

    @Override // defpackage.fc0
    public final r83 q(kc0 kc0Var, ch4 ch4Var, r83 r83Var) {
        return this.g.b.q(kc0Var, ch4Var, r83Var);
    }

    @Override // defpackage.fc0
    public final void r(Set set) {
        HashSet hashSet = this.d;
        if (hashSet == null) {
            hashSet = new HashSet();
            this.d = hashSet;
        }
        hashSet.add(set);
    }

    @Override // defpackage.fc0
    public final void s(ih1 ih1Var) {
        this.e.a(ih1Var);
    }

    @Override // defpackage.fc0
    public final void t(ey3 ey3Var) {
        this.g.b.t(ey3Var);
    }

    @Override // defpackage.fc0
    public final void u(kc0 kc0Var) {
        this.g.b.u(kc0Var);
    }

    @Override // defpackage.fc0
    public final y30 v(e9 e9Var) {
        return this.g.b.v(e9Var);
    }

    @Override // defpackage.fc0
    public final void w() {
        this.g.A++;
    }

    @Override // defpackage.fc0
    public final void x(ih1 ih1Var) {
        HashSet hashSet = this.d;
        if (hashSet != null) {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                Set set = (Set) it.next();
                ih1Var.getClass();
                set.remove(ih1Var.y());
            }
        }
        if (ih1Var != null) {
            this.e.l(ih1Var);
        }
    }

    @Override // defpackage.fc0
    public final void y(kc0 kc0Var) {
        this.g.b.y(kc0Var);
    }

    public final void z() {
        r83 r83Var = this.e;
        if (r83Var.h()) {
            HashSet hashSet = this.d;
            if (hashSet != null) {
                Object[] objArr = r83Var.b;
                long[] jArr = r83Var.a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i = 0;
                    while (true) {
                        long j = jArr[i];
                        if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i2 = 8 - ((~(i - length)) >>> 31);
                            for (int i3 = 0; i3 < i2; i3++) {
                                if ((255 & j) < 128) {
                                    ih1 ih1Var = (ih1) objArr[(i << 3) + i3];
                                    Iterator it = hashSet.iterator();
                                    while (it.hasNext()) {
                                        ((Set) it.next()).remove(ih1Var.y());
                                    }
                                }
                                j >>= 8;
                            }
                            if (i2 != 8) {
                                break;
                            }
                        }
                        if (i == length) {
                            break;
                        } else {
                            i++;
                        }
                    }
                }
            }
            r83Var.b();
        }
    }
}
