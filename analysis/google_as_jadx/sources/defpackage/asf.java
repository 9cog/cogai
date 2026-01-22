package defpackage;
/* compiled from: PG */
/* renamed from: asf  reason: default package */
/* loaded from: classes.dex */
public final class asf extends aij {
    public asf() {
        super(20, 21);
    }

    @Override // defpackage.aij
    public final void a(ajm ajmVar) {
        ajmVar.g("ALTER TABLE `WorkSpec` ADD COLUMN `required_network_request` BLOB NOT NULL DEFAULT x''");
    }
}
