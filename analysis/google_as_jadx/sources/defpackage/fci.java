package defpackage;

import com.google.android.apps.miphone.aiai.echo.persistence.EchoDatabase_Impl;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
/* compiled from: PG */
/* renamed from: fci  reason: default package */
/* loaded from: classes.dex */
public final class fci extends agt {
    final /* synthetic */ EchoDatabase_Impl d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fci(EchoDatabase_Impl echoDatabase_Impl) {
        super(2, "125152f50a3268e60c5e18cf7ec90587", "a76b53713b29b23f4564f0c9ddef7680");
        this.d = echoDatabase_Impl;
    }

    @Override // defpackage.agt
    public final void c(bdx bdxVar) {
        wp.x(bdxVar, "CREATE TABLE IF NOT EXISTS `echo_events` (`event_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `entity_type` INTEGER NOT NULL, `entity_version` INTEGER NOT NULL, `trigger_time` INTEGER NOT NULL, `blob` BLOB NOT NULL)");
        wp.x(bdxVar, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        wp.x(bdxVar, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '125152f50a3268e60c5e18cf7ec90587')");
    }

    @Override // defpackage.agt
    public final void d(bdx bdxVar) {
        wp.x(bdxVar, "DROP TABLE IF EXISTS `echo_events`");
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
        linkedHashMap.put("event_id", new aiw("event_id", "INTEGER", true, 1, null, 1));
        linkedHashMap.put("entity_type", new aiw("entity_type", "INTEGER", true, 0, null, 1));
        linkedHashMap.put("entity_version", new aiw("entity_version", "INTEGER", true, 0, null, 1));
        linkedHashMap.put("trigger_time", new aiw("trigger_time", "INTEGER", true, 0, null, 1));
        linkedHashMap.put("blob", new aiw("blob", "BLOB", true, 0, null, 1));
        aiz aizVar = new aiz("echo_events", linkedHashMap, new LinkedHashSet(), new LinkedHashSet());
        aiz w = wo.w(bdxVar, "echo_events");
        if (!wo.m(aizVar, w)) {
            return new ngw(false, a.ao(w, aizVar, "echo_events(com.google.android.apps.miphone.aiai.echo.persistence.EchoEventEntity).\n Expected:\n", "\n Found:\n"));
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
