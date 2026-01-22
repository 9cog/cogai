package defpackage;
/* compiled from: PG */
/* renamed from: asg  reason: default package */
/* loaded from: classes.dex */
public final class asg extends aij {
    public asg() {
        super(22, 23);
    }

    @Override // defpackage.aij
    public final void a(ajm ajmVar) {
        ajmVar.g("ALTER TABLE `WorkSpec` ADD COLUMN `trace_tag` TEXT DEFAULT NULL");
    }
}
