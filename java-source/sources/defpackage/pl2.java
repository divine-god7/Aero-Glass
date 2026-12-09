package defpackage;

import java.util.Map;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class pl2 implements j33 {
    public final /* synthetic */ j33 a;
    public final /* synthetic */ ul2 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ j33 d;

    public pl2(j33 j33Var, ul2 ul2Var, int i, j33 j33Var2) {
        this.b = ul2Var;
        this.c = i;
        this.d = j33Var2;
        this.a = j33Var;
    }

    @Override // defpackage.j33
    public final Map a() {
        return this.a.a();
    }

    @Override // defpackage.j33
    public final void b() {
        int i;
        int i2 = this.c;
        ul2 ul2Var = this.b;
        ul2Var.s = i2;
        this.d.b();
        z83 z83Var = ul2Var.A;
        q83 q83Var = ul2Var.z;
        long[] jArr = q83Var.a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i3 = 0;
            while (true) {
                long j = jArr[i3];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i4 = 8;
                    int i5 = 8 - ((~(i3 - length)) >>> 31);
                    int i6 = 0;
                    while (i6 < i5) {
                        if ((255 & j) < 128) {
                            int i7 = (i3 << 3) + i6;
                            Object obj = q83Var.b[i7];
                            fp4 fp4Var = (fp4) q83Var.c[i7];
                            int i8 = z83Var.i(obj);
                            if (i8 < 0 || i8 >= ul2Var.s) {
                                if (i8 >= 0) {
                                    Object obj2 = ux5.j;
                                    i = i4;
                                    Object[] objArr = z83Var.o;
                                    Object obj3 = objArr[i8];
                                    objArr[i8] = obj2;
                                } else {
                                    i = i4;
                                }
                                if (ul2Var.x.b(obj)) {
                                    fp4Var.a();
                                }
                                q83Var.l(i7);
                                j >>= i;
                                i6++;
                                i4 = i;
                            }
                        }
                        i = i4;
                        j >>= i;
                        i6++;
                        i4 = i;
                    }
                    if (i5 != i4) {
                        break;
                    }
                }
                if (i3 == length) {
                    break;
                } else {
                    i3++;
                }
            }
        }
        ul2Var.f(ul2Var.r);
    }

    @Override // defpackage.j33
    public final pg1 c() {
        return this.a.c();
    }

    @Override // defpackage.j33
    public final int d() {
        return this.a.d();
    }

    @Override // defpackage.j33
    public final bg1 e() {
        return this.a.e();
    }

    @Override // defpackage.j33
    public final bg1 f() {
        return this.a.f();
    }

    @Override // defpackage.j33
    public final int g() {
        return this.a.g();
    }
}
