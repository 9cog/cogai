package defpackage;
/* compiled from: PG */
/* renamed from: ghp  reason: default package */
/* loaded from: classes.dex */
public final class ghp extends aij {
    public ghp() {
        super(33, 34);
    }

    @Override // defpackage.aij
    public final void b(bdx bdxVar) {
        wp.x(bdxVar, "CREATE TABLE IF NOT EXISTS `pack_indexing_status` (`pack_name` TEXT NOT NULL, `status` TEXT, `created_timestamp` INTEGER NOT NULL, PRIMARY KEY(`pack_name`))");
    }
}
