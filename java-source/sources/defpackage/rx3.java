package defpackage;

import android.graphics.Shader;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class rx3 extends kf4 {
    public final List c;
    public final List d;
    public final long e;
    public final float f;

    public rx3(List list, ArrayList arrayList, long j, float f) {
        this.c = list;
        this.d = arrayList;
        this.e = j;
        this.f = f;
    }

    @Override // defpackage.kf4
    public final Shader b(long j) {
        float intBitsToFloat;
        float intBitsToFloat2;
        long j2 = this.e;
        if ((9223372034707292159L & j2) == 9205357640488583168L) {
            long v = d7.v(j);
            intBitsToFloat = Float.intBitsToFloat((int) (v >> 32));
            intBitsToFloat2 = Float.intBitsToFloat((int) (v & 4294967295L));
        } else {
            int i = (int) (j2 >> 32);
            if (Float.intBitsToFloat(i) == Float.POSITIVE_INFINITY) {
                i = (int) (j >> 32);
            }
            intBitsToFloat = Float.intBitsToFloat(i);
            int i2 = (int) (j2 & 4294967295L);
            if (Float.intBitsToFloat(i2) == Float.POSITIVE_INFINITY) {
                i2 = (int) (j & 4294967295L);
            }
            intBitsToFloat2 = Float.intBitsToFloat(i2);
        }
        long floatToRawIntBits = (Float.floatToRawIntBits(intBitsToFloat) << 32) | (Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L);
        float f = this.f;
        if (f == Float.POSITIVE_INFINITY) {
            f = rh4.b(j) / 2.0f;
        }
        float f2 = f;
        List list = this.c;
        List list2 = this.d;
        b33.h0(list, list2);
        return qt1.a.b(floatToRawIntBits, f2, b33.e0(list), list2 != null ? v70.M0(list2) : null, 0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rx3)) {
            return false;
        }
        rx3 rx3Var = (rx3) obj;
        return this.c.equals(rx3Var.c) && x92.j(this.d, rx3Var.d) && qc3.c(this.e, rx3Var.e) && this.f == rx3Var.f;
    }

    public final int hashCode() {
        int hashCode = this.c.hashCode() * 31;
        List list = this.d;
        return Integer.hashCode(0) + ge.c(this.f, yk2.b((hashCode + (list != null ? list.hashCode() : 0)) * 31, 31, this.e), 31);
    }

    public final String toString() {
        long j = this.e;
        String str = "";
        String o = (9223372034707292159L & j) != 9205357640488583168L ? ru3.o("center=", qc3.h(j), ", ") : "";
        float f = this.f;
        if ((Float.floatToRawIntBits(f) & Integer.MAX_VALUE) < 2139095040) {
            str = "radius=" + f + ", ";
        }
        String f2 = lo4.f(0);
        StringBuilder sb = new StringBuilder("RadialGradient(colors=");
        sb.append(this.c);
        sb.append(", stops=");
        sb.append(this.d);
        sb.append(", ");
        ru3.y(sb, o, str, "tileMode=", f2);
        sb.append(")");
        return sb.toString();
    }
}
