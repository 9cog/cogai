package defpackage;
/* compiled from: PG */
/* renamed from: ghl  reason: default package */
/* loaded from: classes.dex */
public final class ghl extends aij {
    public ghl() {
        super(39, 40);
    }

    @Override // defpackage.aij
    public final void a(ajm ajmVar) {
        ajmVar.g("DELETE FROM app_info WHERE id NOT IN (SELECT MAX(id) FROM app_info GROUP BY `user_id`, `package_name`, `class_name`, `title`)");
        ajmVar.g("CREATE UNIQUE INDEX IF NOT EXISTS `index_app_info_user_id_package_name_class_name_title` ON `app_info` (`user_id`, `package_name`, `class_name`, `title`)");
    }
}
