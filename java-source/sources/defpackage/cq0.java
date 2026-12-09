package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class cq0 {
    public int a;
    public boolean b;
    public int c;
    public float d;
    public Object e;

    public static int a(vo2 vo2Var, boolean z) {
        return z ? ((wo2) v70.C0(vo2Var.l)).a + 1 : ((wo2) v70.v0(vo2Var.l)).a - 1;
    }

    public static int b(pm2 pm2Var, boolean z) {
        li3 li3Var = li3.o;
        if (z) {
            qm2 qm2Var = (qm2) v70.C0(pm2Var.n);
            return (pm2Var.r == li3Var ? qm2Var.q : qm2Var.r) + 1;
        }
        qm2 qm2Var2 = (qm2) v70.v0(pm2Var.n);
        return (pm2Var.r == li3Var ? qm2Var2.q : qm2Var2.r) - 1;
    }
}
