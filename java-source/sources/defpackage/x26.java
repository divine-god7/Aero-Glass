package defpackage;

import android.os.Bundle;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class x26 implements pr6 {
    public final /* synthetic */ a86 a;

    public x26(a86 a86Var) {
        this.a = a86Var;
    }

    @Override // defpackage.pr6
    public final void c(String str, String str2, Bundle bundle) {
        a86 a86Var = this.a;
        a86Var.a(new n56(a86Var, str, str2, bundle, true));
    }

    @Override // defpackage.pr6
    public final long d() {
        return this.a.d();
    }

    @Override // defpackage.pr6
    public final void e(String str, String str2, Bundle bundle) {
        a86 a86Var = this.a;
        a86Var.a(new d46(a86Var, str, str2, bundle, (byte) 0));
    }

    @Override // defpackage.pr6
    public final String f() {
        l16 l16Var = new l16();
        a86 a86Var = this.a;
        a86Var.a(new e56(a86Var, l16Var, (byte) 3, false));
        return (String) l16.c(l16Var.b(500L), String.class);
    }

    @Override // defpackage.pr6
    public final String g() {
        l16 l16Var = new l16();
        a86 a86Var = this.a;
        a86Var.a(new e56(a86Var, l16Var, (byte) 4, false));
        return (String) l16.c(l16Var.b(500L), String.class);
    }

    @Override // defpackage.pr6
    public final List h(String str, String str2) {
        l16 l16Var = new l16();
        a86 a86Var = this.a;
        a86Var.a(new d46(a86Var, str, str2, l16Var, (byte) 1));
        List list = (List) l16.c(l16Var.b(5000L), List.class);
        return list == null ? Collections.EMPTY_LIST : list;
    }

    @Override // defpackage.pr6
    public final void i(Bundle bundle) {
        a86 a86Var = this.a;
        a86Var.a(new a46(a86Var, bundle, (byte) 0));
    }

    @Override // defpackage.pr6
    public final int j(String str) {
        l16 l16Var = new l16();
        a86 a86Var = this.a;
        a86Var.a(new x36(a86Var, str, l16Var, (byte) 2));
        Integer num = (Integer) l16.c(l16Var.b(10000L), Integer.class);
        if (num == null) {
            return 25;
        }
        return num.intValue();
    }

    @Override // defpackage.pr6
    public final String k() {
        l16 l16Var = new l16();
        a86 a86Var = this.a;
        a86Var.a(new e56(a86Var, l16Var, (byte) 1));
        return (String) l16.c(l16Var.b(50L), String.class);
    }

    @Override // defpackage.pr6
    public final void l(String str) {
        a86 a86Var = this.a;
        a86Var.a(new w46(a86Var, str, (byte) 1));
    }

    @Override // defpackage.pr6
    public final String m() {
        l16 l16Var = new l16();
        a86 a86Var = this.a;
        a86Var.a(new e56(a86Var, l16Var, (byte) 0));
        return (String) l16.c(l16Var.b(500L), String.class);
    }

    @Override // defpackage.pr6
    public final Map n(String str, String str2, boolean z) {
        l16 l16Var = new l16();
        a86 a86Var = this.a;
        a86Var.a(new n56(a86Var, str, str2, z, l16Var));
        Bundle b = l16Var.b(5000L);
        if (b == null || b.size() == 0) {
            return Collections.EMPTY_MAP;
        }
        HashMap hashMap = new HashMap(b.size());
        for (String str3 : b.keySet()) {
            Object obj = b.get(str3);
            if ((obj instanceof Double) || (obj instanceof Long) || (obj instanceof String)) {
                hashMap.put(str3, obj);
            }
        }
        return hashMap;
    }

    @Override // defpackage.pr6
    public final void o(String str) {
        a86 a86Var = this.a;
        a86Var.a(new w46(a86Var, str, (byte) 0));
    }
}
