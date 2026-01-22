package defpackage;
/* compiled from: PG */
/* renamed from: arb  reason: default package */
/* loaded from: classes.dex */
public final class arb extends aij {
    public static final arb c = new arb();

    private arb() {
        super(6, 7);
    }

    @Override // defpackage.aij
    public final void a(ajm ajmVar) {
        ajmVar.g("\n    CREATE TABLE IF NOT EXISTS `WorkProgress` (`work_spec_id` TEXT NOT NULL, `progress`\n    BLOB NOT NULL, PRIMARY KEY(`work_spec_id`), FOREIGN KEY(`work_spec_id`)\n    REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )\n    ");
    }
}
