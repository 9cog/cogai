package defpackage;
/* compiled from: PG */
/* renamed from: evh  reason: default package */
/* loaded from: classes.dex */
public final class evh extends aij {
    public evh() {
        super(3, 4);
    }

    @Override // defpackage.aij
    public final void a(ajm ajmVar) {
        ajmVar.g("CREATE TABLE IF NOT EXISTS `echo_in_app_interaction_event`(\n  `echo_in_app_interaction_event_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,\n  `trigger_time` INTEGER NOT NULL, \n  `package_name` TEXT NOT NULL,\n  `conversation_title` TEXT NOT NULL,\n  `chat_event_type` INTEGER NOT NULL\n);");
    }
}
