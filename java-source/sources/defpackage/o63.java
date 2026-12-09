package defpackage;

import android.content.Context;
import android.util.Log;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class o63 implements a20, qh0, jp4, cc4, lj4, pa0, be0, cw3, sg4 {
    public static final l7 r;
    public static final o63 s;
    public final /* synthetic */ byte o;
    public static final l7 p = new l7(0);
    public static final l7 q = new l7(1);
    public static final pk2 t = pk2.o;
    public static final wu0 u = new wu0(1.0f, 1.0f);
    public static final /* synthetic */ o63 v = new o63((byte) 3);
    public static final o63 w = new o63((byte) 4);
    public static final o63 x = new o63((byte) 5);
    public static final o63 y = new o63((byte) 6);
    public static final wf5 z = new wf5();
    public static final /* synthetic */ o63 A = new o63((byte) 8);
    public static final /* synthetic */ o63 B = new o63((byte) 9);
    public static final /* synthetic */ o63 C = new o63((byte) 10);

    static {
        byte b = 2;
        r = new l7(b);
        s = new o63(b);
    }

    public o63(Set set) {
        this.o = (byte) 0;
        new HashMap();
        new HashMap();
        Iterator it = set.iterator();
        if (it.hasNext()) {
            ge.q(it.next());
            throw null;
        }
    }

    public static void k(i54 i54Var, Object obj) {
        ln lnVar = (ln) obj;
        i54Var.getClass();
        i54Var.o(1, lnVar.e());
        i54Var.o(2, lnVar.a());
        i54Var.c(3, lnVar.f());
        String d = lnVar.d();
        if (d == null) {
            i54Var.a(4);
        } else {
            i54Var.o(4, d);
        }
        i54Var.c(5, lnVar.b() ? 1L : 0L);
        String c = lnVar.c();
        if (c == null) {
            i54Var.a(6);
        } else {
            i54Var.o(6, c);
        }
        i54Var.o(7, lnVar.e());
        i54Var.o(8, lnVar.a());
        i54Var.c(9, lnVar.f());
    }

    public static bs2 m(List list, float f, int i) {
        return new bs2(list, null, (Float.floatToRawIntBits(0.0f) << 32) | (Float.floatToRawIntBits(0.0f) & 4294967295L), (Float.floatToRawIntBits((i & 4) != 0 ? Float.POSITIVE_INFINITY : f) << 32) | (Float.floatToRawIntBits(0.0f) & 4294967295L));
    }

    public static bs2 n(dm3[] dm3VarArr, float f, float f2) {
        return o((dm3[]) Arrays.copyOf(dm3VarArr, dm3VarArr.length), (Float.floatToRawIntBits(f) << 32) | (Float.floatToRawIntBits(0.0f) & 4294967295L), (Float.floatToRawIntBits(0.0f) & 4294967295L) | (Float.floatToRawIntBits(f2) << 32));
    }

    public static bs2 o(dm3[] dm3VarArr, long j, long j2) {
        ArrayList arrayList = new ArrayList(dm3VarArr.length);
        for (dm3 dm3Var : dm3VarArr) {
            b80 b80Var = (b80) dm3Var.p;
            long j3 = b80Var.a;
            arrayList.add(b80Var);
        }
        ArrayList arrayList2 = new ArrayList(dm3VarArr.length);
        for (dm3 dm3Var2 : dm3VarArr) {
            arrayList2.add(Float.valueOf(((Number) dm3Var2.o).floatValue()));
        }
        return new bs2(arrayList, arrayList2, j, j2);
    }

    public static bs2 p(List list, long j, long j2) {
        return new bs2(list, null, j, j2);
    }

    public static rx3 q(List list, long j, float f) {
        return new rx3(list, null, j, f);
    }

    public static rx3 t(dm3[] dm3VarArr, long j, float f, int i) {
        if ((i & 2) != 0) {
            j = 9205357640488583168L;
        }
        long j2 = j;
        if ((i & 4) != 0) {
            f = Float.POSITIVE_INFINITY;
        }
        float f2 = f;
        ArrayList arrayList = new ArrayList(dm3VarArr.length);
        for (dm3 dm3Var : dm3VarArr) {
            b80 b80Var = (b80) dm3Var.p;
            long j3 = b80Var.a;
            arrayList.add(b80Var);
        }
        ArrayList arrayList2 = new ArrayList(dm3VarArr.length);
        for (dm3 dm3Var2 : dm3VarArr) {
            arrayList2.add(Float.valueOf(((Number) dm3Var2.o).floatValue()));
        }
        return new rx3(arrayList, arrayList2, j2, f2);
    }

    public static bs2 u(List list, float f, float f2, int i) {
        return new bs2(list, null, (Float.floatToRawIntBits(0.0f) << 32) | (Float.floatToRawIntBits((i & 2) != 0 ? 0.0f : f) & 4294967295L), (Float.floatToRawIntBits(0.0f) << 32) | (Float.floatToRawIntBits((i & 4) != 0 ? Float.POSITIVE_INFINITY : f2) & 4294967295L));
    }

    public static bs2 v(dm3[] dm3VarArr, float f, float f2, int i) {
        if ((i & 2) != 0) {
            f = 0.0f;
        }
        if ((i & 4) != 0) {
            f2 = Float.POSITIVE_INFINITY;
        }
        return o((dm3[]) Arrays.copyOf(dm3VarArr, dm3VarArr.length), (Float.floatToRawIntBits(0.0f) << 32) | (Float.floatToRawIntBits(f) & 4294967295L), (Float.floatToRawIntBits(f2) & 4294967295L) | (Float.floatToRawIntBits(0.0f) << 32));
    }

    @Override // defpackage.lj4
    public boolean a(Object obj, Object obj2) {
        return x92.j(obj, obj2);
    }

    @Override // defpackage.a20
    public tu0 b() {
        return u;
    }

    @Override // defpackage.sg4
    public ha1 c(up4 up4Var) {
        return new zm(up4Var, (byte) 4);
    }

    @Override // defpackage.a20
    public long d() {
        return 9205357640488583168L;
    }

    @Override // defpackage.be0
    public long e(long j, long j2) {
        float max = Math.max(Float.intBitsToFloat((int) (j2 >> 32)) / Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j2 & 4294967295L)) / Float.intBitsToFloat((int) (j & 4294967295L)));
        long floatToRawIntBits = (Float.floatToRawIntBits(max) << 32) | (Float.floatToRawIntBits(max) & 4294967295L);
        int i = t64.a;
        return floatToRawIntBits;
    }

    @Override // defpackage.cc4
    public Object f() {
        return new m83(true);
    }

    @Override // defpackage.jp4
    public void g(ip4 ip4Var) {
        ip4Var.clear();
    }

    @Override // defpackage.a20
    public pk2 getLayoutDirection() {
        return t;
    }

    @Override // defpackage.cw3
    public void h() {
        Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
    }

    @Override // defpackage.jp4
    public boolean i(Object obj, Object obj2) {
        return false;
    }

    @Override // defpackage.cw3
    public void j(int i, Object obj) {
        String str;
        switch (i) {
            case 1:
                str = "RESULT_INSTALL_SUCCESS";
                break;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                str = "RESULT_ALREADY_INSTALLED";
                break;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                str = "RESULT_UNSUPPORTED_ART_VERSION";
                break;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                str = "RESULT_NOT_WRITABLE";
                break;
            case 5:
                str = "RESULT_DESIRED_FORMAT_UNSUPPORTED";
                break;
            case 6:
                str = "RESULT_BASELINE_PROFILE_NOT_FOUND";
                break;
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                str = "RESULT_IO_EXCEPTION";
                break;
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                str = "RESULT_PARSE_EXCEPTION";
                break;
            case 9:
            default:
                str = "";
                break;
            case 10:
                str = "RESULT_INSTALL_SKIP_FILE_SUCCESS";
                break;
            case 11:
                str = "RESULT_DELETE_SKIP_FILE_SUCCESS";
                break;
        }
        if (i == 6 || i == 7 || i == 8) {
            Log.e("ProfileInstaller", str, (Throwable) obj);
        } else {
            Log.d("ProfileInstaller", str);
        }
    }

    @Override // defpackage.cc4
    public void l(Object obj, l45 l45Var) {
        uh1 b;
        Map a = ((m83) obj).a();
        lu3 o = nu3.o();
        for (Map.Entry entry : a.entrySet()) {
            iu3 iu3Var = (iu3) entry.getKey();
            Object value = entry.getValue();
            String str = iu3Var.a;
            if (value instanceof Boolean) {
                qu3 w2 = su3.w();
                w2.e(((Boolean) value).booleanValue());
                b = w2.b();
            } else if (value instanceof Float) {
                qu3 w3 = su3.w();
                w3.h(((Number) value).floatValue());
                b = w3.b();
            } else if (value instanceof Double) {
                qu3 w4 = su3.w();
                w4.g(((Number) value).doubleValue());
                b = w4.b();
            } else if (value instanceof Integer) {
                qu3 w5 = su3.w();
                w5.i(((Number) value).intValue());
                b = w5.b();
            } else if (value instanceof Long) {
                qu3 w6 = su3.w();
                w6.j(((Number) value).longValue());
                b = w6.b();
            } else if (value instanceof String) {
                qu3 w7 = su3.w();
                w7.k((String) value);
                b = w7.b();
            } else if (value instanceof Set) {
                qu3 w8 = su3.w();
                ou3 p2 = pu3.p();
                p2.e((Set) value);
                w8.l(p2);
                b = w8.b();
            } else {
                if (!(value instanceof byte[])) {
                    kp.w("PreferencesSerializer does not support type: ".concat(value.getClass().getName()));
                    return;
                }
                qu3 w9 = su3.w();
                byte[] bArr = (byte[]) value;
                w9.f(i20.e(bArr, 0, bArr.length));
                b = w9.b();
            }
            o.e(str, (su3) b);
        }
        nu3 nu3Var = (nu3) o.b();
        t70 N = t70.N(l45Var, t70.w(nu3Var.a(null)));
        nu3Var.b(N);
        N.L();
    }

    @Override // defpackage.pa0
    public Object r(sh shVar) {
        switch (this.o) {
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                return new f06((q56) shVar.a(q56.class), (r51) shVar.a(r51.class));
            case 9:
                return new g70((byte) 0);
            default:
                return new eg4((Context) shVar.a(Context.class));
        }
    }

    @Override // defpackage.cc4
    public Object s(FileInputStream fileInputStream) {
        byte[] bArr;
        try {
            nu3 p2 = nu3.p(fileInputStream);
            m83 m83Var = new m83(false);
            ju3[] ju3VarArr = (ju3[]) Arrays.copyOf(new ju3[0], 0);
            m83Var.b();
            if (ju3VarArr.length > 0) {
                ju3 ju3Var = ju3VarArr[0];
                throw null;
            }
            Map m = p2.m();
            m.getClass();
            for (Map.Entry entry : m.entrySet()) {
                String str = (String) entry.getKey();
                su3 su3Var = (su3) entry.getValue();
                str.getClass();
                su3Var.getClass();
                int v2 = su3Var.v();
                switch (v2 == 0 ? -1 : ku3.a[ru3.D(v2)]) {
                    case -1:
                        throw new fi0("Value case is null.", null);
                    case u42.s /* 0 */:
                    default:
                        kp.r();
                        return null;
                    case 1:
                        m83Var.f(new iu3(str), Boolean.valueOf(su3Var.m()));
                        break;
                    case su3.FLOAT_FIELD_NUMBER /* 2 */:
                        m83Var.f(new iu3(str), Float.valueOf(su3Var.q()));
                        break;
                    case su3.INTEGER_FIELD_NUMBER /* 3 */:
                        m83Var.f(new iu3(str), Double.valueOf(su3Var.p()));
                        break;
                    case su3.LONG_FIELD_NUMBER /* 4 */:
                        m83Var.f(new iu3(str), Integer.valueOf(su3Var.r()));
                        break;
                    case 5:
                        m83Var.f(new iu3(str), Long.valueOf(su3Var.s()));
                        break;
                    case 6:
                        m83Var.f(new iu3(str), su3Var.t());
                        break;
                    case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                        iu3 iu3Var = new iu3(str);
                        j92 o = su3Var.u().o();
                        o.getClass();
                        m83Var.f(iu3Var, v70.Q0(o));
                        break;
                    case su3.BYTES_FIELD_NUMBER /* 8 */:
                        iu3 iu3Var2 = new iu3(str);
                        i20 n = su3Var.n();
                        int size = n.size();
                        if (size == 0) {
                            bArr = k92.b;
                        } else {
                            byte[] bArr2 = new byte[size];
                            n.f(size, bArr2);
                            bArr = bArr2;
                        }
                        m83Var.f(iu3Var2, bArr);
                        break;
                    case 9:
                        throw new fi0("Value not set.", null);
                }
            }
            return new m83(new LinkedHashMap(m83Var.a()), true);
        } catch (fa2 e) {
            throw new fi0("Unable to parse preferences proto.", e);
        }
    }

    public String toString() {
        switch (this.o) {
            case 6:
                return "StructuralEqualityPolicy";
            case 20:
                int hashCode = hashCode();
                or4.i(16);
                String num = Integer.toString(hashCode, 16);
                num.getClass();
                return ru3.p("CreationExtras.Key@", num, "<", fz3.a(i64.class).c(), ">");
            case 21:
                return "SharingStarted.Lazily";
            case 23:
                int hashCode2 = hashCode();
                or4.i(16);
                String num2 = Integer.toString(hashCode2, 16);
                num2.getClass();
                return ru3.p("CreationExtras.Key@", num2, "<", fz3.a(String.class).c(), ">");
            default:
                return super.toString();
        }
    }

    public /* synthetic */ o63(byte b) {
        this.o = b;
    }
}
