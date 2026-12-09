package defpackage;

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class j00 {
    public final z83 a;

    public j00(byte b) {
        switch (b) {
            case 1:
                this.a = new z83(new dn2[16]);
                break;
            default:
                this.a = new z83(new wd0[16]);
                break;
        }
    }

    public void a(CancellationException cancellationException) {
        z83 z83Var = this.a;
        int i = z83Var.q;
        w30[] w30VarArr = new w30[i];
        for (int i2 = 0; i2 < i; i2++) {
            w30VarArr[i2] = ((wd0) z83Var.o[i2]).b;
        }
        for (int i3 = 0; i3 < i; i3++) {
            w30VarArr[i3].p(cancellationException);
        }
        if (z83Var.q == 0) {
            return;
        }
        k72.c("uncancelled requests present");
    }

    public void b() {
        z83 z83Var = this.a;
        w82 g0 = b33.g0(0, z83Var.q);
        int i = g0.o;
        int i2 = g0.p;
        if (i <= i2) {
            while (true) {
                ((wd0) z83Var.o[i]).b.h(t45.a);
                if (i == i2) {
                    break;
                } else {
                    i++;
                }
            }
        }
        z83Var.g();
    }
}
