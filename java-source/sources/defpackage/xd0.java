package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class xd0 extends rq4 implements pg1 {
    public final /* synthetic */ byte s = 0;
    public boolean t;
    public final /* synthetic */ long u;
    public /* synthetic */ Object v;
    public final /* synthetic */ Object w;
    public final /* synthetic */ Object x;
    public final /* synthetic */ Object y;
    public final /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xd0(rr3 rr3Var, String str, long j, aw4 aw4Var, tu4 tu4Var, kx3 kx3Var, ne0 ne0Var) {
        super(2, ne0Var);
        this.v = rr3Var;
        this.w = str;
        this.u = j;
        this.x = aw4Var;
        this.y = tu4Var;
        this.z = kx3Var;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.s;
        t45 t45Var = t45.a;
        switch (b) {
            case u42.s /* 0 */:
                return ((xd0) r((ne0) obj2, (v84) obj)).t(t45Var);
            default:
                return ((xd0) r((ne0) obj2, (ai0) obj)).t(t45Var);
        }
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        byte b = this.s;
        Object obj2 = this.z;
        Object obj3 = this.y;
        Object obj4 = this.x;
        Object obj5 = this.w;
        switch (b) {
            case u42.s /* 0 */:
                xd0 xd0Var = new xd0((m55) obj5, (zd0) obj4, (s00) obj3, this.u, (yb2) obj2, ne0Var);
                xd0Var.v = obj;
                return xd0Var;
            default:
                return new xd0((rr3) this.v, (String) obj5, this.u, (aw4) obj4, (tu4) obj3, (kx3) obj2, ne0Var);
        }
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        Object obj2;
        String str;
        byte b = this.s;
        Object obj3 = this.x;
        bi0 bi0Var = bi0.o;
        Object obj4 = this.y;
        Object obj5 = this.w;
        Object obj6 = this.z;
        t45 t45Var = t45.a;
        ne0 ne0Var = null;
        switch (b) {
            case u42.s /* 0 */:
                s00 s00Var = (s00) obj4;
                zd0 zd0Var = (zd0) obj3;
                m55 m55Var = (m55) obj5;
                boolean z = this.t;
                if (!z) {
                    u42.R(obj);
                    v84 v84Var = (v84) this.v;
                    m55Var.e = zd0Var.e1(s00Var, this.u);
                    rd rdVar = new rd(zd0Var, m55Var, (yb2) obj6, v84Var);
                    c cVar = new c((Object) zd0Var, (Object) m55Var, (Object) s00Var, (byte) 9);
                    this.t = true;
                    if (m55Var.a(rdVar, cVar, this) == bi0Var) {
                    }
                } else if (!z) {
                    kp.w("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    u42.R(obj);
                }
                break;
            default:
                kx3 kx3Var = (kx3) obj6;
                String str2 = (String) obj5;
                tu4 tu4Var = (tu4) obj4;
                boolean z2 = this.t;
                if (!z2) {
                    u42.R(obj);
                    rr3 rr3Var = (rr3) this.v;
                    this.t = true;
                    rr3Var.getClass();
                    if (str2.length() != 0) {
                        long j = this.u;
                        if (!aw4.c(j)) {
                            str = str2;
                            obj2 = kp0.Z(rr3Var.a, new en0((Object) rr3Var, (Object) new qr3(j, null, rr3Var, str2), ne0Var, (byte) 5), this);
                            if (obj2 == bi0Var) {
                            }
                        }
                    }
                    obj2 = null;
                    str = str2;
                    if (obj2 == bi0Var) {
                    }
                } else if (!z2) {
                    kp.w("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    u42.R(obj);
                    obj2 = obj;
                    str = str2;
                }
                aw4 aw4Var = (aw4) obj2;
                if (aw4Var != null) {
                    long j2 = aw4Var.a;
                    int i = (int) (j2 >> 32);
                    kx3Var.b(i);
                    int i2 = (int) (j2 & 4294967295L);
                    kx3Var.b(i2);
                    long a = im4.a(i, i2);
                    if (!aw4.a(a, (aw4) obj3) && x92.j(tu4Var.l().a.p, str) && kx3Var == tu4Var.b) {
                        tu4Var.c.k(tu4.b(tu4Var.l().a, a));
                        tu4Var.v = new aw4(a);
                    }
                }
                break;
        }
        return t45Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xd0(m55 m55Var, zd0 zd0Var, s00 s00Var, long j, yb2 yb2Var, ne0 ne0Var) {
        super(2, ne0Var);
        this.w = m55Var;
        this.x = zd0Var;
        this.y = s00Var;
        this.u = j;
        this.z = yb2Var;
    }
}
