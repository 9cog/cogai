package defpackage;

import android.database.Cursor;
/* compiled from: PG */
/* renamed from: ghk  reason: default package */
/* loaded from: classes.dex */
public final class ghk extends aij {
    public ghk() {
        super(36, 37);
    }

    @Override // defpackage.aij
    public final void a(ajm ajmVar) {
        lph lphVar = ghn.a;
        Cursor b = ajmVar.b(String.format("PRAGMA table_info('%s')", "pack_indexing_status"));
        if (b != null) {
            try {
                if (b.moveToFirst()) {
                    do {
                        int columnIndex = b.getColumnIndex("name");
                        if (columnIndex >= 0 && "version".equals(b.getString(columnIndex))) {
                            b.close();
                            ((lpe) ((lpe) ghn.a.f()).j("com/google/android/apps/miphone/aiai/smartrec/pixelsearch/db/PixelSearchDatabaseModule$6", "migrate", 95, "PixelSearchDatabaseModule.java")).s("Column `version` already exists in `pack_indexing_status`, no migration needed");
                            return;
                        }
                    } while (b.moveToNext());
                    b.close();
                    ((lpe) ((lpe) ghn.a.f()).j("com/google/android/apps/miphone/aiai/smartrec/pixelsearch/db/PixelSearchDatabaseModule$6", "migrate", 98, "PixelSearchDatabaseModule.java")).s("Column `version` do not exist in `pack_indexing_status`, add it now");
                    ajmVar.g("ALTER TABLE `pack_indexing_status` ADD COLUMN `version` TEXT DEFAULT NULL");
                }
            } catch (Throwable th) {
                try {
                    b.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        if (b != null) {
            b.close();
        }
        ((lpe) ((lpe) ghn.a.f()).j("com/google/android/apps/miphone/aiai/smartrec/pixelsearch/db/PixelSearchDatabaseModule$6", "migrate", 98, "PixelSearchDatabaseModule.java")).s("Column `version` do not exist in `pack_indexing_status`, add it now");
        ajmVar.g("ALTER TABLE `pack_indexing_status` ADD COLUMN `version` TEXT DEFAULT NULL");
    }
}
