package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.TextUtils;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.Serializable;
import java.security.MessageDigest;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.zip.GZIPOutputStream;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class hy6 extends tw6 {
    public long r;
    public long s;

    public static bs5 D0(bs5 bs5Var, byte[] bArr) {
        wr5 a = wr5.a();
        if (a != null) {
            bs5Var.getClass();
            bs5Var.g(bArr, bArr.length, a);
            return bs5Var;
        }
        bs5Var.getClass();
        int length = bArr.length;
        int i = dr5.a;
        bs5Var.g(bArr, length, wr5.b);
        return bs5Var;
    }

    public static int E0(String str, jo6 jo6Var) {
        for (int i = 0; i < ((no6) jo6Var.p).X1(); i++) {
            if (str.equals(((no6) jo6Var.p).Y1(i).v())) {
                return i;
            }
        }
        return -1;
    }

    public static Bundle[] W(os5 os5Var) {
        ArrayList arrayList = new ArrayList();
        Iterator it = os5Var.iterator();
        while (it.hasNext()) {
            nn6 nn6Var = (nn6) it.next();
            if (nn6Var != null) {
                Bundle bundle = new Bundle();
                for (nn6 nn6Var2 : nn6Var.D()) {
                    if (nn6Var2.v()) {
                        bundle.putString(nn6Var2.u(), nn6Var2.w());
                    } else if (nn6Var2.x()) {
                        bundle.putLong(nn6Var2.u(), nn6Var2.y());
                    } else if (nn6Var2.B()) {
                        bundle.putDouble(nn6Var2.u(), nn6Var2.C());
                    }
                }
                if (!bundle.isEmpty()) {
                    arrayList.add(bundle);
                }
            }
        }
        return (Bundle[]) arrayList.toArray(new Bundle[arrayList.size()]);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0032, code lost:
    
        r5 = new java.util.ArrayList();
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0038, code lost:
    
        if (r4 == false) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x003a, code lost:
    
        r3 = (android.os.Parcelable[]) r3;
        r4 = r3.length;
        r7 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x003e, code lost:
    
        if (r7 >= r4) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0040, code lost:
    
        r8 = r3[r7];
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0044, code lost:
    
        if ((r8 instanceof android.os.Bundle) == false) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0046, code lost:
    
        r5.add(X((android.os.Bundle) r8, false));
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x004f, code lost:
    
        r7 = r7 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0080, code lost:
    
        r0.put(r2, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0054, code lost:
    
        if ((r3 instanceof java.util.ArrayList) == false) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0056, code lost:
    
        r3 = (java.util.ArrayList) r3;
        r4 = r3.size();
        r7 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x005d, code lost:
    
        if (r7 >= r4) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x005f, code lost:
    
        r8 = r3.get(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0065, code lost:
    
        if ((r8 instanceof android.os.Bundle) == false) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0067, code lost:
    
        r5.add(X((android.os.Bundle) r8, false));
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0070, code lost:
    
        r7 = r7 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0075, code lost:
    
        if ((r3 instanceof android.os.Bundle) == false) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0077, code lost:
    
        r5.add(X((android.os.Bundle) r3, false));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.HashMap X(android.os.Bundle r10, boolean r11) {
        /*
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            java.util.Set r1 = r10.keySet()
            java.util.Iterator r1 = r1.iterator()
        Ld:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L84
            java.lang.Object r2 = r1.next()
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r3 = r10.get(r2)
            boolean r4 = r3 instanceof android.os.Parcelable[]
            if (r4 != 0) goto L30
            boolean r5 = r3 instanceof java.util.ArrayList
            if (r5 != 0) goto L30
            boolean r5 = r3 instanceof android.os.Bundle
            if (r5 == 0) goto L2a
            goto L30
        L2a:
            if (r3 == 0) goto Ld
            r0.put(r2, r3)
            goto Ld
        L30:
            if (r11 == 0) goto Ld
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            r6 = 0
            if (r4 == 0) goto L52
            android.os.Parcelable[] r3 = (android.os.Parcelable[]) r3
            int r4 = r3.length
            r7 = r6
        L3e:
            if (r7 >= r4) goto L80
            r8 = r3[r7]
            boolean r9 = r8 instanceof android.os.Bundle
            if (r9 == 0) goto L4f
            android.os.Bundle r8 = (android.os.Bundle) r8
            java.util.HashMap r8 = X(r8, r6)
            r5.add(r8)
        L4f:
            int r7 = r7 + 1
            goto L3e
        L52:
            boolean r4 = r3 instanceof java.util.ArrayList
            if (r4 == 0) goto L73
            java.util.ArrayList r3 = (java.util.ArrayList) r3
            int r4 = r3.size()
            r7 = r6
        L5d:
            if (r7 >= r4) goto L80
            java.lang.Object r8 = r3.get(r7)
            boolean r9 = r8 instanceof android.os.Bundle
            if (r9 == 0) goto L70
            android.os.Bundle r8 = (android.os.Bundle) r8
            java.util.HashMap r8 = X(r8, r6)
            r5.add(r8)
        L70:
            int r7 = r7 + 1
            goto L5d
        L73:
            boolean r4 = r3 instanceof android.os.Bundle
            if (r4 == 0) goto L80
            android.os.Bundle r3 = (android.os.Bundle) r3
            java.util.HashMap r3 = X(r3, r6)
            r5.add(r3)
        L80:
            r0.put(r2, r5)
            goto Ld
        L84:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hy6.X(android.os.Bundle, boolean):java.util.HashMap");
    }

    public static ey5 Y(xn5 xn5Var) {
        Object obj;
        Bundle Z = Z(xn5Var.c, true);
        String obj2 = (!Z.containsKey("_o") || (obj = Z.get("_o")) == null) ? "app" : obj.toString();
        String d = gs6.d(xn5Var.a, li6.a, li6.d);
        if (d == null) {
            d = xn5Var.a;
        }
        return new ey5(d, new rx5(Z), obj2, xn5Var.b, 0L);
    }

    public static Bundle Z(Map map, boolean z) {
        Bundle bundle = new Bundle();
        for (String str : map.keySet()) {
            Object obj = map.get(str);
            if (obj == null) {
                bundle.putString(str, null);
            } else if (obj instanceof Long) {
                bundle.putLong(str, ((Long) obj).longValue());
            } else if (obj instanceof Double) {
                bundle.putDouble(str, ((Double) obj).doubleValue());
            } else if (!(obj instanceof ArrayList)) {
                bundle.putString(str, obj.toString());
            } else if (z) {
                ArrayList arrayList = (ArrayList) obj;
                ArrayList arrayList2 = new ArrayList();
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    arrayList2.add(Z((Map) arrayList.get(i), false));
                }
                bundle.putParcelableArray(str, (Parcelable[]) arrayList2.toArray(new Parcelable[0]));
            }
        }
        return bundle;
    }

    public static final void d0(wm6 wm6Var, String str, Long l) {
        List h = wm6Var.h();
        int i = 0;
        while (true) {
            if (i >= h.size()) {
                i = -1;
                break;
            } else if (str.equals(((nn6) h.get(i)).u())) {
                break;
            } else {
                i++;
            }
        }
        jn6 F = nn6.F();
        F.h(str);
        F.j(l.longValue());
        if (i < 0) {
            wm6Var.l(F);
        } else {
            wm6Var.c();
            ((an6) wm6Var.p).K(i, (nn6) F.e());
        }
    }

    public static final Bundle e0(List list) {
        Bundle bundle = new Bundle();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            nn6 nn6Var = (nn6) it.next();
            String u = nn6Var.u();
            if (nn6Var.B()) {
                bundle.putDouble(u, nn6Var.C());
            } else if (nn6Var.z()) {
                bundle.putFloat(u, nn6Var.A());
            } else if (nn6Var.v()) {
                bundle.putString(u, nn6Var.w());
            } else if (nn6Var.x()) {
                bundle.putLong(u, nn6Var.y());
            }
        }
        return bundle;
    }

    public static final nn6 f0(String str, an6 an6Var) {
        for (nn6 nn6Var : an6Var.v()) {
            if (nn6Var.u().equals(str)) {
                return nn6Var;
            }
        }
        return null;
    }

    public static final String g0(String str, Map map) {
        if (map == null) {
            return null;
        }
        for (Map.Entry entry : map.entrySet()) {
            if (str.equalsIgnoreCase((String) entry.getKey())) {
                if (entry.getValue() == null || ((List) entry.getValue()).isEmpty()) {
                    return null;
                }
                return (String) ((List) entry.getValue()).get(0);
            }
        }
        return null;
    }

    public static final void j0(int i, StringBuilder sb) {
        for (int i2 = 0; i2 < i; i2++) {
            sb.append("  ");
        }
    }

    public static final String k0(boolean z, boolean z2, boolean z3) {
        StringBuilder sb = new StringBuilder();
        if (z) {
            sb.append("Dynamic ");
        }
        if (z2) {
            sb.append("Sequence ");
        }
        if (z3) {
            sb.append("Session-Scoped ");
        }
        return sb.toString();
    }

    /* JADX WARN: Type inference failed for: r2v4, types: [android.os.Bundle[], java.io.Serializable] */
    public static final Serializable l0(nn6 nn6Var) {
        if (nn6Var.v()) {
            return nn6Var.w();
        }
        if (nn6Var.x()) {
            return Long.valueOf(nn6Var.y());
        }
        if (nn6Var.B()) {
            return Double.valueOf(nn6Var.C());
        }
        if (nn6Var.E() > 0) {
            return W((os5) nn6Var.D());
        }
        return null;
    }

    public static final void m0(StringBuilder sb, String str, bp6 bp6Var) {
        if (bp6Var == null) {
            return;
        }
        j0(3, sb);
        sb.append(str);
        sb.append(" {\n");
        if (bp6Var.w() != 0) {
            j0(4, sb);
            sb.append("results: ");
            int i = 0;
            for (Long l : bp6Var.v()) {
                int i2 = i + 1;
                if (i != 0) {
                    sb.append(", ");
                }
                sb.append(l);
                i = i2;
            }
            sb.append('\n');
        }
        if (bp6Var.u() != 0) {
            j0(4, sb);
            sb.append("status: ");
            int i3 = 0;
            for (Long l2 : bp6Var.t()) {
                int i4 = i3 + 1;
                if (i3 != 0) {
                    sb.append(", ");
                }
                sb.append(l2);
                i3 = i4;
            }
            sb.append('\n');
        }
        if (bp6Var.y() != 0) {
            j0(4, sb);
            sb.append("dynamic_filter_timestamps: {");
            int i5 = 0;
            for (tm6 tm6Var : bp6Var.x()) {
                int i6 = i5 + 1;
                if (i5 != 0) {
                    sb.append(", ");
                }
                sb.append(tm6Var.t() ? Integer.valueOf(tm6Var.u()) : null);
                sb.append(':');
                sb.append(tm6Var.v() ? Long.valueOf(tm6Var.w()) : null);
                i5 = i6;
            }
            sb.append("}\n");
        }
        if (bp6Var.A() != 0) {
            j0(4, sb);
            sb.append("sequence_filter_timestamps: {");
            int i7 = 0;
            for (hp6 hp6Var : bp6Var.z()) {
                int i8 = i7 + 1;
                if (i7 != 0) {
                    sb.append(", ");
                }
                sb.append(hp6Var.t() ? Integer.valueOf(hp6Var.u()) : null);
                sb.append(": [");
                Iterator it = hp6Var.v().iterator();
                int i9 = 0;
                while (it.hasNext()) {
                    long longValue = ((Long) it.next()).longValue();
                    int i10 = i9 + 1;
                    if (i9 != 0) {
                        sb.append(", ");
                    }
                    sb.append(longValue);
                    i9 = i10;
                }
                sb.append(']');
                i7 = i8;
            }
            sb.append("}\n");
        }
        j0(3, sb);
        sb.append("}\n");
    }

    public static final void n0(StringBuilder sb, int i, String str, Object obj) {
        if (obj == null) {
            return;
        }
        j0(i + 1, sb);
        sb.append(str);
        sb.append(": ");
        sb.append(obj);
        sb.append('\n');
    }

    public static final void o0(StringBuilder sb, int i, String str, tg6 tg6Var) {
        if (tg6Var == null) {
            return;
        }
        j0(i, sb);
        sb.append(str);
        sb.append(" {\n");
        if (tg6Var.t()) {
            int D = tg6Var.D();
            n0(sb, i, "comparison_type", D != 1 ? D != 2 ? D != 3 ? D != 4 ? "BETWEEN" : "EQUAL" : "GREATER_THAN" : "LESS_THAN" : "UNKNOWN_COMPARISON_TYPE");
        }
        if (tg6Var.u()) {
            n0(sb, i, "match_as_float", Boolean.valueOf(tg6Var.v()));
        }
        if (tg6Var.w()) {
            n0(sb, i, "comparison_value", tg6Var.x());
        }
        if (tg6Var.y()) {
            n0(sb, i, "min_comparison_value", tg6Var.z());
        }
        if (tg6Var.A()) {
            n0(sb, i, "max_comparison_value", tg6Var.B());
        }
        j0(i, sb);
        sb.append("}\n");
    }

    public static boolean w0(String str) {
        return str != null && str.matches("([+-])?([0-9]+\\.?[0-9]*|[0-9]*\\.?[0-9]+)") && str.length() <= 310;
    }

    public static boolean x0(ns5 ns5Var, int i) {
        if (i < ns5Var.size() * 64) {
            return ((1 << (i % 64)) & ((Long) ns5Var.get(i / 64)).longValue()) != 0;
        }
        return false;
    }

    public static ArrayList y0(BitSet bitSet) {
        int length = (bitSet.length() + 63) / 64;
        ArrayList arrayList = new ArrayList(length);
        for (int i = 0; i < length; i++) {
            long j = 0;
            for (int i2 = 0; i2 < 64; i2++) {
                int i3 = (i * 64) + i2;
                if (i3 >= bitSet.length()) {
                    break;
                }
                if (bitSet.get(i3)) {
                    j |= 1 << i2;
                }
            }
            arrayList.add(Long.valueOf(j));
        }
        return arrayList;
    }

    public final boolean A0(long j, long j2) {
        if (j == 0 || j2 <= 0) {
            return true;
        }
        ((ui6) this.o).y.getClass();
        return Math.abs(System.currentTimeMillis() - j) > j2;
    }

    public final long B0(byte[] bArr) {
        o35.t(bArr);
        ui6 ui6Var = (ui6) this.o;
        vy6 vy6Var = ui6Var.w;
        ui6.k(vy6Var);
        vy6Var.G();
        MessageDigest m0 = vy6.m0();
        if (m0 != null) {
            return vy6.n0(m0.digest(bArr));
        }
        gf6 gf6Var = ui6Var.t;
        ui6.m(gf6Var);
        gf6Var.t.a("Failed to get MD5");
        return 0L;
    }

    public final byte[] C0(byte[] bArr) {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
            gZIPOutputStream.write(bArr);
            gZIPOutputStream.close();
            byteArrayOutputStream.close();
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e) {
            gf6 gf6Var = ((ui6) this.o).t;
            ui6.m(gf6Var);
            gf6Var.t.b(e, "Failed to gzip content");
            throw e;
        }
    }

    public final void a0(Map map) {
        long j;
        ui6 ui6Var = (ui6) this.o;
        String g0 = g0("Date", map);
        if (TextUtils.isEmpty(g0)) {
            return;
        }
        try {
            j = ZonedDateTime.parse(g0, DateTimeFormatter.RFC_1123_DATE_TIME).toInstant().toEpochMilli();
        } catch (DateTimeParseException unused) {
            gf6 gf6Var = ui6Var.t;
            ui6.m(gf6Var);
            gf6Var.w.b(g0, "Unable to parse header time, time");
            j = 0;
        }
        if (j > 0) {
            ui6Var.y.getClass();
            long elapsedRealtime = SystemClock.elapsedRealtime();
            G();
            if (this.s == 0) {
                this.r = elapsedRealtime;
                this.s = j;
            }
        }
    }

    public final long b0(long j) {
        G();
        long j2 = this.s;
        if (j2 == 0 || j == 0) {
            return 0L;
        }
        return (j2 - this.r) + j;
    }

    public final void c0(String str, long j) {
        xx6 xx6Var = this.p;
        lb6 lb6Var = xx6Var.y;
        ui6 ui6Var = (ui6) this.o;
        G();
        if (j == 0) {
            if (ui6Var.r.b0(null, xc6.S0)) {
                lb6Var.b(str, "gct_zero_elapsed", null, 1);
                return;
            }
            da6 da6Var = xx6Var.q;
            xx6.V(da6Var);
            da6Var.C0(str, "gct_zero_elapsed", "", 1L, 0L);
            return;
        }
        if (this.s == 0) {
            if (ui6Var.r.b0(null, xc6.S0)) {
                lb6Var.b(str, "gct_zero_reference", null, 1);
                return;
            }
            da6 da6Var2 = xx6Var.q;
            xx6.V(da6Var2);
            da6Var2.C0(str, "gct_zero_reference", "", 1L, 0L);
        }
    }

    public final void h0(StringBuilder sb, int i, os5 os5Var) {
        if (os5Var == null) {
            return;
        }
        int i2 = i + 1;
        Iterator it = os5Var.iterator();
        while (it.hasNext()) {
            nn6 nn6Var = (nn6) it.next();
            if (nn6Var != null) {
                j0(i2, sb);
                sb.append("param {\n");
                n0(sb, i2, "name", nn6Var.t() ? ((ui6) this.o).x.b(nn6Var.u()) : null);
                n0(sb, i2, "string_value", nn6Var.v() ? nn6Var.w() : null);
                n0(sb, i2, "int_value", nn6Var.x() ? Long.valueOf(nn6Var.y()) : null);
                n0(sb, i2, "double_value", nn6Var.B() ? Double.valueOf(nn6Var.C()) : null);
                if (nn6Var.E() > 0) {
                    h0(sb, i2, (os5) nn6Var.D());
                }
                j0(i2, sb);
                sb.append("}\n");
            }
        }
    }

    public final void i0(StringBuilder sb, int i, hg6 hg6Var) {
        String str;
        if (hg6Var == null) {
            return;
        }
        j0(i, sb);
        sb.append("filter {\n");
        if (hg6Var.x()) {
            n0(sb, i, "complement", Boolean.valueOf(hg6Var.y()));
        }
        if (hg6Var.z()) {
            n0(sb, i, "param_name", ((ui6) this.o).x.b(hg6Var.A()));
        }
        if (hg6Var.t()) {
            int i2 = i + 1;
            lh6 u = hg6Var.u();
            if (u != null) {
                j0(i2, sb);
                sb.append("string_filter {\n");
                if (u.t()) {
                    switch (u.B()) {
                        case 1:
                            str = "UNKNOWN_MATCH_TYPE";
                            break;
                        case su3.FLOAT_FIELD_NUMBER /* 2 */:
                            str = "REGEXP";
                            break;
                        case su3.INTEGER_FIELD_NUMBER /* 3 */:
                            str = "BEGINS_WITH";
                            break;
                        case su3.LONG_FIELD_NUMBER /* 4 */:
                            str = "ENDS_WITH";
                            break;
                        case 5:
                            str = "PARTIAL";
                            break;
                        case 6:
                            str = "EXACT";
                            break;
                        default:
                            str = "IN_LIST";
                            break;
                    }
                    n0(sb, i2, "match_type", str);
                }
                if (u.u()) {
                    n0(sb, i2, "expression", u.v());
                }
                if (u.w()) {
                    n0(sb, i2, "case_sensitive", Boolean.valueOf(u.x()));
                }
                if (u.z() > 0) {
                    j0(i + 2, sb);
                    sb.append("expression_list {\n");
                    for (String str2 : u.y()) {
                        j0(i + 3, sb);
                        sb.append(str2);
                        sb.append('\n');
                    }
                    sb.append("}\n");
                }
                j0(i2, sb);
                sb.append("}\n");
            }
        }
        if (hg6Var.v()) {
            o0(sb, i + 1, "number_filter", hg6Var.w());
        }
        j0(i, sb);
        sb.append("}\n");
    }

    public final void p0(dq6 dq6Var, Object obj) {
        dq6Var.c();
        ((gq6) dq6Var.p).G();
        dq6Var.c();
        ((gq6) dq6Var.p).I();
        dq6Var.c();
        ((gq6) dq6Var.p).K();
        if (obj instanceof String) {
            dq6Var.c();
            ((gq6) dq6Var.p).F((String) obj);
        } else if (obj instanceof Long) {
            long longValue = ((Long) obj).longValue();
            dq6Var.c();
            ((gq6) dq6Var.p).H(longValue);
        } else if (obj instanceof Double) {
            double doubleValue = ((Double) obj).doubleValue();
            dq6Var.c();
            ((gq6) dq6Var.p).J(doubleValue);
        } else {
            gf6 gf6Var = ((ui6) this.o).t;
            ui6.m(gf6Var);
            gf6Var.t.b(obj, "Ignoring invalid (type) user attribute value");
        }
    }

    public final void q0(jn6 jn6Var, Object obj) {
        jn6Var.c();
        ((nn6) jn6Var.p).I();
        jn6Var.c();
        ((nn6) jn6Var.p).K();
        jn6Var.c();
        ((nn6) jn6Var.p).M();
        jn6Var.c();
        ((nn6) jn6Var.p).P();
        if (obj instanceof String) {
            jn6Var.i((String) obj);
            return;
        }
        if (obj instanceof Long) {
            jn6Var.j(((Long) obj).longValue());
            return;
        }
        if (obj instanceof Double) {
            double doubleValue = ((Double) obj).doubleValue();
            jn6Var.c();
            ((nn6) jn6Var.p).L(doubleValue);
            return;
        }
        if (!(obj instanceof Bundle[])) {
            gf6 gf6Var = ((ui6) this.o).t;
            ui6.m(gf6Var);
            gf6Var.t.b(obj, "Ignoring invalid (type) event param value");
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (Bundle bundle : (Bundle[]) obj) {
            if (bundle != null) {
                jn6 F = nn6.F();
                for (String str : bundle.keySet()) {
                    jn6 F2 = nn6.F();
                    F2.h(str);
                    Object obj2 = bundle.get(str);
                    if (obj2 instanceof Long) {
                        F2.j(((Long) obj2).longValue());
                    } else if (obj2 instanceof String) {
                        F2.i((String) obj2);
                    } else if (obj2 instanceof Double) {
                        double doubleValue2 = ((Double) obj2).doubleValue();
                        F2.c();
                        ((nn6) F2.p).L(doubleValue2);
                    }
                    F.c();
                    ((nn6) F.p).N((nn6) F2.e());
                }
                if (((nn6) F.p).E() > 0) {
                    arrayList.add((nn6) F.e());
                }
            }
        }
        jn6Var.c();
        ((nn6) jn6Var.p).O(arrayList);
    }

    public final an6 r0(hx5 hx5Var) {
        wm6 J = an6.J();
        long j = hx5Var.f;
        J.c();
        ((an6) J.p).R(j);
        long j2 = hx5Var.e;
        J.c();
        ((an6) J.p).t(j2);
        Bundle bundle = hx5Var.g.o;
        for (String str : bundle.keySet()) {
            jn6 F = nn6.F();
            F.h(str);
            Object obj = bundle.get(str);
            o35.t(obj);
            q0(F, obj);
            J.l(F);
        }
        String str2 = hx5Var.c;
        if (!TextUtils.isEmpty(str2) && bundle.get("_o") == null) {
            jn6 F2 = nn6.F();
            F2.h("_o");
            F2.i(str2);
            J.k((nn6) F2.e());
        }
        return (an6) J.e();
    }

    public final int s0(String str, byte[] bArr) {
        if (bArr == null) {
            return 0;
        }
        try {
            Iterator it = ((go6) ((bo6) D0(go6.A(), bArr)).e()).t().iterator();
            int i = 0;
            while (it.hasNext()) {
                i += ((no6) it.next()).U1();
            }
            return i;
        } catch (IOException e) {
            gf6 gf6Var = ((ui6) this.o).t;
            ui6.m(gf6Var);
            gf6Var.t.c("Failed to parse MeasurementBatch for diagnostics. appId", str, e);
            return 0;
        }
    }

    public final String t0(go6 go6Var) {
        ll6 N0;
        StringBuilder sb = new StringBuilder();
        sb.append("\nbatch {\n");
        if (go6Var.y()) {
            n0(sb, 0, "upload_subdomain", go6Var.z());
        }
        if (go6Var.w()) {
            n0(sb, 0, "sgtm_join_id", go6Var.x());
        }
        for (no6 no6Var : go6Var.t()) {
            if (no6Var != null) {
                j0(1, sb);
                sb.append("bundle {\n");
                if (no6Var.T()) {
                    n0(sb, 1, "protocol_version", Integer.valueOf(no6Var.T0()));
                }
                ui6 ui6Var = (ui6) this.o;
                aw5 aw5Var = ui6Var.r;
                fe6 fe6Var = ui6Var.x;
                if (aw5Var.b0(no6Var.t(), xc6.L0) && no6Var.B0()) {
                    n0(sb, 1, "session_stitching_token", no6Var.C0());
                }
                n0(sb, 1, "platform", no6Var.j2());
                if (no6Var.v()) {
                    n0(sb, 1, "gmp_version", Long.valueOf(no6Var.w()));
                }
                if (no6Var.x()) {
                    n0(sb, 1, "uploading_gmp_version", Long.valueOf(no6Var.y()));
                }
                if (no6Var.x0()) {
                    n0(sb, 1, "dynamite_version", Long.valueOf(no6Var.y0()));
                }
                if (no6Var.P()) {
                    n0(sb, 1, "config_version", Long.valueOf(no6Var.Q()));
                }
                n0(sb, 1, "gmp_app_id", no6Var.I());
                n0(sb, 1, "app_id", no6Var.t());
                n0(sb, 1, "app_version", no6Var.u());
                if (no6Var.N()) {
                    n0(sb, 1, "app_version_major", Integer.valueOf(no6Var.O()));
                }
                n0(sb, 1, "firebase_instance_id", no6Var.M());
                if (no6Var.D()) {
                    n0(sb, 1, "dev_cert_hash", Long.valueOf(no6Var.E()));
                }
                n0(sb, 1, "app_store", no6Var.p2());
                if (no6Var.Z1()) {
                    n0(sb, 1, "upload_timestamp_millis", Long.valueOf(no6Var.a2()));
                }
                if (no6Var.b2()) {
                    n0(sb, 1, "start_timestamp_millis", Long.valueOf(no6Var.c2()));
                }
                if (no6Var.d2()) {
                    n0(sb, 1, "end_timestamp_millis", Long.valueOf(no6Var.e2()));
                }
                if (no6Var.f2()) {
                    n0(sb, 1, "previous_bundle_start_timestamp_millis", Long.valueOf(no6Var.g2()));
                }
                if (no6Var.h2()) {
                    n0(sb, 1, "previous_bundle_end_timestamp_millis", Long.valueOf(no6Var.i2()));
                }
                n0(sb, 1, "app_instance_id", no6Var.C());
                n0(sb, 1, "resettable_device_id", no6Var.z());
                n0(sb, 1, "ds_id", no6Var.S());
                if (no6Var.A()) {
                    n0(sb, 1, "limited_ad_tracking", Boolean.valueOf(no6Var.B()));
                }
                if (no6Var.w0() > 0) {
                    String join = TextUtils.join(", ", no6Var.v0());
                    StringBuilder sb2 = new StringBuilder(String.valueOf(join).length() + 2);
                    sb2.append('[');
                    sb2.append(join);
                    sb2.append(']');
                    n0(sb, 1, "config_flags", sb2.toString());
                }
                n0(sb, 1, "os_version", no6Var.k2());
                n0(sb, 1, "device_model", no6Var.l2());
                n0(sb, 1, "user_default_language", no6Var.m2());
                if (no6Var.n2()) {
                    n0(sb, 1, "time_zone_offset_minutes", Integer.valueOf(no6Var.o2()));
                }
                if (no6Var.F()) {
                    n0(sb, 1, "bundle_sequential_index", Integer.valueOf(no6Var.G()));
                }
                if (no6Var.O0()) {
                    n0(sb, 1, "delivery_index", Integer.valueOf(no6Var.P0()));
                }
                if (no6Var.J()) {
                    n0(sb, 1, "service_upload", Boolean.valueOf(no6Var.K()));
                }
                n0(sb, 1, "health_monitor", no6Var.H());
                if (no6Var.t0()) {
                    n0(sb, 1, "retry_counter", Integer.valueOf(no6Var.u0()));
                }
                if (no6Var.z0()) {
                    n0(sb, 1, "consent_signals", no6Var.A0());
                }
                if (no6Var.H0()) {
                    n0(sb, 1, "is_dma_region", Boolean.valueOf(no6Var.I0()));
                }
                if (no6Var.J0()) {
                    n0(sb, 1, "core_platform_services", no6Var.K0());
                }
                if (no6Var.F0()) {
                    n0(sb, 1, "consent_diagnostics", no6Var.G0());
                }
                if (no6Var.D0()) {
                    n0(sb, 1, "target_os_version", Long.valueOf(no6Var.E0()));
                }
                lv5.p.get();
                if (ui6Var.r.b0(no6Var.t(), xc6.M0)) {
                    n0(sb, 1, "ad_services_version", Integer.valueOf(no6Var.L0()));
                    if (no6Var.M0() && (N0 = no6Var.N0()) != null) {
                        j0(2, sb);
                        sb.append("attribution_eligibility_status {\n");
                        n0(sb, 2, "eligible", Boolean.valueOf(N0.t()));
                        n0(sb, 2, "no_access_adservices_attribution_permission", Boolean.valueOf(N0.u()));
                        n0(sb, 2, "pre_r", Boolean.valueOf(N0.v()));
                        n0(sb, 2, "r_extensions_too_old", Boolean.valueOf(N0.w()));
                        n0(sb, 2, "adservices_extension_too_old", Boolean.valueOf(N0.x()));
                        n0(sb, 2, "ad_storage_not_allowed", Boolean.valueOf(N0.y()));
                        n0(sb, 2, "measurement_manager_disabled", Boolean.valueOf(N0.z()));
                        j0(2, sb);
                        sb.append("}\n");
                    }
                }
                if (no6Var.Q0()) {
                    bl6 R0 = no6Var.R0();
                    j0(2, sb);
                    sb.append("ad_campaign_info {\n");
                    if (R0.G()) {
                        n0(sb, 2, "deep_link_gclid", R0.H());
                    }
                    if (R0.I()) {
                        n0(sb, 2, "deep_link_gbraid", R0.J());
                    }
                    if (R0.K()) {
                        n0(sb, 2, "deep_link_gad_source", R0.L());
                    }
                    if (R0.W()) {
                        n0(sb, 2, "deep_link_url", R0.X());
                    }
                    if (R0.M()) {
                        n0(sb, 2, "deep_link_session_millis", Long.valueOf(R0.N()));
                    }
                    if (R0.O()) {
                        n0(sb, 2, "market_referrer_gclid", R0.P());
                    }
                    if (R0.Q()) {
                        n0(sb, 2, "market_referrer_gbraid", R0.R());
                    }
                    if (R0.S()) {
                        n0(sb, 2, "market_referrer_gad_source", R0.T());
                    }
                    if (R0.U()) {
                        n0(sb, 2, "market_referrer_click_millis", Long.valueOf(R0.V()));
                    }
                    j0(2, sb);
                    sb.append("}\n");
                }
                if (no6Var.V()) {
                    n0(sb, 1, "batching_timestamp_millis", Long.valueOf(no6Var.W()));
                }
                if (no6Var.S0()) {
                    aq6 U = no6Var.U();
                    j0(2, sb);
                    sb.append("sgtm_diagnostics {\n");
                    int x = U.x();
                    n0(sb, 2, "upload_type", x != 1 ? x != 2 ? x != 3 ? x != 4 ? "SDK_SERVICE_UPLOAD" : "PACKAGE_SERVICE_UPLOAD" : "SDK_CLIENT_UPLOAD" : "GA_UPLOAD" : "UPLOAD_TYPE_UNKNOWN");
                    n0(sb, 2, "client_upload_eligibility", x06.h(U.t()));
                    int y = U.y();
                    n0(sb, 2, "service_upload_eligibility", y != 1 ? y != 2 ? y != 3 ? y != 4 ? y != 5 ? "NON_PLAY_MISSING_SGTM_SERVER_URL" : "MISSING_SGTM_PROXY_INFO" : "MISSING_SGTM_SETTINGS" : "NOT_IN_ROLLOUT" : "SERVICE_UPLOAD_ELIGIBLE" : "SERVICE_UPLOAD_ELIGIBILITY_UNKNOWN");
                    j0(2, sb);
                    sb.append("}\n");
                }
                if (no6Var.X()) {
                    mm6 Y = no6Var.Y();
                    j0(2, sb);
                    sb.append("consent_info_extra {\n");
                    for (fm6 fm6Var : Y.t()) {
                        j0(3, sb);
                        sb.append("limited_data_modes {\n");
                        int t = fm6Var.t();
                        n0(sb, 3, "type", t != 1 ? t != 2 ? t != 3 ? t != 4 ? "AD_PERSONALIZATION" : "AD_USER_DATA" : "ANALYTICS_STORAGE" : "AD_STORAGE" : "CONSENT_TYPE_UNSPECIFIED");
                        int u = fm6Var.u();
                        n0(sb, 3, "mode", u != 1 ? u != 2 ? "NO_DATA_MODE" : "LIMITED_MODE" : "NOT_LIMITED");
                        j0(3, sb);
                        sb.append("}\n");
                    }
                    j0(2, sb);
                    sb.append("}\n");
                }
                os5<gq6> W1 = no6Var.W1();
                if (W1 != null) {
                    for (gq6 gq6Var : W1) {
                        if (gq6Var != null) {
                            j0(2, sb);
                            sb.append("user_property {\n");
                            n0(sb, 2, "set_timestamp_millis", gq6Var.t() ? Long.valueOf(gq6Var.u()) : null);
                            n0(sb, 2, "name", fe6Var.c(gq6Var.v()));
                            n0(sb, 2, "string_value", gq6Var.x());
                            n0(sb, 2, "int_value", gq6Var.y() ? Long.valueOf(gq6Var.z()) : null);
                            n0(sb, 2, "double_value", gq6Var.A() ? Double.valueOf(gq6Var.B()) : null);
                            j0(2, sb);
                            sb.append("}\n");
                        }
                    }
                }
                os5<rl6> L = no6Var.L();
                if (L != null) {
                    for (rl6 rl6Var : L) {
                        if (rl6Var != null) {
                            j0(2, sb);
                            sb.append("audience_membership {\n");
                            if (rl6Var.t()) {
                                n0(sb, 2, "audience_id", Integer.valueOf(rl6Var.u()));
                            }
                            if (rl6Var.y()) {
                                n0(sb, 2, "new_audience", Boolean.valueOf(rl6Var.z()));
                            }
                            m0(sb, "current_data", rl6Var.v());
                            if (rl6Var.w()) {
                                m0(sb, "previous_data", rl6Var.x());
                            }
                            j0(2, sb);
                            sb.append("}\n");
                        }
                    }
                }
                List<an6> R1 = no6Var.R1();
                if (R1 != null) {
                    for (an6 an6Var : R1) {
                        if (an6Var != null) {
                            j0(2, sb);
                            sb.append("event {\n");
                            n0(sb, 2, "name", fe6Var.a(an6Var.y()));
                            if (an6Var.z()) {
                                n0(sb, 2, "timestamp_millis", Long.valueOf(an6Var.A()));
                            }
                            if (an6Var.F()) {
                                n0(sb, 2, "corrected_timestamp_millis", Long.valueOf(an6Var.G()));
                            }
                            if (an6Var.B()) {
                                n0(sb, 2, "previous_timestamp_millis", Long.valueOf(an6Var.C()));
                            }
                            if (an6Var.D()) {
                                n0(sb, 2, "count", Integer.valueOf(an6Var.E()));
                            }
                            if (an6Var.w() != 0) {
                                h0(sb, 2, (os5) an6Var.v());
                            }
                            j0(2, sb);
                            sb.append("}\n");
                        }
                    }
                }
                j0(1, sb);
                sb.append("}\n");
            }
        }
        sb.append("} // End-of-batch\n");
        return sb.toString();
    }

    public final String u0(ah6 ah6Var) {
        StringBuilder sb = new StringBuilder();
        sb.append("\nproperty_filter {\n");
        if (ah6Var.t()) {
            n0(sb, 0, "filter_id", Integer.valueOf(ah6Var.u()));
        }
        n0(sb, 0, "property_name", ((ui6) this.o).x.c(ah6Var.v()));
        String k0 = k0(ah6Var.x(), ah6Var.y(), ah6Var.A());
        if (!k0.isEmpty()) {
            n0(sb, 0, "filter_type", k0);
        }
        i0(sb, 1, ah6Var.w());
        sb.append("}\n");
        return sb.toString();
    }

    public final Parcelable v0(byte[] bArr, Parcelable.Creator creator) {
        Parcelable parcelable = null;
        if (bArr == null) {
            return null;
        }
        Parcel obtain = Parcel.obtain();
        try {
            try {
                obtain.unmarshall(bArr, 0, bArr.length);
                obtain.setDataPosition(0);
                parcelable = (Parcelable) creator.createFromParcel(obtain);
            } catch (q54 unused) {
                gf6 gf6Var = ((ui6) this.o).t;
                ui6.m(gf6Var);
                gf6Var.t.a("Failed to load parcelable from buffer");
            }
            return parcelable;
        } finally {
            obtain.recycle();
        }
    }

    public final List z0(ns5 ns5Var, List list) {
        int i;
        ui6 ui6Var = (ui6) this.o;
        ArrayList arrayList = new ArrayList(ns5Var);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Integer num = (Integer) it.next();
            if (num.intValue() < 0) {
                gf6 gf6Var = ui6Var.t;
                ui6.m(gf6Var);
                gf6Var.w.b(num, "Ignoring negative bit index to be cleared");
            } else {
                int intValue = num.intValue() / 64;
                if (intValue >= arrayList.size()) {
                    gf6 gf6Var2 = ui6Var.t;
                    ui6.m(gf6Var2);
                    gf6Var2.w.c("Ignoring bit index greater than bitSet size", num, Integer.valueOf(arrayList.size()));
                } else {
                    arrayList.set(intValue, Long.valueOf(((Long) arrayList.get(intValue)).longValue() & (~(1 << (num.intValue() % 64)))));
                }
            }
        }
        int size = arrayList.size();
        int size2 = arrayList.size() - 1;
        while (true) {
            int i2 = size2;
            i = size;
            size = i2;
            if (size < 0 || ((Long) arrayList.get(size)).longValue() != 0) {
                break;
            }
            size2 = size - 1;
        }
        return arrayList.subList(0, i);
    }

    @Override // defpackage.tw6
    public final void V() {
    }
}
