package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class j06 {
    public final m40 a;
    public m40 b;
    public final ki0 c;
    public final mz6 d;

    public j06() {
        m40 m40Var = new m40();
        final byte b = 0;
        lx5 lx5Var = new lx5((byte) 0);
        m40Var.p = lx5Var;
        m40 m40Var2 = new m40(null, lx5Var);
        m40Var.o = m40Var2;
        m40Var.q = m40Var2.m();
        final byte b2 = 1;
        l34 l34Var = new l34((byte) 1);
        m40Var.r = l34Var;
        m40Var2.s("require", new w67(l34Var));
        l34Var.a.put("internal.platform", wx5.c);
        m40Var2.s("runtime.counter", new ys5(Double.valueOf(0.0d)));
        this.a = m40Var;
        this.b = ((m40) m40Var.q).m();
        this.c = new ki0((byte) 21);
        this.d = new mz6((byte) 5);
        Callable callable = new Callable(this) { // from class: un5
            public final /* synthetic */ j06 b;

            {
                this.b = this;
            }

            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                byte b3 = b2;
                j06 j06Var = this.b;
                switch (b3) {
                    case u42.s /* 0 */:
                        return new rn6(j06Var.c);
                    default:
                        return new rn6(j06Var.d);
                }
            }
        };
        HashMap hashMap = ((l34) m40Var.r).a;
        hashMap.put("internal.registerCallback", callable);
        hashMap.put("internal.eventLogger", new Callable(this) { // from class: un5
            public final /* synthetic */ j06 b;

            {
                this.b = this;
            }

            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                byte b3 = b;
                j06 j06Var = this.b;
                switch (b3) {
                    case u42.s /* 0 */:
                        return new rn6(j06Var.c);
                    default:
                        return new rn6(j06Var.d);
                }
            }
        });
    }

    public final boolean a(xn5 xn5Var) {
        ki0 ki0Var = this.c;
        try {
            ki0Var.p = xn5Var;
            ki0Var.q = xn5Var.clone();
            ((ArrayList) ki0Var.r).clear();
            ((m40) this.a.o).s("runtime.counter", new ys5(Double.valueOf(0.0d)));
            this.d.d(this.b.m(), ki0Var);
            if (((xn5) ki0Var.q).equals((xn5) ki0Var.p)) {
                return !((ArrayList) ki0Var.r).isEmpty();
            }
            return true;
        } catch (Throwable th) {
            throw new d36(th);
        }
    }

    public final void b(xq6 xq6Var) {
        rt5 rt5Var;
        try {
            m40 m40Var = this.a;
            this.b = ((m40) m40Var.q).m();
            if (m40Var.i(this.b, (gr6[]) xq6Var.t().toArray(new gr6[0])) instanceof hs5) {
                throw new IllegalStateException("Program loading failed");
            }
            for (rq6 rq6Var : xq6Var.u().t()) {
                List u = rq6Var.u();
                String t = rq6Var.t();
                Iterator it = u.iterator();
                while (it.hasNext()) {
                    iw5 i = m40Var.i(this.b, (gr6) it.next());
                    if (!(i instanceof bw5)) {
                        throw new IllegalArgumentException("Invalid rule definition");
                    }
                    m40 m40Var2 = this.b;
                    tz5 tz5Var = je6.a;
                    if (m40Var2.r(t)) {
                        iw5 u2 = m40Var2.u(t);
                        if (!(u2 instanceof rt5)) {
                            throw new IllegalStateException("Invalid function name: ".concat(String.valueOf(t)));
                        }
                        rt5Var = (rt5) u2;
                    } else {
                        rt5Var = null;
                    }
                    if (rt5Var == null) {
                        throw new IllegalStateException("Rule function is undefined: ".concat(String.valueOf(t)));
                    }
                    rt5Var.c(this.b, Collections.singletonList(i));
                }
            }
        } catch (Throwable th) {
            throw new d36(th);
        }
    }
}
