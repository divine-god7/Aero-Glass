package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class cz0 {
    public final int a;
    public final vy3 b;
    public final cu1 c;
    public final ArrayList d;
    public final float e;
    public final float f;
    public final vy3 g;
    public final ArrayList h;
    public final boolean i;
    public final ArrayList j;
    public final float k;
    public final boolean l;
    public final q40 m;

    public cz0(int i, vy3 vy3Var, cu1 cu1Var, ArrayList arrayList, float f, float f2, vy3 vy3Var2, ArrayList arrayList2, boolean z, ArrayList arrayList3, float f3, boolean z2) {
        cu1Var.getClass();
        this.a = i;
        this.b = vy3Var;
        this.c = cu1Var;
        this.d = arrayList;
        this.e = f;
        this.f = f2;
        this.g = vy3Var2;
        this.h = arrayList2;
        this.i = z;
        this.j = arrayList3;
        this.k = f3;
        this.l = z2;
        this.m = new q40(cu1Var, (vy3Var.c - vy3Var.a) / cu1Var.a, (vy3Var.d - vy3Var.b) / cu1Var.b);
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00d8 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0098 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final defpackage.q22 a(long r26, defpackage.mr2 r28) {
        /*
            Method dump skipped, instructions count: 598
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cz0.a(long, mr2):q22");
    }

    public final vy3 b(fr3 fr3Var) {
        vy3 vy3Var = this.b;
        float f = vy3Var.b;
        float f2 = vy3Var.a;
        float f3 = vy3Var.c;
        fr3Var.getClass();
        p40 p40Var = fr3Var.a;
        float f4 = p40Var.a;
        q40 q40Var = this.m;
        float f5 = q40Var.b;
        Float valueOf = Float.valueOf(f4 * f5);
        float f6 = p40Var.b;
        float f7 = q40Var.c;
        Float valueOf2 = Float.valueOf(f6 * f7);
        float floatValue = valueOf.floatValue();
        float floatValue2 = valueOf2.floatValue();
        float f8 = f5 * r10.a;
        boolean equals = fr3Var.b.equals(jk4.c);
        boolean z = this.l;
        if (!equals) {
            float f9 = f7 * r10.b;
            float f10 = z ? (f3 - floatValue) - f8 : f2 + floatValue;
            float f11 = f + floatValue2;
            return new vy3(f10, f11, f8 + f10, f9 + f11);
        }
        float f12 = this.e;
        float b = ru3.b(f8, f12, 2.0f, floatValue);
        float f13 = z ? (f3 - b) - f12 : f2 + b;
        float f14 = f + floatValue2 + this.f;
        return new vy3(f13, f14, f13 + f12, f12 + f14);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cz0)) {
            return false;
        }
        cz0 cz0Var = (cz0) obj;
        return this.a == cz0Var.a && this.b.equals(cz0Var.b) && x92.j(this.c, cz0Var.c) && this.d.equals(cz0Var.d) && Float.compare(this.e, cz0Var.e) == 0 && Float.compare(this.f, cz0Var.f) == 0 && this.g.equals(cz0Var.g) && this.h.equals(cz0Var.h) && this.i == cz0Var.i && this.j.equals(cz0Var.j) && Float.compare(this.k, cz0Var.k) == 0 && this.l == cz0Var.l;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.l) + ge.c(this.k, (this.j.hashCode() + yk2.c((this.h.hashCode() + ((this.g.hashCode() + ge.c(this.f, ge.c(this.e, (this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (Integer.hashCode(this.a) * 31)) * 31)) * 31)) * 31, 31), 31)) * 31)) * 31, 31, this.i)) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DragGeometry(page=");
        sb.append(this.a);
        sb.append(", pageBounds=");
        sb.append(this.b);
        sb.append(", grid=");
        sb.append(this.c);
        sb.append(", tiles=");
        sb.append(this.d);
        sb.append(", iconSize=");
        ge.r(sb, this.e, ", iconTop=", this.f, ", dockBounds=");
        sb.append(this.g);
        sb.append(", dockIcons=");
        sb.append(this.h);
        sb.append(", dockTakes=");
        sb.append(this.i);
        sb.append(", actions=");
        sb.append(this.j);
        sb.append(", edge=");
        sb.append(this.k);
        sb.append(", rtl=");
        sb.append(this.l);
        sb.append(")");
        return sb.toString();
    }
}
