package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class r05 extends rq4 implements pg1 {
    public final /* synthetic */ float A;
    public final /* synthetic */ boolean B;
    public final /* synthetic */ yy0 C;
    public final /* synthetic */ float D;
    public final /* synthetic */ float E;
    public final /* synthetic */ w83 F;
    public final /* synthetic */ boolean G;
    public final /* synthetic */ w83 H;
    public final /* synthetic */ w83 I;
    public final /* synthetic */ d84 J;
    public final /* synthetic */ w83 K;
    public float s;
    public float t;
    public float u;
    public byte v;
    public final /* synthetic */ xz4 w;
    public final /* synthetic */ tu0 x;
    public final /* synthetic */ e00 y;
    public final /* synthetic */ vz4 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r05(xz4 xz4Var, tu0 tu0Var, e00 e00Var, vz4 vz4Var, float f, boolean z, yy0 yy0Var, float f2, float f3, w83 w83Var, boolean z2, w83 w83Var2, w83 w83Var3, d84 d84Var, w83 w83Var4, ne0 ne0Var) {
        super(2, ne0Var);
        this.w = xz4Var;
        this.x = tu0Var;
        this.y = e00Var;
        this.z = vz4Var;
        this.A = f;
        this.B = z;
        this.C = yy0Var;
        this.D = f2;
        this.E = f3;
        this.F = w83Var;
        this.G = z2;
        this.H = w83Var2;
        this.I = w83Var3;
        this.J = d84Var;
        this.K = w83Var4;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        return ((r05) r((ne0) obj2, (ai0) obj)).t(t45.a);
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        return new r05(this.w, this.x, this.y, this.z, this.A, this.B, this.C, this.D, this.E, this.F, this.G, this.H, this.I, this.J, this.K, ne0Var);
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        float g;
        w83 w83Var;
        tu0 tu0Var;
        vz4 vz4Var;
        bi0 bi0Var;
        p12 p12Var;
        float f;
        float f2;
        p12 p12Var2;
        byte b = this.v;
        yy0 yy0Var = this.C;
        w83 w83Var2 = this.F;
        vz4 vz4Var2 = this.z;
        t45 t45Var = t45.a;
        xz4 xz4Var = this.w;
        tu0 tu0Var2 = this.x;
        bi0 bi0Var2 = bi0.o;
        if (b == 0) {
            u42.R(obj);
            if (xz4Var == null) {
                return t45Var;
            }
            lm4 lm4Var = s05.a;
            float D = tu0Var2.D(64.0f);
            float D2 = tu0Var2.D(12.0f);
            dm3 dm3Var = new dm3(new Float(tu0Var2.D(this.D)), new Float(tu0Var2.D(this.E)));
            g = od0.g(this.y.b);
            w83Var = w83Var2;
            tu0Var = tu0Var2;
            vz4Var = vz4Var2;
            bi0Var = bi0Var2;
            p12Var = null;
            q05 q05Var = new q05(g, D, D2, null, yy0Var, this.I, dm3Var, this.J, new i05(vz4Var2, this.x, this.w, this.A, w83Var, this.G, this.H));
            this.s = D;
            this.t = D2;
            this.u = g;
            this.v = (byte) 1;
            if (n63.o(q05Var, this) == bi0Var) {
                return bi0Var;
            }
            f = D2;
            f2 = D;
        } else {
            if (b != 1) {
                if (b != 2) {
                    kp.w("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                u42.R(obj);
                p12Var2 = null;
                vz4Var2.a.setValue(p12Var2);
                return t45Var;
            }
            float f3 = this.u;
            f = this.t;
            f2 = this.s;
            u42.R(obj);
            w83Var = w83Var2;
            tu0Var = tu0Var2;
            p12Var = null;
            vz4Var = vz4Var2;
            g = f3;
            bi0Var = bi0Var2;
        }
        lm4 lm4Var2 = s05.a;
        List a = vz4Var.a((s52) w83Var.getValue());
        Iterator it = a.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            }
            if (((b05) it.next()).a.getId() == xz4Var.a.getId()) {
                break;
            }
            i++;
        }
        List list = a;
        ArrayList arrayList = new ArrayList(w70.s(list, 10));
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList.add(new Long(((b05) it2.next()).a.getId()));
        }
        s52 s52Var = (s52) w83Var.getValue();
        ArrayList arrayList2 = new ArrayList(w70.s(s52Var, 10));
        Iterator<E> it3 = s52Var.iterator();
        while (it3.hasNext()) {
            arrayList2.add(new Long(((b05) it3.next()).a.getId()));
            bi0Var = bi0Var;
        }
        bi0 bi0Var3 = bi0Var;
        if (!arrayList.equals(arrayList2)) {
            pg1 pg1Var = (pg1) this.K.getValue();
            p12 p12Var3 = xz4Var.a;
            b05 b05Var = (b05) v70.x0(i + 1, a);
            pg1Var.f(p12Var3, b05Var != null ? b05Var.a : p12Var);
        }
        hy0 hy0Var = (hy0) v70.x0(i, s05.g(a, this.A));
        if (hy0Var == null || this.B) {
            vz4Var2 = vz4Var;
            p12Var2 = p12Var;
        } else {
            boolean z = this.G;
            w83 w83Var3 = this.H;
            float D3 = z ? ((vy3) w83Var3.getValue()).c - tu0Var.D(hy0Var.c) : ((vy3) w83Var3.getValue()).a + tu0Var.D(hy0Var.a);
            float D4 = tu0Var.D(hy0Var.b) + ((vy3) w83Var3.getValue()).b;
            long e = qc3.e(yy0Var.b, xz4Var.b);
            w83 w83Var4 = this.I;
            long e2 = qc3.e(e, s05.d(w83Var4));
            long e3 = qc3.e((Float.floatToRawIntBits(D3) << 32) | (Float.floatToRawIntBits(D4) & 4294967295L), ((qc3) w83Var4.getValue()).a);
            this.s = f2;
            this.t = f;
            this.u = g;
            this.v = (byte) 2;
            p12Var2 = p12Var;
            vz4Var2 = vz4Var;
            if (xz4Var.a(e2, e3, this) == bi0Var3) {
                return bi0Var3;
            }
        }
        vz4Var2.a.setValue(p12Var2);
        return t45Var;
    }
}
