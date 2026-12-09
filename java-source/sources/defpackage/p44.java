package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class p44 implements pf4 {
    public final oh0 a;
    public final oh0 b;
    public final oh0 c;
    public final oh0 d;

    public p44(oh0 oh0Var, oh0 oh0Var2, oh0 oh0Var3, oh0 oh0Var4) {
        this.a = oh0Var;
        this.b = oh0Var2;
        this.c = oh0Var3;
        this.d = oh0Var4;
    }

    @Override // defpackage.pf4
    public final n63 a(long j, pk2 pk2Var, tu0 tu0Var) {
        float a = this.a.a(j, tu0Var);
        float a2 = this.b.a(j, tu0Var);
        float a3 = this.c.a(j, tu0Var);
        float a4 = this.d.a(j, tu0Var);
        float b = rh4.b(j);
        float f = a + a4;
        if (f > b) {
            float f2 = b / f;
            a *= f2;
            a4 *= f2;
        }
        float f3 = a2 + a3;
        if (f3 > b) {
            float f4 = b / f3;
            a2 *= f4;
            a3 *= f4;
        }
        if (a < 0.0f || a2 < 0.0f || a3 < 0.0f || a4 < 0.0f) {
            StringBuilder r = ru3.r("Corner size in Px can't be negative(topStart = ", a, ", topEnd = ", a2, ", bottomEnd = ");
            r.append(a3);
            r.append(", bottomStart = ");
            r.append(a4);
            r.append(")!");
            k72.a(r.toString());
        }
        if (a + a2 + a3 + a4 == 0.0f) {
            return new oi3(o35.i(0L, j));
        }
        vy3 i = o35.i(0L, j);
        pk2 pk2Var2 = pk2.o;
        float f5 = pk2Var == pk2Var2 ? a : a2;
        long floatToRawIntBits = (Float.floatToRawIntBits(f5) << 32) | (Float.floatToRawIntBits(f5) & 4294967295L);
        if (pk2Var == pk2Var2) {
            a = a2;
        }
        long floatToRawIntBits2 = (Float.floatToRawIntBits(a) << 32) | (Float.floatToRawIntBits(a) & 4294967295L);
        float f6 = pk2Var == pk2Var2 ? a3 : a4;
        long floatToRawIntBits3 = (Float.floatToRawIntBits(f6) << 32) | (Float.floatToRawIntBits(f6) & 4294967295L);
        if (pk2Var != pk2Var2) {
            a4 = a3;
        }
        return new pi3(new m44(i.a, i.b, i.c, i.d, floatToRawIntBits, floatToRawIntBits2, floatToRawIntBits3, (Float.floatToRawIntBits(a4) << 32) | (Float.floatToRawIntBits(a4) & 4294967295L)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p44)) {
            return false;
        }
        p44 p44Var = (p44) obj;
        return this.a.equals(p44Var.a) && this.b.equals(p44Var.b) && this.c.equals(p44Var.c) && this.d.equals(p44Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "RoundedCornerShape(topStart = " + this.a + ", topEnd = " + this.b + ", bottomEnd = " + this.c + ", bottomStart = " + this.d + ")";
    }
}
