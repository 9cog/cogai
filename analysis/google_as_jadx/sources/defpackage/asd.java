package defpackage;
/* compiled from: PG */
/* renamed from: asd  reason: default package */
/* loaded from: classes.dex */
public final class asd extends aij {
    public asd() {
        super(18, 19);
    }

    @Override // defpackage.aij
    public final void a(ajm ajmVar) {
        ajmVar.g("ALTER TABLE `WorkSpec` ADD COLUMN `stop_reason` INTEGER NOT NULL DEFAULT -256");
    }
}
