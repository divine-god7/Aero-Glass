package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class gf2 extends q43 {
    public final /* synthetic */ byte c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gf2(int i, int i2, byte b) {
        super(i, i2);
        this.c = b;
    }

    @Override // defpackage.q43
    public final void a(b54 b54Var) {
        byte b = this.c;
        b54Var.getClass();
        switch (b) {
            case u42.s /* 0 */:
                or4.s(b54Var, "CREATE TABLE IF NOT EXISTS `home_pages` (`id` INTEGER NOT NULL, `position` INTEGER NOT NULL, PRIMARY KEY(`id`))");
                or4.s(b54Var, "CREATE TABLE IF NOT EXISTS `home_items` (`id` INTEGER NOT NULL, `container` TEXT NOT NULL, `containerId` INTEGER NOT NULL, `position` INTEGER NOT NULL, `type` TEXT NOT NULL, `packageName` TEXT, `activityName` TEXT, `profileId` INTEGER, `shortcutId` TEXT, `title` TEXT, `spanColumns` INTEGER NOT NULL, `spanRows` INTEGER NOT NULL, PRIMARY KEY(`id`))");
                or4.s(b54Var, "CREATE INDEX IF NOT EXISTS `index_home_items_container_containerId_position` ON `home_items` (`container`, `containerId`, `position`)");
                break;
            case 1:
                or4.s(b54Var, "ALTER TABLE `apps` ADD COLUMN `category` TEXT DEFAULT NULL");
                break;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                or4.s(b54Var, "ALTER TABLE `home_items` ADD COLUMN `appWidgetId` INTEGER DEFAULT NULL");
                break;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                or4.s(b54Var, "ALTER TABLE `home_items` ADD COLUMN `widgetConfig` TEXT DEFAULT NULL");
                break;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                or4.s(b54Var, "CREATE TABLE IF NOT EXISTS `launches` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `key` TEXT NOT NULL, `time` INTEGER NOT NULL)");
                or4.s(b54Var, "CREATE INDEX IF NOT EXISTS `index_launches_key` ON `launches` (`key`)");
                or4.s(b54Var, "CREATE INDEX IF NOT EXISTS `index_launches_time` ON `launches` (`time`)");
                break;
            case 5:
                or4.s(b54Var, "ALTER TABLE `apps` ADD COLUMN `installed` INTEGER NOT NULL DEFAULT 0");
                break;
            case 6:
                or4.s(b54Var, "CREATE TABLE IF NOT EXISTS `app_overrides` (`packageName` TEXT NOT NULL, `activityName` TEXT NOT NULL, `profileId` INTEGER NOT NULL, `label` TEXT, `hidden` INTEGER NOT NULL, PRIMARY KEY(`packageName`, `activityName`, `profileId`))");
                break;
            default:
                or4.s(b54Var, "ALTER TABLE `app_overrides` ADD COLUMN `icon` TEXT DEFAULT NULL");
                break;
        }
    }
}
