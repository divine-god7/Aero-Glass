package defpackage;

import android.os.Bundle;
import java.util.EnumMap;
import java.util.Objects;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class q86 {
    public static final q86 f = new q86((Boolean) null, 100, (Boolean) null, (String) null);
    public final int a;
    public final String b;
    public final Boolean c;
    public final String d;
    public final EnumMap e;

    public q86(Boolean bool, int i, Boolean bool2, String str) {
        EnumMap enumMap = new EnumMap(z86.class);
        this.e = enumMap;
        c96 c96Var = c96.c;
        enumMap.put((EnumMap) z86.r, (z86) (bool == null ? t86.p : bool.booleanValue() ? t86.s : t86.r));
        this.a = i;
        this.b = e();
        this.c = bool2;
        this.d = str;
    }

    public static q86 b(String str) {
        if (str == null || str.length() <= 0) {
            return f;
        }
        String[] split = str.split(":");
        int parseInt = Integer.parseInt(split[0]);
        EnumMap enumMap = new EnumMap(z86.class);
        z86[] z86VarArr = w86.DMA.o;
        int length = z86VarArr.length;
        int i = 1;
        int i2 = 0;
        while (i2 < length) {
            enumMap.put((EnumMap) z86VarArr[i2], (z86) c96.e(split[i].charAt(0)));
            i2++;
            i++;
        }
        return new q86(enumMap, parseInt, (Boolean) null, (String) null);
    }

    public static q86 c(int i, Bundle bundle) {
        if (bundle == null) {
            return new q86((Boolean) null, i, (Boolean) null, (String) null);
        }
        EnumMap enumMap = new EnumMap(z86.class);
        for (z86 z86Var : w86.DMA.o) {
            enumMap.put((EnumMap) z86Var, (z86) c96.d(bundle.getString(z86Var.o)));
        }
        return new q86(enumMap, i, bundle.containsKey("is_dma_region") ? Boolean.valueOf(bundle.getString("is_dma_region")) : null, bundle.getString("cps_display_str"));
    }

    public static Boolean d(Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        int ordinal = c96.d(bundle.getString("ad_personalization")).ordinal();
        if (ordinal == 2) {
            return Boolean.FALSE;
        }
        if (ordinal != 3) {
            return null;
        }
        return Boolean.TRUE;
    }

    public final t86 a() {
        t86 t86Var = (t86) this.e.get(z86.r);
        return t86Var == null ? t86.p : t86Var;
    }

    public final String e() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.a);
        for (z86 z86Var : w86.DMA.o) {
            sb.append(':');
            sb.append(c96.h((t86) this.e.get(z86Var)));
        }
        return sb.toString();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof q86)) {
            return false;
        }
        q86 q86Var = (q86) obj;
        if (this.b.equalsIgnoreCase(q86Var.b) && Objects.equals(this.c, q86Var.c)) {
            return Objects.equals(this.d, q86Var.d);
        }
        return false;
    }

    public final int hashCode() {
        Boolean bool = this.c;
        int i = bool == null ? 3 : true != bool.booleanValue() ? 13 : 7;
        String str = this.d;
        return ((str == null ? 17 : str.hashCode()) * 137) + this.b.hashCode() + (i * 29);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("source=");
        sb.append(c96.a(this.a));
        for (z86 z86Var : w86.DMA.o) {
            sb.append(',');
            sb.append(z86Var.o);
            sb.append('=');
            t86 t86Var = (t86) this.e.get(z86Var);
            if (t86Var == null) {
                sb.append("uninitialized");
            } else {
                int ordinal = t86Var.ordinal();
                if (ordinal == 0) {
                    sb.append("uninitialized");
                } else if (ordinal == 1) {
                    sb.append("eu_consent_policy");
                } else if (ordinal == 2) {
                    sb.append("denied");
                } else if (ordinal == 3) {
                    sb.append("granted");
                }
            }
        }
        Boolean bool = this.c;
        if (bool != null) {
            sb.append(",isDmaRegion=");
            sb.append(bool);
        }
        String str = this.d;
        if (str != null) {
            sb.append(",cpsDisplayStr=");
            sb.append(str);
        }
        return sb.toString();
    }

    public q86(EnumMap enumMap, int i, Boolean bool, String str) {
        EnumMap enumMap2 = new EnumMap(z86.class);
        this.e = enumMap2;
        enumMap2.putAll(enumMap);
        this.a = i;
        this.b = e();
        this.c = bool;
        this.d = str;
    }
}
