package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public class fo4 implements ib6 {
    public final /* synthetic */ byte o;
    public int p;
    public final Object q;
    public Serializable r;
    public final Serializable s;
    public Object t;

    public fo4(String str) {
        this.o = (byte) 0;
        str.getClass();
        a9 a9Var = new a9((byte) 3);
        a9Var.c = new Object[8];
        int[] iArr = new int[8];
        for (int i = 0; i < 8; i++) {
            iArr[i] = -1;
        }
        a9Var.d = iArr;
        a9Var.b = -1;
        this.q = a9Var;
        this.t = new StringBuilder();
        this.s = str;
    }

    public static /* synthetic */ void l(fo4 fo4Var, String str, int i, int i2) {
        if ((i2 & 2) != 0) {
            i = fo4Var.p;
        }
        fo4Var.k(i, str, (i2 & 4) != 0 ? "" : "It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'");
        throw null;
    }

    public int a(CharSequence charSequence, int i) {
        int i2 = i + 4;
        if (i2 < charSequence.length()) {
            ((StringBuilder) this.t).append((char) (m(charSequence, i + 3) + (m(charSequence, i) << 12) + (m(charSequence, i + 1) << 8) + (m(charSequence, i + 2) << 4)));
            return i2;
        }
        this.p = i;
        if (i2 < charSequence.length()) {
            return a(charSequence, this.p);
        }
        l(this, "Unexpected EOF during unicode escape", 0, 6);
        throw null;
    }

    public boolean b() {
        int i = this.p;
        if (i == -1) {
            return false;
        }
        String str = (String) this.s;
        while (i < str.length()) {
            char charAt = str.charAt(i);
            if (charAt != ' ' && charAt != '\n' && charAt != '\r' && charAt != '\t') {
                this.p = i;
                return (charAt == ',' || charAt == ':' || charAt == ']' || charAt == '}') ? false : true;
            }
            i++;
        }
        this.p = i;
        return false;
    }

    /* JADX WARN: Not initialized variable reg: 1, insn: 0x0013: MONITOR_EXIT (r1 I:??[OBJECT, ARRAY]) A[Catch: all -> 0x000d, TRY_ENTER, TRY_LEAVE] (LINE:20), block:B:11:0x0013 */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @Override // defpackage.ib6
    public synchronized void c(String str, String str2) {
        Object obj;
        try {
            s(1, 0L, "param_dropped_count", str2);
        } catch (Throwable th) {
            throw th;
        }
    }

    public void d(int i, String str) {
        String str2 = (String) this.s;
        if (str2.length() - i < str.length()) {
            l(this, "Unexpected end of boolean literal", 0, 6);
            throw null;
        }
        int length = str.length();
        for (int i2 = 0; i2 < length; i2++) {
            if (str.charAt(i2) != (str2.charAt(i + i2) | ' ')) {
                l(this, "Expected valid boolean literal prefix, but had '" + j() + '\'', 0, 6);
                throw null;
            }
        }
        this.p = str.length() + i;
    }

    public String e() {
        String str;
        StringBuilder sb = (StringBuilder) this.t;
        String str2 = (String) this.s;
        g('\"');
        int i = this.p;
        int z = ko4.z(str2, '\"', i, 4);
        if (z == -1) {
            j();
            int i2 = this.p;
            l(this, ru3.o("Expected quotation mark '\"', but had '", (i2 == str2.length() || i2 < 0) ? "EOF" : String.valueOf(str2.charAt(i2)), "' instead"), i2, 4);
            throw null;
        }
        int i3 = i;
        while (i3 < z) {
            if (str2.charAt(i3) == '\\') {
                int i4 = this.p;
                char charAt = str2.charAt(i3);
                boolean z2 = false;
                while (charAt != '\"') {
                    if (charAt == '\\') {
                        sb.append((CharSequence) str2, i4, i3);
                        int o = o(i3 + 1);
                        if (o == -1) {
                            l(this, "Expected escape sequence to continue, got EOF", 0, 6);
                            throw null;
                        }
                        int i5 = o + 1;
                        char charAt2 = str2.charAt(o);
                        if (charAt2 == 'u') {
                            i5 = a(str2, i5);
                        } else {
                            char c = charAt2 < 'u' ? k50.a[charAt2] : (char) 0;
                            if (c == 0) {
                                l(this, "Invalid escaped char '" + charAt2 + '\'', 0, 6);
                                throw null;
                            }
                            sb.append(c);
                        }
                        i4 = o(i5);
                        if (i4 == -1) {
                            l(this, "Unexpected EOF", i4, 4);
                            throw null;
                        }
                    } else {
                        i3++;
                        if (i3 >= str2.length()) {
                            sb.append((CharSequence) str2, i4, i3);
                            i4 = o(i3);
                            if (i4 == -1) {
                                l(this, "Unexpected EOF", i4, 4);
                                throw null;
                            }
                        } else {
                            continue;
                            charAt = str2.charAt(i3);
                        }
                    }
                    i3 = i4;
                    z2 = true;
                    charAt = str2.charAt(i3);
                }
                if (z2) {
                    sb.append((CharSequence) str2, i4, i3);
                    String sb2 = sb.toString();
                    sb.setLength(0);
                    str = sb2;
                } else {
                    str = str2.subSequence(i4, i3).toString();
                }
                this.p = i3 + 1;
                return str;
            }
            i3++;
        }
        this.p = z + 1;
        return str2.substring(i, z);
    }

    public byte f() {
        String str = (String) this.s;
        int i = this.p;
        while (i != -1 && i < str.length()) {
            int i2 = i + 1;
            char charAt = str.charAt(i);
            if (charAt != ' ' && charAt != '\n' && charAt != '\r' && charAt != '\t') {
                this.p = i2;
                return uj6.a(charAt);
            }
            i = i2;
        }
        this.p = str.length();
        return (byte) 10;
    }

    public void g(char c) {
        int i = this.p;
        if (i == -1) {
            r(c);
            throw null;
        }
        String str = (String) this.s;
        while (i < str.length()) {
            int i2 = i + 1;
            char charAt = str.charAt(i);
            if (charAt != ' ' && charAt != '\n' && charAt != '\r' && charAt != '\t') {
                this.p = i2;
                if (charAt == c) {
                    return;
                }
                r(c);
                throw null;
            }
            i = i2;
        }
        this.p = -1;
        r(c);
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:101:0x0183, code lost:
    
        if (r10 == Long.MIN_VALUE) goto L109;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x0186, code lost:
    
        return -r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x0187, code lost:
    
        l(r24, "Numeric value overflow", 0, 6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x018b, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x015a, code lost:
    
        l(r24, "Can't convert " + r1 + " to Long", 0, 6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x0171, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x0172, code lost:
    
        l(r24, "Numeric value overflow", 0, 6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x0176, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x013c, code lost:
    
        if (r11 != true) goto L100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x013e, code lost:
    
        r3 = java.lang.Math.pow(10.0d, r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x0177, code lost:
    
        defpackage.g24.c();
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x017a, code lost:
    
        return r20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x017b, code lost:
    
        r10 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x018c, code lost:
    
        l(r24, "Expected numeric literal", 0, 6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x0191, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x0101, code lost:
    
        r5 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00e5, code lost:
    
        l(r24, "Unexpected symbol '" + r5 + "' in numeric literal", 0, 6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x00fc, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x00fd, code lost:
    
        if (r12 == r1) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x00ff, code lost:
    
        r5 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0102, code lost:
    
        if (r1 == r12) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0104, code lost:
    
        if (r14 == false) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0108, code lost:
    
        if (r1 == (r12 - 1)) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x010e, code lost:
    
        if (r3 == false) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0110, code lost:
    
        if (r5 == false) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0118, code lost:
    
        if (r2.charAt(r12) != '\"') goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x011a, code lost:
    
        r12 = r12 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x011d, code lost:
    
        l(r24, "Expected closing quotation mark", 0, 6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0123, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0124, code lost:
    
        l(r24, "EOF", 0, 6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0128, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x0129, code lost:
    
        r24.p = r12;
        r1 = r17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x012d, code lost:
    
        if (r13 == false) goto L102;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x012f, code lost:
    
        r1 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0132, code lost:
    
        if (r11 != false) goto L86;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x0134, code lost:
    
        r3 = java.lang.Math.pow(10.0d, -r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x0143, code lost:
    
        r1 = r1 * r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x0148, code lost:
    
        if (r1 > 9.223372036854776E18d) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x014e, code lost:
    
        if (r1 < (-9.223372036854776E18d)) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x0156, code lost:
    
        if (java.lang.Math.floor(r1) != r1) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x0158, code lost:
    
        r10 = (long) r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x017c, code lost:
    
        if (r14 == false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x017e, code lost:
    
        return r10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public long h() {
        /*
            Method dump skipped, instructions count: 409
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fo4.h():long");
    }

    public String i() {
        String str = (String) this.r;
        if (str == null) {
            return e();
        }
        str.getClass();
        this.r = null;
        return str;
    }

    public String j() {
        String str;
        StringBuilder sb = (StringBuilder) this.t;
        String str2 = (String) this.s;
        String str3 = (String) this.r;
        if (str3 != null) {
            str3.getClass();
            this.r = null;
            return str3;
        }
        int p = p();
        if (p >= str2.length() || p == -1) {
            l(this, "EOF", p, 4);
            throw null;
        }
        byte a = uj6.a(str2.charAt(p));
        if (a == 1) {
            return i();
        }
        if (a != 0) {
            l(this, "Expected beginning of the string, but got " + str2.charAt(p), 0, 6);
            throw null;
        }
        boolean z = false;
        while (uj6.a(str2.charAt(p)) == 0) {
            p++;
            if (p >= str2.length()) {
                sb.append((CharSequence) str2, this.p, p);
                int o = o(p);
                if (o == -1) {
                    this.p = p;
                    sb.append((CharSequence) str2, 0, 0);
                    String sb2 = sb.toString();
                    sb.setLength(0);
                    return sb2;
                }
                p = o;
                z = true;
            }
        }
        int i = this.p;
        if (z) {
            sb.append((CharSequence) str2, i, p);
            String sb3 = sb.toString();
            sb.setLength(0);
            str = sb3;
        } else {
            str = str2.subSequence(i, p).toString();
        }
        this.p = p;
        return str;
    }

    public void k(int i, String str, String str2) {
        str2.getClass();
        throw n17.a(str + " at path: " + ((a9) this.q).i() + (str2.length() == 0 ? "" : "\n".concat(str2)), (String) this.s, i);
    }

    public int m(CharSequence charSequence, int i) {
        char charAt = charSequence.charAt(i);
        if ('0' <= charAt && charAt < ':') {
            return charAt - '0';
        }
        if ('a' <= charAt && charAt < 'g') {
            return charAt - 'W';
        }
        if ('A' <= charAt && charAt < 'G') {
            return charAt - '7';
        }
        l(this, "Invalid toHexChar char '" + charAt + "' in unicode escape", 0, 6);
        throw null;
    }

    public byte n() {
        String str = (String) this.s;
        int i = this.p;
        while (true) {
            int o = o(i);
            if (o == -1) {
                this.p = o;
                return (byte) 10;
            }
            char charAt = str.charAt(o);
            if (charAt != '\t' && charAt != '\n' && charAt != '\r' && charAt != ' ') {
                this.p = o;
                return uj6.a(charAt);
            }
            i = o + 1;
        }
    }

    public int o(int i) {
        if (i < ((String) this.s).length()) {
            return i;
        }
        return -1;
    }

    public int p() {
        char charAt;
        int i = this.p;
        if (i == -1) {
            return i;
        }
        String str = (String) this.s;
        while (i < str.length() && ((charAt = str.charAt(i)) == ' ' || charAt == '\n' || charAt == '\r' || charAt == '\t')) {
            i++;
        }
        this.p = i;
        return i;
    }

    public boolean q() {
        int p = p();
        String str = (String) this.s;
        if (p >= str.length() || p == -1 || str.charAt(p) != ',') {
            return false;
        }
        this.p++;
        return true;
    }

    public void r(char c) {
        String str = (String) this.s;
        int i = this.p;
        if (i > 0 && c == '\"') {
            try {
                this.p = i - 1;
                String j = j();
                this.p = i;
                if (x92.j(j, "null")) {
                    k(this.p - 1, "Expected string literal but 'null' literal was found", "Use 'coerceInputValues = true' in 'Json {}' builder to coerce nulls if property has a default value.");
                    throw null;
                }
            } catch (Throwable th) {
                this.p = i;
                throw th;
            }
        }
        byte a = uj6.a(c);
        String str2 = a == 1 ? "quotation mark '\"'" : a == 2 ? "string escape sequence '\\'" : a == 4 ? "comma ','" : a == 5 ? "colon ':'" : a == 6 ? "start of the object '{'" : a == 7 ? "end of the object '}'" : a == 8 ? "start of the array '['" : a == 9 ? "end of the array ']'" : a == 10 ? "end of the input" : a == Byte.MAX_VALUE ? "invalid token" : "valid token";
        int i2 = this.p;
        int i3 = i2 - 1;
        l(this, ru3.p("Expected ", str2, ", but had '", (i2 == str.length() || i3 < 0) ? "EOF" : String.valueOf(str.charAt(i3)), "' instead"), i3, 4);
        throw null;
    }

    public synchronized void s(int i, long j, String str, String str2) {
        try {
            HashMap hashMap = (HashMap) this.r;
            Map map = (Map) hashMap.get(str);
            if (map == null) {
                map = new HashMap();
                hashMap.put(str, map);
            }
            if (str2 == null) {
                str2 = "";
            }
            Integer num = (Integer) map.get(str2);
            map.put(str2, Integer.valueOf(num == null ? i : num.intValue() + i));
            mr6 mr6Var = (mr6) this.q;
            if (((ui6) mr6Var.o).r.b0(null, xc6.k1) && j != 0) {
                HashMap hashMap2 = (HashMap) this.s;
                Map map2 = (Map) hashMap2.get(str);
                if (map2 == null) {
                    map2 = new HashMap();
                    hashMap2.put(str, map2);
                }
                Long l = (Long) map2.get(str2);
                if (l != null) {
                    j += l.longValue();
                }
                map2.put(str2, Long.valueOf(j));
            }
            int i2 = this.p + i;
            this.p = i2;
            qa6 qa6Var = (qa6) this.t;
            if (i2 >= 50) {
                if (qa6Var != null) {
                    qa6Var.d();
                }
                mr6Var.e().b0(new dw0((Object) this, (byte) 7));
                return;
            }
            byte b = 0;
            if (qa6Var == null) {
                qa6 qa6Var2 = new qa6(this, (mr6) this.q, b);
                this.t = qa6Var2;
                qa6Var = qa6Var2;
            }
            if (qa6Var.c()) {
                return;
            }
            qa6 qa6Var3 = (qa6) this.t;
            if (qa6Var3 == null) {
                qa6 qa6Var4 = new qa6(this, (mr6) this.q, b);
                this.t = qa6Var4;
                qa6Var3 = qa6Var4;
            }
            qa6Var3.b(5000L);
        } catch (Throwable th) {
            throw th;
        }
    }

    public void t() {
        ((mr6) this.q).G();
        synchronized (this) {
            try {
                qa6 qa6Var = (qa6) this.t;
                if (qa6Var != null) {
                    qa6Var.d();
                }
                HashMap hashMap = (HashMap) this.r;
                if (hashMap.isEmpty()) {
                    ((HashMap) this.s).clear();
                    return;
                }
                mr6 mr6Var = (mr6) this.q;
                boolean b0 = ((ui6) mr6Var.o).r.b0(null, xc6.k1);
                ArrayList arrayList = new ArrayList();
                for (Map.Entry entry : hashMap.entrySet()) {
                    String str = (String) entry.getKey();
                    Map map = b0 ? (Map) ((HashMap) this.s).get(str) : null;
                    for (Map.Entry entry2 : ((Map) entry.getValue()).entrySet()) {
                        String str2 = (String) entry2.getKey();
                        int intValue = ((Integer) entry2.getValue()).intValue();
                        if (b0) {
                            long j = 0;
                            if (map != null && map.containsKey(str2)) {
                                j = ((Long) map.get(str2)).longValue();
                            }
                            arrayList.add(new vw5(intValue, j, str, str2));
                        } else {
                            arrayList.add(new vw5(intValue, 0L, str, str2));
                        }
                    }
                }
                hashMap.clear();
                ((HashMap) this.s).clear();
                this.p = 0;
                ((ui6) mr6Var.o).o().k0(arrayList);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public String toString() {
        switch (this.o) {
            case u42.s /* 0 */:
                StringBuilder sb = new StringBuilder("JsonReader(source='");
                sb.append(this.s);
                sb.append("', currentPosition=");
                sb.append(this.p);
                sb.append(')');
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public fo4(mr6 mr6Var) {
        this.o = (byte) 1;
        this.r = new HashMap();
        this.s = new HashMap();
        this.p = 0;
        this.q = mr6Var;
    }
}
