package defpackage;

import java.util.Map;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class kf extends td2 implements bg1 {
    public final /* synthetic */ byte p;
    public final /* synthetic */ lf q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kf(lf lfVar, long j) {
        super(1);
        this.p = (byte) 2;
        this.q = lfVar;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        hn4 hn4Var;
        byte b = this.p;
        t45 t45Var = t45.a;
        lf lfVar = this.q;
        switch (b) {
            case u42.s /* 0 */:
                ar3 ar3Var = lfVar.H;
                ar3Var.getClass();
                long j = lfVar.J;
                long j2 = (ar3Var.o << 32) | (ar3Var.p & 4294967295L);
                zq3.j((zq3) obj, ar3Var, (Math.round((1.0f - 1.0f) * ((((int) (j >> 32)) - ((int) (j2 >> 32))) / 2.0f)) << 32) | (4294967295L & Math.round((1.0f - 1.0f) * ((((int) (j & 4294967295L)) - ((int) (j2 & 4294967295L))) / 2.0f))));
                return t45Var;
            case 1:
                ar3 ar3Var2 = lfVar.G;
                ar3Var2.getClass();
                long j3 = lfVar.I;
                long j4 = (ar3Var2.p & 4294967295L) | (ar3Var2.o << 32);
                zq3.j((zq3) obj, ar3Var2, (Math.round((1.0f - 1.0f) * ((((int) (j3 >> 32)) - ((int) (j4 >> 32))) / 2.0f)) << 32) | (Math.round((1.0f - 1.0f) * ((((int) (j3 & 4294967295L)) - ((int) (j4 & 4294967295L))) / 2.0f)) & 4294967295L));
                return t45Var;
            default:
                w15 w15Var = (w15) obj;
                if (!x92.j(w15Var.b(), lfVar.F.b()) && (hn4Var = (hn4) lfVar.F.c.g(w15Var.b())) != null) {
                    long j5 = ((b92) hn4Var.getValue()).a;
                }
                hn4 hn4Var2 = (hn4) lfVar.F.c.g(w15Var.d());
                if (hn4Var2 != null) {
                    long j6 = ((b92) hn4Var2.getValue()).a;
                }
                if (((vh4) lfVar.E.getValue()) == null) {
                    return or4.c0(0.0f, 400.0f, null, 5);
                }
                Map map = m85.a;
                return or4.c0(0.0f, 400.0f, new b92(4294967297L), 1);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ kf(lf lfVar, byte b) {
        super(1);
        this.p = b;
        this.q = lfVar;
    }
}
