package defpackage;
/* compiled from: PG */
/* renamed from: ghs  reason: default package */
/* loaded from: classes.dex */
public final class ghs extends aij {
    public ghs() {
        super(38, 39);
    }

    @Override // defpackage.aij
    public final void b(bdx bdxVar) {
        wp.x(bdxVar, "CREATE TABLE IF NOT EXISTS `q2d` (`query` TEXT NOT NULL, `user_id` INTEGER NOT NULL, `week_nbr` INTEGER NOT NULL, `day_of_week` INTEGER NOT NULL, `query_feature` BLOB, `doc_features` BLOB, PRIMARY KEY(`query`, `user_id`, `week_nbr`, `day_of_week`))");
    }
}
