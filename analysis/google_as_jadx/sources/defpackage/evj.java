package defpackage;
/* compiled from: PG */
/* renamed from: evj  reason: default package */
/* loaded from: classes.dex */
public final class evj extends aij {
    public evj() {
        super(5, 6);
    }

    @Override // defpackage.aij
    public final void a(ajm ajmVar) {
        ajmVar.g("CREATE TABLE IF NOT EXISTS `zero_state_blocked_target`(\n  `zero_state_blocked_target_id` INTEGER PRIMARY KEY AUTOINCREMENT,\n  `trigger_time` INTEGER NOT NULL, \n  `docId` TEXT NOT NULL\n);");
        ajmVar.g("CREATE UNIQUE INDEX IF NOT EXISTS `index_zero_state_blocked_target_docId` \nON `zero_state_blocked_target` (`docId`);");
    }
}
