package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class ie implements Runnable {
    public final /* synthetic */ byte o;
    public final /* synthetic */ ke p;

    public /* synthetic */ ie(ke keVar, byte b) {
        this.o = b;
        this.p = keVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.o;
        ke keVar = this.p;
        switch (b) {
            case u42.s /* 0 */:
                try {
                    keVar.a.stopListening();
                    break;
                } catch (RuntimeException unused) {
                    return;
                }
            default:
                keVar.a.a();
                keVar.k = false;
                break;
        }
    }
}
