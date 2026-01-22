package defpackage;

import com.google.android.apps.miphone.aiai.actions.data.federated.ActionDatabase_Impl;
import java.util.HashMap;
import java.util.HashSet;
/* compiled from: PG */
/* renamed from: blw  reason: default package */
/* loaded from: classes.dex */
public final class blw extends agt {
    final /* synthetic */ ActionDatabase_Impl d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public blw(ActionDatabase_Impl actionDatabase_Impl) {
        super(5, "cafc4dc42da4057c2f1ff16c4ff3b276", "e7f6ae090a162b2e80a3f9af85f15797");
        this.d = actionDatabase_Impl;
    }

    @Override // defpackage.agt
    public final void c(bdx bdxVar) {
        wp.x(bdxVar, "CREATE TABLE IF NOT EXISTS `actions` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `name` TEXT, `timestamp_millis` INTEGER NOT NULL, `invoked` INTEGER NOT NULL, `vertical` TEXT, `is_random` INTEGER NOT NULL, `selections` TEXT)");
        wp.x(bdxVar, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        wp.x(bdxVar, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'cafc4dc42da4057c2f1ff16c4ff3b276')");
    }

    @Override // defpackage.agt
    public final void d(bdx bdxVar) {
        wp.x(bdxVar, "DROP TABLE IF EXISTS `actions`");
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
        hashMap.put("id", new aiw("id", "INTEGER", true, 1, null, 1));
        hashMap.put("name", new aiw("name", "TEXT", false, 0, null, 1));
        hashMap.put("timestamp_millis", new aiw("timestamp_millis", "INTEGER", true, 0, null, 1));
        hashMap.put("invoked", new aiw("invoked", "INTEGER", true, 0, null, 1));
        hashMap.put("vertical", new aiw("vertical", "TEXT", false, 0, null, 1));
        hashMap.put("is_random", new aiw("is_random", "INTEGER", true, 0, null, 1));
        hashMap.put("selections", new aiw("selections", "TEXT", false, 0, null, 1));
        aiz aizVar = new aiz("actions", hashMap, new HashSet(0), new HashSet(0));
        aiz w = wo.w(bdxVar, "actions");
        if (!wo.m(aizVar, w)) {
            return new ngw(false, bfn.b(w, aizVar, "actions(com.google.android.apps.miphone.aiai.actions.data.federated.Action).\n Expected:\n"));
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
