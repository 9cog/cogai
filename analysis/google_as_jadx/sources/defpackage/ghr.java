package defpackage;
/* compiled from: PG */
/* renamed from: ghr  reason: default package */
/* loaded from: classes.dex */
public final class ghr extends aij {
    public ghr() {
        super(35, 36);
    }

    @Override // defpackage.aij
    public final void b(bdx bdxVar) {
        wp.x(bdxVar, "ALTER TABLE `app_info` ADD COLUMN `keywords_breakpoint_info` TEXT DEFAULT NULL");
        wp.x(bdxVar, "ALTER TABLE `app_info` ADD COLUMN `categories_breakpoint_info` TEXT DEFAULT NULL");
    }
}
