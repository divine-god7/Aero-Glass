package defpackage;

import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class ol2 implements hp4 {
    public pk2 o = pk2.p;
    public float p;
    public float q;
    public final /* synthetic */ ul2 r;

    public ol2(ul2 ul2Var) {
        this.r = ul2Var;
    }

    @Override // defpackage.hp4
    public final List O(pg1 pg1Var, Object obj) {
        ul2 ul2Var = this.r;
        ul2Var.h();
        gl2 gl2Var = ul2Var.o;
        cl2 cl2Var = gl2Var.U.d;
        cl2 cl2Var2 = cl2.q;
        cl2 cl2Var3 = cl2.o;
        if (cl2Var != cl2Var3 && cl2Var != cl2Var2 && cl2Var != cl2.p && cl2Var != cl2.r) {
            h72.b("subcompose can only be used inside the measure or layout blocks");
        }
        q83 q83Var = ul2Var.u;
        Object g = q83Var.g(obj);
        if (g == null) {
            g = (gl2) ul2Var.x.k(obj);
            if (g != null) {
                if (ul2Var.C <= 0) {
                    h72.b("Check failed.");
                }
                ul2Var.C--;
            } else {
                g = ul2Var.n(obj);
                if (g == null) {
                    int i = ul2Var.r;
                    gl2 gl2Var2 = new gl2(2);
                    gl2Var.E = true;
                    gl2Var.B(i, gl2Var2);
                    gl2Var.E = false;
                    g = gl2Var2;
                }
            }
            q83Var.m(obj, g);
        }
        gl2 gl2Var3 = (gl2) g;
        if (v70.x0(ul2Var.r, gl2Var.o()) != gl2Var3) {
            int i2 = ((y83) gl2Var.o()).o.i(gl2Var3);
            if (i2 < ul2Var.r) {
                h72.a("Key \"" + obj + "\" was already used. If you are using LazyColumn/Row please make sure you provide a unique key for each item.");
            }
            int i3 = ul2Var.r;
            if (i3 != i2) {
                ul2Var.j(i2, i3);
            }
        }
        ul2Var.r++;
        ul2Var.m(gl2Var3, obj, false, pg1Var);
        return (cl2Var == cl2Var3 || cl2Var == cl2Var2) ? gl2Var3.m() : gl2Var3.l();
    }

    @Override // defpackage.k33
    public final j33 Z(int i, int i2, Map map, bg1 bg1Var, bg1 bg1Var2) {
        if ((i & (-16777216)) != 0 || ((-16777216) & i2) != 0) {
            h72.b("Size(" + i + " x " + i2 + ") is out of range. Each dimension must be between 0 and 16777215.");
        }
        return new nl2(i, i2, map, bg1Var, this, this.r, bg1Var2);
    }

    @Override // defpackage.tu0
    public final float b() {
        return this.p;
    }

    @Override // defpackage.q92
    public final pk2 getLayoutDirection() {
        return this.o;
    }

    @Override // defpackage.tu0
    public final float n() {
        return this.q;
    }

    @Override // defpackage.q92
    public final boolean v() {
        cl2 cl2Var = this.r.o.U.d;
        return cl2Var == cl2.r || cl2Var == cl2.p;
    }
}
