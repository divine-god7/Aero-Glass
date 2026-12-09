package defpackage;

import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class al1 {
    public static final int u;
    public static final float v;
    public static final float w;
    public static final float x;
    public static final float y;
    public final pm3 a = new pm3(0.08f);
    public final qm3 b = new qm3(u);
    public final pm3 c = new pm3(v);
    public final pm3 d = new pm3(w);
    public final pm3 e = new pm3(0.0f);
    public final pm3 f = new pm3(1.35f);
    public final pm3 g = new pm3(0.5f);
    public final pm3 h = new pm3(0.5f);
    public final pm3 i = new pm3(1.5f);
    public final pm3 j = new pm3(0.0f);
    public final pm3 k = new pm3(x);
    public final pm3 l;
    public final pm3 m;
    public final tm3 n;
    public final pm3 o;
    public final pm3 p;
    public final tm3 q;
    public final tm3 r;
    public final tm3 s;
    public final pm3 t;

    static {
        List list = ui1.a;
        u = ui1.a(ip1.c);
        v = ip1.d;
        w = ip1.e;
        x = ip1.l;
        long j = el1.b;
        y = (float) Math.toDegrees((float) Math.atan2(Float.intBitsToFloat((int) (4294967295L & j)), Float.intBitsToFloat((int) (j >> 32))));
    }

    public al1(boolean z) {
        float f = ip1.a;
        this.l = new pm3(28.0f);
        this.m = new pm3(0.6f);
        this.n = ux5.x(dl1.o);
        this.o = new pm3(1.0f);
        this.p = new pm3(0.0f);
        this.q = ux5.x(null);
        this.r = ux5.x(Boolean.valueOf(z));
        this.s = ux5.x(Boolean.FALSE);
        this.t = new pm3(y);
    }

    public final boolean a() {
        return ((Boolean) this.r.getValue()).booleanValue();
    }

    public final boolean b() {
        return ((Boolean) this.s.getValue()).booleanValue();
    }

    public final jp1 c() {
        return new jp1(this.a.h() / 0.08f, this.b.h() - u, this.c.h() / v, this.d.h() / w, (this.f.h() - 1.0f) / 0.35000002f, this.g.h() / 0.5f, this.h.h() / 0.5f, this.i.h() / 1.5f, this.k.h() / x, this.e.h(), this.j.h(), this.p.h(), this.o.h(), ((dl1) this.n.getValue()) == dl1.p);
    }
}
