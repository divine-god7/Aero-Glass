package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class jz3 {
    public boolean a = false;
    public Object b;
    public Object c;
    public Object d;
    public Object e;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0292  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0298  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x02b1  */
    /* JADX WARN: Type inference failed for: r20v10 */
    /* JADX WARN: Type inference failed for: r20v11 */
    /* JADX WARN: Type inference failed for: r20v12 */
    /* JADX WARN: Type inference failed for: r20v4, types: [java.lang.Throwable] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public jz3(defpackage.zz6 r31, defpackage.b57 r32) {
        /*
            Method dump skipped, instructions count: 962
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jz3.<init>(zz6, b57):void");
    }

    public jz3(g57 g57Var, b57 b57Var) {
        g57.B().equals(g57Var);
        this.b = g57Var.t();
        this.c = g57Var.u();
        int i = v52.q;
        Object[] objArr = qz3.w;
        a9 a = pz3.a(g57Var.y() + 3);
        for (j57 j57Var : g57Var.x()) {
            int G = j57Var.G();
            int i2 = G - 1;
            if (G == 0) {
                throw null;
            }
            if (i2 == 0) {
                a.k(j57Var.t(), Long.valueOf(j57Var.u()));
            } else if (i2 == 1) {
                a.k(j57Var.t(), Boolean.valueOf(j57Var.v()));
            } else if (i2 == 2) {
                a.k(j57Var.t(), Double.valueOf(j57Var.w()));
            } else if (i2 == 3) {
                a.k(j57Var.t(), j57Var.x());
            } else if (i2 == 4) {
                a.k(j57Var.t(), j57Var.y().p());
            }
        }
        a.k("__phenotype_server_token", g57Var.v());
        a.k("__phenotype_snapshot_token", g57Var.t());
        a.k("__phenotype_configuration_version", Long.valueOf(g57Var.w()));
        this.d = a.g(false);
        this.e = b57Var;
    }
}
