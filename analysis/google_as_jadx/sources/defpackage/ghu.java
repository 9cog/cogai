package defpackage;
/* compiled from: PG */
/* renamed from: ghu  reason: default package */
/* loaded from: classes.dex */
public final class ghu extends aij {
    public ghu() {
        super(41, 42);
    }

    @Override // defpackage.aij
    public final void b(bdx bdxVar) {
        wp.x(bdxVar, "CREATE TABLE IF NOT EXISTS `photo` (`uri` TEXT NOT NULL, `thumbnail` BLOB, PRIMARY KEY(`uri`))");
    }
}
