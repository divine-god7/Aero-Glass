package defpackage;

import android.content.Context;
import android.content.IntentFilter;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final /* synthetic */ class o4 implements bg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ Object p;
    public final /* synthetic */ Object q;
    public final /* synthetic */ Object r;

    public /* synthetic */ o4(Object obj, Object obj2, Object obj3, byte b) {
        this.o = b;
        this.p = obj;
        this.q = obj2;
        this.r = obj3;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        g01 g01Var;
        byte b = this.o;
        t45 t45Var = t45.a;
        final byte b2 = 1;
        final byte b3 = 0;
        Object obj2 = this.r;
        Object obj3 = this.q;
        Object obj4 = this.p;
        switch (b) {
            case u42.s /* 0 */:
                Context context = (Context) obj4;
                er2 er2Var = (er2) obj3;
                qm3 qm3Var = (qm3) obj2;
                ((ex0) obj).getClass();
                dz3 dz3Var = new dz3();
                u4 u4Var = new u4(er2Var, dz3Var, qm3Var);
                r4 r4Var = new r4(dz3Var, qm3Var, b3);
                o35.V(context, u4Var, new IntentFilter("android.intent.action.USER_PRESENT"), null, 4);
                er2Var.a(r4Var);
                return new x4(context, u4Var, er2Var, r4Var);
            case 1:
                il2 il2Var = (il2) obj4;
                d40 d40Var = il2Var.o;
                bg1 bg1Var = (bg1) obj2;
                h01 h01Var = (h01) obj;
                g01 g01Var2 = il2Var.p;
                il2Var.p = (g01) obj3;
                try {
                    tu0 k = h01Var.L().k();
                    pk2 p = h01Var.L().p();
                    b40 i = h01Var.L().i();
                    long t = h01Var.L().t();
                    tt1 tt1Var = (tt1) h01Var.L().p;
                    tu0 k2 = d40Var.p.k();
                    pk2 p2 = d40Var.p.p();
                    b40 i2 = d40Var.p.i();
                    long t2 = d40Var.p.t();
                    sk skVar = d40Var.p;
                    try {
                        tt1 tt1Var2 = (tt1) skVar.p;
                        skVar.B(k);
                        skVar.C(p);
                        skVar.A(i);
                        skVar.D(t);
                        skVar.p = tt1Var;
                        i.o();
                        try {
                            bg1Var.k(il2Var);
                            i.l();
                            sk skVar2 = d40Var.p;
                            skVar2.B(k2);
                            skVar2.C(p2);
                            skVar2.A(i2);
                            skVar2.D(t2);
                            skVar2.p = tt1Var2;
                            il2Var.p = g01Var2;
                            return t45Var;
                        } catch (Throwable th) {
                            g01Var = g01Var2;
                            try {
                                i.l();
                                sk skVar3 = d40Var.p;
                                skVar3.B(k2);
                                skVar3.C(p2);
                                skVar3.A(i2);
                                skVar3.D(t2);
                                skVar3.p = tt1Var2;
                                throw th;
                            } catch (Throwable th2) {
                                th = th2;
                                il2Var.p = g01Var;
                                throw th;
                            }
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        g01Var = g01Var2;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    g01Var = g01Var2;
                }
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                br2 br2Var = (br2) obj4;
                final fr2 fr2Var = (fr2) obj3;
                final bg1 bg1Var2 = (bg1) obj2;
                final ez3 ez3Var = new ez3();
                zq2 zq2Var = new zq2() { // from class: xq2
                    @Override // defpackage.zq2
                    public final void l(br2 br2Var2, qq2 qq2Var) {
                        byte b4 = b3;
                        bg1 bg1Var3 = bg1Var2;
                        ez3 ez3Var2 = ez3Var;
                        br2 br2Var3 = fr2Var;
                        switch (b4) {
                            case u42.s /* 0 */:
                                fr2 fr2Var2 = (fr2) br2Var3;
                                int i3 = yq2.a[qq2Var.ordinal()];
                                if (i3 == 3) {
                                    ez3Var2.o = bg1Var3.k(fr2Var2);
                                    break;
                                } else if (i3 == 4) {
                                    cr2 cr2Var = (cr2) ez3Var2.o;
                                    if (cr2Var != null) {
                                        cr2Var.a();
                                    }
                                    ez3Var2.o = null;
                                    break;
                                }
                                break;
                            default:
                                jr2 jr2Var = (jr2) br2Var3;
                                int i4 = yq2.a[qq2Var.ordinal()];
                                if (i4 == 1) {
                                    ez3Var2.o = bg1Var3.k(jr2Var);
                                    break;
                                } else if (i4 == 2) {
                                    kr2 kr2Var = (kr2) ez3Var2.o;
                                    if (kr2Var != null) {
                                        kr2Var.a();
                                    }
                                    ez3Var2.o = null;
                                    break;
                                }
                                break;
                        }
                    }
                };
                br2Var.h().a(zq2Var);
                return new so1(br2Var, zq2Var, ez3Var, b2);
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                br2 br2Var2 = (br2) obj4;
                final jr2 jr2Var = (jr2) obj3;
                final bg1 bg1Var3 = (bg1) obj2;
                final ez3 ez3Var2 = new ez3();
                zq2 zq2Var2 = new zq2() { // from class: xq2
                    @Override // defpackage.zq2
                    public final void l(br2 br2Var22, qq2 qq2Var) {
                        byte b4 = b2;
                        bg1 bg1Var32 = bg1Var3;
                        ez3 ez3Var22 = ez3Var2;
                        br2 br2Var3 = jr2Var;
                        switch (b4) {
                            case u42.s /* 0 */:
                                fr2 fr2Var2 = (fr2) br2Var3;
                                int i3 = yq2.a[qq2Var.ordinal()];
                                if (i3 == 3) {
                                    ez3Var22.o = bg1Var32.k(fr2Var2);
                                    break;
                                } else if (i3 == 4) {
                                    cr2 cr2Var = (cr2) ez3Var22.o;
                                    if (cr2Var != null) {
                                        cr2Var.a();
                                    }
                                    ez3Var22.o = null;
                                    break;
                                }
                                break;
                            default:
                                jr2 jr2Var2 = (jr2) br2Var3;
                                int i4 = yq2.a[qq2Var.ordinal()];
                                if (i4 == 1) {
                                    ez3Var22.o = bg1Var32.k(jr2Var2);
                                    break;
                                } else if (i4 == 2) {
                                    kr2 kr2Var = (kr2) ez3Var22.o;
                                    if (kr2Var != null) {
                                        kr2Var.a();
                                    }
                                    ez3Var22.o = null;
                                    break;
                                }
                                break;
                        }
                    }
                };
                br2Var2.h().a(zq2Var2);
                return new so1(br2Var2, zq2Var2, ez3Var2, (byte) 2);
            case su3.LONG_FIELD_NUMBER /* 4 */:
                u54 u54Var = (u54) obj4;
                z54 z54Var = (z54) obj2;
                q83 q83Var = u54Var.p;
                if (q83Var.b(obj3)) {
                    kp.h("Key ", obj3, " was used multiple times ");
                    return null;
                }
                u54Var.o.remove(obj3);
                q83Var.m(obj3, z54Var);
                return new so1(u54Var, obj3, z54Var, (byte) 3);
            case 5:
                eb0 eb0Var = (eb0) obj2;
                Throwable th5 = (Throwable) obj;
                ((e6) obj4).k(th5);
                i10 i10Var = (i10) ((y8) obj3).b;
                i10Var.d(th5, false);
                while (true) {
                    Object a = h50.a(i10Var.u());
                    if (a == null) {
                        return t45Var;
                    }
                    eb0Var.f(a, th5);
                }
            default:
                w83 w83Var = (w83) obj2;
                ok2 ok2Var = (ok2) obj;
                ok2Var.getClass();
                ((ok2[]) obj4)[0] = ok2Var;
                w83Var.setValue(w70.p(ok2Var, true));
                ((bg1) obj3).k((vy3) w83Var.getValue());
                return t45Var;
        }
    }
}
