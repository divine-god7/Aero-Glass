package defpackage;

import java.io.Serializable;
import java.util.ArrayList;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class ab0 implements pg1, qg1, rg1, sg1, tg1, ug1, vg1, wg1, ag1, cg1, eg1, fg1, gg1, hg1, ig1, jg1, kg1, mg1, ng1 {
    public final int o;
    public final boolean p;
    public lg1 q;
    public ey3 r;
    public ArrayList s;

    public ab0(int i, boolean z, lg1 lg1Var) {
        this.o = i;
        this.p = z;
        this.q = lg1Var;
    }

    @Override // defpackage.vg1
    public final /* bridge */ /* synthetic */ Object b(Object obj, Boolean bool, Object obj2, Object obj3, Object obj4, ih1 ih1Var, Integer num) {
        return h(obj, bool, obj2, obj3, obj4, ih1Var, num.intValue());
    }

    public final Object d(int i, ih1 ih1Var) {
        ih1Var.e0(this.o);
        r(ih1Var);
        int e = i | (ih1Var.f(this) ? d7.e(2, 0) : d7.e(1, 0));
        lg1 lg1Var = this.q;
        o35.l(2, lg1Var);
        Object f = ((pg1) lg1Var).f(ih1Var, Integer.valueOf(e));
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new za0(2, this, ab0.class, "invoke", "invoke(Landroidx/compose/runtime/Composer;I)Ljava/lang/Object;", 8);
        }
        return f;
    }

    @Override // defpackage.qg1
    public final /* bridge */ /* synthetic */ Object e(Object obj, Object obj2, Object obj3) {
        return g(obj, (ih1) obj2, ((Number) obj3).intValue());
    }

    @Override // defpackage.pg1
    public final /* bridge */ /* synthetic */ Object f(Object obj, Object obj2) {
        return d(((Number) obj2).intValue(), (ih1) obj);
    }

    public final Object g(Object obj, ih1 ih1Var, int i) {
        ih1Var.e0(this.o);
        r(ih1Var);
        byte b = 1;
        int e = ih1Var.f(this) ? d7.e(2, 1) : d7.e(1, 1);
        lg1 lg1Var = this.q;
        o35.l(3, lg1Var);
        Object e2 = ((qg1) lg1Var).e(obj, ih1Var, Integer.valueOf(e | i));
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new f40(this, obj, i, b);
        }
        return e2;
    }

    public final Object h(Object obj, Boolean bool, Object obj2, Object obj3, Object obj4, ih1 ih1Var, int i) {
        ih1Var.e0(this.o);
        r(ih1Var);
        int e = ih1Var.f(this) ? d7.e(2, 6) : d7.e(1, 6);
        lg1 lg1Var = this.q;
        o35.l(8, lg1Var);
        Object b = ((vg1) lg1Var).b(obj, bool, obj2, obj3, obj4, ih1Var, Integer.valueOf(i | e));
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new wa0(this, obj, bool, obj2, obj3, obj4, i);
        }
        return b;
    }

    public final Object i(Object obj, Object obj2, ih1 ih1Var, int i) {
        ih1Var.e0(this.o);
        r(ih1Var);
        int e = ih1Var.f(this) ? d7.e(2, 2) : d7.e(1, 2);
        lg1 lg1Var = this.q;
        o35.l(4, lg1Var);
        Object n = ((rg1) lg1Var).n(obj, obj2, ih1Var, Integer.valueOf(e | i));
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new p4((byte) 1, i, (Object) this, obj, obj2);
        }
        return n;
    }

    @Override // defpackage.ug1
    public final /* bridge */ /* synthetic */ Object j(Object obj, Object obj2, Boolean bool, Object obj3, Object obj4, ih1 ih1Var, Integer num) {
        return m(obj, obj2, bool, obj3, obj4, ih1Var, num.intValue());
    }

    @Override // defpackage.sg1
    public final /* bridge */ /* synthetic */ Object l(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        return o(obj, obj2, obj3, (ih1) obj4, ((Number) obj5).intValue());
    }

    public final Object m(Object obj, Object obj2, Boolean bool, Object obj3, Object obj4, ih1 ih1Var, int i) {
        ih1Var.e0(this.o);
        r(ih1Var);
        int e = ih1Var.f(this) ? d7.e(2, 5) : d7.e(1, 5);
        lg1 lg1Var = this.q;
        o35.l(7, lg1Var);
        Object j = ((ug1) lg1Var).j(obj, obj2, bool, obj3, obj4, ih1Var, Integer.valueOf(i | e));
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new wa0(this, obj, obj2, bool, obj3, obj4, i);
        }
        return j;
    }

    @Override // defpackage.rg1
    public final /* bridge */ /* synthetic */ Object n(Object obj, Object obj2, Object obj3, Object obj4) {
        return i(obj, obj2, (ih1) obj3, ((Number) obj4).intValue());
    }

    public final Object o(Object obj, Object obj2, Object obj3, ih1 ih1Var, int i) {
        ih1Var.e0(this.o);
        r(ih1Var);
        int e = ih1Var.f(this) ? d7.e(2, 3) : d7.e(1, 3);
        lg1 lg1Var = this.q;
        o35.l(5, lg1Var);
        Object l = ((sg1) lg1Var).l(obj, obj2, obj3, ih1Var, Integer.valueOf(e | i));
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new xa0((Object) this, obj, obj2, obj3, i, (byte) 0);
        }
        return l;
    }

    public final Object p(Object obj, Object obj2, Object obj3, Object obj4, ih1 ih1Var, int i) {
        ih1Var.e0(this.o);
        r(ih1Var);
        int e = ih1Var.f(this) ? d7.e(2, 4) : d7.e(1, 4);
        lg1 lg1Var = this.q;
        o35.l(6, lg1Var);
        Object q = ((tg1) lg1Var).q(obj, obj2, obj3, obj4, ih1Var, Integer.valueOf(i | e));
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new ya0((Object) this, obj, obj2, obj3, obj4, i, (byte) 0);
        }
        return q;
    }

    @Override // defpackage.tg1
    public final /* bridge */ /* synthetic */ Object q(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Serializable serializable) {
        return p(obj, obj2, obj3, obj4, (ih1) obj5, ((Number) serializable).intValue());
    }

    public final void r(ih1 ih1Var) {
        ey3 A;
        if (!this.p || (A = ih1Var.A()) == null) {
            return;
        }
        A.b |= 1;
        ey3 ey3Var = this.r;
        if (ey3Var == null || !ey3Var.a() || ey3Var == A || x92.j(ey3Var.c, A.c)) {
            this.r = A;
            return;
        }
        ArrayList arrayList = this.s;
        if (arrayList == null) {
            ArrayList arrayList2 = new ArrayList();
            this.s = arrayList2;
            arrayList2.add(A);
            return;
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ey3 ey3Var2 = (ey3) arrayList.get(i);
            if (ey3Var2 == null || !ey3Var2.a() || ey3Var2 == A || x92.j(ey3Var2.c, A.c)) {
                arrayList.set(i, A);
                return;
            }
        }
        arrayList.add(A);
    }
}
