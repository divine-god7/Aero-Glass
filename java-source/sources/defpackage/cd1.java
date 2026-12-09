package defpackage;

import android.content.pm.ShortcutInfo;
import android.media.MediaCodecInfo;
import java.io.File;
import java.util.Comparator;
import java.util.Locale;
import java.util.Map;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class cd1 implements Comparator {
    public static final cd1 p = new cd1(0);
    public static final cd1 q = new cd1(1);
    public static final cd1 r = new cd1(2);
    public static final cd1 s = new cd1(3);
    public static final /* synthetic */ cd1 t = new cd1(4);
    public final /* synthetic */ byte o;

    public /* synthetic */ cd1(byte b) {
        this.o = b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.lang.Object, java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r4v9, types: [java.lang.Object, java.lang.Object[]] */
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.o) {
            case u42.s /* 0 */:
                zc1 zc1Var = (zc1) obj;
                zc1 zc1Var2 = (zc1) obj2;
                if (dy6.f(zc1Var) && dy6.f(zc1Var2)) {
                    gl2 X = x92.X(zc1Var);
                    gl2 X2 = x92.X(zc1Var2);
                    if (!x92.j(X, X2)) {
                        gl2[] gl2VarArr = new gl2[16];
                        int i = 0;
                        while (X != null) {
                            int i2 = i + 1;
                            if (gl2VarArr.length < i2) {
                                int length = gl2VarArr.length;
                                ?? r4 = new Object[Math.max(i2, length * 2)];
                                System.arraycopy(gl2VarArr, 0, r4, 0, length);
                                gl2VarArr = r4;
                            }
                            if (i != 0) {
                                System.arraycopy(gl2VarArr, 0, gl2VarArr, 0 + 1, i + 0);
                            }
                            gl2VarArr[0] = X;
                            i++;
                            X = X.u();
                        }
                        gl2[] gl2VarArr2 = new gl2[16];
                        int i3 = 0;
                        while (X2 != null) {
                            int i4 = i3 + 1;
                            if (gl2VarArr2.length < i4) {
                                int length2 = gl2VarArr2.length;
                                ?? r42 = new Object[Math.max(i4, length2 * 2)];
                                System.arraycopy(gl2VarArr2, 0, r42, 0, length2);
                                gl2VarArr2 = r42;
                            }
                            if (i3 != 0) {
                                System.arraycopy(gl2VarArr2, 0, gl2VarArr2, 0 + 1, i3 + 0);
                            }
                            gl2VarArr2[0] = X2;
                            i3++;
                            X2 = X2.u();
                        }
                        int min = Math.min(i - 1, i3 - 1);
                        if (min >= 0) {
                            int i5 = 0;
                            while (x92.j(gl2VarArr[i5], gl2VarArr2[i5])) {
                                if (i5 != min) {
                                    i5++;
                                }
                            }
                            return x92.p(gl2VarArr[i5].v(), gl2VarArr2[i5].v());
                        }
                        kp.w("Could not find a common ancestor between the two FocusModifiers.");
                    }
                } else {
                    if (dy6.f(zc1Var)) {
                        return -1;
                    }
                    if (dy6.f(zc1Var2)) {
                        return 1;
                    }
                }
                return 0;
            case 1:
                vy3 h = ((ya4) obj).h();
                vy3 h2 = ((ya4) obj2).h();
                int compare = Float.compare(h.a, h2.a);
                if (compare != 0) {
                    return compare;
                }
                int compare2 = Float.compare(h.b, h2.b);
                if (compare2 != 0) {
                    return compare2;
                }
                int compare3 = Float.compare(h.d, h2.d);
                return compare3 != 0 ? compare3 : Float.compare(h.c, h2.c);
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                vy3 h3 = ((ya4) obj).h();
                vy3 h4 = ((ya4) obj2).h();
                int compare4 = Float.compare(h4.c, h3.c);
                if (compare4 != 0) {
                    return compare4;
                }
                int compare5 = Float.compare(h3.b, h4.b);
                if (compare5 != 0) {
                    return compare5;
                }
                int compare6 = Float.compare(h3.d, h4.d);
                return compare6 != 0 ? compare6 : Float.compare(h4.a, h3.a);
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                dm3 dm3Var = (dm3) obj;
                dm3 dm3Var2 = (dm3) obj2;
                int compare7 = Float.compare(((vy3) dm3Var.o).b, ((vy3) dm3Var2.o).b);
                return compare7 != 0 ? compare7 : Float.compare(((vy3) dm3Var.o).d, ((vy3) dm3Var2.o).d);
            case su3.LONG_FIELD_NUMBER /* 4 */:
                j61 j61Var = (j61) obj;
                j61 j61Var2 = (j61) obj2;
                return !j61Var.o.equals(j61Var2.o) ? j61Var.o.compareTo(j61Var2.o) : (j61Var.b() > j61Var2.b() ? 1 : (j61Var.b() == j61Var2.b() ? 0 : -1));
            case 5:
                return Integer.valueOf(((ShortcutInfo) obj).getRank()).compareTo(Integer.valueOf(((ShortcutInfo) obj2).getRank()));
            case 6:
                String str = ((u32) obj).b;
                Locale locale = Locale.ROOT;
                String lowerCase = str.toLowerCase(locale);
                lowerCase.getClass();
                String lowerCase2 = ((u32) obj2).b.toLowerCase(locale);
                lowerCase2.getClass();
                return lowerCase.compareTo(lowerCase2);
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                return or4.l((Long) ((Map.Entry) obj2).getValue(), (Long) ((Map.Entry) obj).getValue());
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                return Integer.valueOf(((qg) obj).b).compareTo(Integer.valueOf(((qg) obj2).b));
            case 9:
                return Integer.valueOf(((qg) obj).b).compareTo(Integer.valueOf(((qg) obj2).b));
            case 10:
                return Integer.valueOf(!((ShortcutInfo) obj).isDeclaredInManifest() ? 1 : 0).compareTo(Integer.valueOf(!((ShortcutInfo) obj2).isDeclaredInManifest() ? 1 : 0));
            case 11:
                return Boolean.valueOf(((Map.Entry) obj).getKey() == null).compareTo(Boolean.valueOf(((Map.Entry) obj2).getKey() == null));
            case w17.c /* 12 */:
                String str2 = ((bk) obj).b;
                Locale locale2 = Locale.ROOT;
                String lowerCase3 = str2.toLowerCase(locale2);
                lowerCase3.getClass();
                String lowerCase4 = ((bk) obj2).b.toLowerCase(locale2);
                lowerCase4.getClass();
                return lowerCase3.compareTo(lowerCase4);
            case 13:
                return Long.valueOf(((bk) obj2).g).compareTo(Long.valueOf(((bk) obj).g));
            case 14:
                String str3 = ((bk) obj).b;
                Locale locale3 = Locale.ROOT;
                String lowerCase5 = str3.toLowerCase(locale3);
                lowerCase5.getClass();
                String lowerCase6 = ((bk) obj2).b.toLowerCase(locale3);
                lowerCase6.getClass();
                return lowerCase5.compareTo(lowerCase6);
            case ho4.e /* 15 */:
                return or4.l((Comparable) ((Map.Entry) obj2).getValue(), (Comparable) ((Map.Entry) obj).getValue());
            case 16:
                return ((on) obj2).b.a.compareTo(((on) obj).b.a);
            case 17:
                return or4.l(((File) obj).getName(), ((File) obj2).getName());
            case 18:
                return Long.valueOf(((cv2) obj2).f).compareTo(Long.valueOf(((cv2) obj).f));
            case 19:
                return Boolean.valueOf(x92.j((String) obj, "#")).compareTo(Boolean.valueOf(x92.j((String) obj2, "#")));
            case 20:
                return or4.l((Integer) ((Map.Entry) obj2).getValue(), (Integer) ((Map.Entry) obj).getValue());
            case 21:
                return Boolean.valueOf(((g4) obj2).b).compareTo(Boolean.valueOf(((g4) obj).b));
            case 22:
                return Boolean.valueOf(((g4) obj).b).compareTo(Boolean.valueOf(((g4) obj2).b));
            case 23:
                return Long.valueOf(((Number) ((dm3) obj).p).longValue()).compareTo(Long.valueOf(((Number) ((dm3) obj2).p).longValue()));
            case 24:
                return Long.valueOf(((lt2) obj).b).compareTo(Long.valueOf(((lt2) obj2).b));
            case 25:
                return Boolean.valueOf(((MediaCodecInfo) obj).isSoftwareOnly()).compareTo(Boolean.valueOf(((MediaCodecInfo) obj2).isSoftwareOnly()));
            case 26:
                return or4.l((Integer) ((Map.Entry) obj).getKey(), (Integer) ((Map.Entry) obj2).getKey());
            case 27:
                return or4.l((Integer) ((Map.Entry) obj).getKey(), (Integer) ((Map.Entry) obj2).getKey());
            case 28:
                return or4.l(((pr4) obj).a, ((pr4) obj2).a);
            default:
                return or4.l(((rr4) obj).a, ((rr4) obj2).a);
        }
    }
}
