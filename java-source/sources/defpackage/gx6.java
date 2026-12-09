package defpackage;

import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Level;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class gx6 {
    public static final k44 a;

    static {
        ur5 ur5Var;
        ((rp5) mp5.a).getClass();
        AtomicReference atomicReference = vp5.t;
        String str = "Phlogger";
        if (atomicReference.get() != null) {
            xp5 xp5Var = (xp5) atomicReference.get();
            ur5Var = new zp5("Phlogger", xp5Var.a, xp5Var.b, xp5Var.c);
        } else {
            int i = 7;
            while (true) {
                if (i >= 0) {
                    char charAt = "Phlogger".charAt(i);
                    if (charAt != '$') {
                        if (charAt == '.') {
                            break;
                        } else {
                            i--;
                        }
                    } else {
                        str = "Phlogger".replace('$', '.');
                        break;
                    }
                } else {
                    break;
                }
            }
            vp5 vp5Var = new vp5(str);
            if (vp5.q || vp5.r) {
                vp5Var.p = new yp5(str);
            } else if (vp5.s) {
                xp5 xp5Var2 = zp5.v;
                vp5Var.p = new zp5(str, Level.OFF, xp5Var2.b, xp5Var2.c);
            } else {
                vp5Var.p = null;
            }
            ConcurrentLinkedQueue concurrentLinkedQueue = tp5.a;
            concurrentLinkedQueue.offer(vp5Var);
            ur5Var = vp5Var;
            if (atomicReference.get() != null) {
                while (true) {
                    vp5 vp5Var2 = (vp5) concurrentLinkedQueue.poll();
                    if (vp5Var2 == null) {
                        break;
                    }
                    xp5 xp5Var3 = (xp5) atomicReference.get();
                    vp5Var2.p = new zp5((String) vp5Var2.o, xp5Var3.a, xp5Var3.b, xp5Var3.c);
                }
                vp5.S();
                ur5Var = vp5Var;
            }
        }
        a = new k44(ur5Var);
    }
}
