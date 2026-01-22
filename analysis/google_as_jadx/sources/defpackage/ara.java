package defpackage;
/* compiled from: PG */
/* renamed from: ara  reason: default package */
/* loaded from: classes.dex */
public final class ara extends aij {
    public static final ara c = new ara();

    private ara() {
        super(4, 5);
    }

    @Override // defpackage.aij
    public final void a(ajm ajmVar) {
        ajmVar.g("ALTER TABLE workspec ADD COLUMN `trigger_content_update_delay` INTEGER NOT NULL DEFAULT -1");
        ajmVar.g("ALTER TABLE workspec ADD COLUMN `trigger_max_content_delay` INTEGER NOT NULL DEFAULT -1");
    }
}
