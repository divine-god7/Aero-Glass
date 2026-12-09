package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class aq0 implements d33 {
    public final /* synthetic */ byte o;
    public final d33 p;
    public final Enum q;
    public final Enum r;

    public /* synthetic */ aq0(d33 d33Var, Enum r2, Enum r3, byte b) {
        this.o = b;
        this.p = d33Var;
        this.q = r2;
        this.r = r3;
    }

    @Override // defpackage.d33
    public final int V(int i) {
        switch (this.o) {
        }
        return this.p.V(i);
    }

    @Override // defpackage.d33
    public final ar3 e(long j) {
        byte b = this.o;
        Enum r1 = this.q;
        Enum r2 = this.r;
        d33 d33Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                v92 v92Var = (v92) r2;
                r92 r92Var = (r92) r1;
                r92 r92Var2 = r92.p;
                if (v92Var == v92.o) {
                    return new p91(r92Var == r92Var2 ? d33Var.g0(od0.g(j)) : d33Var.V(od0.g(j)), od0.c(j) ? od0.g(j) : 32767, (byte) 0);
                }
                return new p91(od0.d(j) ? od0.h(j) : 32767, r92Var == r92Var2 ? d33Var.g(od0.h(j)) : d33Var.j0(od0.h(j)), (byte) 0);
            case 1:
                p33 p33Var = (p33) r2;
                o33 o33Var = (o33) r1;
                o33 o33Var2 = o33.p;
                if (p33Var == p33.o) {
                    return new p91(o33Var == o33Var2 ? d33Var.g0(od0.g(j)) : d33Var.V(od0.g(j)), od0.c(j) ? od0.g(j) : 32767, (byte) 1);
                }
                return new p91(od0.d(j) ? od0.h(j) : 32767, o33Var == o33Var2 ? d33Var.g(od0.h(j)) : d33Var.j0(od0.h(j)), (byte) 1);
            default:
                gb3 gb3Var = (gb3) r2;
                fb3 fb3Var = (fb3) r1;
                fb3 fb3Var2 = fb3.p;
                if (gb3Var == gb3.o) {
                    return new p91(fb3Var == fb3Var2 ? d33Var.g0(od0.g(j)) : d33Var.V(od0.g(j)), od0.c(j) ? od0.g(j) : 32767, (byte) 2);
                }
                return new p91(od0.d(j) ? od0.h(j) : 32767, fb3Var == fb3Var2 ? d33Var.g(od0.h(j)) : d33Var.j0(od0.h(j)), (byte) 2);
        }
    }

    @Override // defpackage.d33
    public final int g(int i) {
        switch (this.o) {
        }
        return this.p.g(i);
    }

    @Override // defpackage.d33
    public final int g0(int i) {
        switch (this.o) {
        }
        return this.p.g0(i);
    }

    @Override // defpackage.d33
    public final int j0(int i) {
        switch (this.o) {
        }
        return this.p.j0(i);
    }

    @Override // defpackage.d33
    public final Object k() {
        switch (this.o) {
        }
        return this.p.k();
    }
}
