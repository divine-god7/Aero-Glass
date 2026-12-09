package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class n30 implements Runnable {
    public final /* synthetic */ byte o;
    public final /* synthetic */ int p;
    public final /* synthetic */ Object q;

    public /* synthetic */ n30(Object obj, int i, byte b) {
        this.o = b;
        this.q = obj;
        this.p = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.o;
        int i = this.p;
        Object obj = this.q;
        switch (b) {
            case u42.s /* 0 */:
                uh uhVar = (uh) ((k44) obj).o;
                if (uhVar != null) {
                    uhVar.m(i);
                    break;
                }
                break;
            default:
                ((em5) obj).j(i);
                break;
        }
    }
}
