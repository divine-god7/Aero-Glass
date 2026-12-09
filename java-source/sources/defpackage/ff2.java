package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ff2 extends q43 {
    public final /* synthetic */ byte c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ff2(byte b) {
        super(10, 11);
        this.c = b;
        switch (b) {
            case 1:
                super(9, 10);
                break;
            default:
                break;
        }
    }

    @Override // defpackage.q43
    public final void a(b54 b54Var) {
        byte b = this.c;
        b54Var.getClass();
        switch (b) {
            case u42.s /* 0 */:
                or4.s(b54Var, "ALTER TABLE `home_items` ADD COLUMN `cellColumn` INTEGER DEFAULT NULL");
                or4.s(b54Var, "ALTER TABLE `home_items` ADD COLUMN `cellRow` INTEGER DEFAULT NULL");
                break;
            default:
                or4.s(b54Var, "ALTER TABLE `home_items` ADD COLUMN `depth` TEXT DEFAULT NULL");
                break;
        }
    }
}
