package defpackage;
/* compiled from: PG */
/* renamed from: ghh  reason: default package */
/* loaded from: classes.dex */
public final class ghh extends aij {
    public ghh() {
        super(3, 4);
    }

    @Override // defpackage.aij
    public final void a(ajm ajmVar) {
        ajmVar.g("CREATE TABLE IF NOT EXISTS `entity_info` (`mid` TEXT  NOT NULL, `entity_title` TEXT, `type` TEXT, PRIMARY KEY(`mid`))");
    }
}
