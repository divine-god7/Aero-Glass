package defpackage;

import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class cm2 implements in2 {
    public final ym2 a;

    public cm2(ym2 ym2Var) {
        this.a = ym2Var;
    }

    @Override // defpackage.in2
    public final int a() {
        return this.a.g().q;
    }

    @Override // defpackage.in2
    public final int b() {
        return ((qm2) v70.C0(this.a.g().n)).a;
    }

    @Override // defpackage.in2
    public final boolean c() {
        return !this.a.g().n.isEmpty();
    }

    @Override // defpackage.in2
    public final int d() {
        int i;
        ym2 ym2Var = this.a;
        int i2 = 0;
        if (ym2Var.g().n.isEmpty()) {
            return 0;
        }
        pm2 g = ym2Var.g();
        li3 li3Var = g.r;
        li3 li3Var2 = li3.o;
        int i3 = (int) (li3Var == li3Var2 ? g.i() & 4294967295L : g.i() >> 32);
        pm2 g2 = ym2Var.g();
        li3 li3Var3 = g2.r;
        List list = g2.n;
        boolean z = li3Var3 == li3Var2;
        if (!list.isEmpty()) {
            int i4 = 0;
            int i5 = 0;
            int i6 = 0;
            while (i4 < list.size()) {
                qm2 qm2Var = (qm2) list.get(i4);
                int i7 = z ? qm2Var.q : qm2Var.r;
                if (i7 == -1) {
                    i4++;
                } else {
                    int i8 = 0;
                    while (i4 < list.size()) {
                        qm2 qm2Var2 = (qm2) list.get(i4);
                        if ((z ? qm2Var2.q : qm2Var2.r) != i7) {
                            break;
                        }
                        i8 = Math.max(i8, (int) (z ? ((qm2) list.get(i4)).o & 4294967295L : ((qm2) list.get(i4)).o >> 32));
                        i4++;
                    }
                    i5 += i8;
                    i6++;
                }
            }
            i2 = (i5 / i6) + g2.t;
        }
        if (i2 != 0 && (i = i3 / i2) >= 1) {
            return i;
        }
        return 1;
    }

    @Override // defpackage.in2
    public final int e() {
        return this.a.d.b.h();
    }
}
