package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class xq4 extends f53 implements ct3, tu0, bt3 {
    public Object C;
    public Object D;
    public Object[] E;
    public PointerInputEventHandler F;
    public zm4 G;
    public qs3 H = tq4.a;
    public final z83 I;
    public final z83 J;
    public final z83 K;
    public qs3 L;
    public long M;

    public xq4(Object obj, Object obj2, Object[] objArr, PointerInputEventHandler pointerInputEventHandler) {
        this.C = obj;
        this.D = obj2;
        this.E = objArr;
        this.F = pointerInputEventHandler;
        z83 z83Var = new z83(new wq4[16]);
        this.I = z83Var;
        this.J = z83Var;
        this.K = new z83(new wq4[16]);
        this.M = 0L;
    }

    @Override // defpackage.bt3
    public final void S(qs3 qs3Var, rs3 rs3Var, long j) {
        this.M = j;
        if (rs3Var == rs3.o) {
            this.H = qs3Var;
        }
        ne0 ne0Var = null;
        if (this.G == null) {
            this.G = kp0.M(S0(), null, new m70(this, ne0Var, (byte) 7), 1);
        }
        f1(qs3Var, rs3Var);
        List list = qs3Var.a;
        int size = list.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                qs3Var = null;
                break;
            } else if (!ky5.d((xs3) list.get(i))) {
                break;
            } else {
                i++;
            }
        }
        this.L = qs3Var;
    }

    @Override // defpackage.f53
    public final void X0() {
        g1();
    }

    @Override // defpackage.fr0
    public final void a() {
        g1();
    }

    @Override // defpackage.tu0
    public final float b() {
        return x92.X(this).M.b();
    }

    public final Object e1(pg1 pg1Var, ne0 ne0Var) {
        x30 x30Var = new x30(1, n63.E(ne0Var));
        x30Var.u();
        wq4 wq4Var = new wq4(this, x30Var);
        synchronized (this.J) {
            this.I.b(wq4Var);
            new m54(n63.E(n63.q(wq4Var, wq4Var, pg1Var))).h(t45.a);
        }
        x30Var.w(new ya(wq4Var, (byte) 6));
        return x30Var.t();
    }

    public final void f1(qs3 qs3Var, rs3 rs3Var) {
        x30 x30Var;
        x30 x30Var2;
        synchronized (this.J) {
            z83 z83Var = this.K;
            z83Var.c(z83Var.q, this.I);
        }
        try {
            int ordinal = rs3Var.ordinal();
            if (ordinal != 0) {
                if (ordinal == 1) {
                    z83 z83Var2 = this.K;
                    int i = z83Var2.q - 1;
                    Object[] objArr = z83Var2.o;
                    if (i < objArr.length) {
                        while (i >= 0) {
                            wq4 wq4Var = (wq4) objArr[i];
                            if (rs3Var == wq4Var.r && (x30Var2 = wq4Var.q) != null) {
                                wq4Var.q = null;
                                x30Var2.h(qs3Var);
                            }
                            i--;
                        }
                    }
                    this.K.g();
                }
                if (ordinal != 2) {
                    throw new u90((byte) 2);
                }
            }
            z83 z83Var3 = this.K;
            Object[] objArr2 = z83Var3.o;
            int i2 = z83Var3.q;
            for (int i3 = 0; i3 < i2; i3++) {
                wq4 wq4Var2 = (wq4) objArr2[i3];
                if (rs3Var == wq4Var2.r && (x30Var = wq4Var2.q) != null) {
                    wq4Var2.q = null;
                    x30Var.h(qs3Var);
                }
            }
            this.K.g();
        } catch (Throwable th) {
            this.K.g();
            throw th;
        }
    }

    public final void g1() {
        zm4 zm4Var = this.G;
        if (zm4Var != null) {
            zm4Var.G(new l53((byte) 1));
            this.G = null;
        }
    }

    @Override // defpackage.tu0
    public final float n() {
        return x92.X(this).M.n();
    }

    @Override // defpackage.bt3
    public final void u0() {
        g1();
    }

    @Override // defpackage.bt3
    public final void x0() {
        qs3 qs3Var = this.L;
        if (qs3Var == null) {
            return;
        }
        List list = qs3Var.a;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (((xs3) list.get(i)).f()) {
                ArrayList arrayList = new ArrayList(list.size());
                int size2 = list.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    xs3 xs3Var = (xs3) list.get(i2);
                    arrayList.add(new xs3(xs3Var.d(), xs3Var.k(), xs3Var.e(), xs3Var.g(), xs3Var.k(), xs3Var.e(), xs3Var.f(), xs3Var.f(), xs3Var.j()));
                }
                qs3 qs3Var2 = new qs3(arrayList, null);
                this.H = qs3Var2;
                f1(qs3Var2, rs3.o);
                f1(qs3Var2, rs3.p);
                f1(qs3Var2, rs3.q);
                this.L = null;
                return;
            }
        }
    }
}
