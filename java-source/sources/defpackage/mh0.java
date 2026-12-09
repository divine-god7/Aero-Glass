package defpackage;

import android.view.autofill.AutofillValue;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class mh0 extends gr0 implements wa4 {
    public p15 E;
    public bv4 F;
    public vp2 G;
    public boolean H;
    public kx3 I;
    public tu4 J;
    public j52 K;
    public qc1 L;

    public static void h1(vp2 vp2Var, String str, boolean z) {
        if (z) {
            jv4 jv4Var = vp2Var.e;
            yg0 yg0Var = vp2Var.v;
            if (jv4Var == null) {
                int length = str.length();
                yg0Var.k(new bv4(4, im4.a(length, length), str));
            } else {
                bv4 f = vp2Var.d.f(w70.R(new tr0(), new k90(1, str)));
                jv4Var.a(null, f);
                yg0Var.k(f);
            }
        }
    }

    @Override // defpackage.wa4
    public final boolean A0() {
        return true;
    }

    @Override // defpackage.wa4
    public final void w0(hb4 hb4Var) {
        rg rgVar = this.F.a;
        ad2[] ad2VarArr = eb4.a;
        gb4 gb4Var = db4.D;
        ad2[] ad2VarArr2 = eb4.a;
        ad2 ad2Var = ad2VarArr2[18];
        gb4Var.getClass();
        hb4Var.b(gb4Var, rgVar);
        rg rgVar2 = this.E.a;
        gb4 gb4Var2 = db4.E;
        ad2 ad2Var2 = ad2VarArr2[19];
        gb4Var2.getClass();
        hb4Var.b(gb4Var2, rgVar2);
        long j = this.F.b;
        gb4 gb4Var3 = db4.F;
        ad2 ad2Var3 = ad2VarArr2[20];
        aw4 aw4Var = new aw4(j);
        gb4Var3.getClass();
        hb4Var.b(gb4Var3, aw4Var);
        l7 l7Var = o63.q;
        gb4 gb4Var4 = db4.r;
        ad2 ad2Var4 = ad2VarArr2[9];
        gb4Var4.getClass();
        hb4Var.b(gb4Var4, l7Var);
        l8 l8Var = new l8(AutofillValue.forText(ho6.b(this.F.a)));
        gb4 gb4Var5 = db4.s;
        ad2 ad2Var5 = ad2VarArr2[10];
        gb4Var5.getClass();
        hb4Var.b(gb4Var5, l8Var);
        hb4Var.b(sa4.h, new r1(null, new lh0(this, (byte) 0)));
        int i = this.K.d;
        if (i == 6) {
            ee0.a.getClass();
            eb4.e(hb4Var, de0.c);
        } else if (i == 7 || i == 8) {
            ee0.a.getClass();
            eb4.e(hb4Var, de0.b);
        } else if (i == 4) {
            ee0.a.getClass();
            eb4.e(hb4Var, de0.d);
        }
        if (!this.H) {
            hb4Var.b(db4.j, t45.a);
        }
        boolean z = this.H;
        gb4 gb4Var6 = db4.O;
        ad2 ad2Var6 = ad2VarArr2[28];
        Boolean valueOf = Boolean.valueOf(z);
        gb4Var6.getClass();
        hb4Var.b(gb4Var6, valueOf);
        eb4.a(hb4Var, new lh0(this, (byte) 1));
        if (z) {
            hb4Var.b(sa4.k, new r1(null, new lh0(this, (byte) 2)));
            hb4Var.b(sa4.o, new r1(null, new lh0(this, hb4Var)));
        }
        hb4Var.b(sa4.j, new r1(null, new fr1(this, (byte) 3)));
        int i2 = this.K.e;
        kh0 kh0Var = new kh0(this, (byte) 6);
        hb4Var.b(db4.H, new h52(i2));
        hb4Var.b(sa4.p, new r1(null, kh0Var));
        eb4.c(hb4Var, null, new kh0(this, (byte) 7));
        hb4Var.b(sa4.c, new r1(null, new kh0(this, (byte) 1)));
        if (!aw4.c(this.F.b)) {
            hb4Var.b(sa4.q, new r1(null, new kh0(this, (byte) 2)));
            if (this.H) {
                hb4Var.b(sa4.r, new r1(null, new kh0(this, (byte) 3)));
            }
        }
        if (this.H) {
            hb4Var.b(sa4.s, new r1(null, new kh0(this, (byte) 5)));
        }
    }
}
