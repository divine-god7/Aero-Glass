package defpackage;

import com.siddastic.launcher.HomeActivity;
import com.siddastic.launcher.LauncherApplication;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class jq1 implements bg1 {
    public final /* synthetic */ byte o;

    public /* synthetic */ jq1(byte b) {
        this.o = b;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        byte b = this.o;
        t45 t45Var = t45.a;
        switch (b) {
            case u42.s /* 0 */:
                return t45Var;
            case 1:
                return t45Var;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                ((hb4) obj).getClass();
                return t45Var;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                m83 m83Var = (m83) obj;
                iu3 iu3Var = dv1.c;
                Iterator it = m83Var.a().entrySet().iterator();
                long j = 0;
                while (true) {
                    if (it.hasNext()) {
                        Map.Entry entry = (Map.Entry) it.next();
                        if (entry.getValue() instanceof Set) {
                            iu3 iu3Var2 = (iu3) entry.getKey();
                            Set set = (Set) entry.getValue();
                            String b2 = dv1.b(System.currentTimeMillis());
                            if (set.contains(b2)) {
                                Object[] objArr = {b2};
                                HashSet hashSet = new HashSet(1);
                                Object obj2 = objArr[0];
                                Objects.requireNonNull(obj2);
                                if (hashSet.add(obj2)) {
                                    m83Var.e(iu3Var2, Collections.unmodifiableSet(hashSet));
                                    j++;
                                } else {
                                    kp.p(obj2, "duplicate element: ");
                                }
                            } else {
                                m83Var.d(iu3Var2);
                            }
                        }
                    } else if (j == 0) {
                        m83Var.d(iu3Var);
                    } else {
                        m83Var.e(iu3Var, Long.valueOf(j));
                    }
                }
                return null;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                int i = HomeActivity.J0;
                ((ra2) obj).getClass();
                return t45Var;
            case 5:
                ((hb4) obj).getClass();
                return t45Var;
            case 6:
                hb4 hb4Var = (hb4) obj;
                hb4Var.getClass();
                gb4 gb4Var = u42.l;
                ad2 ad2Var = fb4.a[0];
                hb4Var.b(gb4Var, Boolean.TRUE);
                return t45Var;
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                vo4 vo4Var = (vo4) obj;
                vo4Var.getClass();
                return vo4Var.a;
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                vo4 vo4Var2 = (vo4) obj;
                vo4Var2.getClass();
                return vo4Var2.b;
            case 9:
                ((vo4) obj).getClass();
                return Boolean.valueOf(!r0.c);
            case 10:
                ((Long) obj).getClass();
                return t45Var;
            case 11:
                b54 b54Var = (b54) obj;
                b54Var.getClass();
                try {
                    b54Var.E("DELETE FROM home_pages").A();
                    return t45Var;
                } finally {
                }
            case w17.c /* 12 */:
                b54 b54Var2 = (b54) obj;
                b54Var2.getClass();
                try {
                    b54Var2.E("DELETE FROM home_items").A();
                    return t45Var;
                } finally {
                }
            case 13:
                dm3 dm3Var = (dm3) obj;
                dm3Var.getClass();
                Object obj3 = dm3Var.p;
                obj3.getClass();
                return Integer.valueOf(((fr3) obj3).a.b);
            case 14:
                dm3 dm3Var2 = (dm3) obj;
                dm3Var2.getClass();
                Object obj4 = dm3Var2.p;
                obj4.getClass();
                return Integer.valueOf(((fr3) obj4).a.a);
            case ho4.e /* 15 */:
                WeakReference weakReference = (WeakReference) obj;
                weakReference.getClass();
                return Boolean.valueOf(weakReference.get() == null);
            case 16:
                ((r22) obj).getClass();
                return Boolean.TRUE;
            case 17:
                return t45Var;
            case 18:
                ((hb4) obj).getClass();
                return t45Var;
            case 19:
                ((hb4) obj).getClass();
                return t45Var;
            case 20:
                ((hb4) obj).getClass();
                return t45Var;
            case 21:
                ((gf) obj).getClass();
                return new ce0(o41.c(null, 3), o41.d(null, 3));
            case 22:
                xg xgVar = (xg) obj;
                int i2 = LauncherApplication.D;
                xgVar.getClass();
                throw xgVar;
            case 23:
                l42 l42Var = (l42) obj;
                l42Var.getClass();
                l42Var.c(1.5f, new pf2((byte) 25));
                c52 c52Var = l42Var.a;
                ck4 ck4Var = new ck4(b80.b);
                int i3 = m65.a;
                c52.a(c52Var, ru3.g(12.0f, 9.0f, 12.0f, 16.0f).a, 0, null, ck4Var, 1.5f, 1, 1);
                ck4 ck4Var2 = new ck4(b80.b);
                int i4 = m65.a;
                hn3 hn3Var = new hn3();
                vf2.a(hn3Var, 12.0f, 17.3f, 2.2f);
                c52.a(c52Var, hn3Var.a, 0, ck4Var2, null, 0.0f, 0, 0);
                return t45Var;
            case 24:
                l42 l42Var2 = (l42) obj;
                l42Var2.getClass();
                l42Var2.c(1.35f, new nf2((byte) 14));
                c52 c52Var2 = l42Var2.a;
                ck4 ck4Var3 = new ck4(b80.b);
                int i5 = m65.a;
                hn3 hn3Var2 = new hn3();
                vf2.c(hn3Var2, new float[]{12.0f, 14.5f, 17.5f, 21.0f, 6.5f, 21.0f});
                c52.a(c52Var2, hn3Var2.a, 0, ck4Var3, null, 0.0f, 0, 0);
                return t45Var;
            case 25:
                l42 l42Var3 = (l42) obj;
                l42Var3.getClass();
                c52 c52Var3 = l42Var3.a;
                ck4 ck4Var4 = new ck4(b80.b);
                int i6 = m65.a;
                c52.a(c52Var3, ru3.g(5.0f, 12.0f, 19.0f, 12.0f).a, 0, null, ck4Var4, 1.5f, 1, 1);
                return t45Var;
            case 26:
                l42 l42Var4 = (l42) obj;
                l42Var4.getClass();
                c52 c52Var4 = l42Var4.a;
                ck4 ck4Var5 = new ck4(b80.b);
                int i7 = m65.a;
                ArrayList arrayList = new ArrayList(32);
                arrayList.add(new on3(12.0f - 8.5f, 12.0f));
                arrayList.add(new sn3(8.5f, 8.5f, 0.0f, true, true, 2.0f * 8.5f, 0.0f));
                arrayList.add(new sn3(8.5f, 8.5f, 0.0f, true, true, (-2.0f) * 8.5f, 0.0f));
                arrayList.add(kn3.c);
                c52.a(c52Var4, arrayList, 0, null, ck4Var5, 1.5f, 1, 1);
                ck4 ck4Var6 = new ck4(b80.b);
                int i8 = m65.a;
                hn3 hn3Var3 = new hn3();
                vf2.a(hn3Var3, 12.0f, 12.0f, 4.6f);
                c52.a(c52Var4, hn3Var3.a, 0, ck4Var6, null, 0.0f, 0, 0);
                return t45Var;
            case 27:
                l42 l42Var5 = (l42) obj;
                l42Var5.getClass();
                c52 c52Var5 = l42Var5.a;
                ck4 ck4Var7 = new ck4(b80.b);
                int i9 = m65.a;
                hn3 f = ge.f(7.5f, 3.5f, 16.5f, 20.5f, 2.5f);
                vf2.f(f, 10.5f, 5.0f, 13.5f, 6.2f, 0.6f);
                c52.a(c52Var5, f.a, 1, ck4Var7, null, 0.0f, 0, 0);
                return t45Var;
            case 28:
                l42 l42Var6 = (l42) obj;
                l42Var6.getClass();
                c52 c52Var6 = l42Var6.a;
                ck4 ck4Var8 = new ck4(b80.b);
                int i10 = m65.a;
                ArrayList arrayList2 = new ArrayList(32);
                arrayList2.add(new on3(12.0f - 4.0f, 12.0f));
                arrayList2.add(new sn3(4.0f, 4.0f, 0.0f, true, true, 2.0f * 4.0f, 0.0f));
                arrayList2.add(new sn3(4.0f, 4.0f, 0.0f, true, true, (-2.0f) * 4.0f, 0.0f));
                arrayList2.add(kn3.c);
                c52.a(c52Var6, arrayList2, 0, null, ck4Var8, 1.5f, 1, 1);
                l42Var6.c(1.5f, new nf2((byte) 24));
                return t45Var;
            default:
                l42 l42Var7 = (l42) obj;
                l42Var7.getClass();
                c52 c52Var7 = l42Var7.a;
                ck4 ck4Var9 = new ck4(b80.b);
                int i11 = m65.a;
                c52.a(c52Var7, ru3.g(12.6f, 11.4f, 19.8f, 4.2f).a, 0, null, ck4Var9, 1.5f, 1, 1);
                l42Var7.a(new qf2((byte) 5));
                return t45Var;
        }
    }

    public /* synthetic */ jq1(Object obj, byte b) {
        this.o = b;
    }
}
