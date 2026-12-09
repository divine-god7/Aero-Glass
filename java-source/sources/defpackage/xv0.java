package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class xv0 implements Runnable {
    public final /* synthetic */ byte o;
    public final /* synthetic */ byte p;
    public final /* synthetic */ Object q;
    public final /* synthetic */ Object r;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ xv0(Object obj, int i, Object obj2, byte b) {
        this.o = b;
        this.r = obj;
        this.p = i;
        this.q = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.o;
        Object obj = this.q;
        byte b2 = this.p;
        Object obj2 = this.r;
        switch (b) {
            case u42.s /* 0 */:
                ((yv0) obj2).c.j(b2, obj);
                break;
            default:
                ((m04) obj2).j(b2, obj);
                break;
        }
    }
}
