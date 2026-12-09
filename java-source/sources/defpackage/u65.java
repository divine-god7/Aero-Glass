package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class u65 {
    public final ca1 a;
    public lg b;
    public lg c;
    public lg d;
    public final float e;

    public u65(ca1 ca1Var) {
        this.a = ca1Var;
        this.e = ca1Var.b();
    }

    public final lg a(lg lgVar, lg lgVar2) {
        lg lgVar3 = this.d;
        if (lgVar3 == null) {
            lgVar3 = lgVar.c();
            this.d = lgVar3;
        }
        int b = lgVar3.b();
        int i = 0;
        while (true) {
            lg lgVar4 = this.d;
            if (i >= b) {
                if (lgVar4 != null) {
                    return lgVar4;
                }
                x92.g0("targetVector");
                throw null;
            }
            if (lgVar4 == null) {
                x92.g0("targetVector");
                throw null;
            }
            lgVar4.e(this.a.c(lgVar.a(i), lgVar2.a(i)), i);
            i++;
        }
    }

    public final lg b(long j, lg lgVar, lg lgVar2) {
        lg lgVar3 = this.c;
        if (lgVar3 == null) {
            lgVar3 = lgVar.c();
            this.c = lgVar3;
        }
        int b = lgVar3.b();
        int i = 0;
        while (true) {
            lg lgVar4 = this.c;
            if (i >= b) {
                if (lgVar4 != null) {
                    return lgVar4;
                }
                x92.g0("velocityVector");
                throw null;
            }
            if (lgVar4 == null) {
                x92.g0("velocityVector");
                throw null;
            }
            lgVar.getClass();
            lgVar4.e(this.a.d(lgVar2.a(i), j), i);
            i++;
        }
    }
}
