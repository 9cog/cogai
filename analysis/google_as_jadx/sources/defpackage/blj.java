package defpackage;

import com.google.android.apps.miphone.aiai.actions.data.ActionInvocationDatabase_Impl;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
/* compiled from: PG */
/* renamed from: blj  reason: default package */
/* loaded from: classes.dex */
public final class blj extends agt {
    final /* synthetic */ ActionInvocationDatabase_Impl d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public blj(ActionInvocationDatabase_Impl actionInvocationDatabase_Impl) {
        super(1, "807020ae8658310c74f8c61cfb6c6894", "e1d00119fdf0d0a54641abcf6bdf60fa");
        this.d = actionInvocationDatabase_Impl;
    }

    @Override // defpackage.agt
    public final void c(bdx bdxVar) {
        wp.x(bdxVar, "CREATE TABLE IF NOT EXISTS `action_invocations` (`app_key` TEXT NOT NULL, `frequency_score` REAL NOT NULL, `last_invoke_time_in_millis` INTEGER NOT NULL, PRIMARY KEY(`app_key`))");
        wp.x(bdxVar, "CREATE TABLE IF NOT EXISTS `action_invocation_meta` (`table_name` TEXT NOT NULL, `last_updated_time_in_millis` INTEGER NOT NULL, PRIMARY KEY(`table_name`))");
        wp.x(bdxVar, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        wp.x(bdxVar, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '807020ae8658310c74f8c61cfb6c6894')");
    }

    @Override // defpackage.agt
    public final void d(bdx bdxVar) {
        wp.x(bdxVar, "DROP TABLE IF EXISTS `action_invocations`");
        wp.x(bdxVar, "DROP TABLE IF EXISTS `action_invocation_meta`");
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
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("app_key", new aiw("app_key", "TEXT", true, 1, null, 1));
        linkedHashMap.put("frequency_score", new aiw("frequency_score", "REAL", true, 0, null, 1));
        linkedHashMap.put("last_invoke_time_in_millis", new aiw("last_invoke_time_in_millis", "INTEGER", true, 0, null, 1));
        aiz aizVar = new aiz("action_invocations", linkedHashMap, new LinkedHashSet(), new LinkedHashSet());
        aiz w = wo.w(bdxVar, "action_invocations");
        if (!wo.m(aizVar, w)) {
            return new ngw(false, a.ao(w, aizVar, "action_invocations(com.google.android.apps.miphone.aiai.actions.data.ActionInvocation).\n Expected:\n", "\n Found:\n"));
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        linkedHashMap2.put("table_name", new aiw("table_name", "TEXT", true, 1, null, 1));
        linkedHashMap2.put("last_updated_time_in_millis", new aiw("last_updated_time_in_millis", "INTEGER", true, 0, null, 1));
        aiz aizVar2 = new aiz("action_invocation_meta", linkedHashMap2, new LinkedHashSet(), new LinkedHashSet());
        aiz w2 = wo.w(bdxVar, "action_invocation_meta");
        if (!wo.m(aizVar2, w2)) {
            return new ngw(false, a.ao(w2, aizVar2, "action_invocation_meta(com.google.android.apps.miphone.aiai.actions.data.ActionInvocationMeta).\n Expected:\n", "\n Found:\n"));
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
