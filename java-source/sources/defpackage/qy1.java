package defpackage;

import android.content.Context;
import android.content.Intent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public abstract class qy1 {
    public static final m35 a = or4.m0(2500, 0, qf6.a, 2);
    public static final long b = x92.c(4294951638L);
    public static final float c = 72.0f;
    public static final lm4 d = or4.c0(0.78f, 170.0f, null, 4);
    public static final String[] e = {"application/octet-stream", "application/json", "text/plain"};
    public static final long f = x92.c(4294942533L);
    public static final sx0 g = new sx0("", 0);

    public static final ki1 A(w83 w83Var) {
        return (ki1) w83Var.getValue();
    }

    public static final void B(e75 e75Var, w83 w83Var, w83 w83Var2, w83 w83Var3, y4 y4Var, Context context, w83 w83Var4, w83 w83Var5) {
        w83Var.setValue(o47.a((jz2) w83Var.getValue(), e75Var != null && ((Boolean) w83Var2.getValue()).booleanValue(), ((Boolean) w83Var3.getValue()).booleanValue()));
        int ordinal = ((jz2) w83Var.getValue()).ordinal();
        if (ordinal == 2) {
            c(y4Var, context, w83Var4);
        } else {
            if (ordinal != 3) {
                return;
            }
            b(y4Var, context, w83Var5);
        }
    }

    public static final void C(fb5 fb5Var, ih1 ih1Var, int i) {
        ih1Var.e0(1131636324);
        int i2 = (ih1Var.f(fb5Var) ? 4 : 2) | i;
        if (ih1Var.U(i2 & 1, (i2 & 3) != 2)) {
            zd5 b2 = ko6.b(ih1Var);
            int d0 = ((tu0) ih1Var.j(qc0.h)).d0(24.0f);
            boolean z = (fb5Var instanceof db5) && b2.a();
            Boolean valueOf = Boolean.valueOf(z);
            Integer valueOf2 = Integer.valueOf(d0);
            boolean f2 = ih1Var.f(b2) | ih1Var.g(z) | ih1Var.d(d0);
            Object P = ih1Var.P();
            if (f2 || P == yb0.a) {
                P = new py1(b2, z, d0, (ne0) null);
                ih1Var.m0(P);
            }
            kp0.o(valueOf, valueOf2, (pg1) P, ih1Var);
        } else {
            ih1Var.X();
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new pw2(fb5Var, i, (byte) 10);
        }
    }

    public static final boolean D(int i, boolean z, boolean z2, boolean z3) {
        return i >= 33 && z && !z2 && !z3;
    }

    public static final String E(boolean z) {
        return z ? "on" : "off";
    }

    public static final ro3 F(String str) {
        if (str == null) {
            return null;
        }
        switch (str.hashCode()) {
            case -1928411001:
                if (str.equals("android.permission.READ_CALENDAR")) {
                    return ro3.q;
                }
                return null;
            case -1925850455:
                if (str.equals("android.permission.POST_NOTIFICATIONS")) {
                    return ro3.y;
                }
                return null;
            case -798669607:
                if (str.equals("android.permission.BLUETOOTH_CONNECT")) {
                    return ro3.x;
                }
                return null;
            case 1977429404:
                if (str.equals("android.permission.READ_CONTACTS")) {
                    return ro3.p;
                }
                return null;
            default:
                return null;
        }
    }

    public static final fa5 G(kb5 kb5Var) {
        int ordinal = kb5Var.ordinal();
        if (ordinal == 0) {
            return fa5.p;
        }
        if (ordinal == 1) {
            return fa5.r;
        }
        if (ordinal == 2) {
            return fa5.q;
        }
        kp.r();
        return null;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(284:154|(1:156)(1:675)|157|158|(1:160)(1:674)|(1:162)(1:673)|163|164|(1:166)|167|(1:169)|170|(1:172)|173|(1:175)|176|(1:178)|179|(1:181)|182|(1:184)|185|(1:187)(1:672)|188|(1:190)|191|(1:193)|194|(1:196)|197|(1:199)|200|(1:671)(1:203)|204|(1:206)(1:670)|207|(1:209)(1:669)|210|(1:212)(1:668)|213|(1:215)|216|(1:218)|219|(1:221)|222|(1:224)|225|(1:227)|228|(1:230)(1:667)|231|(1:666)(1:234)|235|(1:237)|238|(1:240)(1:665)|241|(1:664)|244|(1:246)(1:663)|247|(1:662)(1:250)|251|(1:253)|254|(1:256)|257|(2:259|(192:261|262|(1:264)|265|(8:645|646|647|648|649|650|(1:652)|653)(1:268)|269|(1:271)|272|(1:274)|275|(1:277)(1:644)|278|(1:643)(1:281)|282|(1:642)(1:285)|286|(1:641)|289|(1:640)(1:292)|293|(1:639)|296|(1:638)|299|(1:637)|302|(1:304)(1:636)|305|(1:635)(1:308)|309|(1:634)(1:312)|313|(1:315)(1:633)|316|(1:632)(1:319)|320|(1:631)|323|(1:325)(1:630)|326|(1:629)(1:329)|330|(1:332)|333|(1:335)|336|(1:338)|339|(1:341)|342|(1:628)(1:345)|346|(1:348)|349|(1:351)(1:627)|352|(1:354)|355|(1:357)|358|(1:360)(1:626)|361|(1:363)(1:625)|364|(1:624)(1:367)|368|(1:370)|371|(1:373)(1:623)|374|(1:376)|377|(1:379)(1:622)|380|(1:382)(1:621)|383|(1:385)|386|(1:620)(1:389)|390|(2:392|(106:618|396|(1:398)|399|(1:401)|402|(1:617)(1:405)|406|(1:408)|409|(1:616)(1:412)|413|(1:615)|416|(1:614)(1:419)|420|(1:422)|423|(2:425|(83:433|(1:435)(1:611)|610|438|(1:440)|441|(1:609)(1:447)|448|(2:607|608)(1:451)|452|(1:606)(1:466)|467|(1:605)(2:475|(56:479|480|(1:482)(1:603)|483|(1:602)(1:486)|487|(1:489)(1:601)|490|(1:600)|493|(1:495)|496|(1:599)|499|(1:501)(1:598)|502|(1:597)(1:505)|506|(1:596)(1:510)|511|512|(1:595)(1:518)|519|(1:521)(1:594)|522|(2:592|593)(1:525)|526|(1:528)(1:591)|529|(1:590)(1:532)|533|(1:535)(1:589)|536|(1:588)(1:539)|540|(1:542)|543|(1:587)|546|(1:548)|549|(1:551)|552|(1:554)(1:586)|555|556|(1:585)(1:559)|560|(1:562)(1:584)|563|(1:583)|566|(1:582)(1:570)|571|(1:573)(1:581)|574))|604|480|(0)(0)|483|(0)|602|487|(0)(0)|490|(0)|600|493|(0)|496|(0)|599|499|(0)(0)|502|(0)|597|506|(1:508)|596|511|512|(1:514)|595|519|(0)(0)|522|(0)|592|593|526|(0)(0)|529|(0)|590|533|(0)(0)|536|(0)|588|540|(0)|543|(0)|587|546|(0)|549|(0)|552|(0)(0)|555|556|(0)|585|560|(0)(0)|563|(0)|583|566|(1:568)|582|571|(0)(0)|574))(1:613)|612|437|438|(0)|441|(0)|609|448|(0)|607|608|452|(1:454)|606|467|(1:469)|605|604|480|(0)(0)|483|(0)|602|487|(0)(0)|490|(0)|600|493|(0)|496|(0)|599|499|(0)(0)|502|(0)|597|506|(0)|596|511|512|(0)|595|519|(0)(0)|522|(0)|592|593|526|(0)(0)|529|(0)|590|533|(0)(0)|536|(0)|588|540|(0)|543|(0)|587|546|(0)|549|(0)|552|(0)(0)|555|556|(0)|585|560|(0)(0)|563|(0)|583|566|(0)|582|571|(0)(0)|574))(1:619)|394|395|396|(0)|399|(0)|402|(0)|617|406|(0)|409|(0)|616|413|(0)|615|416|(0)|614|420|(0)|423|(0)(0)|612|437|438|(0)|441|(0)|609|448|(0)|607|608|452|(0)|606|467|(0)|605|604|480|(0)(0)|483|(0)|602|487|(0)(0)|490|(0)|600|493|(0)|496|(0)|599|499|(0)(0)|502|(0)|597|506|(0)|596|511|512|(0)|595|519|(0)(0)|522|(0)|592|593|526|(0)(0)|529|(0)|590|533|(0)(0)|536|(0)|588|540|(0)|543|(0)|587|546|(0)|549|(0)|552|(0)(0)|555|556|(0)|585|560|(0)(0)|563|(0)|583|566|(0)|582|571|(0)(0)|574))(1:661)|660|262|(0)|265|(0)|645|646|647|648|649|650|(0)|653|269|(0)|272|(0)|275|(0)(0)|278|(0)|643|282|(0)|642|286|(0)|641|289|(0)|640|293|(0)|639|296|(0)|638|299|(0)|637|302|(0)(0)|305|(0)|635|309|(0)|634|313|(0)(0)|316|(0)|632|320|(0)|631|323|(0)(0)|326|(0)|629|330|(0)|333|(0)|336|(0)|339|(0)|342|(0)|628|346|(0)|349|(0)(0)|352|(0)|355|(0)|358|(0)(0)|361|(0)(0)|364|(0)|624|368|(0)|371|(0)(0)|374|(0)|377|(0)(0)|380|(0)(0)|383|(0)|386|(0)|620|390|(0)(0)|394|395|396|(0)|399|(0)|402|(0)|617|406|(0)|409|(0)|616|413|(0)|615|416|(0)|614|420|(0)|423|(0)(0)|612|437|438|(0)|441|(0)|609|448|(0)|607|608|452|(0)|606|467|(0)|605|604|480|(0)(0)|483|(0)|602|487|(0)(0)|490|(0)|600|493|(0)|496|(0)|599|499|(0)(0)|502|(0)|597|506|(0)|596|511|512|(0)|595|519|(0)(0)|522|(0)|592|593|526|(0)(0)|529|(0)|590|533|(0)(0)|536|(0)|588|540|(0)|543|(0)|587|546|(0)|549|(0)|552|(0)(0)|555|556|(0)|585|560|(0)(0)|563|(0)|583|566|(0)|582|571|(0)(0)|574) */
    /* JADX WARN: Code restructure failed: missing block: B:436:0x0e09, code lost:
    
        if (r0.b() >= 3) goto L556;
     */
    /* JADX WARN: Code restructure failed: missing block: B:655:0x06f4, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:656:0x06f9, code lost:
    
        r0 = defpackage.u42.n(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:658:0x06f6, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:659:0x06f7, code lost:
    
        r18 = r14;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:264:0x06aa  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x0713  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x0724  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x0742  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x0750 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:284:0x079d A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:288:0x07c9 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:291:0x07ea A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:295:0x081a A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:298:0x083c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:301:0x0861 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:304:0x0877  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x088e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:311:0x08bf A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:315:0x08e1  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x08f9 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:322:0x093c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:325:0x0966  */
    /* JADX WARN: Removed duplicated region for block: B:328:0x0970 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:332:0x098e  */
    /* JADX WARN: Removed duplicated region for block: B:335:0x099f  */
    /* JADX WARN: Removed duplicated region for block: B:338:0x09b2  */
    /* JADX WARN: Removed duplicated region for block: B:341:0x09c5  */
    /* JADX WARN: Removed duplicated region for block: B:344:0x09e4 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:348:0x0a01  */
    /* JADX WARN: Removed duplicated region for block: B:351:0x0a14  */
    /* JADX WARN: Removed duplicated region for block: B:354:0x0a30  */
    /* JADX WARN: Removed duplicated region for block: B:357:0x0a43  */
    /* JADX WARN: Removed duplicated region for block: B:360:0x0a5f  */
    /* JADX WARN: Removed duplicated region for block: B:363:0x0a81  */
    /* JADX WARN: Removed duplicated region for block: B:366:0x0aa4 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:370:0x0ac3  */
    /* JADX WARN: Removed duplicated region for block: B:373:0x0ada  */
    /* JADX WARN: Removed duplicated region for block: B:376:0x0af9  */
    /* JADX WARN: Removed duplicated region for block: B:379:0x0b18  */
    /* JADX WARN: Removed duplicated region for block: B:382:0x0b3a  */
    /* JADX WARN: Removed duplicated region for block: B:385:0x0b59  */
    /* JADX WARN: Removed duplicated region for block: B:388:0x0b6e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:392:0x0bcb  */
    /* JADX WARN: Removed duplicated region for block: B:398:0x0c36  */
    /* JADX WARN: Removed duplicated region for block: B:401:0x0c5f  */
    /* JADX WARN: Removed duplicated region for block: B:404:0x0cb3 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:408:0x0cf6  */
    /* JADX WARN: Removed duplicated region for block: B:411:0x0d33 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:415:0x0d78 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:418:0x0db4 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:422:0x0dd9  */
    /* JADX WARN: Removed duplicated region for block: B:425:0x0de8  */
    /* JADX WARN: Removed duplicated region for block: B:440:0x0e21  */
    /* JADX WARN: Removed duplicated region for block: B:443:0x0e34 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:450:0x0e69 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:454:0x0ea1  */
    /* JADX WARN: Removed duplicated region for block: B:469:0x0edf  */
    /* JADX WARN: Removed duplicated region for block: B:482:0x0f36  */
    /* JADX WARN: Removed duplicated region for block: B:485:0x0f6d A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:489:0x0fbb  */
    /* JADX WARN: Removed duplicated region for block: B:492:0x0fe2 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:495:0x0ffc  */
    /* JADX WARN: Removed duplicated region for block: B:498:0x1024 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:501:0x103a  */
    /* JADX WARN: Removed duplicated region for block: B:504:0x1043 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:508:0x1061  */
    /* JADX WARN: Removed duplicated region for block: B:514:0x1078  */
    /* JADX WARN: Removed duplicated region for block: B:521:0x1093  */
    /* JADX WARN: Removed duplicated region for block: B:524:0x10b1 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:528:0x10f0  */
    /* JADX WARN: Removed duplicated region for block: B:531:0x10f9 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:535:0x111e  */
    /* JADX WARN: Removed duplicated region for block: B:538:0x1127 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:542:0x114d  */
    /* JADX WARN: Removed duplicated region for block: B:545:0x1172 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:548:0x118b  */
    /* JADX WARN: Removed duplicated region for block: B:551:0x119c  */
    /* JADX WARN: Removed duplicated region for block: B:554:0x11be  */
    /* JADX WARN: Removed duplicated region for block: B:558:0x11de A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:562:0x1206  */
    /* JADX WARN: Removed duplicated region for block: B:565:0x1214 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:568:0x1224  */
    /* JADX WARN: Removed duplicated region for block: B:573:0x1233  */
    /* JADX WARN: Removed duplicated region for block: B:577:0x12ec  */
    /* JADX WARN: Removed duplicated region for block: B:580:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:581:0x123d  */
    /* JADX WARN: Removed duplicated region for block: B:584:0x1208  */
    /* JADX WARN: Removed duplicated region for block: B:586:0x11c2  */
    /* JADX WARN: Removed duplicated region for block: B:589:0x1120  */
    /* JADX WARN: Removed duplicated region for block: B:591:0x10f2  */
    /* JADX WARN: Removed duplicated region for block: B:594:0x1095  */
    /* JADX WARN: Removed duplicated region for block: B:598:0x103c  */
    /* JADX WARN: Removed duplicated region for block: B:601:0x0fc6  */
    /* JADX WARN: Removed duplicated region for block: B:603:0x0f38  */
    /* JADX WARN: Removed duplicated region for block: B:613:0x0e14  */
    /* JADX WARN: Removed duplicated region for block: B:619:0x0bee  */
    /* JADX WARN: Removed duplicated region for block: B:621:0x0b47  */
    /* JADX WARN: Removed duplicated region for block: B:622:0x0b25  */
    /* JADX WARN: Removed duplicated region for block: B:623:0x0ae7  */
    /* JADX WARN: Removed duplicated region for block: B:625:0x0a8d  */
    /* JADX WARN: Removed duplicated region for block: B:626:0x0a6b  */
    /* JADX WARN: Removed duplicated region for block: B:627:0x0a1e  */
    /* JADX WARN: Removed duplicated region for block: B:630:0x0968  */
    /* JADX WARN: Removed duplicated region for block: B:633:0x08e3  */
    /* JADX WARN: Removed duplicated region for block: B:636:0x0879  */
    /* JADX WARN: Removed duplicated region for block: B:644:0x0744  */
    /* JADX WARN: Removed duplicated region for block: B:652:0x0701  */
    /* JADX WARN: Type inference failed for: r15v70 */
    /* JADX WARN: Type inference failed for: r15v71, types: [br2, java.lang.Object, ne0] */
    /* JADX WARN: Type inference failed for: r15v83 */
    /* JADX WARN: Type inference failed for: r16v47, types: [boolean] */
    /* JADX WARN: Type inference failed for: r16v48 */
    /* JADX WARN: Type inference failed for: r16v49 */
    /* JADX WARN: Type inference failed for: r30v4, types: [br2, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v104 */
    /* JADX WARN: Type inference failed for: r6v46 */
    /* JADX WARN: Type inference failed for: r6v47, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v37 */
    /* JADX WARN: Type inference failed for: r9v38, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v71 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void a(final defpackage.la5 r115, final defpackage.gk2 r116, final defpackage.dx4 r117, final defpackage.xf2 r118, final int r119, final int r120, final int r121, final boolean r122, final defpackage.zf1 r123, final java.lang.Boolean r124, final boolean r125, final defpackage.zf1 r126, final defpackage.zf1 r127, final defpackage.zf1 r128, final defpackage.zf1 r129, final defpackage.bg1 r130, final defpackage.cu1 r131, final defpackage.qg1 r132, final defpackage.pg1 r133, final defpackage.bg1 r134, final defpackage.q12 r135, final defpackage.kc5 r136, final defpackage.fv0 r137, final defpackage.bg1 r138, final defpackage.bg1 r139, final defpackage.bg1 r140, final defpackage.zf1 r141, final defpackage.io3 r142, final defpackage.pg1 r143, final boolean r144, final defpackage.zf1 r145, final defpackage.ks3 r146, final defpackage.bg1 r147, final defpackage.bg1 r148, final defpackage.zf1 r149, final defpackage.sz1 r150, final defpackage.f44 r151, final defpackage.s85 r152, final defpackage.sy1 r153, final int r154, final defpackage.bg1 r155, final defpackage.s32 r156, final defpackage.la3 r157, final boolean r158, final defpackage.zf1 r159, final defpackage.zf1 r160, defpackage.ih1 r161, final int r162) {
        /*
            Method dump skipped, instructions count: 4952
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qy1.a(la5, gk2, dx4, xf2, int, int, int, boolean, zf1, java.lang.Boolean, boolean, zf1, zf1, zf1, zf1, bg1, cu1, qg1, pg1, bg1, q12, kc5, fv0, bg1, bg1, bg1, zf1, io3, pg1, boolean, zf1, ks3, bg1, bg1, zf1, sz1, f44, s85, sy1, int, bg1, s32, la3, boolean, zf1, zf1, ih1, int):void");
    }

    public static final void b(y4 y4Var, Context context, w83 w83Var) {
        w83Var.setValue(Boolean.TRUE);
        y4Var.a(t57.x(ro3.v, 6));
        List list = cd2.a;
        ArrayList e2 = cd2.e(context);
        int size = e2.size();
        int i = 0;
        while (i < size) {
            Object obj = e2.get(i);
            i++;
            if (pl6.c(context, (Intent) obj) == me2.o) {
                return;
            }
        }
    }

    public static final void c(y4 y4Var, Context context, w83 w83Var) {
        w83Var.setValue(Boolean.TRUE);
        y4Var.a(t57.x(ro3.u, 6));
        Iterator it = e75.a.c(context).iterator();
        while (it.hasNext() && pl6.c(context, (Intent) it.next()) != me2.o) {
        }
    }

    public static final void d(ai0 ai0Var, o01 o01Var, w83 w83Var, eg0 eg0Var, w83 w83Var2, w83 w83Var3) {
        ne0 ne0Var = null;
        kp0.M(ai0Var, null, new my1(o01Var, ne0Var, (byte) 2), 3);
        w83Var.setValue(false);
        kp0.M(ai0Var, null, new zf0(eg0Var, ne0Var, (byte) 3), 3);
        w83Var2.setValue(false);
        y(w83Var3, false);
    }

    public static final void e(ai0 ai0Var, w83 w83Var, fz1 fz1Var, ku1 ku1Var, boolean z) {
        ne0 ne0Var = null;
        if (((ku1) w83Var.getValue()) == ku1Var) {
            w83Var.setValue(null);
        }
        kp0.M(ai0Var, null, new mg0((Object) fz1Var, (Object) ku1Var, z, ne0Var, (byte) 3), 3);
    }

    public static final void f(y4 y4Var, ai0 ai0Var, w83 w83Var, hn4 hn4Var, gk2 gk2Var, hi1 hi1Var) {
        ne0 ne0Var = null;
        if (((hi1) w83Var.getValue()) == hi1Var) {
            w83Var.setValue(null);
        }
        ki1 ki1Var = (ki1) hn4Var.getValue();
        if (ki1Var == null || !ki1Var.a() || ki1Var.c(hi1Var)) {
            return;
        }
        String lowerCase = hi1Var.name().toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        y4Var.a(t57.o(lowerCase));
        kp0.M(ai0Var, null, new gy1((Object) gk2Var, (Object) hi1Var, ne0Var, (byte) 4), 3);
    }

    public static final fb5 g(w83 w83Var) {
        return (fb5) w83Var.getValue();
    }

    public static final pg1 h(w83 w83Var) {
        return (pg1) w83Var.getValue();
    }

    public static final ku1 i(w83 w83Var) {
        return (ku1) w83Var.getValue();
    }

    public static final boolean j(w83 w83Var) {
        return ((Boolean) w83Var.getValue()).booleanValue();
    }

    public static final vy3 k(w83 w83Var) {
        return (vy3) w83Var.getValue();
    }

    public static final u32 l(w83 w83Var) {
        return (u32) w83Var.getValue();
    }

    public static final z8 m(hn4 hn4Var) {
        return (z8) hn4Var.getValue();
    }

    public static final boolean n(hn4 hn4Var) {
        return ((Boolean) hn4Var.getValue()).booleanValue();
    }

    public static final vy3 o(w83 w83Var) {
        return (vy3) w83Var.getValue();
    }

    /* JADX WARN: Code restructure failed: missing block: B:201:0x06b1, code lost:
    
        if (r5 == r2) goto L279;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0357  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0372  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0378  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0380  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0386  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x038f  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0392  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x039a  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x03a8 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:126:0x03b7  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x03c5 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:133:0x03de A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:140:0x03f9 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0419 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:148:0x043c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0479  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0490 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:159:0x04a2  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x04c3  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x04e4  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0526  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0538  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x055e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0575  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0587  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x05b9 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:200:0x06af  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x06e6 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0705  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0740 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:217:0x075c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0792 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:224:0x07c5 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:227:0x07dd  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x0813  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0834  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x095a  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x0978  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x09e2  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x0a0b  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x0a78  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x0acc  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x0b0a  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x0b23  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x0b34  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x0b54  */
    /* JADX WARN: Removed duplicated region for block: B:303:0x0bb0  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x0c83  */
    /* JADX WARN: Removed duplicated region for block: B:313:0x0cf5 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:316:0x0d04  */
    /* JADX WARN: Removed duplicated region for block: B:323:0x0d69  */
    /* JADX WARN: Removed duplicated region for block: B:338:0x0da9 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:341:0x0dcf A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:344:0x0df1  */
    /* JADX WARN: Removed duplicated region for block: B:347:0x0e4e  */
    /* JADX WARN: Removed duplicated region for block: B:350:0x0e7d  */
    /* JADX WARN: Removed duplicated region for block: B:353:0x0ec8  */
    /* JADX WARN: Removed duplicated region for block: B:356:0x0f97  */
    /* JADX WARN: Removed duplicated region for block: B:359:0x116e  */
    /* JADX WARN: Removed duplicated region for block: B:364:0x1178  */
    /* JADX WARN: Removed duplicated region for block: B:365:0x0fa2  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:419:0x0ed5  */
    /* JADX WARN: Removed duplicated region for block: B:447:0x0e87  */
    /* JADX WARN: Removed duplicated region for block: B:454:0x0e58  */
    /* JADX WARN: Removed duplicated region for block: B:458:0x0dfb  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:474:0x0d29  */
    /* JADX WARN: Removed duplicated region for block: B:477:0x0ca9  */
    /* JADX WARN: Removed duplicated region for block: B:478:0x0bbf  */
    /* JADX WARN: Removed duplicated region for block: B:491:0x0b1c  */
    /* JADX WARN: Removed duplicated region for block: B:493:0x0af8  */
    /* JADX WARN: Removed duplicated region for block: B:494:0x0a89  */
    /* JADX WARN: Removed duplicated region for block: B:497:0x0a64  */
    /* JADX WARN: Removed duplicated region for block: B:498:0x09f4  */
    /* JADX WARN: Removed duplicated region for block: B:499:0x0989  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0170 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:500:0x096b  */
    /* JADX WARN: Removed duplicated region for block: B:511:0x0944  */
    /* JADX WARN: Removed duplicated region for block: B:512:0x081d  */
    /* JADX WARN: Removed duplicated region for block: B:518:0x0723  */
    /* JADX WARN: Removed duplicated region for block: B:521:0x06b4  */
    /* JADX WARN: Removed duplicated region for block: B:523:0x0594  */
    /* JADX WARN: Removed duplicated region for block: B:524:0x0578  */
    /* JADX WARN: Removed duplicated region for block: B:529:0x050e  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x019e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:531:0x0514  */
    /* JADX WARN: Removed duplicated region for block: B:534:0x0518  */
    /* JADX WARN: Removed duplicated region for block: B:535:0x0510  */
    /* JADX WARN: Removed duplicated region for block: B:536:0x04c8  */
    /* JADX WARN: Removed duplicated region for block: B:537:0x04a5  */
    /* JADX WARN: Removed duplicated region for block: B:539:0x047d  */
    /* JADX WARN: Removed duplicated region for block: B:545:0x03ba  */
    /* JADX WARN: Removed duplicated region for block: B:547:0x039d  */
    /* JADX WARN: Removed duplicated region for block: B:549:0x0383  */
    /* JADX WARN: Removed duplicated region for block: B:550:0x037b  */
    /* JADX WARN: Removed duplicated region for block: B:551:0x0375  */
    /* JADX WARN: Removed duplicated region for block: B:552:0x0361  */
    /* JADX WARN: Removed duplicated region for block: B:557:0x029f A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:558:0x027d  */
    /* JADX WARN: Removed duplicated region for block: B:559:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:560:0x025a  */
    /* JADX WARN: Removed duplicated region for block: B:561:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:563:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:564:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:565:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:568:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:572:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0207 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x026b  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0271  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x028e  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x02b7 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x02cc A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x033b  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0348  */
    /* JADX WARN: Type inference failed for: r15v44 */
    /* JADX WARN: Type inference failed for: r15v45, types: [boolean, byte, int] */
    /* JADX WARN: Type inference failed for: r15v68 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void p(final defpackage.la5 r91, final boolean r92, defpackage.zf1 r93, defpackage.sz1 r94, final defpackage.yy0 r95, final defpackage.w83 r96, final defpackage.xf2 r97, final defpackage.eg0 r98, final defpackage.fv0 r99, final defpackage.gk2 r100, defpackage.y84 r101, final defpackage.ai0 r102, final android.content.Context r103, defpackage.zf1 r104, final defpackage.y4 r105, final boolean r106, defpackage.ks3 r107, defpackage.io3 r108, final defpackage.zf1 r109, defpackage.f44 r110, final defpackage.s85 r111, boolean r112, defpackage.kb5 r113, defpackage.zf1 r114, boolean r115, final defpackage.zf1 r116, final defpackage.k13 r117, defpackage.hs3 r118, final defpackage.w83 r119, defpackage.w83 r120, final defpackage.w83 r121, final defpackage.fz1 r122, final defpackage.w83 r123, final defpackage.w83 r124, defpackage.hn4 r125, final defpackage.w83 r126, defpackage.hn4 r127, defpackage.w83 r128, final defpackage.w83 r129, final defpackage.w83 r130, final defpackage.zf1 r131, final defpackage.zf1 r132, final defpackage.sy1 r133, final defpackage.kz2 r134, final java.lang.Boolean r135, final defpackage.bg1 r136, final int r137, final int r138, final defpackage.w83 r139, final defpackage.bg1 r140, final defpackage.q12 r141, final defpackage.mo3 r142, final defpackage.k13 r143, final defpackage.w83 r144, final defpackage.k13 r145, final defpackage.bg1 r146, final defpackage.k13 r147, final java.lang.String r148, final defpackage.bg1 r149, final defpackage.w83 r150, final defpackage.w83 r151, final boolean r152, final defpackage.zf1 r153, final java.lang.String r154, final defpackage.pg1 r155, final defpackage.bg1 r156, final defpackage.k13 r157, final defpackage.o01 r158, final defpackage.hn4 r159, final defpackage.dx4 r160, final defpackage.hn4 r161, final defpackage.w83 r162, final defpackage.w83 r163, final defpackage.w83 r164, final defpackage.w83 r165, final defpackage.w83 r166, final defpackage.w83 r167, final defpackage.w83 r168, final defpackage.w83 r169, final defpackage.w83 r170, final defpackage.w83 r171, final defpackage.w83 r172, final defpackage.w83 r173, final defpackage.qm3 r174, final defpackage.w83 r175, final defpackage.w83 r176, final defpackage.w83 r177, final defpackage.w83 r178, final defpackage.w83 r179, defpackage.bg1 r180, final defpackage.w83 r181, defpackage.cu1 r182, defpackage.qg1 r183, defpackage.pg1 r184, defpackage.s32 r185, final defpackage.mo1 r186, final defpackage.el1 r187, final defpackage.w83 r188, defpackage.hn4 r189, defpackage.w83 r190, boolean r191, defpackage.zf1 r192, defpackage.zf1 r193, defpackage.ih1 r194, int r195) {
        /*
            Method dump skipped, instructions count: 4498
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qy1.p(la5, boolean, zf1, sz1, yy0, w83, xf2, eg0, fv0, gk2, y84, ai0, android.content.Context, zf1, y4, boolean, ks3, io3, zf1, f44, s85, boolean, kb5, zf1, boolean, zf1, k13, hs3, w83, w83, w83, fz1, w83, w83, hn4, w83, hn4, w83, w83, w83, zf1, zf1, sy1, kz2, java.lang.Boolean, bg1, int, int, w83, bg1, q12, mo3, k13, w83, k13, bg1, k13, java.lang.String, bg1, w83, w83, boolean, zf1, java.lang.String, pg1, bg1, k13, o01, hn4, dx4, hn4, w83, w83, w83, w83, w83, w83, w83, w83, w83, w83, w83, w83, qm3, w83, w83, w83, w83, w83, bg1, w83, cu1, qg1, pg1, s32, mo1, el1, w83, hn4, w83, boolean, zf1, zf1, ih1, int):void");
    }

    public static final boolean q(w83 w83Var) {
        return ((Boolean) w83Var.getValue()).booleanValue();
    }

    public static final int r(qm3 qm3Var) {
        return qm3Var.h();
    }

    public static final boolean s(w83 w83Var) {
        return ((Boolean) w83Var.getValue()).booleanValue();
    }

    public static final boolean t(w83 w83Var) {
        return ((Boolean) w83Var.getValue()).booleanValue();
    }

    public static final boolean u(hn4 hn4Var) {
        return ((Boolean) hn4Var.getValue()).booleanValue();
    }

    public static final boolean v(w83 w83Var) {
        return ((Boolean) w83Var.getValue()).booleanValue();
    }

    public static final boolean w(hn4 hn4Var) {
        return ((Boolean) hn4Var.getValue()).booleanValue();
    }

    public static final boolean x(w83 w83Var) {
        return ((Boolean) w83Var.getValue()).booleanValue();
    }

    public static final void y(w83 w83Var, boolean z) {
        w83Var.setValue(Boolean.valueOf(z));
    }

    public static final boolean z(w83 w83Var) {
        return ((Boolean) w83Var.getValue()).booleanValue();
    }
}
