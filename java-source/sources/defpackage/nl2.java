package defpackage;

import java.util.Map;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class nl2 implements j33 {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Map c;
    public final /* synthetic */ bg1 d;
    public final /* synthetic */ ol2 e;
    public final /* synthetic */ ul2 f;
    public final /* synthetic */ bg1 g;

    public nl2(int i, int i2, Map map, bg1 bg1Var, ol2 ol2Var, ul2 ul2Var, bg1 bg1Var2) {
        this.a = i;
        this.b = i2;
        this.c = map;
        this.d = bg1Var;
        this.e = ol2Var;
        this.f = ul2Var;
        this.g = bg1Var2;
    }

    @Override // defpackage.j33
    public final Map a() {
        return this.c;
    }

    @Override // defpackage.j33
    public final void b() {
        m72 m72Var;
        gl2 gl2Var = this.f.o;
        boolean v = this.e.v();
        bg1 bg1Var = this.g;
        if (!v || (m72Var = gl2Var.T.c.q0) == null) {
            bg1Var.k(gl2Var.T.c.D);
        } else {
            bg1Var.k(m72Var.D);
        }
    }

    @Override // defpackage.j33
    public final int d() {
        return this.b;
    }

    @Override // defpackage.j33
    public final bg1 e() {
        return this.d;
    }

    @Override // defpackage.j33
    public final int g() {
        return this.a;
    }
}
