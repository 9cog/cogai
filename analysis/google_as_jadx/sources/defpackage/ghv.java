package defpackage;
/* compiled from: PG */
/* renamed from: ghv  reason: default package */
/* loaded from: classes.dex */
public final class ghv extends aij {
    private final aii c;

    public ghv() {
        super(42, 43);
        this.c = new ghe(1);
    }

    @Override // defpackage.aij
    public final void b(bdx bdxVar) {
        wp.x(bdxVar, "DROP TABLE `photo`");
        wp.x(bdxVar, "CREATE TABLE IF NOT EXISTS `media` (`uri` TEXT NOT NULL, `thumbnail` BLOB, `type` TEXT, PRIMARY KEY(`uri`))");
        aaw.g(this.c, bdxVar);
    }
}
