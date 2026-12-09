package defpackage;

import java.time.ZonedDateTime;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class f30 implements pg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ boolean p;
    public final /* synthetic */ int q;
    public final /* synthetic */ byte r;
    public final /* synthetic */ Object s;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ f30(Object obj, Object obj2, Object obj3, boolean z, int i, int i2, byte b) {
        this.o = b;
        this.s = obj;
        this.t = obj2;
        this.u = obj3;
        this.p = z;
        this.q = i;
        this.r = i2;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.o;
        t45 t45Var = t45.a;
        int i = this.q;
        Object obj3 = this.u;
        Object obj4 = this.t;
        Object obj5 = this.s;
        switch (b) {
            case u42.s /* 0 */:
                ((Integer) obj2).getClass();
                int Z = e44.Z(i | 1);
                g30.a((z20) obj5, (ZonedDateTime) obj4, (g53) obj3, this.p, (ih1) obj, Z, this.r);
                break;
            default:
                ((Integer) obj2).getClass();
                int Z2 = e44.Z(i | 1);
                rf3.a((String) obj5, (si1) obj4, (zf1) obj3, this.p, (ih1) obj, Z2, this.r);
                break;
        }
        return t45Var;
    }
}
