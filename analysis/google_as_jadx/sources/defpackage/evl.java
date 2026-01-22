package defpackage;
/* compiled from: PG */
/* renamed from: evl  reason: default package */
/* loaded from: classes.dex */
public final class evl extends aij {
    public evl() {
        super(7, 8);
    }

    @Override // defpackage.aij
    public final void a(ajm ajmVar) {
        ajmVar.g("CREATE TABLE IF NOT EXISTS `fa_score_p_corpus`(\n  `fa_score_p_corpus_id` INTEGER PRIMARY KEY AUTOINCREMENT,\n  `trigger_time` INTEGER NOT NULL,\n  `result_type` INTEGER NOT NULL,\n  `query_length` INTEGER NOT NULL,\n  `probability` REAL NOT NULL\n);");
        ajmVar.g("CREATE UNIQUE INDEX IF NOT EXISTS `index_fa_score_p_corpus_result_type_query_length`\nON `fa_score_p_corpus` (`result_type`, `query_length`);");
        ajmVar.g("CREATE TABLE IF NOT EXISTS `fa_score_p_query`(\n  `fa_score_p_query_id` INTEGER PRIMARY KEY AUTOINCREMENT,\n  `trigger_time` INTEGER NOT NULL,\n  `result_type` INTEGER NOT NULL,\n  `query` TEXT NOT NULL,\n  `probability` REAL NOT NULL\n);");
        ajmVar.g("CREATE UNIQUE INDEX IF NOT EXISTS `index_fa_score_p_query_result_type_query`\nON `fa_score_p_query` (`result_type`, `query`);");
    }
}
