package defpackage;
/* compiled from: PG */
/* renamed from: blu  reason: default package */
/* loaded from: classes.dex */
final class blu extends aij {
    public blu() {
        super(4, 5);
    }

    @Override // defpackage.aij
    public final void a(ajm ajmVar) {
        ajmVar.d();
        ajmVar.g("ALTER TABLE actions  ADD COLUMN vertical TEXT");
        ajmVar.g("ALTER TABLE actions  ADD COLUMN is_random INTEGER NOT NULL DEFAULT 1");
        ajmVar.g("ALTER TABLE actions   ADD COLUMN selections TEXT");
        ajmVar.h();
        ajmVar.f();
        ((lpe) ((lpe) blv.a.f()).j("com/google/android/apps/miphone/aiai/actions/data/federated/ActionDatabaseMigrator$1", "migrate", 30, "ActionDatabaseMigrator.java")).s("Database successfully migrated from schema v4 to v5");
    }
}
