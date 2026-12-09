package defpackage;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class zb4 implements yb4, q20 {
    public final yb4 a;
    public final String b;
    public final Set c;

    public zb4(yb4 yb4Var) {
        Set set;
        yb4Var.getClass();
        this.a = yb4Var;
        this.b = yb4Var.b() + '?';
        if (yb4Var instanceof q20) {
            set = ((q20) yb4Var).g();
        } else {
            HashSet hashSet = new HashSet(yb4Var.d());
            int d = yb4Var.d();
            for (int i = 0; i < d; i++) {
                hashSet.add(yb4Var.e(i));
            }
            set = hashSet;
        }
        this.c = set;
    }

    @Override // defpackage.yb4
    public final int a(String str) {
        str.getClass();
        return this.a.a(str);
    }

    @Override // defpackage.yb4
    public final String b() {
        return this.b;
    }

    @Override // defpackage.yb4
    public final j46 c() {
        return this.a.c();
    }

    @Override // defpackage.yb4
    public final int d() {
        return this.a.d();
    }

    @Override // defpackage.yb4
    public final String e(int i) {
        return this.a.e(i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zb4) {
            return x92.j(this.a, ((zb4) obj).a);
        }
        return false;
    }

    @Override // defpackage.yb4
    public final boolean f() {
        return this.a.f();
    }

    @Override // defpackage.q20
    public final Set g() {
        return this.c;
    }

    @Override // defpackage.yb4
    public final List getAnnotations() {
        return this.a.getAnnotations();
    }

    @Override // defpackage.yb4
    public final boolean h() {
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode() * 31;
    }

    @Override // defpackage.yb4
    public final List i(int i) {
        return this.a.i(i);
    }

    @Override // defpackage.yb4
    public final yb4 j(int i) {
        return this.a.j(i);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.a);
        sb.append('?');
        return sb.toString();
    }
}
