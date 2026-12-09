package defpackage;

import android.os.Build;
import android.window.BackEvent;
import java.util.ListIterator;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class gj0 {
    public static final void a(a25 a25Var, g53 g53Var, bg1 bg1Var, bg1 bg1Var2, ab0 ab0Var, ih1 ih1Var, int i) {
        int i2;
        hy hyVar = g70.p;
        ih1Var.e0(511725103);
        if ((i & 6) == 0) {
            i2 = (ih1Var.f(a25Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ih1Var.f(g53Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= ih1Var.h(bg1Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= ih1Var.f(hyVar) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= ih1Var.h(bg1Var2) ? 16384 : 8192;
        }
        if ((i & 196608) == 0) {
            i2 |= ih1Var.h(ab0Var) ? 131072 : 65536;
        }
        if (ih1Var.U(i2 & 1, (74899 & i2) != 74898)) {
            Object P = ih1Var.P();
            if (P == yb0.a) {
                P = ue.r;
                ih1Var.m0(P);
            }
            c(a25Var, g53Var, bg1Var, bg1Var2, (bg1) P, ab0Var, ih1Var, 196608 | (i2 & 14) | (i2 & 112) | (i2 & 896) | (i2 & 7168) | (57344 & i2) | ((i2 << 3) & 3670016));
        } else {
            ih1Var.X();
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new we(a25Var, g53Var, bg1Var, bg1Var2, ab0Var, i);
        }
    }

    public static final void b(Object obj, g53 g53Var, bg1 bg1Var, h4 h4Var, String str, bg1 bg1Var2, ab0 ab0Var, ih1 ih1Var, int i, int i2) {
        int i3;
        g53 g53Var2;
        h4 h4Var2;
        bg1 bg1Var3;
        ih1Var.e0(1501828832);
        if ((i & 6) == 0) {
            i3 = ((i & 8) == 0 ? ih1Var.f(obj) : ih1Var.h(obj) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= ih1Var.f(g53Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= ih1Var.h(bg1Var) ? 256 : 128;
        }
        int i5 = i3 | 3072;
        if ((i & 24576) == 0) {
            i5 |= ih1Var.f(str) ? 16384 : 8192;
        }
        int i6 = i5 | 196608;
        if ((1572864 & i) == 0) {
            i6 |= ih1Var.h(ab0Var) ? 1048576 : 524288;
        }
        if (ih1Var.U(i6 & 1, (599187 & i6) != 599186)) {
            if (i4 != 0) {
                g53Var = d53.a;
            }
            hy hyVar = g70.p;
            Object P = ih1Var.P();
            if (P == yb0.a) {
                P = ue.q;
                ih1Var.m0(P);
            }
            bg1 bg1Var4 = (bg1) P;
            a25 g = pk4.g(obj, str, ih1Var, (i6 & 14) | ((i6 >> 9) & 112));
            int i7 = i6 & 8176;
            int i8 = i6 >> 3;
            g53 g53Var3 = g53Var;
            a(g, g53Var3, bg1Var, bg1Var4, ab0Var, ih1Var, i7 | (57344 & i8) | (i8 & 458752));
            h4Var2 = hyVar;
            g53Var2 = g53Var3;
            bg1Var3 = bg1Var4;
        } else {
            ih1Var.X();
            g53Var2 = g53Var;
            h4Var2 = h4Var;
            bg1Var3 = bg1Var2;
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new ve(obj, g53Var2, bg1Var, h4Var2, str, bg1Var3, ab0Var, i, i2);
        }
    }

    public static final void c(a25 a25Var, g53 g53Var, bg1 bg1Var, bg1 bg1Var2, bg1 bg1Var3, ab0 ab0Var, ih1 ih1Var, int i) {
        bg1 bg1Var4;
        ih1 ih1Var2;
        int i2;
        v15 v15Var;
        Object obj;
        q83 q83Var;
        sj4 sj4Var;
        tm3 tm3Var;
        mf mfVar;
        v15 v15Var2;
        Object obj2;
        sj4 sj4Var2;
        v15 v15Var3;
        boolean z;
        int i3;
        int i4;
        Object obj3 = g70.p;
        ih1Var.e0(1935038908);
        int i5 = (i & 6) == 0 ? (ih1Var.f(a25Var) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i5 |= ih1Var.f(g53Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i5 |= ih1Var.h(bg1Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i5 |= ih1Var.f(obj3) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i5 |= ih1Var.h(bg1Var2) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i5 |= ih1Var.h(bg1Var3) ? 131072 : 65536;
        }
        ab0 ab0Var2 = ab0Var;
        if ((1572864 & i) == 0) {
            i5 |= ih1Var.h(ab0Var2) ? 1048576 : 524288;
        }
        if (ih1Var.U(i5 & 1, (599187 & i5) != 599186)) {
            int i6 = i5 & 14;
            boolean z2 = i6 == 4;
            Object P = ih1Var.P();
            Object obj4 = yb0.a;
            if (z2 || P == obj4) {
                P = new mf(a25Var);
                ih1Var.m0(P);
            }
            mf mfVar2 = (mf) P;
            boolean z3 = i6 == 4;
            Object P2 = ih1Var.P();
            Object obj5 = P2;
            if (z3 || P2 == obj4) {
                Object[] objArr = {a25Var.c()};
                sj4 sj4Var3 = new sj4();
                sj4Var3.addAll(aq.D0(objArr));
                ih1Var.m0(sj4Var3);
                obj5 = sj4Var3;
            }
            sj4 sj4Var4 = (sj4) obj5;
            tm3 tm3Var2 = a25Var.e;
            tm3 tm3Var3 = a25Var.d;
            boolean f = (i6 == 4) | ih1Var.f(tm3Var2.getValue());
            Object P3 = ih1Var.P();
            if (f || P3 == obj4) {
                long[] jArr = u64.a;
                P3 = new q83();
                ih1Var.m0(P3);
            }
            q83 q83Var2 = (q83) P3;
            if (!sj4Var4.contains(a25Var.c())) {
                sj4Var4.clear();
                sj4Var4.add(a25Var.c());
            }
            if (x92.j(a25Var.c(), tm3Var3.getValue()) && tm3Var2.getValue() == null) {
                if (sj4Var4.size() != 1 || !x92.j(sj4Var4.get(0), a25Var.c())) {
                    sj4Var4.clear();
                    sj4Var4.add(a25Var.c());
                }
                if (q83Var2.e != 1 || q83Var2.c(a25Var.c())) {
                    q83Var2.a();
                }
                mfVar2.getClass();
            }
            Object value = tm3Var2.getValue();
            if (value == null || value.equals(a25Var.c())) {
                i2 = i5;
            } else {
                ListIterator listIterator = sj4Var4.listIterator();
                int i7 = 0;
                while (true) {
                    rv1 rv1Var = (rv1) listIterator;
                    if (!rv1Var.hasNext()) {
                        i2 = i5;
                        i4 = -1;
                        break;
                    }
                    i2 = i5;
                    if (x92.j(bg1Var2.k(rv1Var.next()), bg1Var2.k(value))) {
                        i4 = i7;
                        break;
                    } else {
                        i7++;
                        i5 = i2;
                    }
                }
                if (i4 == -1) {
                    sj4Var4.add(value);
                } else if (!x92.j(sj4Var4.get(i4), value)) {
                    sj4Var4.set(i4, value);
                }
            }
            if (!x92.j(a25Var.c(), tm3Var3.getValue())) {
                ListIterator listIterator2 = sj4Var4.listIterator();
                int i8 = 0;
                while (true) {
                    rv1 rv1Var2 = (rv1) listIterator2;
                    if (!rv1Var2.hasNext()) {
                        i3 = -1;
                        break;
                    } else {
                        if (x92.j(bg1Var2.k(rv1Var2.next()), bg1Var2.k(tm3Var3.getValue()))) {
                            i3 = i8;
                            break;
                        }
                        i8++;
                    }
                }
                if (i3 == -1) {
                    sj4Var4.add(tm3Var3.getValue());
                } else if (!x92.j(sj4Var4.get(i3), tm3Var3.getValue()) || i3 != sj4Var4.size() - 1) {
                    x92.j(tm3Var3.getValue(), sj4Var4.get(i3));
                    sj4Var4.remove(i3);
                    sj4Var4.add(tm3Var3.getValue());
                }
            }
            Object value2 = tm3Var2.getValue();
            boolean f2 = ih1Var.f(value2);
            Object P4 = ih1Var.P();
            if (f2 || P4 == obj4) {
                P4 = value2 != null ? new lo3(mfVar2, tm3Var3.getValue(), value2) : null;
                ih1Var.m0(P4);
            }
            lo3 lo3Var = (lo3) P4;
            boolean f3 = ih1Var.f(lo3Var) | ((i2 & 458752) == 131072);
            Object P5 = ih1Var.P();
            if (!f3 && P5 != obj4) {
                obj = P5;
                v15Var = null;
            } else if (lo3Var != null && bg1Var3.k(lo3Var) != null) {
                kp.x();
                return;
            } else {
                v15Var = null;
                ih1Var.m0(null);
                obj = null;
            }
            if (obj != null) {
                kp.x();
                return;
            }
            if (q83Var2.b(tm3Var3.getValue()) && q83Var2.b(a25Var.c()) && (value2 == null || q83Var2.b(value2))) {
                ih1Var.d0(-297322234);
                ih1Var.q(false);
                q83Var = q83Var2;
                sj4Var = sj4Var4;
                tm3Var = tm3Var2;
                mfVar = mfVar2;
                bg1Var4 = bg1Var;
                v15Var2 = v15Var;
                obj2 = obj4;
            } else {
                ih1Var.d0(-302069574);
                q83Var2.a();
                int size = sj4Var4.size();
                int i9 = 0;
                while (i9 < size) {
                    int i10 = i9;
                    Object obj6 = sj4Var4.get(i10);
                    q83 q83Var3 = q83Var2;
                    tm3 tm3Var4 = tm3Var2;
                    ab0 ab0Var3 = ab0Var2;
                    sj4 sj4Var5 = sj4Var4;
                    Object obj7 = obj4;
                    mf mfVar3 = mfVar2;
                    q83Var3.m(obj6, d7.I(427839334, new cf(obj6, a25Var, lo3Var, bg1Var, mfVar3, sj4Var5, ab0Var3), ih1Var));
                    i9 = i10 + 1;
                    sj4Var4 = sj4Var5;
                    q83Var2 = q83Var3;
                    mfVar2 = mfVar3;
                    tm3Var2 = tm3Var4;
                    ab0Var2 = ab0Var;
                    obj4 = obj7;
                    v15Var = v15Var;
                }
                mf mfVar4 = mfVar2;
                q83Var = q83Var2;
                sj4Var = sj4Var4;
                tm3Var = tm3Var2;
                mfVar = mfVar4;
                bg1Var4 = bg1Var;
                v15Var2 = v15Var;
                obj2 = obj4;
                ih1Var.q(false);
            }
            boolean f4 = ih1Var.f(a25Var.f()) | ih1Var.f(mfVar) | ih1Var.f(tm3Var.getValue());
            Object P6 = ih1Var.P();
            if (f4 || P6 == obj2) {
                P6 = (ce0) bg1Var4.k(mfVar);
                ih1Var.m0(P6);
            }
            ce0 ce0Var = (ce0) P6;
            a25 a25Var2 = mfVar.a;
            boolean f5 = ih1Var.f(mfVar);
            Object P7 = ih1Var.P();
            if (f5 || P7 == obj2) {
                P7 = ux5.x(Boolean.FALSE);
                ih1Var.m0(P7);
            }
            w83 w83Var = (w83) P7;
            w83 F = ux5.F(ce0Var.d, ih1Var);
            if (x92.j(a25Var2.c(), a25Var2.d.getValue())) {
                w83Var.setValue(Boolean.FALSE);
            } else if (F.getValue() != null) {
                w83Var.setValue(Boolean.TRUE);
            }
            boolean booleanValue = ((Boolean) w83Var.getValue()).booleanValue();
            g53 g53Var2 = d53.a;
            if (booleanValue) {
                ih1Var.d0(1353077497);
                sj4Var2 = sj4Var;
                ih1Var2 = ih1Var;
                v15Var3 = pk4.b(mfVar.a, w70.m, null, ih1Var2, 0, 2);
                boolean f6 = ih1Var2.f(v15Var3);
                Object P8 = ih1Var2.P();
                if (f6 || P8 == obj2) {
                    vh4 vh4Var = (vh4) F.getValue();
                    if (vh4Var == null || vh4Var.a) {
                        g53Var2 = d7.h(g53Var2);
                    }
                    ih1Var2.m0(g53Var2);
                    P8 = g53Var2;
                }
                g53Var2 = (g53) P8;
                ih1Var2.q(false);
            } else {
                ih1Var2 = ih1Var;
                sj4Var2 = sj4Var;
                ih1Var2.d0(1353343539);
                ih1Var2.q(false);
                v15Var3 = v15Var2;
            }
            g53 f7 = g53Var.f(g53Var2.f(new jf(v15Var3, F, mfVar)));
            Object P9 = ih1Var2.P();
            if (P9 == obj2) {
                P9 = new ef(mfVar);
                ih1Var2.m0(P9);
            }
            ef efVar = (ef) P9;
            int hashCode = Long.hashCode(ih1Var2.T);
            to3 l = ih1Var2.l();
            g53 U = w70.U(ih1Var2, f7);
            sb0.d.getClass();
            ih1Var2.g0();
            if (ih1Var2.S) {
                ih1Var2.k(gl2.g0);
            } else {
                ih1Var2.p0();
            }
            lo4.d(c53.t, ih1Var2, efVar);
            lo4.d(c53.s, ih1Var2, l);
            Object valueOf = Integer.valueOf(hashCode);
            pg1 pg1Var = c53.u;
            if (ih1Var2.S) {
                ih1Var2.b(pg1Var, valueOf);
            }
            lo4.c(ih1Var2);
            lo4.d(c53.r, ih1Var2, U);
            ih1Var2.d0(758586195);
            int size2 = sj4Var2.size();
            for (int i11 = 0; i11 < size2; i11++) {
                Object obj8 = sj4Var2.get(i11);
                ih1Var2.b0(1420119555, bg1Var2.k(obj8));
                pg1 pg1Var2 = (pg1) q83Var.g(obj8);
                if (pg1Var2 == null) {
                    ih1Var2.d0(1074069702);
                    z = false;
                } else {
                    z = false;
                    ih1Var2.d0(1420120731);
                    pg1Var2.f(ih1Var2, 0);
                }
                ih1Var2.q(z);
                ih1Var2.q(z);
            }
            ih1Var2.q(false);
            ih1Var2.q(true);
        } else {
            bg1Var4 = bg1Var;
            ih1Var2 = ih1Var;
            ih1Var2.X();
        }
        ey3 u = ih1Var2.u();
        if (u != null) {
            u.d = new xe(a25Var, g53Var, bg1Var4, bg1Var2, bg1Var3, ab0Var, i);
        }
    }

    public static final o93 d(BackEvent backEvent) {
        float touchX;
        float touchY;
        float progress;
        int swipeEdge;
        touchX = backEvent.getTouchX();
        touchY = backEvent.getTouchY();
        progress = backEvent.getProgress();
        swipeEdge = backEvent.getSwipeEdge();
        return new o93(swipeEdge, progress, touchX, touchY, Build.VERSION.SDK_INT >= 36 ? backEvent.getFrameTimeMillis() : 0L);
    }
}
