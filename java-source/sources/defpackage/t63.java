package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class t63 implements tu0 {
    public qv4 o;
    public final /* synthetic */ u63 p;

    public t63(u63 u63Var) {
        this.p = u63Var;
    }

    public final qv4 a(long j, long j2) {
        long j3;
        u63 u63Var = this.p;
        iw4 iw4Var = u63Var.l;
        long a = lw4.d(j2) ? v63.a(u63Var.l.a.b, j2) : j2;
        if (!lw4.a(a, u63Var.l.a.b)) {
            u63Var.f(iw4.a(u63Var.l, 0L, a, null, null, 0L, null, 0L, null, 0, 16777213));
        }
        if (u63Var.f > 1) {
            pk2 pk2Var = u63Var.n;
            pk2Var.getClass();
            j3 = u63Var.h(j, pk2Var);
        } else {
            j3 = j;
        }
        pk2 pk2Var2 = u63Var.n;
        pk2Var2.getClass();
        r63 b = u63Var.b(j3, pk2Var2);
        pk2 pk2Var3 = u63Var.n;
        pk2Var3.getClass();
        qv4 g = u63Var.g(pk2Var3, j3, b);
        this.o = g;
        u63Var.f(iw4Var);
        return g;
    }

    @Override // defpackage.tu0
    public final float b() {
        tu0 tu0Var = this.p.k;
        tu0Var.getClass();
        return tu0Var.b();
    }

    @Override // defpackage.tu0
    public final float n() {
        tu0 tu0Var = this.p.k;
        tu0Var.getClass();
        return tu0Var.n();
    }

    @Override // defpackage.tu0
    public final float v0(long j) {
        if (!lw4.d(j)) {
            return b() * T(j);
        }
        u63 u63Var = this.p;
        if (lw4.d(u63Var.l.a.b)) {
            kp.w("InternalAutoSize -> toPx(): Cannot convert Em to Px when style.fontSize is Em\nDeclare the composable's style.fontSize with Sp units instead.");
            return 0.0f;
        }
        if (lw4.a(u63Var.l.a.b, lw4.c)) {
            kp.w("InternalAutoSize -> toPx(): Cannot convert Em to Px when style.fontSize is not set. Please specify a font size.");
            return 0.0f;
        }
        return lw4.c(j) * v0(u63Var.l.a.b);
    }
}
