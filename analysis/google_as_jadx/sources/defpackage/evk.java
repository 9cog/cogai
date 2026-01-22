package defpackage;
/* compiled from: PG */
/* renamed from: evk  reason: default package */
/* loaded from: classes.dex */
public final class evk extends aij {
    public evk() {
        super(6, 7);
    }

    @Override // defpackage.aij
    public final void a(ajm ajmVar) {
        ajmVar.g("CREATE TABLE IF NOT EXISTS `chat_message_event`(\n  `chat_message_event_id` INTEGER PRIMARY KEY AUTOINCREMENT,\n  `package_name` TEXT NOT NULL,\n  `shortcut_id` TEXT NOT NULL,\n  `user_id` INTEGER NOT NULL,\n  `trigger_time` INTEGER NOT NULL,\n  `message_type` INTEGER NOT NULL\n);");
    }
}
