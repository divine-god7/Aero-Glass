package defpackage;

import android.view.Choreographer;
import android.view.InputDevice;
import android.view.KeyEvent;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class na implements bg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ Object p;
    public final /* synthetic */ Object q;

    public /* synthetic */ na(Object obj, Object obj2, byte b) {
        this.o = b;
        this.p = obj;
        this.q = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.bg1
    public final Object k(Object obj) {
        qy3 qy3Var;
        r2 = false;
        r2 = false;
        r2 = false;
        r2 = false;
        r2 = false;
        boolean z = false;
        r2 = false;
        r2 = false;
        boolean z2 = false;
        switch (this.o) {
            case u42.s /* 0 */:
                r72 r72Var = (r72) this.p;
                synchronized (r72Var.c) {
                    try {
                        r72Var.e = true;
                        z83 z83Var = r72Var.d;
                        Object[] objArr = z83Var.o;
                        int i = z83Var.q;
                        for (int i2 = 0; i2 < i; i2++) {
                            ac3 ac3Var = (ac3) ((mb5) objArr[i2]).get();
                            if (ac3Var != null && (qy3Var = ac3Var.b) != null) {
                                qy3Var.closeConnection();
                                ac3Var.b = null;
                            }
                        }
                        r72Var.d.g();
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                fv4 fv4Var = ((oa) this.q).p;
                fv4Var.b.set(null);
                fv4Var.a.f();
                return t45.a;
            case 1:
                ((Choreographer) ((md) this.p).p).removeFrameCallback((ld) this.q);
                return t45.a;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                return ((w5) this.p).k(((List) this.q).get(((Number) obj).intValue()));
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                return ((w5) this.p).k(((List) this.q).get(((Number) obj).intValue()));
            case su3.LONG_FIELD_NUMBER /* 4 */:
                return ((w5) this.p).k(((List) this.q).get(((Number) obj).intValue()));
            case 5:
                return ((w5) this.p).k(((List) this.q).get(((Number) obj).intValue()));
            case 6:
                return ((w5) this.p).k(((List) this.q).get(((Number) obj).intValue()));
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                KeyEvent keyEvent = ((gd2) obj).a;
                if (((vp2) this.p).a() == nu1.p && keyEvent.getKeyCode() == 4 && u17.b(keyEvent) == 1) {
                    ((tu4) this.q).d(null);
                    z2 = true;
                }
                return Boolean.valueOf(z2);
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                zd2 zd2Var = (zd2) this.p;
                Object obj2 = zd2Var.b;
                x30 x30Var = (x30) this.q;
                synchronized (obj2) {
                    ((ArrayList) zd2Var.c).remove(x30Var);
                }
                return t45.a;
            case 9:
                int intValue = ((Number) obj).intValue();
                return ((nk3) this.p).f(Integer.valueOf(intValue), ((List) this.q).get(intValue));
            case 10:
                KeyEvent keyEvent2 = ((gd2) obj).a;
                kc1 kc1Var = (kc1) this.p;
                InputDevice device = keyEvent2.getDevice();
                if (device != null && device.supportsSource(513) && ((!device.isVirtual() || keyEvent2.getSource() == 33554433) && u17.b(keyEvent2) == 2 && keyEvent2.getSource() != 257)) {
                    if (ai6.a(19, keyEvent2)) {
                        z = ((mc1) kc1Var).g(5, true);
                    } else if (ai6.a(20, keyEvent2)) {
                        z = ((mc1) kc1Var).g(6, true);
                    } else if (ai6.a(21, keyEvent2)) {
                        z = ((mc1) kc1Var).g(3, true);
                    } else if (ai6.a(22, keyEvent2)) {
                        z = ((mc1) kc1Var).g(4, true);
                    } else if (ai6.a(23, keyEvent2)) {
                        yj4 yj4Var = ((vp2) this.q).c;
                        if (yj4Var != null) {
                            ((qr0) yj4Var).b();
                        }
                        z = true;
                    }
                }
                return Boolean.valueOf(z);
            case 11:
                ((qg1) this.p).e((bz4) this.q, null, (vy3) obj);
                return t45.a;
            case w17.c /* 12 */:
                return ((gv4) this.p).k(((List) this.q).get(((Number) obj).intValue()));
            default:
                return ((gv4) this.p).k(((ArrayList) this.q).get(((Number) obj).intValue()));
        }
    }
}
