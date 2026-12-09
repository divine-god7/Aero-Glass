package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class y65 extends f53 implements g01 {
    public v15 C;
    public t41 D;
    public u51 E;
    public dg4 F;

    @Override // defpackage.g01
    public final void Y(il2 il2Var) {
        il2Var.a();
        v15 v15Var = this.C;
        x65 x65Var = new x65(this, (byte) 0);
        dg4 dg4Var = this.F;
        u15 a = v15Var.a(x65Var, dg4Var.e() ? new b80(dg4Var.e) : null, null, new x65(this, (byte) 1));
        dg4 dg4Var2 = this.F;
        long j = ((b80) a.getValue()).a;
        fi fiVar = dg4Var2.c;
        if (dg4Var2.f() && ((Boolean) ((tm3) fiVar.a).getValue()).booleanValue()) {
            j = ((b80) ((tm3) fiVar.h).getValue()).a;
        }
        long j2 = j;
        if (dg4Var2.f()) {
            dg4Var2.e = j2;
        }
        if (b80.c(j2) == 0.0f) {
            return;
        }
        z15 z15Var = this.D.a;
        z15 z15Var2 = this.E.a;
        h01.Q(il2Var, j2, 0L, 0L, 0.0f, null, 0, 126);
    }
}
