package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public abstract class g51 implements Runnable, Comparable, gx0 {
    private volatile Object _heap;
    public long o;
    public int p = -1;

    public g51(long j) {
        this.o = j;
    }

    @Override // defpackage.gx0
    public final void a() {
        synchronized (this) {
            try {
                Object obj = this._heap;
                m04 m04Var = u42.j;
                if (obj == m04Var) {
                    return;
                }
                h51 h51Var = obj instanceof h51 ? (h51) obj : null;
                if (h51Var != null) {
                    synchronized (h51Var) {
                        Object obj2 = this._heap;
                        if ((obj2 instanceof wx4 ? (wx4) obj2 : null) != null) {
                            h51Var.c(this.p);
                        }
                    }
                }
                this._heap = m04Var;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final int b(long j, h51 h51Var, i51 i51Var) {
        synchronized (this) {
            if (this._heap == u42.j) {
                return 2;
            }
            synchronized (h51Var) {
                try {
                    g51[] g51VarArr = h51Var.a;
                    g51 g51Var = g51VarArr != null ? g51VarArr[0] : null;
                    int i = i51.x;
                    if (cq.a.getIntVolatile(i51Var, i51.v) == 1) {
                        return 1;
                    }
                    if (g51Var == null) {
                        h51Var.c = j;
                    } else {
                        long j2 = g51Var.o;
                        if (j2 - j < 0) {
                            j = j2;
                        }
                        long j3 = h51Var.c;
                        if (j - j3 > 0) {
                            h51Var.c = j;
                        } else {
                            j = j3;
                        }
                    }
                    if (this.o - j < 0) {
                        this.o = j;
                    }
                    h51Var.a(this);
                    return 0;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        long j = this.o - ((g51) obj).o;
        if (j > 0) {
            return 1;
        }
        return j < 0 ? -1 : 0;
    }

    public final void d(h51 h51Var) {
        if (this._heap != u42.j) {
            this._heap = h51Var;
        } else {
            kp.q("Failed requirement.");
        }
    }

    public String toString() {
        return "Delayed[nanos=" + this.o + ']';
    }
}
