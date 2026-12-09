package defpackage;

import android.text.TextUtils;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class mo6 implements Runnable {
    public final /* synthetic */ byte o;
    public final /* synthetic */ AtomicReference p;
    public final /* synthetic */ mr6 q;

    public mo6(mr6 mr6Var, AtomicReference atomicReference, byte b) {
        this.o = b;
        switch (b) {
            case 1:
                this.p = atomicReference;
                Objects.requireNonNull(mr6Var);
                this.q = mr6Var;
                break;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                this.p = atomicReference;
                Objects.requireNonNull(mr6Var);
                this.q = mr6Var;
                break;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                this.p = atomicReference;
                Objects.requireNonNull(mr6Var);
                this.q = mr6Var;
                break;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                this.p = atomicReference;
                Objects.requireNonNull(mr6Var);
                this.q = mr6Var;
                break;
            case 5:
                this.q = mr6Var;
                this.p = atomicReference;
                break;
            default:
                this.p = atomicReference;
                Objects.requireNonNull(mr6Var);
                this.q = mr6Var;
                break;
        }
    }

    private final void a() {
        AtomicReference atomicReference = this.p;
        synchronized (atomicReference) {
            try {
                try {
                    ui6 ui6Var = (ui6) this.q.o;
                    atomicReference.set(Double.valueOf(ui6Var.r.a0(ui6Var.q().X(), xc6.o0)));
                } finally {
                    this.p.notify();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.o) {
            case u42.s /* 0 */:
                AtomicReference atomicReference = this.p;
                synchronized (atomicReference) {
                    try {
                        try {
                            ui6 ui6Var = (ui6) this.q.o;
                            atomicReference.set(Boolean.valueOf(ui6Var.r.b0(ui6Var.q().X(), xc6.k0)));
                        } finally {
                        }
                    } finally {
                    }
                }
                return;
            case 1:
                AtomicReference atomicReference2 = this.p;
                synchronized (atomicReference2) {
                    try {
                        try {
                            ui6 ui6Var2 = (ui6) this.q.o;
                            aw5 aw5Var = ui6Var2.r;
                            String X = ui6Var2.q().X();
                            tc6 tc6Var = xc6.l0;
                            aw5Var.getClass();
                            atomicReference2.set(TextUtils.isEmpty(X) ? (String) tc6Var.a(null) : (String) tc6Var.a(aw5Var.r.c(X, tc6Var.a)));
                        } finally {
                        }
                    } finally {
                    }
                }
                return;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                AtomicReference atomicReference3 = this.p;
                synchronized (atomicReference3) {
                    try {
                        try {
                            ui6 ui6Var3 = (ui6) this.q.o;
                            atomicReference3.set(Long.valueOf(ui6Var3.r.Y(ui6Var3.q().X(), xc6.m0)));
                        } finally {
                        }
                    } finally {
                    }
                }
                return;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                AtomicReference atomicReference4 = this.p;
                synchronized (atomicReference4) {
                    try {
                        try {
                            ui6 ui6Var4 = (ui6) this.q.o;
                            atomicReference4.set(Integer.valueOf(ui6Var4.r.Z(ui6Var4.q().X(), xc6.n0)));
                        } finally {
                        }
                    } finally {
                    }
                }
                return;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                a();
                return;
            default:
                hv6 o = ((ui6) this.q.o).o();
                nw6 b = nw6.b(xe6.s);
                AtomicReference atomicReference5 = this.p;
                o.G();
                o.S();
                o.g0(new ge5(o, atomicReference5, o.i0(false), b, (byte) 7));
                return;
        }
    }
}
