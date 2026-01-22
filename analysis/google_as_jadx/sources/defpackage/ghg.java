package defpackage;
/* compiled from: PG */
/* renamed from: ghg  reason: default package */
/* loaded from: classes.dex */
public final class ghg extends aij {
    public ghg() {
        super(2, 3);
    }

    @Override // defpackage.aij
    public final void a(ajm ajmVar) {
        ajmVar.g("CREATE TABLE IF NOT EXISTS `device_content` (`id` LONG, `uri` TEXT, `title` TEXT, `type` TEXT, `artist` TEXT, `album` TEXT, `metadata` TEXT, PRIMARY KEY(`id`))");
    }
}
