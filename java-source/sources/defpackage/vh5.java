package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class vh5 extends rq4 implements pg1 {
    public final /* synthetic */ tl3 A;
    public final /* synthetic */ boolean B;
    public final /* synthetic */ w83 C;
    public final /* synthetic */ w83 D;
    public final /* synthetic */ w83 E;
    public final /* synthetic */ w83 F;
    public boolean s;
    public final /* synthetic */ boolean t;
    public final /* synthetic */ vu1 u;
    public final /* synthetic */ yy0 v;
    public final /* synthetic */ tu0 w;
    public final /* synthetic */ w83 x;
    public final /* synthetic */ float y;
    public final /* synthetic */ zz0 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vh5(boolean z, vu1 vu1Var, yy0 yy0Var, tu0 tu0Var, w83 w83Var, float f, zz0 zz0Var, tl3 tl3Var, boolean z2, w83 w83Var2, w83 w83Var3, w83 w83Var4, w83 w83Var5, ne0 ne0Var) {
        super(2, ne0Var);
        this.t = z;
        this.u = vu1Var;
        this.v = yy0Var;
        this.w = tu0Var;
        this.x = w83Var;
        this.y = f;
        this.z = zz0Var;
        this.A = tl3Var;
        this.B = z2;
        this.C = w83Var2;
        this.D = w83Var3;
        this.E = w83Var4;
        this.F = w83Var5;
    }

    public static final void v(zz0 zz0Var, tl3 tl3Var, float f, float f2, float f3, boolean z, w83 w83Var, w83 w83Var2, w83 w83Var3, long j) {
        cz0 cz0Var;
        q22 q22Var;
        mr2 mr2Var;
        dr3 dr3Var;
        jk4 jk4Var;
        Object obj;
        lm4 lm4Var = li5.a;
        vj5 vj5Var = (vj5) w83Var.getValue();
        int h = tl3Var.d.b.h();
        zz0Var.getClass();
        vj5Var.getClass();
        a01 a01Var = vj5Var.g;
        vy3 vy3Var = (vy3) zz0Var.a.get(Integer.valueOf(h));
        if (vy3Var == null) {
            cz0Var = null;
        } else {
            Long valueOf = a01Var != null ? Long.valueOf(a01Var.e().getId()) : null;
            s52 s52Var = vj5Var.c;
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : s52Var) {
                long id = ((p12) obj2).getId();
                if (valueOf == null || id != valueOf.longValue()) {
                    arrayList.add(obj2);
                }
            }
            cu1 cu1Var = vj5Var.a;
            mi5 mi5Var = (mi5) v70.x0(h, vj5Var.b);
            List list = mi5Var != null ? mi5Var.b : null;
            List<m11> list2 = s31.o;
            if (list == null) {
                list = list2;
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj3 : list) {
                long id2 = ((dr3) obj3).a.getId();
                if (valueOf == null || id2 != valueOf.longValue()) {
                    arrayList2.add(obj3);
                }
            }
            ArrayList arrayList3 = new ArrayList(w70.s(arrayList2, 10));
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj4 = arrayList2.get(i);
                i++;
                dr3 dr3Var2 = (dr3) obj4;
                arrayList3.add(new dm3(Long.valueOf(dr3Var2.a.getId()), dr3Var2.b));
                a01Var = a01Var;
            }
            a01 a01Var2 = a01Var;
            vy3 vy3Var2 = zz0Var.b;
            ArrayList arrayList4 = new ArrayList();
            int size2 = arrayList.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj5 = arrayList.get(i2);
                i2++;
                p12 p12Var = (p12) obj5;
                int i3 = size2;
                vy3 vy3Var3 = (vy3) zz0Var.c.get(Long.valueOf(p12Var.getId()));
                dm3 dm3Var = vy3Var3 != null ? new dm3(Long.valueOf(p12Var.getId()), vy3Var3) : null;
                if (dm3Var != null) {
                    arrayList4.add(dm3Var);
                }
                size2 = i3;
            }
            boolean z2 = arrayList.size() < vj5Var.h;
            List a = a01Var2 != null ? a01Var2.a() : null;
            if (a != null) {
                list2 = a;
            }
            ArrayList arrayList5 = new ArrayList();
            for (m11 m11Var : list2) {
                vy3 vy3Var4 = (vy3) zz0Var.f.get(m11Var);
                dm3 dm3Var2 = vy3Var4 != null ? new dm3(m11Var, vy3Var4) : null;
                if (dm3Var2 != null) {
                    arrayList5.add(dm3Var2);
                }
            }
            cz0Var = new cz0(h, vy3Var, cu1Var, arrayList3, f, f2, vy3Var2, arrayList4, z2, arrayList5, f3, z);
        }
        bg1 bg1Var = (bg1) w83Var2.getValue();
        if (cz0Var != null) {
            vj5 vj5Var2 = (vj5) w83Var.getValue();
            qc3 qc3Var = (qc3) ((zf1) w83Var3.getValue()).a();
            a01 a01Var3 = vj5Var2.g;
            if (a01Var3 != null) {
                p12 e = a01Var3.e();
                if (!w55.g(e)) {
                    e = null;
                }
                if (e != null && qc3Var != null) {
                    long j2 = qc3Var.a;
                    Iterator<E> it = vj5Var2.b.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            dr3Var = null;
                            break;
                        }
                        Iterator<E> it2 = ((mi5) it.next()).b.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                obj = it2.next();
                                if (((dr3) obj).a.getId() == e.getId()) {
                                    break;
                                }
                            } else {
                                obj = null;
                                break;
                            }
                        }
                        dr3Var = (dr3) obj;
                        if (dr3Var != null) {
                            break;
                        }
                    }
                    if (dr3Var != null && (jk4Var = dr3Var.b.b) != null) {
                        mr2Var = new mr2(qc3.e(j, j2), jk4Var);
                        q22Var = cz0Var.a(j, mr2Var);
                    }
                }
            }
            mr2Var = null;
            q22Var = cz0Var.a(j, mr2Var);
        } else {
            q22Var = n22.a;
        }
        bg1Var.k(q22Var);
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        return ((vh5) r((ne0) obj2, (ai0) obj)).t(t45.a);
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        return new vh5(this.t, this.u, this.v, this.w, this.x, this.y, this.z, this.A, this.B, this.C, this.D, this.E, this.F, ne0Var);
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        boolean z = this.s;
        t45 t45Var = t45.a;
        if (z) {
            if (z) {
                u42.R(obj);
                return t45Var;
            }
            kp.w("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        u42.R(obj);
        if (!this.t) {
            lm4 lm4Var = li5.a;
            ((zf1) this.x.getValue()).a();
            return t45Var;
        }
        this.u.a(23);
        yy0 yy0Var = this.v;
        yy0Var.c.setValue(Boolean.TRUE);
        float f = this.y;
        tu0 tu0Var = this.w;
        float D = tu0Var.D(f);
        float D2 = tu0Var.D(li5.h);
        float D3 = tu0Var.D(li5.l);
        po0 W = o35.W(new jq3(yy0Var, (byte) 1));
        uh5 uh5Var = new uh5(yy0Var, this.z, this.A, D, D2, D3, this.B, this.C, this.D, this.E, this.F);
        this.s = true;
        Object b = W.b(uh5Var, this);
        bi0 bi0Var = bi0.o;
        return b == bi0Var ? bi0Var : t45Var;
    }
}
