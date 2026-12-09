package defpackage;

import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class vd extends q70 {
    public final /* synthetic */ y75 q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vd(y75 y75Var) {
        super(1);
        this.q = y75Var;
    }

    @Override // defpackage.q70
    public final ff5 g(ff5 ff5Var, List list) {
        return this.q.e(ff5Var);
    }

    @Override // defpackage.q70
    public final q72 h(me5 me5Var, q72 q72Var) {
        n72 n72Var = this.q.N.T.c;
        if (n72Var.p0.B) {
            long M = u42.M(n72Var.U(0L));
            int i = (int) (M >> 32);
            if (i < 0) {
                i = 0;
            }
            int i2 = (int) (M & 4294967295L);
            if (i2 < 0) {
                i2 = 0;
            }
            long S = w70.B(n72Var).S();
            int i3 = (int) (S >> 32);
            int i4 = (int) (S & 4294967295L);
            long j = n72Var.q;
            long M2 = u42.M(n72Var.U((Float.floatToRawIntBits((int) (j >> 32)) << 32) | (Float.floatToRawIntBits((int) (j & 4294967295L)) & 4294967295L)));
            int i5 = i3 - ((int) (M2 >> 32));
            if (i5 < 0) {
                i5 = 0;
            }
            int i6 = i4 - ((int) (M2 & 4294967295L));
            int i7 = i6 >= 0 ? i6 : 0;
            if (i != 0 || i2 != 0 || i5 != 0 || i7 != 0) {
                return new q72(zd.d((v72) q72Var.p, i, i2, i5, i7), zd.d((v72) q72Var.q, i, i2, i5, i7), (byte) 27);
            }
        }
        return q72Var;
    }
}
