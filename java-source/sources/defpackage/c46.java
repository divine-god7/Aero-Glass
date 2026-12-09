package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class c46 {
    public static final ki0 a;
    public static ki0 b;

    static {
        Object obj = null;
        a = new ki0(obj, obj, obj, (byte) 14);
    }

    public static final da4 a(h77 h77Var, nz nzVar) {
        pk0 c = h77Var.c();
        eh1 eh1Var = (eh1) h77Var.d;
        boolean z = c == pk0.o;
        return new da4(b(eh1Var, z, true, nzVar), b(eh1Var, z, false, nzVar), z);
    }

    public static final ca4 b(eh1 eh1Var, boolean z, boolean z2, nz nzVar) {
        long j;
        long f = nzVar.f(eh1Var, z2 ? eh1Var.b : eh1Var.c);
        if (z ^ z2) {
            int i = aw4.c;
            j = f >> 32;
        } else {
            int i2 = aw4.c;
            j = 4294967295L & f;
        }
        return eh1Var.a((int) j);
    }

    public static final ca4 c(ca4 ca4Var, eh1 eh1Var, int i) {
        return new ca4(((qv4) eh1Var.e).a(i), i, ca4Var.c);
    }

    public static final ca4 d(final h77 h77Var, final eh1 eh1Var, ca4 ca4Var) {
        int i = eh1Var.c;
        int i2 = eh1Var.b;
        boolean z = h77Var.b;
        final int i3 = z ? i2 : i;
        qv4 qv4Var = (qv4) eh1Var.e;
        int i4 = eh1Var.d;
        nl0 nl0Var = new nl0((Object) eh1Var, i3, (byte) 3);
        kp2 kp2Var = kp2.p;
        final yl2 K = e44.K(kp2Var, nl0Var);
        final int i5 = z ? i : i2;
        yl2 K2 = e44.K(kp2Var, new zf1() { // from class: ea4
            @Override // defpackage.zf1
            public final Object a() {
                eh1 eh1Var2 = eh1.this;
                qv4 qv4Var2 = (qv4) eh1Var2.e;
                int intValue = ((Number) K.getValue()).intValue();
                h77 h77Var2 = h77Var;
                boolean z2 = h77Var2.b;
                boolean z3 = h77Var2.c() == pk0.o;
                int i6 = i3;
                long k = qv4Var2.k(i6);
                r63 r63Var = qv4Var2.b;
                int i7 = aw4.c;
                int i8 = (int) (k >> 32);
                int d = r63Var.d(i8);
                int i9 = r63Var.f;
                if (d != intValue) {
                    i8 = intValue >= i9 ? qv4Var2.h(i9 - 1) : qv4Var2.h(intValue);
                }
                int i10 = (int) (k & 4294967295L);
                if (r63Var.d(i10) != intValue) {
                    i10 = intValue >= i9 ? r63Var.c(i9 - 1, false) : r63Var.c(intValue, false);
                }
                int i11 = i5;
                if (i8 == i11) {
                    return eh1Var2.a(i10);
                }
                if (i10 == i11) {
                    return eh1Var2.a(i8);
                }
                if (!(z2 ^ z3) ? i6 >= i8 : i6 > i10) {
                    i8 = i10;
                }
                return eh1Var2.a(i8);
            }
        });
        if (1 != ca4Var.c) {
            return (ca4) K2.getValue();
        }
        if (i3 == i4) {
            return ca4Var;
        }
        if (((Number) K.getValue()).intValue() != qv4Var.b.d(i4)) {
            return (ca4) K2.getValue();
        }
        int i6 = ca4Var.b;
        long k = qv4Var.k(i6);
        if (i4 != -1) {
            if (i3 != i4) {
                pk0 pk0Var = pk0.o;
                if (!(((i2 < i ? pk0.p : i2 > i ? pk0Var : pk0.q) == pk0Var) ^ z)) {
                }
            }
            return eh1Var.a(i3);
        }
        int i7 = aw4.c;
        return (i6 == ((int) (k >> 32)) || i6 == ((int) (4294967295L & k))) ? (ca4) K2.getValue() : eh1Var.a(i3);
    }
}
