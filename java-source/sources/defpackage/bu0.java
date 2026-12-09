package defpackage;

import android.graphics.Path;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class bu0 implements bg1 {
    public final /* synthetic */ byte o = 0;
    public final /* synthetic */ int p;
    public final /* synthetic */ int q;
    public final /* synthetic */ Object r;

    public /* synthetic */ bu0(int i, int i2, bg1 bg1Var) {
        this.p = i;
        this.q = i2;
        this.r = bg1Var;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        byte b = this.o;
        int i = this.q;
        int i2 = this.p;
        Object obj2 = this.r;
        switch (b) {
            case u42.s /* 0 */:
                Float f = (Float) obj;
                f.getClass();
                float floatValue = ((Number) ((bg1) obj2).k(f)).floatValue();
                return new qc3((Float.floatToRawIntBits(floatValue * (i2 - i) * 76.0f) & 4294967295L) | (Float.floatToRawIntBits(0.0f) << 32));
            default:
                ha haVar = (ha) obj2;
                hm3 hm3Var = (hm3) obj;
                ca caVar = hm3Var.a;
                int d = hm3Var.d(i2);
                int d2 = hm3Var.d(i);
                CharSequence charSequence = caVar.e;
                if (d < 0 || d > d2 || d2 > charSequence.length()) {
                    int length = charSequence.length();
                    StringBuilder s = ru3.s("start(", d, ") or end(", d2, ") is out of range [0..");
                    s.append(length);
                    s.append("], or start > end!");
                    i72.a(s.toString());
                }
                Path path = new Path();
                ov4 ov4Var = caVar.d;
                ov4Var.f.getSelectionPath(d, d2, path);
                int i3 = ov4Var.h;
                if (i3 != 0 && !path.isEmpty()) {
                    path.offset(0.0f, i3);
                }
                ha haVar2 = new ha(path);
                float f2 = hm3Var.f;
                haVar2.k((4294967295L & Float.floatToRawIntBits(f2)) | (Float.floatToRawIntBits(0.0f) << 32));
                ha.a(haVar, haVar2);
                return t45.a;
        }
    }

    public /* synthetic */ bu0(ha haVar, int i, int i2) {
        this.r = haVar;
        this.p = i;
        this.q = i2;
    }
}
