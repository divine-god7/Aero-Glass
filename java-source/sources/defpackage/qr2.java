package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class qr2 implements de5 {
    public final de5 a;
    public final int b;

    public qr2(de5 de5Var, int i) {
        this.a = de5Var;
        this.b = i;
    }

    @Override // defpackage.de5
    public final int a(tu0 tu0Var) {
        if ((this.b & 32) != 0) {
            return this.a.a(tu0Var);
        }
        return 0;
    }

    @Override // defpackage.de5
    public final int b(tu0 tu0Var) {
        if ((this.b & 16) != 0) {
            return this.a.b(tu0Var);
        }
        return 0;
    }

    @Override // defpackage.de5
    public final int c(tu0 tu0Var, pk2 pk2Var) {
        if (((pk2Var == pk2.o ? 4 : 1) & this.b) != 0) {
            return this.a.c(tu0Var, pk2Var);
        }
        return 0;
    }

    @Override // defpackage.de5
    public final int d(tu0 tu0Var, pk2 pk2Var) {
        if (((pk2Var == pk2.o ? 8 : 2) & this.b) != 0) {
            return this.a.d(tu0Var, pk2Var);
        }
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qr2)) {
            return false;
        }
        qr2 qr2Var = (qr2) obj;
        return x92.j(this.a, qr2Var.a) && this.b == qr2Var.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        int i = this.b;
        int i2 = ho4.a;
        if ((i & i2) == i2) {
            ho4.g("Start", sb);
        }
        int i3 = ho4.c;
        if ((i & i3) == i3) {
            ho4.g("Left", sb);
        }
        if ((i & 16) == 16) {
            ho4.g("Top", sb);
        }
        int i4 = ho4.b;
        if ((i & i4) == i4) {
            ho4.g("End", sb);
        }
        int i5 = ho4.d;
        if ((i & i5) == i5) {
            ho4.g("Right", sb);
        }
        if ((i & 32) == 32) {
            ho4.g("Bottom", sb);
        }
        return "(" + this.a + " only " + ru3.o("WindowInsetsSides(", sb.toString(), ")") + ")";
    }
}
