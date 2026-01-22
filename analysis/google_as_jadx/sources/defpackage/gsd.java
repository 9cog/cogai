package defpackage;

import com.google.android.apps.miphone.aiai.translate.settings.data.LanguageDatabase_Impl;
import java.util.HashMap;
import java.util.HashSet;
/* compiled from: PG */
/* renamed from: gsd  reason: default package */
/* loaded from: classes.dex */
public final class gsd extends agt {
    final /* synthetic */ LanguageDatabase_Impl d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gsd(LanguageDatabase_Impl languageDatabase_Impl) {
        super(4, "d7a430f02ba0cc1aac2321f07e07e8be", "0f42d2acc7d735cfc9b48c564d6e7a87");
        this.d = languageDatabase_Impl;
    }

    @Override // defpackage.agt
    public final void c(bdx bdxVar) {
        wp.x(bdxVar, "CREATE TABLE IF NOT EXISTS `language` (`name` TEXT NOT NULL, `usage` INTEGER NOT NULL, `size` INTEGER NOT NULL, `preference` INTEGER NOT NULL, `target` INTEGER NOT NULL, `capability` INTEGER NOT NULL, `use_area` INTEGER NOT NULL, PRIMARY KEY(`name`))");
        wp.x(bdxVar, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        wp.x(bdxVar, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'd7a430f02ba0cc1aac2321f07e07e8be')");
    }

    @Override // defpackage.agt
    public final void d(bdx bdxVar) {
        wp.x(bdxVar, "DROP TABLE IF EXISTS `language`");
    }

    @Override // defpackage.agt
    public final void e(bdx bdxVar) {
        this.d.y(bdxVar);
    }

    @Override // defpackage.agt
    public final void f(bdx bdxVar) {
        wl.A(bdxVar);
    }

    @Override // defpackage.agt
    public final ngw g(bdx bdxVar) {
        HashMap hashMap = new HashMap(7);
        hashMap.put("name", new aiw("name", "TEXT", true, 1, null, 1));
        hashMap.put("usage", new aiw("usage", "INTEGER", true, 0, null, 1));
        hashMap.put("size", new aiw("size", "INTEGER", true, 0, null, 1));
        hashMap.put("preference", new aiw("preference", "INTEGER", true, 0, null, 1));
        hashMap.put("target", new aiw("target", "INTEGER", true, 0, null, 1));
        hashMap.put("capability", new aiw("capability", "INTEGER", true, 0, null, 1));
        hashMap.put("use_area", new aiw("use_area", "INTEGER", true, 0, null, 1));
        aiz aizVar = new aiz("language", hashMap, new HashSet(0), new HashSet(0));
        aiz w = wo.w(bdxVar, "language");
        if (!wo.m(aizVar, w)) {
            return new ngw(false, bfn.b(w, aizVar, "language(com.google.android.apps.miphone.aiai.translate.settings.data.LanguageEntity).\n Expected:\n"));
        }
        return new ngw(true, (String) null);
    }

    @Override // defpackage.agt
    public final void a() {
    }

    @Override // defpackage.agt
    public final void b() {
    }
}
