package defpackage;

import com.google.android.apps.miphone.aiai.textclassifier.smartselect.db.SmartSelectDatabase_Impl;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
/* compiled from: PG */
/* renamed from: grh  reason: default package */
/* loaded from: classes.dex */
public final class grh extends agt {
    final /* synthetic */ SmartSelectDatabase_Impl d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public grh(SmartSelectDatabase_Impl smartSelectDatabase_Impl) {
        super(1, "402363a1c2526e810c379ac52d61d3f9", "c21b2d425c6a2a6ea4d4e36953f476ff");
        this.d = smartSelectDatabase_Impl;
    }

    @Override // defpackage.agt
    public final void c(bdx bdxVar) {
        wp.x(bdxVar, "CREATE TABLE IF NOT EXISTS `LinkFragmentEntity` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `timestampMs` INTEGER NOT NULL, `serializedFragment` BLOB)");
        wp.x(bdxVar, "CREATE INDEX IF NOT EXISTS `index_LinkFragmentEntity_timestampMs` ON `LinkFragmentEntity` (`timestampMs`)");
        wp.x(bdxVar, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        wp.x(bdxVar, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '402363a1c2526e810c379ac52d61d3f9')");
    }

    @Override // defpackage.agt
    public final void d(bdx bdxVar) {
        wp.x(bdxVar, "DROP TABLE IF EXISTS `LinkFragmentEntity`");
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
        HashMap hashMap = new HashMap(3);
        hashMap.put("id", new aiw("id", "INTEGER", true, 1, null, 1));
        hashMap.put("timestampMs", new aiw("timestampMs", "INTEGER", true, 0, null, 1));
        hashMap.put("serializedFragment", new aiw("serializedFragment", "BLOB", false, 0, null, 1));
        HashSet hashSet = new HashSet(0);
        HashSet hashSet2 = new HashSet(1);
        hashSet2.add(new aiy("index_LinkFragmentEntity_timestampMs", false, Arrays.asList("timestampMs"), Arrays.asList("ASC")));
        aiz aizVar = new aiz("LinkFragmentEntity", hashMap, hashSet, hashSet2);
        aiz w = wo.w(bdxVar, "LinkFragmentEntity");
        if (!wo.m(aizVar, w)) {
            return new ngw(false, bfn.b(w, aizVar, "LinkFragmentEntity(com.google.android.apps.miphone.aiai.textclassifier.smartselect.db.LinkFragmentEntity).\n Expected:\n"));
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
