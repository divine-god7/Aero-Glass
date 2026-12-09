package defpackage;

import android.net.Uri;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Random;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class xw6 extends iw6 {
    public HashMap q;
    public String r;
    public final Random s;

    public xw6(xx6 xx6Var) {
        super(xx6Var);
        this.q = null;
        this.r = null;
        this.s = new Random();
    }

    public static final boolean W(String str) {
        String str2 = (String) xc6.t.a(null);
        if (!TextUtils.isEmpty(str2)) {
            for (String str3 : str2.split(",")) {
                if (str.equalsIgnoreCase(str3.trim())) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:49:0x0094, code lost:
    
        if (java.lang.Math.abs(r7.hashCode() % 100) < r9.K().t()) goto L28;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final defpackage.vw6 T(java.lang.String r14) {
        /*
            Method dump skipped, instructions count: 481
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xw6.T(java.lang.String):vw6");
    }

    public final boolean U(String str) {
        ui6 ui6Var = (ui6) this.o;
        G();
        String str2 = (String) xc6.u.a(null);
        if (TextUtils.isEmpty(str2)) {
            this.q = null;
            this.r = null;
            return false;
        }
        if (T(str).c == xe6.s) {
            if (!str2.equals(this.r)) {
                G();
                HashMap hashMap = new HashMap();
                for (String str3 : str2.split(",")) {
                    String[] split = str3.split(":");
                    if (split.length != 2) {
                        gf6 gf6Var = ui6Var.t;
                        ui6.m(gf6Var);
                        gf6Var.w.b(str3, "[sgtm] Invalid format in sgtmRealtimeAppsList");
                    } else {
                        String trim = split[0].trim();
                        if (!trim.isEmpty()) {
                            try {
                                int parseInt = Integer.parseInt(split[1].trim());
                                if (parseInt < 0 || parseInt > 100) {
                                    gf6 gf6Var2 = ui6Var.t;
                                    ui6.m(gf6Var2);
                                    gf6Var2.w.b(str3, "[sgtm] Percentage out of range in sgtmRealtimeAppsList");
                                } else {
                                    hashMap.put(trim, Integer.valueOf(parseInt));
                                }
                            } catch (NumberFormatException unused) {
                                gf6 gf6Var3 = ui6Var.t;
                                ui6.m(gf6Var3);
                                gf6Var3.w.b(trim, "[sgtm] Failed to parse realtime percentage for app");
                            }
                        }
                    }
                }
                this.q = hashMap;
                this.r = str2;
            }
            HashMap hashMap2 = this.q;
            if (hashMap2 != null) {
                Integer num = (Integer) hashMap2.get(str);
                if (num == null) {
                    num = (Integer) this.q.get("*");
                }
                if (num != null && this.s.nextInt(100) < num.intValue()) {
                    return true;
                }
            }
        }
        return false;
    }

    public final String V(String str) {
        ki6 ki6Var = this.p.o;
        xx6.V(ki6Var);
        ki6Var.G();
        ki6Var.X(str);
        String str2 = (String) ki6Var.A.get(str);
        if (TextUtils.isEmpty(str2)) {
            return (String) xc6.r.a(null);
        }
        Uri parse = Uri.parse((String) xc6.r.a(null));
        Uri.Builder buildUpon = parse.buildUpon();
        String authority = parse.getAuthority();
        StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(authority).length());
        sb.append(str2);
        sb.append('.');
        sb.append(authority);
        buildUpon.authority(sb.toString());
        return buildUpon.build().toString();
    }
}
