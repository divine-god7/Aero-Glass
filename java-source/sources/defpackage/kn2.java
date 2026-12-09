package defpackage;

import java.util.Comparator;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class kn2 implements Comparator {
    public final /* synthetic */ byte o;
    public final /* synthetic */ v73 p;

    public /* synthetic */ kn2(v73 v73Var, byte b) {
        this.o = b;
        this.p = v73Var;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        byte b = this.o;
        v73 v73Var = this.p;
        switch (b) {
        }
        return Integer.valueOf(v73Var.c(((tn2) obj2).getKey())).compareTo(Integer.valueOf(v73Var.c(((tn2) obj).getKey())));
    }
}
