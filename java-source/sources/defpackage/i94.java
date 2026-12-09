package defpackage;

import androidx.appcompat.widget.SearchView;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class i94 implements Runnable {
    public final /* synthetic */ byte o;
    public final /* synthetic */ SearchView p;

    public /* synthetic */ i94(SearchView searchView, byte b) {
        this.o = b;
        this.p = searchView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.o;
        SearchView searchView = this.p;
        switch (b) {
            case u42.s /* 0 */:
                searchView.l();
                break;
            default:
                wk0 wk0Var = searchView.f0;
                if (wk0Var instanceof xp4) {
                    wk0Var.b(null);
                    break;
                }
                break;
        }
    }
}
