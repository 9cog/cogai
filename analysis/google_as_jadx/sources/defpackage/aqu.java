package defpackage;
/* compiled from: PG */
/* renamed from: aqu  reason: default package */
/* loaded from: classes.dex */
public final class aqu extends aij {
    public static final aqu c = new aqu();

    private aqu() {
        super(11, 12);
    }

    @Override // defpackage.aij
    public final void a(ajm ajmVar) {
        ajmVar.g("ALTER TABLE workspec ADD COLUMN `out_of_quota_policy` INTEGER NOT NULL DEFAULT 0");
    }
}
