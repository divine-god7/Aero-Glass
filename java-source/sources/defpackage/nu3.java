package defpackage;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class nu3 extends uh1 {
    private static final nu3 DEFAULT_INSTANCE;
    private static volatile wm3 PARSER = null;
    public static final int PREFERENCES_FIELD_NUMBER = 1;
    private y13 preferences_ = y13.p;

    static {
        nu3 nu3Var = new nu3();
        DEFAULT_INSTANCE = nu3Var;
        uh1.j(nu3.class, nu3Var);
    }

    public static lu3 o() {
        return (lu3) ((sh1) DEFAULT_INSTANCE.c(5));
    }

    public static nu3 p(FileInputStream fileInputStream) {
        nu3 nu3Var = DEFAULT_INSTANCE;
        p70 p70Var = new p70(fileInputStream);
        y51 a = y51.a();
        uh1 i = nu3Var.i();
        try {
            rw3 rw3Var = rw3.c;
            rw3Var.getClass();
            z64 a2 = rw3Var.a(i.getClass());
            r70 r70Var = (r70) p70Var.p;
            if (r70Var == null) {
                r70Var = new r70(p70Var);
            }
            a2.h(i, r70Var, a);
            a2.d(i);
            if (uh1.f(i, true)) {
                return (nu3) i;
            }
            throw new fa2(new p45().getMessage());
        } catch (fa2 e) {
            if (e.o) {
                throw new fa2(e.getMessage(), e);
            }
            throw e;
        } catch (IOException e2) {
            if (e2.getCause() instanceof fa2) {
                throw ((fa2) e2.getCause());
            }
            throw new fa2(e2.getMessage(), e2);
        } catch (p45 e3) {
            throw new fa2(e3.getMessage());
        } catch (RuntimeException e4) {
            if (e4.getCause() instanceof fa2) {
                throw ((fa2) e4.getCause());
            }
            throw e4;
        }
    }

    @Override // defpackage.uh1
    public final Object c(int i) {
        wm3 wm3Var;
        switch (ru3.D(i)) {
            case u42.s /* 0 */:
                return (byte) 1;
            case 1:
                return null;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                return new vx3(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", new Object[]{"preferences_", mu3.a});
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                return new nu3();
            case su3.LONG_FIELD_NUMBER /* 4 */:
                return new lu3();
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                wm3 wm3Var2 = PARSER;
                if (wm3Var2 != null) {
                    return wm3Var2;
                }
                synchronized (nu3.class) {
                    try {
                        wm3Var = PARSER;
                        if (wm3Var == null) {
                            wm3Var = new th1();
                            PARSER = wm3Var;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return wm3Var;
            default:
                throw new UnsupportedOperationException();
        }
    }

    public final Map m() {
        return Collections.unmodifiableMap(this.preferences_);
    }

    public final y13 n() {
        y13 y13Var = this.preferences_;
        if (y13Var.o) {
            return y13Var;
        }
        y13 b = y13Var.b();
        this.preferences_ = b;
        return b;
    }
}
