package defpackage;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class eu1 extends c65 {
    public float[] b;
    public final ArrayList c = new ArrayList();
    public boolean d = true;
    public long e = b80.l;
    public List f;
    public boolean g;
    public ha h;
    public bg1 i;
    public final e6 j;
    public String k;
    public float l;
    public float m;
    public float n;
    public float o;
    public float p;
    public float q;
    public float r;
    public boolean s;

    public eu1() {
        int i = m65.a;
        this.f = s31.o;
        this.g = true;
        this.j = new e6(this, (byte) 10);
        this.k = "";
        this.o = 1.0f;
        this.p = 1.0f;
        this.s = true;
    }

    @Override // defpackage.c65
    public final void a(h01 h01Var) {
        if (this.s) {
            float[] fArr = this.b;
            if (fArr == null) {
                fArr = c33.a();
                this.b = fArr;
            } else {
                c33.d(fArr);
            }
            c33.f(fArr, this.q + this.m, this.r + this.n);
            float f = this.l;
            if (fArr.length >= 16) {
                double d = f * 0.017453292519943295d;
                float sin = (float) Math.sin(d);
                float cos = (float) Math.cos(d);
                float f2 = fArr[0];
                float f3 = fArr[4];
                float f4 = (sin * f3) + (cos * f2);
                float f5 = -sin;
                float f6 = (f3 * cos) + (f2 * f5);
                float f7 = fArr[1];
                float f8 = fArr[5];
                float f9 = (sin * f8) + (cos * f7);
                float f10 = (f8 * cos) + (f7 * f5);
                float f11 = fArr[2];
                float f12 = fArr[6];
                float f13 = (sin * f12) + (cos * f11);
                float f14 = (f12 * cos) + (f11 * f5);
                float f15 = fArr[3];
                float f16 = fArr[7];
                fArr[0] = f4;
                fArr[1] = f9;
                fArr[2] = f13;
                fArr[3] = (sin * f16) + (cos * f15);
                fArr[4] = f6;
                fArr[5] = f10;
                fArr[6] = f14;
                fArr[7] = (cos * f16) + (f5 * f15);
            }
            float f17 = this.o;
            float f18 = this.p;
            if (fArr.length >= 16) {
                fArr[0] = fArr[0] * f17;
                fArr[1] = fArr[1] * f17;
                fArr[2] = fArr[2] * f17;
                fArr[3] = fArr[3] * f17;
                fArr[4] = fArr[4] * f18;
                fArr[5] = fArr[5] * f18;
                fArr[6] = fArr[6] * f18;
                fArr[7] = fArr[7] * f18;
                fArr[8] = fArr[8] * 1.0f;
                fArr[9] = fArr[9] * 1.0f;
                fArr[10] = fArr[10] * 1.0f;
                fArr[11] = fArr[11] * 1.0f;
            }
            c33.f(fArr, -this.m, -this.n);
            this.s = false;
        }
        if (this.g) {
            if (!this.f.isEmpty()) {
                ha haVar = this.h;
                if (haVar == null) {
                    haVar = ka.a();
                    this.h = haVar;
                }
                x92.i0(this.f, haVar);
            }
            this.g = false;
        }
        sk L = h01Var.L();
        long t = L.t();
        L.i().o();
        try {
            sk skVar = (sk) ((m04) L.o).p;
            float[] fArr2 = this.b;
            if (fArr2 != null) {
                skVar.i().t(fArr2);
            }
            ha haVar2 = this.h;
            if (!this.f.isEmpty() && haVar2 != null) {
                skVar.i().e(haVar2, 1);
            }
            ArrayList arrayList = this.c;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ((c65) arrayList.get(i)).a(h01Var);
            }
        } finally {
            ru3.w(L, t);
        }
    }

    @Override // defpackage.c65
    public final bg1 b() {
        return this.i;
    }

    @Override // defpackage.c65
    public final void d(e6 e6Var) {
        this.i = e6Var;
    }

    public final void e(int i, c65 c65Var) {
        ArrayList arrayList = this.c;
        if (i < arrayList.size()) {
            arrayList.set(i, c65Var);
        } else {
            arrayList.add(c65Var);
        }
        g(c65Var);
        c65Var.d(this.j);
        c();
    }

    public final void f(long j) {
        if (this.d && j != 16) {
            long j2 = this.e;
            if (j2 == 16) {
                this.e = j;
                return;
            }
            int i = m65.a;
            if (b80.g(j2) == b80.g(j) && b80.f(j2) == b80.f(j) && b80.d(j2) == b80.d(j)) {
                return;
            }
            this.d = false;
            this.e = b80.l;
        }
    }

    public final void g(c65 c65Var) {
        if (!(c65Var instanceof in3)) {
            if (c65Var instanceof eu1) {
                eu1 eu1Var = (eu1) c65Var;
                if (eu1Var.d && this.d) {
                    f(eu1Var.e);
                    return;
                } else {
                    this.d = false;
                    this.e = b80.l;
                    return;
                }
            }
            return;
        }
        in3 in3Var = (in3) c65Var;
        w00 w00Var = in3Var.b;
        if (this.d && w00Var != null) {
            if (w00Var instanceof ck4) {
                f(((ck4) w00Var).a);
            } else {
                this.d = false;
                this.e = b80.l;
            }
        }
        w00 w00Var2 = in3Var.g;
        if (this.d && w00Var2 != null) {
            if (w00Var2 instanceof ck4) {
                f(((ck4) w00Var2).a);
            } else {
                this.d = false;
                this.e = b80.l;
            }
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("VGroup: ");
        sb.append(this.k);
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            c65 c65Var = (c65) arrayList.get(i);
            sb.append("\t");
            sb.append(c65Var.toString());
            sb.append("\n");
        }
        return sb.toString();
    }
}
