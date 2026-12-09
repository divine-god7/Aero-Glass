package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class l65 extends n65 implements Iterable, uc2 {
    public final String o;
    public final float p;
    public final float q;
    public final float r;
    public final float s;
    public final float t;
    public final float u;
    public final float v;
    public final List w;
    public final ArrayList x;

    public l65(String str, float f, float f2, float f3, float f4, float f5, float f6, float f7, List list, ArrayList arrayList) {
        this.o = str;
        this.p = f;
        this.q = f2;
        this.r = f3;
        this.s = f4;
        this.t = f5;
        this.u = f6;
        this.v = f7;
        this.w = list;
        this.x = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof l65)) {
            return false;
        }
        l65 l65Var = (l65) obj;
        return x92.j(this.o, l65Var.o) && this.p == l65Var.p && this.q == l65Var.q && this.r == l65Var.r && this.s == l65Var.s && this.t == l65Var.t && this.u == l65Var.u && this.v == l65Var.v && x92.j(this.w, l65Var.w) && this.x.equals(l65Var.x);
    }

    public final int hashCode() {
        return this.x.hashCode() + yk2.e(this.w, ge.c(this.v, ge.c(this.u, ge.c(this.t, ge.c(this.s, ge.c(this.r, ge.c(this.q, ge.c(this.p, this.o.hashCode() * 31, 31), 31), 31), 31), 31), 31), 31), 31);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new ep3(this);
    }
}
