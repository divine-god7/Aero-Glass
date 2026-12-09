package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ro2 extends o35 {
    public final v73 j = new v73();

    public ro2(bg1 bg1Var) {
        bg1Var.k(this);
    }

    public static void c0(ro2 ro2Var, String str, ab0 ab0Var, int i) {
        byte b = 1;
        if ((i & 1) != 0) {
            str = null;
        }
        ro2Var.j.a(1, new qo2(str != null ? new iz1(str, (byte) 11) : null, new qf2((byte) 21), new ab0(-857469575, true, new fm2(ab0Var, b))));
    }

    @Override // defpackage.o35
    public final v73 J() {
        return this.j;
    }

    public final void d0(int i, bg1 bg1Var, bg1 bg1Var2, ab0 ab0Var) {
        this.j.a(i, new qo2(bg1Var, bg1Var2, ab0Var));
    }
}
