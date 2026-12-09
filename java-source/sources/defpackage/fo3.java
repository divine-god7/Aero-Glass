package defpackage;

import android.os.Trace;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class fo3 {
    public final kc0 a;
    public final fc0 b;
    public final ih1 c;
    public final pg1 d;
    public final boolean e;
    public final h45 f;
    public final Object g;
    public final AtomicReference h = new AtomicReference(ho3.q);
    public long i = ho4.a();
    public r83 j;
    public final wz3 k;
    public final oy3 l;

    public fo3(kc0 kc0Var, fc0 fc0Var, ih1 ih1Var, t83 t83Var, pg1 pg1Var, boolean z, h45 h45Var, Object obj) {
        this.a = kc0Var;
        this.b = fc0Var;
        this.c = ih1Var;
        this.d = pg1Var;
        this.e = z;
        this.f = h45Var;
        this.g = obj;
        r83 r83Var = v64.a;
        r83Var.getClass();
        this.j = r83Var;
        wz3 wz3Var = new wz3();
        wz3Var.g(t83Var, ih1Var.C());
        this.k = wz3Var;
        this.l = new oy3(h45Var.q);
    }

    public final void a() {
        AtomicReference atomicReference = this.h;
        try {
            switch (((ho3) atomicReference.get()).ordinal()) {
                case u42.s /* 0 */:
                    throw new IllegalStateException("The paused composition is invalid because of a previous exception");
                case 1:
                    throw new IllegalStateException("The paused composition has been cancelled");
                case su3.FLOAT_FIELD_NUMBER /* 2 */:
                case su3.INTEGER_FIELD_NUMBER /* 3 */:
                case su3.LONG_FIELD_NUMBER /* 4 */:
                    throw new IllegalStateException("The paused composition has not completed yet");
                case 5:
                    b();
                    ho3 ho3Var = ho3.t;
                    ho3 ho3Var2 = ho3.u;
                    while (!atomicReference.compareAndSet(ho3Var, ho3Var2)) {
                        if (atomicReference.get() != ho3Var) {
                            cu3.b("Unexpected state change from: " + ho3Var + " to: " + ho3Var2 + ".");
                            return;
                        }
                    }
                    return;
                case 6:
                    throw new IllegalStateException("The paused composition has already been applied");
                default:
                    throw new u90((byte) 2);
            }
        } catch (Exception e) {
            atomicReference.set(ho3.o);
            throw e;
        }
    }

    public final void b() {
        Trace.beginSection("PausedComposition:applyChanges");
        try {
            synchronized (this.g) {
                try {
                    this.l.a(this.f, this.k);
                    this.k.c();
                    this.k.d();
                } finally {
                    this.k.b();
                    this.a.E = null;
                }
            }
        } finally {
            Trace.endSection();
        }
    }

    public final boolean c() {
        return ((ho3) this.h.get()).compareTo(ho3.t) >= 0;
    }

    public final void d() {
        AtomicReference atomicReference;
        ho3 ho3Var;
        ho3 ho3Var2;
        do {
            atomicReference = this.h;
            ho3Var = ho3.r;
            ho3Var2 = ho3.t;
            if (atomicReference.compareAndSet(ho3Var, ho3Var2)) {
                return;
            }
        } while (atomicReference.get() == ho3Var);
        cu3.b("Unexpected state change from: " + ho3Var + " to: " + ho3Var2 + ".");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final boolean e(ch4 ch4Var) {
        ho3 ho3Var = ho3.s;
        AtomicReference atomicReference = this.h;
        try {
            int ordinal = ((ho3) atomicReference.get()).ordinal();
            ho3 ho3Var2 = ho3.r;
            kc0 kc0Var = this.a;
            fc0 fc0Var = this.b;
            switch (ordinal) {
                case u42.s /* 0 */:
                    throw new IllegalStateException("The paused composition is invalid because of a previous exception");
                case 1:
                    throw new IllegalStateException("The paused composition has been cancelled");
                case su3.FLOAT_FIELD_NUMBER /* 2 */:
                    ih1 ih1Var = this.c;
                    boolean z = this.e;
                    if (z) {
                        ih1Var.z = 0;
                        ih1Var.y = true;
                    }
                    this.j = fc0Var.b(kc0Var, ch4Var, this.d);
                    if (z) {
                        if (ih1Var.F || ih1Var.z != 0) {
                            cu3.a("Cannot disable reuse from root if it was caused by other groups");
                        }
                        ih1Var.z = -1;
                        ih1Var.y = false;
                    }
                    ho3 ho3Var3 = ho3.q;
                    while (true) {
                        if (!atomicReference.compareAndSet(ho3Var3, ho3Var2)) {
                            if (atomicReference.get() != ho3Var3) {
                                cu3.b("Unexpected state change from: " + ho3Var3 + " to: " + ho3Var2 + ".");
                            }
                        }
                    }
                    if (this.j.g()) {
                        d();
                    }
                    return c();
                case su3.INTEGER_FIELD_NUMBER /* 3 */:
                    while (true) {
                        if (!atomicReference.compareAndSet(ho3Var2, ho3Var)) {
                            if (atomicReference.get() != ho3Var2) {
                                cu3.b("Unexpected state change from: " + ho3Var2 + " to: " + ho3Var + ".");
                            }
                        }
                    }
                    long j = this.i;
                    try {
                        this.i = ho4.a();
                        this.j = fc0Var.q(kc0Var, ch4Var, this.j);
                        this.i = j;
                        while (true) {
                            if (!atomicReference.compareAndSet(ho3Var, ho3Var2)) {
                                if (atomicReference.get() != ho3Var) {
                                    cu3.b("Unexpected state change from: " + ho3Var + " to: " + ho3Var2 + ".");
                                }
                            }
                        }
                        if (this.j.g()) {
                            d();
                        }
                        return c();
                    } catch (Throwable th) {
                        this.i = j;
                        while (true) {
                            if (!atomicReference.compareAndSet(ho3Var, ho3Var2)) {
                                if (atomicReference.get() != ho3Var) {
                                    cu3.b("Unexpected state change from: " + ho3Var + " to: " + ho3Var2 + ".");
                                }
                            }
                        }
                        throw th;
                    }
                case su3.LONG_FIELD_NUMBER /* 4 */:
                    cc0.b("Recursive call to resume()");
                    throw new qd2();
                case 5:
                    throw new IllegalStateException("Pausable composition is complete and apply() should be applied");
                case 6:
                    throw new IllegalStateException("The paused composition has been applied");
                default:
                    throw new u90((byte) 2);
            }
        } catch (Exception e) {
            atomicReference.set(ho3.o);
            throw e;
        }
    }
}
