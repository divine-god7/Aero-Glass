package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class a25 {
    public final x83 a;
    public final a25 b;
    public final String c;
    public final tm3 d = ux5.x(c());
    public final tm3 e = ux5.x(null);
    public final tm3 f = ux5.x(new x15(c(), c()));
    public final rm3 g = new rm3(0);
    public final rm3 h = new rm3(Long.MIN_VALUE);
    public final tm3 i;
    public final sj4 j;
    public final sj4 k;
    public final tm3 l;

    public a25(x83 x83Var, a25 a25Var, String str) {
        this.a = x83Var;
        this.b = a25Var;
        this.c = str;
        Boolean bool = Boolean.FALSE;
        this.i = ux5.x(bool);
        this.j = new sj4();
        this.k = new sj4();
        this.l = ux5.x(bool);
        mj4.b(new t15(this, (byte) 1));
    }

    public final void a(Object obj, ih1 ih1Var, int i) {
        int i2;
        ih1Var.e0(-1493585151);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? ih1Var.f(obj) : ih1Var.h(obj) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ih1Var.f(this) ? 32 : 16;
        }
        byte b = 0;
        if (!ih1Var.U(i2 & 1, (i2 & 19) != 18)) {
            ih1Var.X();
        } else if (g()) {
            ih1Var.d0(467722849);
            ih1Var.q(false);
        } else {
            ih1Var.d0(466062241);
            k(obj);
            int i3 = i2 & 112;
            boolean z = i3 == 32;
            Object P = ih1Var.P();
            g70 g70Var = yb0.a;
            if (z || P == g70Var) {
                P = mj4.b(new t15(this, b));
                ih1Var.m0(P);
            }
            if (((Boolean) ((hn4) P).getValue()).booleanValue()) {
                ih1Var.d0(466470356);
                Object P2 = ih1Var.P();
                if (P2 == g70Var) {
                    P2 = kp0.y(ih1Var);
                    ih1Var.m0(P2);
                }
                ai0 ai0Var = (ai0) P2;
                boolean h = ih1Var.h(ai0Var) | (i3 == 32);
                Object P3 = ih1Var.P();
                if (h || P3 == g70Var) {
                    P3 = new v4(ai0Var, this, (byte) 15);
                    ih1Var.m0(P3);
                }
                kp0.j(ai0Var, this, (bg1) P3, ih1Var);
                ih1Var.q(false);
            } else {
                ih1Var.d0(467712929);
                ih1Var.q(false);
            }
            ih1Var.q(false);
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new f40((Object) this, obj, i, (byte) 7);
        }
    }

    public final long b() {
        sj4 sj4Var = this.j;
        int size = sj4Var.size();
        long j = 0;
        for (int i = 0; i < size; i++) {
            j = Math.max(j, ((y15) sj4Var.get(i)).e());
        }
        sj4 sj4Var2 = this.k;
        int size2 = sj4Var2.size();
        for (int i2 = 0; i2 < size2; i2++) {
            j = Math.max(j, ((a25) sj4Var2.get(i2)).b());
        }
        return j;
    }

    public final Object c() {
        return this.a.b.getValue();
    }

    public final boolean d() {
        sj4 sj4Var = this.j;
        int size = sj4Var.size();
        for (int i = 0; i < size; i++) {
            ((y15) sj4Var.get(i)).getClass();
        }
        sj4 sj4Var2 = this.k;
        int size2 = sj4Var2.size();
        for (int i2 = 0; i2 < size2; i2++) {
            if (((a25) sj4Var2.get(i2)).d()) {
                return true;
            }
        }
        return false;
    }

    public final long e() {
        a25 a25Var = this.b;
        return a25Var != null ? a25Var.e() : this.g.h();
    }

    public final w15 f() {
        return (w15) this.f.getValue();
    }

    public final boolean g() {
        return ((Boolean) this.l.getValue()).booleanValue();
    }

    public final void h(boolean z, long j) {
        x83 x83Var = this.a;
        tm3 tm3Var = x83Var.a;
        rm3 rm3Var = this.h;
        if (rm3Var.h() == Long.MIN_VALUE) {
            rm3Var.i(j);
            x83Var.a.setValue(Boolean.TRUE);
        } else if (!((Boolean) tm3Var.getValue()).booleanValue()) {
            tm3Var.setValue(Boolean.TRUE);
        }
        this.i.setValue(Boolean.FALSE);
        sj4 sj4Var = this.j;
        int size = sj4Var.size();
        boolean z2 = true;
        for (int i = 0; i < size; i++) {
            y15 y15Var = (y15) sj4Var.get(i);
            if (!y15Var.f()) {
                y15Var.g(z, j);
            }
            if (!y15Var.f()) {
                z2 = false;
            }
        }
        sj4 sj4Var2 = this.k;
        int size2 = sj4Var2.size();
        for (int i2 = 0; i2 < size2; i2++) {
            a25 a25Var = (a25) sj4Var2.get(i2);
            if (!x92.j(a25Var.d.getValue(), a25Var.c())) {
                a25Var.h(z, j);
            }
            if (!x92.j(a25Var.d.getValue(), a25Var.c())) {
                z2 = false;
            }
        }
        if (z2) {
            i();
        }
    }

    public final void i() {
        this.h.i(Long.MIN_VALUE);
        Object value = this.d.getValue();
        x83 x83Var = this.a;
        x83Var.b.setValue(value);
        if (this.b == null) {
            this.g.i(0L);
        }
        x83Var.a.setValue(Boolean.FALSE);
        sj4 sj4Var = this.k;
        int size = sj4Var.size();
        for (int i = 0; i < size; i++) {
            ((a25) sj4Var.get(i)).i();
        }
    }

    public final void j(Object obj, Object obj2) {
        this.h.i(Long.MIN_VALUE);
        x83 x83Var = this.a;
        x83Var.a.setValue(Boolean.FALSE);
        boolean g = g();
        tm3 tm3Var = this.d;
        if (!g || !x92.j(c(), obj) || !x92.j(tm3Var.getValue(), obj2)) {
            if (!x92.j(c(), obj)) {
                x83Var.b.setValue(obj);
            }
            tm3Var.setValue(obj2);
            this.l.setValue(Boolean.TRUE);
            this.f.setValue(new x15(obj, obj2));
        }
        sj4 sj4Var = this.k;
        int size = sj4Var.size();
        for (int i = 0; i < size; i++) {
            a25 a25Var = (a25) sj4Var.get(i);
            a25Var.getClass();
            if (a25Var.g()) {
                a25Var.j(a25Var.c(), a25Var.d.getValue());
            }
        }
        sj4 sj4Var2 = this.j;
        int size2 = sj4Var2.size();
        for (int i2 = 0; i2 < size2; i2++) {
            ((y15) sj4Var2.get(i2)).i();
        }
    }

    public final void k(Object obj) {
        tm3 tm3Var = this.d;
        if (x92.j(tm3Var.getValue(), obj)) {
            return;
        }
        this.f.setValue(new x15(tm3Var.getValue(), obj));
        if (!x92.j(c(), tm3Var.getValue())) {
            this.a.b.setValue(tm3Var.getValue());
        }
        tm3Var.setValue(obj);
        if (this.h.h() == Long.MIN_VALUE) {
            this.i.setValue(Boolean.TRUE);
        }
        sj4 sj4Var = this.j;
        int size = sj4Var.size();
        for (int i = 0; i < size; i++) {
            ((y15) sj4Var.get(i)).h();
        }
    }

    public final String toString() {
        sj4 sj4Var = this.j;
        int size = sj4Var.size();
        String str = "Transition animation values: ";
        for (int i = 0; i < size; i++) {
            str = str + ((y15) sj4Var.get(i)) + ", ";
        }
        return str;
    }
}
