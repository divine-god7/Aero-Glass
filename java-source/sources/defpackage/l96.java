package defpackage;

import android.content.SharedPreferences;
import android.text.TextUtils;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class l96 {
    public static final kz3 p;
    public final pz3 a;
    public final pz3 b;
    public final qh4 c;
    public final char[] d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;
    public final int i;
    public final String j;
    public final String k;
    public final String l;
    public final boolean m;
    public final boolean n;
    public final boolean o;

    static {
        n52 n52Var = t52.p;
        Object[] objArr = new Object[24];
        objArr[0] = "Version";
        objArr[1] = "GoogleConsent";
        objArr[2] = "VendorConsent";
        objArr[3] = "VendorLegitimateInterest";
        objArr[4] = "gdprApplies";
        objArr[5] = "EnableAdvertiserConsentMode";
        objArr[6] = "PolicyVersion";
        objArr[7] = "PurposeConsents";
        objArr[8] = "PurposeOneTreatment";
        objArr[9] = "Purpose1";
        objArr[10] = "Purpose3";
        objArr[11] = "Purpose4";
        System.arraycopy(new String[]{"Purpose7", "CmpSdkID", "PublisherCC", "PublisherRestrictions1", "PublisherRestrictions3", "PublisherRestrictions4", "PublisherRestrictions7", "AuthorizePurpose1", "AuthorizePurpose3", "AuthorizePurpose4", "AuthorizePurpose7", "PurposeDiagnostics"}, 0, objArr, 12, 12);
        l82.b(24, objArr);
        p = t52.l(24, objArr);
    }

    public l96(SharedPreferences sharedPreferences) {
        int i;
        int i2;
        int i3;
        int i4;
        uq5 uq5Var = uq5.p;
        i96 i96Var = i96.o;
        uq5 uq5Var2 = uq5.q;
        i96 i96Var2 = i96.p;
        pz3 b = pz3.b(7, new Object[]{uq5Var, i96Var, uq5Var2, i96Var2, uq5.r, i96Var, uq5.s, i96Var, uq5.t, i96Var2, uq5.u, i96Var2, uq5.v, i96Var2}, null);
        int i5 = v52.q;
        qh4 qh4Var = new qh4("CH");
        this.d = new char[5];
        this.a = b;
        this.c = qh4Var;
        this.o = sharedPreferences.contains("IABTCF_TCString");
        int i6 = -1;
        try {
            i = sharedPreferences.getInt("IABTCF_CmpSdkID", -1);
        } catch (ClassCastException unused) {
            i = -1;
        }
        this.e = i;
        try {
            i2 = sharedPreferences.getInt("IABTCF_PolicyVersion", -1);
        } catch (ClassCastException unused2) {
            i2 = -1;
        }
        this.h = i2;
        try {
            i3 = sharedPreferences.getInt("IABTCF_gdprApplies", -1);
        } catch (ClassCastException unused3) {
            i3 = -1;
        }
        this.g = i3;
        try {
            i4 = sharedPreferences.getInt("IABTCF_PurposeOneTreatment", -1);
        } catch (ClassCastException unused4) {
            i4 = -1;
        }
        this.i = i4;
        try {
            i6 = sharedPreferences.getInt("IABTCF_EnableAdvertiserConsentMode", -1);
        } catch (ClassCastException unused5) {
        }
        this.f = i6;
        this.j = b(sharedPreferences, "IABTCF_PublisherCC");
        a9 a9Var = new a9(4);
        z45 it = new nz3(b, new oz3(b.p, 0, b.q)).iterator();
        while (true) {
            n52 n52Var = (n52) it;
            if (!n52Var.hasNext()) {
                break;
            }
            uq5 uq5Var3 = (uq5) n52Var.next();
            int zza = uq5Var3.zza();
            StringBuilder sb = new StringBuilder(String.valueOf(zza).length() + 28);
            sb.append("IABTCF_PublisherRestrictions");
            sb.append(zza);
            String b2 = b(sharedPreferences, sb.toString());
            boolean isEmpty = TextUtils.isEmpty(b2);
            vq5 vq5Var = vq5.s;
            if (!isEmpty && b2.length() >= 755) {
                int digit = Character.digit(b2.charAt(754), 10);
                vq5 vq5Var2 = vq5.p;
                if (digit < 0 || digit > vq5.values().length || digit == 0) {
                    vq5Var = vq5Var2;
                } else if (digit == 1) {
                    vq5Var = vq5.q;
                } else if (digit == 2) {
                    vq5Var = vq5.r;
                }
            }
            a9Var.k(uq5Var3, vq5Var);
        }
        this.b = a9Var.g(true);
        this.k = b(sharedPreferences, "IABTCF_PurposeConsents");
        String b3 = b(sharedPreferences, "IABTCF_VendorConsents");
        if (TextUtils.isEmpty(b3) || b3.length() < 755) {
            this.m = false;
        } else {
            this.m = b3.charAt(754) == '1';
        }
        this.l = b(sharedPreferences, "IABTCF_PurposeLegitimateInterests");
        String b4 = b(sharedPreferences, "IABTCF_VendorLegitimateInterests");
        if (TextUtils.isEmpty(b4) || b4.length() < 755) {
            this.n = false;
        } else {
            this.n = b4.charAt(754) == '1';
        }
        this.d[0] = '2';
    }

    public static String b(SharedPreferences sharedPreferences, String str) {
        try {
            return sharedPreferences.getString(str, "");
        } catch (ClassCastException unused) {
            return "";
        }
    }

    public static final int g(uq5 uq5Var) {
        if (uq5Var == uq5.p) {
            return 1;
        }
        if (uq5Var == uq5.r) {
            return 2;
        }
        if (uq5Var == uq5.s) {
            return 3;
        }
        return uq5Var == uq5.t ? 4 : -1;
    }

    public final boolean a(uq5 uq5Var) {
        i96 i96Var;
        char c;
        int g = g(uq5Var);
        char[] cArr = this.d;
        if (g > 0 && (this.g != 1 || this.f != 1)) {
            cArr[g] = '2';
        }
        if (f(uq5Var) == vq5.p) {
            c = '3';
        } else {
            if (uq5Var == uq5.p && this.i == 1) {
                if (this.c.r.equals(this.j)) {
                    if (g > 0 && cArr[g] != '2') {
                        cArr[g] = '1';
                    }
                    return true;
                }
            }
            pz3 pz3Var = this.a;
            if (pz3Var.containsKey(uq5Var) && (i96Var = (i96) pz3Var.get(uq5Var)) != null) {
                int ordinal = i96Var.ordinal();
                vq5 vq5Var = vq5.r;
                if (ordinal != 0) {
                    vq5 vq5Var2 = vq5.q;
                    if (ordinal != 1) {
                        if (ordinal == 2) {
                            return f(uq5Var) == vq5Var ? e(uq5Var) : d(uq5Var);
                        }
                        if (ordinal == 3) {
                            return f(uq5Var) == vq5Var2 ? d(uq5Var) : e(uq5Var);
                        }
                    } else if (f(uq5Var) != vq5Var2) {
                        return e(uq5Var);
                    }
                } else if (f(uq5Var) != vq5Var) {
                    return d(uq5Var);
                }
                c = '8';
            }
            c = '0';
        }
        if (g <= 0 || cArr[g] == '2') {
            return false;
        }
        cArr[g] = c;
        return false;
    }

    public final String c(uq5 uq5Var) {
        String str = this.k;
        String str2 = "0";
        String valueOf = (TextUtils.isEmpty(str) || str.length() < uq5Var.zza()) ? "0" : String.valueOf(str.charAt(uq5Var.zza() - 1));
        String str3 = this.l;
        if (!TextUtils.isEmpty(str3) && str3.length() >= uq5Var.zza()) {
            str2 = String.valueOf(str3.charAt(uq5Var.zza() - 1));
        }
        return String.valueOf(valueOf).concat(String.valueOf(str2));
    }

    public final boolean d(uq5 uq5Var) {
        char c;
        int g = g(uq5Var);
        char[] cArr = this.d;
        if (this.m) {
            String str = this.k;
            if (str.length() >= uq5Var.zza()) {
                char charAt = str.charAt(uq5Var.zza() - 1);
                boolean z = charAt == '1';
                if (g > 0 && cArr[g] != '2') {
                    cArr[g] = charAt != '1' ? '6' : '1';
                }
                return z;
            }
            c = '0';
        } else {
            c = '4';
        }
        if (g > 0 && cArr[g] != '2') {
            cArr[g] = c;
        }
        return false;
    }

    public final boolean e(uq5 uq5Var) {
        char c;
        int g = g(uq5Var);
        char[] cArr = this.d;
        if (this.n) {
            String str = this.l;
            if (str.length() >= uq5Var.zza()) {
                char charAt = str.charAt(uq5Var.zza() - 1);
                boolean z = charAt == '1';
                if (g > 0 && cArr[g] != '2') {
                    cArr[g] = charAt != '1' ? '7' : '1';
                }
                return z;
            }
            c = '0';
        } else {
            c = '5';
        }
        if (g > 0 && cArr[g] != '2') {
            cArr[g] = c;
        }
        return false;
    }

    public final vq5 f(uq5 uq5Var) {
        Object obj = this.b.get(uq5Var);
        if (obj == null) {
            obj = vq5.s;
        }
        return (vq5) obj;
    }
}
