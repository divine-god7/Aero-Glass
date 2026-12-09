package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final /* synthetic */ class eb0 implements pg1 {
    public final /* synthetic */ byte o;

    public /* synthetic */ eb0(byte b) {
        this.o = b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13, types: [f53] */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18, types: [f53] */
    /* JADX WARN: Type inference failed for: r2v19, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v50 */
    /* JADX WARN: Type inference failed for: r2v51 */
    /* JADX WARN: Type inference failed for: r7v10, types: [z83] */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13, types: [z83] */
    /* JADX WARN: Type inference failed for: r7v23 */
    /* JADX WARN: Type inference failed for: r7v24 */
    /* JADX WARN: Type inference failed for: r7v25 */
    /* JADX WARN: Type inference failed for: r7v26 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        i90 i90Var;
        byte b = this.o;
        t45 t45Var = t45.a;
        switch (b) {
            case u42.s /* 0 */:
                ih1 ih1Var = (ih1) obj;
                int intValue = ((Integer) obj2).intValue();
                if (!ih1Var.U(intValue & 1, (intValue & 3) != 2)) {
                    ih1Var.X();
                }
                return t45Var;
            case 1:
                ih1 ih1Var2 = (ih1) obj;
                int intValue2 = ((Integer) obj2).intValue();
                if (!ih1Var2.U(intValue2 & 1, (intValue2 & 3) != 2)) {
                    ih1Var2.X();
                }
                return t45Var;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                ((gl2) ((sb0) obj)).e0((g53) obj2);
                return t45Var;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                nc0 nc0Var = (nc0) obj2;
                gl2 gl2Var = (gl2) ((sb0) obj);
                gl2Var.P = nc0Var;
                wa3 wa3Var = gl2Var.T;
                t11 t11Var = qc0.h;
                to3 to3Var = (to3) nc0Var;
                to3Var.getClass();
                gl2Var.a0((tu0) n63.N(to3Var, t11Var));
                to3 to3Var2 = (to3) nc0Var;
                pk2 pk2Var = (pk2) n63.N(to3Var2, qc0.n);
                if (gl2Var.N != pk2Var) {
                    gl2Var.N = pk2Var;
                    gl2Var.E();
                    gl2 u = gl2Var.u();
                    if (u != null) {
                        u.C();
                    } else {
                        wj3 wj3Var = gl2Var.B;
                        if (wj3Var != null) {
                            ((n6) wj3Var).invalidate();
                        }
                    }
                    gl2Var.D();
                    for (f53 f53Var = wa3Var.f; f53Var != null; f53Var = f53Var.t) {
                        f53Var.N0();
                    }
                }
                gl2Var.f0((x75) n63.N(to3Var2, qc0.t));
                f53 f53Var2 = wa3Var.f;
                if ((f53Var2.r & 32768) != 0) {
                    while (f53Var2 != null) {
                        if ((f53Var2.q & 32768) != 0) {
                            gr0 gr0Var = f53Var2;
                            ?? r7 = 0;
                            while (gr0Var != 0) {
                                if (gr0Var instanceof lc0) {
                                    f53 f53Var3 = ((f53) ((lc0) gr0Var)).o;
                                    if (f53Var3.B) {
                                        db3.c(f53Var3);
                                    } else {
                                        f53Var3.x = true;
                                    }
                                } else if ((gr0Var.q & 32768) != 0 && (gr0Var instanceof gr0)) {
                                    f53 f53Var4 = gr0Var.D;
                                    int i = 0;
                                    gr0Var = gr0Var;
                                    r7 = r7;
                                    while (f53Var4 != null) {
                                        if ((f53Var4.q & 32768) != 0) {
                                            i++;
                                            r7 = r7;
                                            if (i == 1) {
                                                gr0Var = f53Var4;
                                            } else {
                                                if (r7 == 0) {
                                                    r7 = new z83(new f53[16]);
                                                }
                                                if (gr0Var != 0) {
                                                    r7.b(gr0Var);
                                                    gr0Var = 0;
                                                }
                                                r7.b(f53Var4);
                                            }
                                        }
                                        f53Var4 = f53Var4.t;
                                        gr0Var = gr0Var;
                                        r7 = r7;
                                    }
                                    if (i == 1) {
                                    }
                                }
                                gr0Var = x92.O(r7);
                            }
                        }
                        if ((f53Var2.r & 32768) != 0) {
                            f53Var2 = f53Var2.t;
                        }
                    }
                }
                return t45Var;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                ((gl2) ((sb0) obj)).d0((i33) obj2);
                return t45Var;
            case 5:
                ((Integer) obj2).getClass();
                ((gl2) ((sb0) obj)).getClass();
                return t45Var;
            case 6:
                rh0 rh0Var = (rh0) obj;
                ph0 ph0Var = (ph0) obj2;
                rh0Var.getClass();
                ph0Var.getClass();
                rh0 x = rh0Var.x(ph0Var.getKey());
                p31 p31Var = p31.o;
                if (x == p31Var) {
                    return ph0Var;
                }
                za6 za6Var = za6.p;
                th0 th0Var = (th0) x.q(za6Var);
                if (th0Var == null) {
                    i90Var = new i90(ph0Var, x);
                } else {
                    rh0 x2 = x.x(za6Var);
                    if (x2 == p31Var) {
                        return new i90(th0Var, ph0Var);
                    }
                    i90Var = new i90(th0Var, new i90(ph0Var, x2));
                }
                return i90Var;
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                return Boolean.valueOf(((Boolean) obj).booleanValue());
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                return ((rh0) obj).l((ph0) obj2);
            case 9:
                return ((rh0) obj).l((ph0) obj2);
            case 10:
                d43 d43Var = (d43) obj;
                Throwable th = (Throwable) obj2;
                d43Var.getClass();
                q90 a = d43Var.a();
                if (th == null) {
                    th = new CancellationException("DataStore scope was cancelled before updateData could complete");
                }
                a.X(new t90(th, false));
                return t45Var;
            case 11:
                jq0 jq0Var = (jq0) obj2;
                return w70.R(Integer.valueOf(jq0Var.d.b.h()), Float.valueOf(b33.x(jq0Var.d.c.h(), -0.5f, 0.5f)), Integer.valueOf(jq0Var.l()));
            case w17.c /* 12 */:
                return Boolean.valueOf(x92.j(obj, obj2));
            case 13:
                ((Integer) obj2).getClass();
                ps1.w(e44.Z(1), (ih1) obj);
                return t45Var;
            case 14:
                ((Integer) obj2).getClass();
                ps1.w(e44.Z(1), (ih1) obj);
                return t45Var;
            case ho4.e /* 15 */:
                Map e = ((fp2) obj2).e();
                if (e.isEmpty()) {
                    return null;
                }
                return e;
            case 16:
                return Integer.valueOf(((Integer) obj).intValue() + 1);
            case 17:
                u54 u54Var = (u54) obj2;
                Map map = u54Var.o;
                q83 q83Var = u54Var.p;
                Object[] objArr = q83Var.b;
                Object[] objArr2 = q83Var.c;
                long[] jArr = q83Var.a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i2 = 0;
                    while (true) {
                        long j = jArr[i2];
                        if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i3 = 8 - ((~(i2 - length)) >>> 31);
                            for (int i4 = 0; i4 < i3; i4++) {
                                if ((255 & j) < 128) {
                                    int i5 = (i2 << 3) + i4;
                                    Object obj3 = objArr[i5];
                                    Map e2 = ((w54) objArr2[i5]).e();
                                    if (e2.isEmpty()) {
                                        map.remove(obj3);
                                    } else {
                                        map.put(obj3, e2);
                                    }
                                }
                                j >>= 8;
                            }
                            if (i3 != 8) {
                            }
                        }
                        if (i2 != length) {
                            i2++;
                        }
                    }
                }
                if (map.isEmpty()) {
                    return null;
                }
                return map;
            case 18:
                return obj2;
            case 19:
                rg rgVar = (rg) obj2;
                return w70.j(rgVar.p, r64.a(rgVar.o, r64.a, (s54) obj));
            case 20:
                return Integer.valueOf(((yt4) obj2).a);
            case 21:
                dv4 dv4Var = (dv4) obj2;
                return w70.j(Float.valueOf(dv4Var.a), Float.valueOf(dv4Var.b));
            case 22:
                s54 s54Var = (s54) obj;
                ev4 ev4Var = (ev4) obj2;
                lw4 lw4Var = new lw4(ev4Var.a);
                q64 q64Var = r64.v;
                return w70.j(r64.a(lw4Var, q64Var, s54Var), r64.a(new lw4(ev4Var.b), q64Var, s54Var));
            case 23:
                return Integer.valueOf(((qe1) obj2).o);
            case 24:
                gs2 gs2Var = (gs2) obj2;
                return w70.j(gs2Var.b(), r64.a(gs2Var.a(), r64.i, (s54) obj));
            case 25:
                return Float.valueOf(((jx) obj2).a);
            case 26:
                s54 s54Var2 = (s54) obj;
                List list = (List) obj2;
                ArrayList arrayList = new ArrayList(list.size());
                int size = list.size();
                for (int i6 = 0; i6 < size; i6++) {
                    arrayList.add(r64.a((qg) list.get(i6), r64.b, s54Var2));
                }
                return arrayList;
            case 27:
                aw4 aw4Var = (aw4) obj2;
                return w70.j(Integer.valueOf((int) (aw4Var.a >> 32)), Integer.valueOf((int) (aw4Var.a & 4294967295L)));
            case 28:
                s54 s54Var3 = (s54) obj;
                mf4 mf4Var = (mf4) obj2;
                return w70.j(r64.a(new b80(mf4Var.a), r64.p, s54Var3), r64.a(new qc3(mf4Var.b), r64.x, s54Var3), Float.valueOf(mf4Var.c));
            default:
                return Integer.valueOf(((vs4) obj2).a);
        }
    }

    public /* synthetic */ eb0(int i, byte b) {
        this.o = b;
    }
}
