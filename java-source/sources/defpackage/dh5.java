package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final /* synthetic */ class dh5 implements zf1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ Object p;
    public final /* synthetic */ int q;

    public /* synthetic */ dh5(tl3 tl3Var, int i) {
        this.o = (byte) 1;
        this.p = tl3Var;
        this.q = i;
    }

    @Override // defpackage.zf1
    public final Object a() {
        byte b = this.o;
        Object obj = this.p;
        int i = this.q;
        switch (b) {
            case u42.s /* 0 */:
                return Float.valueOf(b33.x(i - (((tl3) obj).d.c.h() + r3.d.b.h()), 0.0f, 1.0f));
            case 1:
                float h = ((tl3) obj).d.c.h() + r3.d.b.h();
                float f = i - 1.0f;
                if (h > f) {
                    h = f;
                }
                return Float.valueOf(h / (i - 1 >= 1 ? r4 : 1));
            default:
                return new jq0(0.0f, i, (zf1) obj);
        }
    }

    public /* synthetic */ dh5(int i, Object obj, byte b) {
        this.o = b;
        this.q = i;
        this.p = obj;
    }
}
