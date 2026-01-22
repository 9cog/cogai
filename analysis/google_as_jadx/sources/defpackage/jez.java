package defpackage;

import com.google.android.libraries.pcc.chronicle.storage.blobstore.db.BlobDatabase_Impl;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
/* compiled from: PG */
/* renamed from: jez  reason: default package */
/* loaded from: classes.dex */
public final class jez extends agt {
    final /* synthetic */ BlobDatabase_Impl d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jez(BlobDatabase_Impl blobDatabase_Impl) {
        super(1, "1ef9b2df3f59a8f7533251c27669ad66", "117a29873c88f02ee25d9e9887218170");
        this.d = blobDatabase_Impl;
    }

    @Override // defpackage.agt
    public final void c(bdx bdxVar) {
        wp.x(bdxVar, "CREATE TABLE IF NOT EXISTS `blobs` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `key` TEXT NOT NULL, `locusId` TEXT NOT NULL, `createdTimestampMillis` INTEGER NOT NULL, `updateTimestampMillis` INTEGER NOT NULL, `dtdName` TEXT NOT NULL, `blob` BLOB NOT NULL)");
        wp.x(bdxVar, "CREATE UNIQUE INDEX IF NOT EXISTS `index_blobs_key_dtdName` ON `blobs` (`key`, `dtdName`)");
        wp.x(bdxVar, "CREATE TABLE IF NOT EXISTS `packages` (`blobId` INTEGER NOT NULL, `packageName` TEXT NOT NULL, PRIMARY KEY(`blobId`, `packageName`), FOREIGN KEY(`blobId`) REFERENCES `blobs`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
        wp.x(bdxVar, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        wp.x(bdxVar, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '1ef9b2df3f59a8f7533251c27669ad66')");
    }

    @Override // defpackage.agt
    public final void d(bdx bdxVar) {
        wp.x(bdxVar, "DROP TABLE IF EXISTS `blobs`");
        wp.x(bdxVar, "DROP TABLE IF EXISTS `packages`");
    }

    @Override // defpackage.agt
    public final void e(bdx bdxVar) {
        wp.x(bdxVar, "PRAGMA foreign_keys = ON");
        this.d.y(bdxVar);
    }

    @Override // defpackage.agt
    public final void f(bdx bdxVar) {
        wl.A(bdxVar);
    }

    @Override // defpackage.agt
    public final ngw g(bdx bdxVar) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("id", new aiw("id", "INTEGER", true, 1, null, 1));
        linkedHashMap.put("key", new aiw("key", "TEXT", true, 0, null, 1));
        linkedHashMap.put("locusId", new aiw("locusId", "TEXT", true, 0, null, 1));
        linkedHashMap.put("createdTimestampMillis", new aiw("createdTimestampMillis", "INTEGER", true, 0, null, 1));
        linkedHashMap.put("updateTimestampMillis", new aiw("updateTimestampMillis", "INTEGER", true, 0, null, 1));
        linkedHashMap.put("dtdName", new aiw("dtdName", "TEXT", true, 0, null, 1));
        linkedHashMap.put("blob", new aiw("blob", "BLOB", true, 0, null, 1));
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        linkedHashSet2.add(new aiy("index_blobs_key_dtdName", true, obr.P("key", "dtdName"), obr.P("ASC", "ASC")));
        aiz aizVar = new aiz("blobs", linkedHashMap, linkedHashSet, linkedHashSet2);
        aiz w = wo.w(bdxVar, "blobs");
        if (!wo.m(aizVar, w)) {
            return new ngw(false, a.ao(w, aizVar, "blobs(com.google.android.libraries.pcc.chronicle.storage.blobstore.db.BlobEntity).\n Expected:\n", "\n Found:\n"));
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        linkedHashMap2.put("blobId", new aiw("blobId", "INTEGER", true, 1, null, 1));
        linkedHashMap2.put("packageName", new aiw("packageName", "TEXT", true, 2, null, 1));
        LinkedHashSet linkedHashSet3 = new LinkedHashSet();
        linkedHashSet3.add(new aix("blobs", "CASCADE", "CASCADE", obr.N("blobId"), obr.N("id")));
        aiz aizVar2 = new aiz("packages", linkedHashMap2, linkedHashSet3, new LinkedHashSet());
        aiz w2 = wo.w(bdxVar, "packages");
        if (!wo.m(aizVar2, w2)) {
            return new ngw(false, a.ao(w2, aizVar2, "packages(com.google.android.libraries.pcc.chronicle.storage.blobstore.db.PackageEntity).\n Expected:\n", "\n Found:\n"));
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
