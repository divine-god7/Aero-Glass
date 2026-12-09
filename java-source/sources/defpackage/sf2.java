package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final /* synthetic */ class sf2 implements zf1 {
    public final /* synthetic */ byte o;

    public /* synthetic */ sf2(byte b) {
        this.o = b;
    }

    @Override // defpackage.zf1
    public final Object a() {
        byte b = 11;
        byte b2 = 26;
        byte b3 = 29;
        float f = 0.0f;
        byte b4 = 8;
        byte b5 = 23;
        byte b6 = 16;
        byte b7 = 3;
        byte b8 = 27;
        byte b9 = 1;
        byte b10 = 0;
        switch (this.o) {
            case u42.s /* 0 */:
                return vf2.b("ChevronUpDown", false, new nf2(b9));
            case 1:
                c52 c52Var = new c52("Power", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                new l42(c52Var).c(1.5f, new pf2(b));
                return c52Var.b();
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                return vf2.b("AirDrop", false, new qf2(b));
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                return vf2.b("Hotspot", false, new nf2((byte) 10));
            case su3.LONG_FIELD_NUMBER /* 4 */:
                c52 c52Var2 = new c52("Vpn", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                new l42(c52Var2).c(1.35f, new pf2(b8));
                return c52Var2.b();
            case 5:
                return vf2.b("AirPlay", false, new jq1((byte) 24));
            case 6:
                c52 c52Var3 = new c52("CodeScanner", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                l42 l42Var = new l42(c52Var3);
                l42Var.c(1.5f, new nf2(b8));
                l42Var.b(new nf2((byte) 28));
                l42Var.a(new nf2(b3));
                return c52Var3.b();
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                return vf2.b("Alarm", false, new mf2(b2));
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                return vf2.b("Record", false, new jq1(b2));
            case 9:
                c52 c52Var4 = new c52("Heart", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                new l42(c52Var4).a(new pf2(b4));
                return c52Var4.b();
            case 10:
                return vf2.b("Antenna", false, new mf2((byte) 12));
            case 11:
                return vf2.b("Plus", false, new mf2(b3));
            case w17.c /* 12 */:
                c52 c52Var5 = new c52("Sparkle", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                new l42(c52Var5).a(new pf2((byte) 5));
                return c52Var5.b();
            case 13:
                float[] fArr = vf2.a;
                c52 c52Var6 = new c52("Cloud", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                pm0 pm0Var = new pm0(f, f, b9);
                ck4 ck4Var = new ck4(b80.b);
                int i = m65.a;
                hn3 hn3Var = new hn3();
                pm0Var.k(hn3Var);
                c52.a(c52Var6, hn3Var.a, 0, ck4Var, null, 0.0f, 0, 0);
                return c52Var6.b();
            case 14:
                float[] fArr2 = vf2.a;
                c52 c52Var7 = new c52("CloudHigh", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                pm0 pm0Var2 = new pm0(f, -4.0f, b9);
                ck4 ck4Var2 = new ck4(b80.b);
                int i2 = m65.a;
                hn3 hn3Var2 = new hn3();
                pm0Var2.k(hn3Var2);
                c52.a(c52Var7, hn3Var2.a, 0, ck4Var2, null, 0.0f, 0, 0);
                return c52Var7.b();
            case ho4.e /* 15 */:
                float[] fArr3 = vf2.a;
                c52 c52Var8 = new c52("CloudLow", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                pm0 pm0Var3 = new pm0(-1.5f, 2.5f, b9);
                ck4 ck4Var3 = new ck4(b80.b);
                int i3 = m65.a;
                hn3 hn3Var3 = new hn3();
                pm0Var3.k(hn3Var3);
                c52.a(c52Var8, hn3Var3.a, 0, ck4Var3, null, 0.0f, 0, 0);
                return c52Var8.b();
            case 16:
                return vf2.b("SunBehind", false, new qf2(b4));
            case 17:
                c52 c52Var9 = new c52("MoonBehind", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                new l42(c52Var9).a(new qf2((byte) 2));
                return c52Var9.b();
            case 18:
                c52 c52Var10 = new c52("Drops", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                new l42(c52Var10).c(1.5f, new qf2(b7));
                return c52Var10.b();
            case 19:
                return vf2.b("Flakes", false, new mf2(b5));
            case 20:
                c52 c52Var11 = new c52("Bolt", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                new l42(c52Var11).a(new nf2(b6));
                return c52Var11.b();
            case 21:
                c52 c52Var12 = new c52("Fog", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                new l42(c52Var12).c(1.5f, new qf2((byte) 7));
                return c52Var12.b();
            case 22:
                return vf2.b("Minus", false, new jq1((byte) 25));
            case 23:
                c52 c52Var13 = new c52("Speaker", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                l42 l42Var2 = new l42(c52Var13);
                l42Var2.a(new nf2((byte) 22));
                l42Var2.c(1.5f, new nf2(b5));
                return c52Var13.b();
            case 24:
                return vf2.b("Close", false, new mf2(b6));
            case 25:
                return vf2.b("Check", false, new mf2(b8));
            case 26:
                c52 c52Var14 = new c52("Pencil", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                new l42(c52Var14).c(1.5f, new pf2(b10));
                return c52Var14.b();
            case 27:
                return new gl2(3);
            case 28:
            default:
                return null;
        }
    }
}
