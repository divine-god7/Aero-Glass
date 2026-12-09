package defpackage;

import java.util.Iterator;
import java.util.ListIterator;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class p52 extends t52 {
    public final transient int q;
    public final transient int r;
    public final /* synthetic */ t52 s;

    public p52(t52 t52Var, int i, int i2) {
        this.s = t52Var;
        this.q = i;
        this.r = i2;
    }

    @Override // defpackage.m52
    public final Object[] e() {
        return this.s.e();
    }

    @Override // defpackage.m52
    public final int f() {
        return this.s.h() + this.q + this.r;
    }

    @Override // java.util.List
    public final Object get(int i) {
        uy5.d(i, this.r);
        return this.s.get(i + this.q);
    }

    @Override // defpackage.m52
    public final int h() {
        return this.s.h() + this.q;
    }

    @Override // defpackage.t52, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    @Override // defpackage.t52, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // defpackage.t52, java.util.List
    /* renamed from: r */
    public final t52 subList(int i, int i2) {
        uy5.g(i, i2, this.r);
        int i3 = this.q;
        return this.s.subList(i + i3, i2 + i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.r;
    }

    @Override // defpackage.t52, java.util.List
    public final /* bridge */ /* synthetic */ ListIterator listIterator(int i) {
        return listIterator(i);
    }
}
