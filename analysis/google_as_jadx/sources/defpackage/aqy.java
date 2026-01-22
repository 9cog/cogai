package defpackage;
/* compiled from: PG */
/* renamed from: aqy  reason: default package */
/* loaded from: classes.dex */
public final class aqy extends aij {
    public static final aqy c = new aqy();

    private aqy() {
        super(1, 2);
    }

    @Override // defpackage.aij
    public final void a(ajm ajmVar) {
        ajmVar.g("\n    CREATE TABLE IF NOT EXISTS `SystemIdInfo` (`work_spec_id` TEXT NOT NULL, `system_id`\n    INTEGER NOT NULL, PRIMARY KEY(`work_spec_id`), FOREIGN KEY(`work_spec_id`)\n    REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )\n    ");
        ajmVar.g("\n    INSERT INTO SystemIdInfo(work_spec_id, system_id)\n    SELECT work_spec_id, alarm_id AS system_id FROM alarmInfo\n    ");
        ajmVar.g("DROP TABLE IF EXISTS alarmInfo");
        ajmVar.g("\n                INSERT OR IGNORE INTO worktag(tag, work_spec_id)\n                SELECT worker_class_name AS tag, id AS work_spec_id FROM workspec\n                ");
    }
}
