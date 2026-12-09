package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class q11 implements Comparable {
    public static final g70 p = new g70(16);
    public static final long q = u42.q(4611686018427387903L);
    public static final long r = u42.q(-4611686018427387903L);
    public final long o;

    public static final long a(long j, long j2) {
        long j3 = j2 / 1000000;
        long g = u42.g(j, j3);
        if (-4611686018426L > g || g >= 4611686018427L) {
            return u42.q(g);
        }
        long j4 = ((g * 1000000) + (j2 - (j3 * 1000000))) << 1;
        int i = r11.a;
        return j4;
    }

    public static final void b(StringBuilder sb, int i, int i2, int i3, String str, boolean z) {
        sb.append(i);
        if (i2 != 0) {
            sb.append('.');
            String E = ko4.E(i3, String.valueOf(i2));
            int i4 = -1;
            int length = E.length() - 1;
            if (length >= 0) {
                while (true) {
                    int i5 = length - 1;
                    if (E.charAt(length) != '0') {
                        i4 = length;
                        break;
                    } else if (i5 < 0) {
                        break;
                    } else {
                        length = i5;
                    }
                }
            }
            int i6 = i4 + 1;
            if (z || i6 >= 3) {
                sb.append((CharSequence) E, 0, ((i4 + 3) / 3) * 3);
            } else {
                sb.append((CharSequence) E, 0, i6);
            }
        }
        sb.append(str);
    }

    public static int c(long j, long j2) {
        long j3 = j ^ j2;
        if (j3 < 0 || (((int) j3) & 1) == 0) {
            return x92.q(j, j2);
        }
        int i = (((int) j) & 1) - (((int) j2) & 1);
        return j < 0 ? -i : i;
    }

    public static final boolean d(long j) {
        return j == q || j == r;
    }

    public static final long e(long j, long j2) {
        int i = ((int) j) & 1;
        if (i != (((int) j2) & 1)) {
            return i == 1 ? a(j >> 1, j2 >> 1) : a(j2 >> 1, j >> 1);
        }
        if (i == 0) {
            long j3 = (j >> 1) + (j2 >> 1);
            if (-4611686018426999999L > j3 || j3 >= 4611686018427000000L) {
                return u42.q(j3 / 1000000);
            }
            long j4 = j3 << 1;
            int i2 = r11.a;
            return j4;
        }
        long g = u42.g(j >> 1, j2 >> 1);
        if (g == 9223372036854759646L) {
            kp.q("Summing infinite durations of different signs yields an undefined result.");
            return 0L;
        }
        if (g == 4611686018427387903L || g == -4611686018427387903L) {
            return u42.q(g);
        }
        if (-4611686018426L > g || g >= 4611686018427L) {
            return u42.q(b33.z(g, -4611686018427387903L, 4611686018427387903L));
        }
        long j5 = (g * 1000000) << 1;
        int i3 = r11.a;
        return j5;
    }

    public static final long f(long j, s11 s11Var) {
        if (j == q) {
            return Long.MAX_VALUE;
        }
        if (j == r) {
            return Long.MIN_VALUE;
        }
        return s11Var.o.convert(j >> 1, ((((int) j) & 1) == 0 ? s11.NANOSECONDS : s11.MILLISECONDS).o);
    }

    public static final long g(long j) {
        long j2 = ((-(j >> 1)) << 1) + (((int) j) & 1);
        int i = r11.a;
        return j2;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return c(this.o, ((q11) obj).o);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof q11) {
            return this.o == ((q11) obj).o;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.o);
    }

    public final String toString() {
        int i;
        long j = this.o;
        if (j == 0) {
            return "0s";
        }
        if (j == q) {
            return "Infinity";
        }
        if (j == r) {
            return "-Infinity";
        }
        int i2 = 0;
        boolean z = j < 0;
        StringBuilder sb = new StringBuilder();
        if (z) {
            sb.append('-');
        }
        if (j < 0) {
            j = g(j);
        }
        long f = f(j, s11.DAYS);
        int f2 = d(j) ? 0 : (int) (f(j, s11.HOURS) % 24);
        int f3 = d(j) ? 0 : (int) (f(j, s11.MINUTES) % 60);
        int f4 = d(j) ? 0 : (int) (f(j, s11.SECONDS) % 60);
        if (d(j)) {
            i = 0;
        } else {
            i = (int) ((((int) j) & 1) == 1 ? ((j >> 1) % 1000) * 1000000 : (j >> 1) % 1000000000);
        }
        boolean z2 = f != 0;
        boolean z3 = f2 != 0;
        boolean z4 = f3 != 0;
        boolean z5 = (f4 == 0 && i == 0) ? false : true;
        if (z2) {
            sb.append(f);
            sb.append('d');
            i2 = 1;
        }
        if (z3 || (z2 && (z4 || z5))) {
            int i3 = i2 + 1;
            if (i2 > 0) {
                sb.append(' ');
            }
            sb.append(f2);
            sb.append('h');
            i2 = i3;
        }
        if (z4 || (z5 && (z3 || z2))) {
            int i4 = i2 + 1;
            if (i2 > 0) {
                sb.append(' ');
            }
            sb.append(f3);
            sb.append('m');
            i2 = i4;
        }
        if (z5) {
            int i5 = i2 + 1;
            if (i2 > 0) {
                sb.append(' ');
            }
            if (f4 != 0 || z2 || z3 || z4) {
                b(sb, f4, i, 9, "s", false);
            } else if (i >= 1000000) {
                b(sb, i / 1000000, i % 1000000, 6, "ms", false);
            } else if (i >= 1000) {
                b(sb, i / 1000, i % 1000, 3, "us", false);
            } else {
                sb.append(i);
                sb.append("ns");
            }
            i2 = i5;
        }
        if (z && i2 > 1) {
            sb.insert(1, '(').append(')');
        }
        return sb.toString();
    }
}
