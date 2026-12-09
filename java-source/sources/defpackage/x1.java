package defpackage;

import java.text.BreakIterator;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class x1 extends w1 {
    public static x1 e;
    public static x1 f;
    public static x1 g;
    public static final u14 h = u14.p;
    public static final u14 i = u14.o;
    public final /* synthetic */ byte c;
    public Object d;

    @Override // defpackage.w1
    public final int[] a(int i2) {
        int i3;
        switch (this.c) {
            case u42.s /* 0 */:
                int length = c().length();
                if (length <= 0 || i2 >= length) {
                    return null;
                }
                if (i2 < 0) {
                    i2 = 0;
                }
                do {
                    BreakIterator breakIterator = (BreakIterator) this.d;
                    if (breakIterator == null) {
                        x92.g0("impl");
                        throw null;
                    }
                    boolean isBoundary = breakIterator.isBoundary(i2);
                    BreakIterator breakIterator2 = (BreakIterator) this.d;
                    if (isBoundary) {
                        if (breakIterator2 == null) {
                            x92.g0("impl");
                            throw null;
                        }
                        int following = breakIterator2.following(i2);
                        if (following == -1) {
                            return null;
                        }
                        return b(i2, following);
                    }
                    if (breakIterator2 == null) {
                        x92.g0("impl");
                        throw null;
                    }
                    i2 = breakIterator2.following(i2);
                } while (i2 != -1);
                return null;
            case 1:
                if (c().length() <= 0 || i2 >= c().length()) {
                    return null;
                }
                if (i2 < 0) {
                    i2 = 0;
                }
                while (!i(i2) && (!i(i2) || (i2 != 0 && i(i2 - 1)))) {
                    BreakIterator breakIterator3 = (BreakIterator) this.d;
                    if (breakIterator3 == null) {
                        x92.g0("impl");
                        throw null;
                    }
                    i2 = breakIterator3.following(i2);
                    if (i2 == -1) {
                        return null;
                    }
                }
                BreakIterator breakIterator4 = (BreakIterator) this.d;
                if (breakIterator4 == null) {
                    x92.g0("impl");
                    throw null;
                }
                int following2 = breakIterator4.following(i2);
                if (following2 == -1 || !h(following2)) {
                    return null;
                }
                return b(i2, following2);
            default:
                if (c().length() <= 0 || i2 >= c().length()) {
                    return null;
                }
                qv4 qv4Var = (qv4) this.d;
                u14 u14Var = h;
                if (i2 < 0) {
                    if (qv4Var == null) {
                        x92.g0("layoutResult");
                        throw null;
                    }
                    i3 = qv4Var.b.d(0);
                } else {
                    if (qv4Var == null) {
                        x92.g0("layoutResult");
                        throw null;
                    }
                    int d = qv4Var.b.d(i2);
                    i3 = f(d, u14Var) == i2 ? d : d + 1;
                }
                qv4 qv4Var2 = (qv4) this.d;
                if (qv4Var2 == null) {
                    x92.g0("layoutResult");
                    throw null;
                }
                if (i3 >= qv4Var2.b.f) {
                    return null;
                }
                return b(f(i3, u14Var), f(i3, i) + 1);
        }
    }

    @Override // defpackage.w1
    public void d(String str) {
        switch (this.c) {
            case u42.s /* 0 */:
                this.a = str;
                BreakIterator breakIterator = (BreakIterator) this.d;
                if (breakIterator != null) {
                    breakIterator.setText(str);
                    return;
                } else {
                    x92.g0("impl");
                    throw null;
                }
            case 1:
                this.a = str;
                BreakIterator breakIterator2 = (BreakIterator) this.d;
                if (breakIterator2 != null) {
                    breakIterator2.setText(str);
                    return;
                } else {
                    x92.g0("impl");
                    throw null;
                }
            default:
                super.d(str);
                return;
        }
    }

    @Override // defpackage.w1
    public final int[] e(int i2) {
        int i3;
        switch (this.c) {
            case u42.s /* 0 */:
                int length = c().length();
                if (length <= 0 || i2 <= 0) {
                    return null;
                }
                if (i2 > length) {
                    i2 = length;
                }
                do {
                    BreakIterator breakIterator = (BreakIterator) this.d;
                    if (breakIterator == null) {
                        x92.g0("impl");
                        throw null;
                    }
                    boolean isBoundary = breakIterator.isBoundary(i2);
                    BreakIterator breakIterator2 = (BreakIterator) this.d;
                    if (isBoundary) {
                        if (breakIterator2 == null) {
                            x92.g0("impl");
                            throw null;
                        }
                        int preceding = breakIterator2.preceding(i2);
                        if (preceding == -1) {
                            return null;
                        }
                        return b(preceding, i2);
                    }
                    if (breakIterator2 == null) {
                        x92.g0("impl");
                        throw null;
                    }
                    i2 = breakIterator2.preceding(i2);
                } while (i2 != -1);
                return null;
            case 1:
                int length2 = c().length();
                if (length2 <= 0 || i2 <= 0) {
                    return null;
                }
                if (i2 > length2) {
                    i2 = length2;
                }
                while (i2 > 0 && !i(i2 - 1) && !h(i2)) {
                    BreakIterator breakIterator3 = (BreakIterator) this.d;
                    if (breakIterator3 == null) {
                        x92.g0("impl");
                        throw null;
                    }
                    i2 = breakIterator3.preceding(i2);
                    if (i2 == -1) {
                        return null;
                    }
                }
                BreakIterator breakIterator4 = (BreakIterator) this.d;
                if (breakIterator4 == null) {
                    x92.g0("impl");
                    throw null;
                }
                int preceding2 = breakIterator4.preceding(i2);
                if (preceding2 == -1 || !i(preceding2)) {
                    return null;
                }
                if (preceding2 == 0 || !i(preceding2 - 1)) {
                    return b(preceding2, i2);
                }
                return null;
            default:
                if (c().length() <= 0 || i2 <= 0) {
                    return null;
                }
                int length3 = c().length();
                qv4 qv4Var = (qv4) this.d;
                u14 u14Var = i;
                if (i2 > length3) {
                    if (qv4Var == null) {
                        x92.g0("layoutResult");
                        throw null;
                    }
                    i3 = qv4Var.b.d(c().length());
                } else {
                    if (qv4Var == null) {
                        x92.g0("layoutResult");
                        throw null;
                    }
                    int d = qv4Var.b.d(i2);
                    i3 = f(d, u14Var) + 1 == i2 ? d : d - 1;
                }
                if (i3 < 0) {
                    return null;
                }
                return b(f(i3, h), f(i3, u14Var) + 1);
        }
    }

    public int f(int i2, u14 u14Var) {
        qv4 qv4Var = (qv4) this.d;
        if (qv4Var == null) {
            x92.g0("layoutResult");
            throw null;
        }
        int h2 = qv4Var.h(i2);
        qv4 qv4Var2 = (qv4) this.d;
        if (qv4Var2 == null) {
            x92.g0("layoutResult");
            throw null;
        }
        u14 i3 = qv4Var2.i(h2);
        qv4 qv4Var3 = (qv4) this.d;
        if (u14Var != i3) {
            if (qv4Var3 != null) {
                return qv4Var3.h(i2);
            }
            x92.g0("layoutResult");
            throw null;
        }
        if (qv4Var3 != null) {
            return qv4Var3.b.c(i2, false) - 1;
        }
        x92.g0("layoutResult");
        throw null;
    }

    public void g(String str, qv4 qv4Var) {
        this.a = str;
        this.d = qv4Var;
    }

    public boolean h(int i2) {
        if (i2 <= 0 || !i(i2 - 1)) {
            return false;
        }
        return i2 == c().length() || !i(i2);
    }

    public boolean i(int i2) {
        if (i2 < 0 || i2 >= c().length()) {
            return false;
        }
        return Character.isLetterOrDigit(c().codePointAt(i2));
    }
}
