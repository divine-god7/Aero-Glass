package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class et5 implements jt5 {
    public final br5 a;

    public et5(br5 br5Var) {
        this.a = br5Var;
    }

    @Override // defpackage.jt5
    public final void a(Object obj, byte[] bArr, int i, int i2, xm0 xm0Var) {
        ds5 ds5Var = (ds5) obj;
        if (ds5Var.zzc == ot5.f) {
            ds5Var.zzc = ot5.a();
        }
        throw ge.g(obj);
    }

    @Override // defpackage.jt5
    public final int b(ds5 ds5Var) {
        return ds5Var.zzc.hashCode();
    }

    @Override // defpackage.jt5
    public final void c(Object obj, Object obj2) {
        ii6.d(obj, obj2);
    }

    @Override // defpackage.jt5
    public final boolean d(Object obj) {
        throw ge.g(obj);
    }

    @Override // defpackage.jt5
    public final void e(Object obj, eh1 eh1Var, wr5 wr5Var) {
        y57.z(obj);
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // defpackage.jt5
    public final void f(Object obj, k44 k44Var) {
        throw ge.g(obj);
    }

    @Override // defpackage.jt5
    public final boolean g(ds5 ds5Var, ds5 ds5Var2) {
        return ds5Var.zzc.equals(ds5Var2.zzc);
    }

    @Override // defpackage.jt5
    public final void h(Object obj) {
        ot5 ot5Var = ((ds5) obj).zzc;
        if (ot5Var.e) {
            ot5Var.e = false;
        }
        throw ge.g(obj);
    }

    @Override // defpackage.jt5
    public final int i(ds5 ds5Var) {
        ot5 ot5Var = ds5Var.zzc;
        int i = ot5Var.d;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < ot5Var.a; i3++) {
            int i4 = ot5Var.b[i3] >>> 3;
            ir5 ir5Var = (ir5) ot5Var.c[i3];
            int numberOfLeadingZeros = Integer.numberOfLeadingZeros(8) * 9;
            int numberOfLeadingZeros2 = Integer.numberOfLeadingZeros(16) * 9;
            int numberOfLeadingZeros3 = Integer.numberOfLeadingZeros(i4) * 9;
            int numberOfLeadingZeros4 = Integer.numberOfLeadingZeros(24) * 9;
            int d = ir5Var.d();
            int i5 = (352 - numberOfLeadingZeros) >>> 6;
            i2 += ((352 - numberOfLeadingZeros4) >>> 6) + (ge.d(d, 9, 352) >>> 6) + d + ((352 - numberOfLeadingZeros2) >>> 6) + ((352 - numberOfLeadingZeros3) >>> 6) + i5 + i5;
        }
        ot5Var.d = i2;
        return i2;
    }

    @Override // defpackage.jt5
    public final ds5 zza() {
        br5 br5Var = this.a;
        if (br5Var instanceof ds5) {
            return ((ds5) br5Var).i();
        }
        bs5 bs5Var = (bs5) ((ds5) br5Var).s(5);
        boolean g = bs5Var.p.g();
        ds5 ds5Var = bs5Var.p;
        if (!g) {
            return ds5Var;
        }
        ds5Var.getClass();
        gt5.b.a(ds5Var.getClass()).h(ds5Var);
        ds5Var.h();
        return bs5Var.p;
    }
}
