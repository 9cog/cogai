package defpackage;
/* compiled from: PG */
/* renamed from: ard  reason: default package */
/* loaded from: classes.dex */
public final class ard extends aij {
    public static final ard c = new ard();

    private ard() {
        super(8, 9);
    }

    @Override // defpackage.aij
    public final void a(ajm ajmVar) {
        ajmVar.g("ALTER TABLE workspec ADD COLUMN `run_in_foreground` INTEGER NOT NULL DEFAULT 0");
    }
}
