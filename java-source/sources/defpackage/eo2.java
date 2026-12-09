package defpackage;

import android.os.Trace;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class eo2 {
    public final bg1 a;
    public zd2 c;
    public int f;
    public final sk b = new sk((byte) 13);
    public int d = -1;
    public int e = -1;

    public eo2(bg1 bg1Var) {
        this.a = bg1Var;
    }

    public final do2 a(int i, long j, boolean z, bg1 bg1Var) {
        zd2 zd2Var = this.c;
        if (zd2Var == null) {
            return p11.a;
        }
        wu3 wu3Var = (wu3) zd2Var.d;
        boolean z2 = wu3Var instanceof eb;
        vu3 vu3Var = new vu3(zd2Var, i, this.b, bg1Var);
        vu3Var.d = new od0(j);
        if (!z2) {
            wu3Var.a(vu3Var);
        } else if (z) {
            eb ebVar = (eb) wu3Var;
            ebVar.p.add(new lv3(1, vu3Var));
            if (!ebVar.q) {
                ebVar.q = true;
                ebVar.o.post(ebVar);
            }
        } else {
            eb ebVar2 = (eb) wu3Var;
            ebVar2.p.add(new lv3(0, vu3Var));
            if (!ebVar2.q) {
                ebVar2.q = true;
                ebVar2.o.post(ebVar2);
            }
        }
        Trace.setCounter("compose:lazy:schedule_prefetch:index", i);
        return vu3Var;
    }
}
