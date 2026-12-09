package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class ky3 extends rq4 implements qg1 {
    public byte A;
    public /* synthetic */ md B;
    public final /* synthetic */ ly3 C;
    public List s;
    public List t;
    public List u;
    public r83 v;
    public r83 w;
    public r83 x;
    public Set y;
    public r83 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ky3(ly3 ly3Var, ne0 ne0Var) {
        super(3, ne0Var);
        this.C = ly3Var;
    }

    public static final void v(ly3 ly3Var, List list, List list2, List list3, r83 r83Var, r83 r83Var2, r83 r83Var3, r83 r83Var4) {
        char c;
        long j;
        long j2;
        synchronized (ly3Var.c) {
            try {
                list.clear();
                list2.clear();
                int size = list3.size();
                for (int i = 0; i < size; i++) {
                    kc0 kc0Var = (kc0) list3.get(i);
                    kc0Var.d();
                    ly3Var.P(kc0Var);
                }
                list3.clear();
                Object[] objArr = r83Var.b;
                long[] jArr = r83Var.a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i2 = 0;
                    j = 255;
                    while (true) {
                        long j3 = jArr[i2];
                        c = 7;
                        j2 = -9187201950435737472L;
                        if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i3 = 8 - ((~(i2 - length)) >>> 31);
                            for (int i4 = 0; i4 < i3; i4++) {
                                if ((j3 & 255) < 128) {
                                    kc0 kc0Var2 = (kc0) objArr[(i2 << 3) + i4];
                                    kc0Var2.d();
                                    ly3Var.P(kc0Var2);
                                }
                                j3 >>= 8;
                            }
                            if (i3 != 8) {
                                break;
                            }
                        }
                        if (i2 == length) {
                            break;
                        } else {
                            i2++;
                        }
                    }
                } else {
                    c = 7;
                    j = 255;
                    j2 = -9187201950435737472L;
                }
                r83Var.b();
                Object[] objArr2 = r83Var2.b;
                long[] jArr2 = r83Var2.a;
                int length2 = jArr2.length - 2;
                if (length2 >= 0) {
                    int i5 = 0;
                    while (true) {
                        long j4 = jArr2[i5];
                        if ((((~j4) << c) & j4 & j2) != j2) {
                            int i6 = 8 - ((~(i5 - length2)) >>> 31);
                            for (int i7 = 0; i7 < i6; i7++) {
                                if ((j4 & j) < 128) {
                                    ((kc0) objArr2[(i5 << 3) + i7]).j();
                                }
                                j4 >>= 8;
                            }
                            if (i6 != 8) {
                                break;
                            }
                        }
                        if (i5 == length2) {
                            break;
                        } else {
                            i5++;
                        }
                    }
                }
                r83Var2.b();
                r83Var3.b();
                Object[] objArr3 = r83Var4.b;
                long[] jArr3 = r83Var4.a;
                int length3 = jArr3.length - 2;
                if (length3 >= 0) {
                    int i8 = 0;
                    while (true) {
                        long j5 = jArr3[i8];
                        if ((((~j5) << c) & j5 & j2) != j2) {
                            int i9 = 8 - ((~(i8 - length3)) >>> 31);
                            for (int i10 = 0; i10 < i9; i10++) {
                                if ((j5 & j) < 128) {
                                    kc0 kc0Var3 = (kc0) objArr3[(i8 << 3) + i10];
                                    kc0Var3.d();
                                    ly3Var.P(kc0Var3);
                                }
                                j5 >>= 8;
                            }
                            if (i9 != 8) {
                                break;
                            }
                        }
                        if (i8 == length3) {
                            break;
                        } else {
                            i8++;
                        }
                    }
                }
                r83Var4.b();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static final void w(List list, ly3 ly3Var) {
        list.clear();
        synchronized (ly3Var.c) {
            try {
                ArrayList arrayList = ly3Var.k;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    list.add((k63) arrayList.get(i));
                }
                ly3Var.k.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.qg1
    public final Object e(Object obj, Object obj2, Object obj3) {
        ky3 ky3Var = new ky3(this.C, (ne0) obj3);
        ky3Var.B = (md) obj2;
        ky3Var.t(t45.a);
        return bi0.o;
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00a6 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0153 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:65:0x0144 -> B:6:0x014c). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:66:0x0245 -> B:41:0x009f). Please report as a decompilation issue!!! */
    @Override // defpackage.ax
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object t(java.lang.Object r23) {
        /*
            Method dump skipped, instructions count: 592
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ky3.t(java.lang.Object):java.lang.Object");
    }
}
