package defpackage;

import android.os.Trace;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class uu3 {
    public final List a;
    public final List[] b;
    public int c;
    public int d;
    public boolean e;
    public final /* synthetic */ vu3 f;

    public uu3(vu3 vu3Var, List list) {
        this.f = vu3Var;
        this.a = list;
        this.b = new List[list.size()];
        if (list.isEmpty()) {
            k72.a("NestedPrefetchController shouldn't be created with no states");
        }
    }

    public final int a() {
        List list = this.a;
        int size = list.size();
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < size; i2++) {
            i = Math.min(i, ((eo2) list.get(i2)).e);
        }
        if (i == Integer.MAX_VALUE) {
            return 0;
        }
        return i;
    }

    public final int b() {
        List list = this.a;
        int size = list.size();
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < size; i2++) {
            i = Math.min(i, ((eo2) list.get(i2)).f);
        }
        if (i == Integer.MAX_VALUE) {
            return 0;
        }
        return i;
    }

    public final boolean c(db dbVar, int i, boolean z) {
        List[] listArr = this.b;
        int i2 = this.c;
        List list = this.a;
        if (i2 >= list.size()) {
            return false;
        }
        if (this.f.h) {
            k72.c("Should not execute nested prefetch on canceled request");
        }
        Trace.beginSection("compose:lazy:prefetch:update_nested_prefetch_count");
        try {
            int size = list.size();
            for (int i3 = 0; i3 < size; i3++) {
                ((eo2) list.get(i3)).d = i;
            }
            Trace.endSection();
            Trace.beginSection("compose:lazy:prefetch:nested");
            while (this.c < list.size()) {
                try {
                    if (listArr[this.c] == null) {
                        if (dbVar.a() <= 0) {
                            return true;
                        }
                        int i4 = this.c;
                        eo2 eo2Var = (eo2) list.get(i4);
                        bg1 bg1Var = eo2Var.a;
                        co2 co2Var = new co2(eo2Var, eo2Var.d);
                        bg1Var.k(co2Var);
                        ArrayList arrayList = co2Var.b;
                        eo2Var.f = arrayList.size();
                        listArr[i4] = arrayList;
                    }
                    List list2 = listArr[this.c];
                    list2.getClass();
                    while (this.d < list2.size()) {
                        vu3 vu3Var = (vu3) list2.get(this.d);
                        if (z) {
                            vu3 vu3Var2 = vu3Var != null ? vu3Var : null;
                            if (vu3Var2 != null) {
                                vu3Var2.m = true;
                            }
                        }
                        this.e = true;
                        if (vu3Var.c(dbVar)) {
                            return true;
                        }
                        this.d++;
                    }
                    this.d = 0;
                    this.c++;
                } finally {
                }
            }
            return false;
        } finally {
        }
    }

    public final boolean d() {
        return this.e;
    }

    public final void e() {
        this.e = false;
    }
}
