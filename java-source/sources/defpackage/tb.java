package defpackage;

import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class tb implements bg1 {
    public final /* synthetic */ byte o = 0;
    public final /* synthetic */ long p;
    public final /* synthetic */ boolean q;
    public final /* synthetic */ Object r;

    public /* synthetic */ tb(long j, zf1 zf1Var, boolean z) {
        this.p = j;
        this.r = zf1Var;
        this.q = z;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        byte b = this.o;
        Object obj2 = this.r;
        long j = this.p;
        switch (b) {
            case u42.s /* 0 */:
                m20 m20Var = (m20) obj;
                return m20Var.c(new lb((zf1) obj2, this.q, jm6.e(m20Var, Float.intBitsToFloat((int) (m20Var.o.d() >> 32)) / 2.0f), new jy(5, j), (byte) 0));
            default:
                jz1 jz1Var = (jz1) obj;
                jz1Var.getClass();
                cu1 cu1Var = (cu1) ((y02) obj2).q.o.getValue();
                cu1Var.getClass();
                jz1 q = jz1Var.q(cu1Var);
                List list = q.a;
                oz1 h = q.h(j);
                mz1 mz1Var = h instanceof mz1 ? (mz1) h : null;
                if (mz1Var == null) {
                    return null;
                }
                int i = mz1Var.a;
                Object obj3 = ((pz1) list.get(i)).b.get(mz1Var.b);
                id1 id1Var = obj3 instanceof id1 ? (id1) obj3 : null;
                if (id1Var == null) {
                    return null;
                }
                jk4 jk4Var = this.q ? id1.e : jk4.c;
                if (jk4Var.a > cu1Var.a || jk4Var.b > cu1Var.b) {
                    return null;
                }
                p40 p40Var = (p40) ((pz1) list.get(i)).d(cu1Var).c.get(Long.valueOf(j));
                if (p40Var == null) {
                    p40Var = new p40(0, 0);
                }
                return q.v(j).k(id1.c(id1Var, null, null, jk4Var, 7), mz1Var.a, p40Var, cu1Var, true);
        }
    }

    public /* synthetic */ tb(long j, boolean z, y02 y02Var) {
        this.p = j;
        this.q = z;
        this.r = y02Var;
    }
}
