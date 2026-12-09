package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class db6 {
    public Long A;
    public long B;
    public String C;
    public int D;
    public int E;
    public long F;
    public String G;
    public byte[] H;
    public int I;
    public long J;
    public long K;
    public boolean L;
    public long M;
    public long N;
    public long O;
    public long P;
    public long Q;
    public long R;
    public long S;
    public String T;
    public boolean U;
    public long V;
    public long W;
    public final ui6 a;
    public final String b;
    public String c;
    public String d;
    public String e;
    public String f;
    public long g;
    public long h;
    public long i;
    public String j;
    public long k;
    public String l;
    public long m;
    public long n;
    public boolean o;
    public boolean p;
    public Boolean q;
    public long r;
    public ArrayList s;
    public String t;
    public boolean u;
    public long v;
    public long w;
    public int x;
    public boolean y;
    public Long z;

    public db6(ui6 ui6Var, String str) {
        o35.t(ui6Var);
        o35.q(str);
        this.a = ui6Var;
        this.b = str;
        xb6 xb6Var = ui6Var.u;
        ui6.m(xb6Var);
        xb6Var.G();
    }

    public final Boolean A() {
        xb6 xb6Var = this.a.u;
        ui6.m(xb6Var);
        xb6Var.G();
        return this.q;
    }

    public final void B(List list) {
        xb6 xb6Var = this.a.u;
        ui6.m(xb6Var);
        xb6Var.G();
        if (Objects.equals(this.s, list)) {
            return;
        }
        this.U = true;
        this.s = list != null ? new ArrayList(list) : null;
    }

    public final boolean C() {
        xb6 xb6Var = this.a.u;
        ui6.m(xb6Var);
        xb6Var.G();
        return this.u;
    }

    public final void D(long j) {
        xb6 xb6Var = this.a.u;
        ui6.m(xb6Var);
        xb6Var.G();
        this.U |= this.v != j;
        this.v = j;
    }

    public final void E(long j) {
        xb6 xb6Var = this.a.u;
        ui6.m(xb6Var);
        xb6Var.G();
        this.U |= this.w != j;
        this.w = j;
    }

    public final void F(long j) {
        xb6 xb6Var = this.a.u;
        ui6.m(xb6Var);
        xb6Var.G();
        this.U |= this.B != j;
        this.B = j;
    }

    public final String G() {
        xb6 xb6Var = this.a.u;
        ui6.m(xb6Var);
        xb6Var.G();
        return this.C;
    }

    public final String H() {
        xb6 xb6Var = this.a.u;
        ui6.m(xb6Var);
        xb6Var.G();
        return this.b;
    }

    public final String I() {
        xb6 xb6Var = this.a.u;
        ui6.m(xb6Var);
        xb6Var.G();
        return this.c;
    }

    public final void J(String str) {
        xb6 xb6Var = this.a.u;
        ui6.m(xb6Var);
        xb6Var.G();
        this.U |= !Objects.equals(this.c, str);
        this.c = str;
    }

    public final String K() {
        xb6 xb6Var = this.a.u;
        ui6.m(xb6Var);
        xb6Var.G();
        return this.d;
    }

    public final void L(String str) {
        xb6 xb6Var = this.a.u;
        ui6.m(xb6Var);
        xb6Var.G();
        if (true == TextUtils.isEmpty(str)) {
            str = null;
        }
        this.U |= true ^ Objects.equals(this.d, str);
        this.d = str;
    }

    public final void M(String str) {
        xb6 xb6Var = this.a.u;
        ui6.m(xb6Var);
        xb6Var.G();
        this.U |= !Objects.equals(this.e, str);
        this.e = str;
    }

    public final String N() {
        xb6 xb6Var = this.a.u;
        ui6.m(xb6Var);
        xb6Var.G();
        return this.f;
    }

    public final void O(String str) {
        xb6 xb6Var = this.a.u;
        ui6.m(xb6Var);
        xb6Var.G();
        this.U |= !Objects.equals(this.f, str);
        this.f = str;
    }

    public final void P(long j) {
        xb6 xb6Var = this.a.u;
        ui6.m(xb6Var);
        xb6Var.G();
        this.U |= this.h != j;
        this.h = j;
    }

    public final void Q(long j) {
        xb6 xb6Var = this.a.u;
        ui6.m(xb6Var);
        xb6Var.G();
        this.U |= this.i != j;
        this.i = j;
    }

    public final String R() {
        xb6 xb6Var = this.a.u;
        ui6.m(xb6Var);
        xb6Var.G();
        return this.j;
    }

    public final void S(String str) {
        xb6 xb6Var = this.a.u;
        ui6.m(xb6Var);
        xb6Var.G();
        this.U |= !Objects.equals(this.j, str);
        this.j = str;
    }

    public final long T() {
        xb6 xb6Var = this.a.u;
        ui6.m(xb6Var);
        xb6Var.G();
        return this.k;
    }

    public final void U(long j) {
        xb6 xb6Var = this.a.u;
        ui6.m(xb6Var);
        xb6Var.G();
        this.U |= this.k != j;
        this.k = j;
    }

    public final void V(String str) {
        xb6 xb6Var = this.a.u;
        ui6.m(xb6Var);
        xb6Var.G();
        this.U |= !Objects.equals(this.l, str);
        this.l = str;
    }

    public final void W(long j) {
        xb6 xb6Var = this.a.u;
        ui6.m(xb6Var);
        xb6Var.G();
        this.U |= this.m != j;
        this.m = j;
    }

    public final void a(long j) {
        xb6 xb6Var = this.a.u;
        ui6.m(xb6Var);
        xb6Var.G();
        this.U |= this.n != j;
        this.n = j;
    }

    public final long b() {
        xb6 xb6Var = this.a.u;
        ui6.m(xb6Var);
        xb6Var.G();
        return this.r;
    }

    public final void c(long j) {
        xb6 xb6Var = this.a.u;
        ui6.m(xb6Var);
        xb6Var.G();
        this.U |= this.r != j;
        this.r = j;
    }

    public final void d(boolean z) {
        xb6 xb6Var = this.a.u;
        ui6.m(xb6Var);
        xb6Var.G();
        this.U |= this.o != z;
        this.o = z;
    }

    public final void e(long j) {
        o35.n(j >= 0);
        xb6 xb6Var = this.a.u;
        ui6.m(xb6Var);
        xb6Var.G();
        this.U |= this.g != j;
        this.g = j;
    }

    public final void f(long j) {
        xb6 xb6Var = this.a.u;
        ui6.m(xb6Var);
        xb6Var.G();
        this.U |= this.V != j;
        this.V = j;
    }

    public final void g(long j) {
        xb6 xb6Var = this.a.u;
        ui6.m(xb6Var);
        xb6Var.G();
        this.U |= this.W != j;
        this.W = j;
    }

    public final void h(long j) {
        ui6 ui6Var = this.a;
        xb6 xb6Var = ui6Var.u;
        gf6 gf6Var = ui6Var.t;
        ui6.m(xb6Var);
        xb6Var.G();
        long j2 = this.g + j;
        String str = this.b;
        if (j2 > 2147483647L) {
            ui6.m(gf6Var);
            gf6Var.w.b(gf6.V(str), "Bundle index overflow. appId");
            j2 = (-1) + j;
        }
        long j3 = this.F + 1;
        if (j3 > 2147483647L) {
            ui6.m(gf6Var);
            gf6Var.w.b(gf6.V(str), "Delivery index overflow. appId");
            j3 = 0;
        }
        this.U = true;
        this.g = j2;
        this.F = j3;
    }

    public final void i(long j) {
        xb6 xb6Var = this.a.u;
        ui6.m(xb6Var);
        xb6Var.G();
        this.U |= this.N != j;
        this.N = j;
    }

    public final void j(long j) {
        xb6 xb6Var = this.a.u;
        ui6.m(xb6Var);
        xb6Var.G();
        this.U |= this.O != j;
        this.O = j;
    }

    public final void k(long j) {
        xb6 xb6Var = this.a.u;
        ui6.m(xb6Var);
        xb6Var.G();
        this.U |= this.P != j;
        this.P = j;
    }

    public final void l(long j) {
        xb6 xb6Var = this.a.u;
        ui6.m(xb6Var);
        xb6Var.G();
        this.U |= this.Q != j;
        this.Q = j;
    }

    public final void m(long j) {
        xb6 xb6Var = this.a.u;
        ui6.m(xb6Var);
        xb6Var.G();
        this.U |= this.S != j;
        this.S = j;
    }

    public final void n(long j) {
        xb6 xb6Var = this.a.u;
        ui6.m(xb6Var);
        xb6Var.G();
        this.U |= this.R != j;
        this.R = j;
    }

    public final boolean o() {
        xb6 xb6Var = this.a.u;
        ui6.m(xb6Var);
        xb6Var.G();
        return this.U;
    }

    public final void p(int i) {
        xb6 xb6Var = this.a.u;
        ui6.m(xb6Var);
        xb6Var.G();
        this.U |= this.D != i;
        this.D = i;
    }

    public final void q(int i) {
        xb6 xb6Var = this.a.u;
        ui6.m(xb6Var);
        xb6Var.G();
        this.U |= this.E != i;
        this.E = i;
    }

    public final void r(long j) {
        xb6 xb6Var = this.a.u;
        ui6.m(xb6Var);
        xb6Var.G();
        this.U |= this.F != j;
        this.F = j;
    }

    public final String s() {
        xb6 xb6Var = this.a.u;
        ui6.m(xb6Var);
        xb6Var.G();
        return this.G;
    }

    public final int t() {
        xb6 xb6Var = this.a.u;
        ui6.m(xb6Var);
        xb6Var.G();
        return this.I;
    }

    public final void u(long j) {
        xb6 xb6Var = this.a.u;
        ui6.m(xb6Var);
        xb6Var.G();
        this.U |= this.J != j;
        this.J = j;
    }

    public final void v(long j) {
        xb6 xb6Var = this.a.u;
        ui6.m(xb6Var);
        xb6Var.G();
        this.U |= this.K != j;
        this.K = j;
    }

    public final void w(boolean z) {
        xb6 xb6Var = this.a.u;
        ui6.m(xb6Var);
        xb6Var.G();
        this.U |= this.L != z;
        this.L = z;
    }

    public final void x(long j) {
        xb6 xb6Var = this.a.u;
        ui6.m(xb6Var);
        xb6Var.G();
        this.U |= this.M != j;
        this.M = j;
    }

    public final String y() {
        xb6 xb6Var = this.a.u;
        ui6.m(xb6Var);
        xb6Var.G();
        String str = this.T;
        z(null);
        return str;
    }

    public final void z(String str) {
        xb6 xb6Var = this.a.u;
        ui6.m(xb6Var);
        xb6Var.G();
        this.U |= !Objects.equals(this.T, str);
        this.T = str;
    }
}
