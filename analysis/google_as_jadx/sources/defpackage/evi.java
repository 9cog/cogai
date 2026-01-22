package defpackage;

import android.database.Cursor;
import com.google.android.apps.miphone.aiai.echo.cell.room.helpers.CellDatabase;
import java.util.Arrays;
/* compiled from: PG */
/* renamed from: evi  reason: default package */
/* loaded from: classes.dex */
public final class evi extends aij {
    public evi() {
        super(4, 5);
    }

    @Override // defpackage.aij
    public final void a(ajm ajmVar) {
        aij aijVar = CellDatabase.m;
        String format = String.format("PRAGMA table_info('%s')", Arrays.copyOf(new Object[]{"echo_in_app_interaction_event"}, 1));
        ogo.d(format, "format(...)");
        Cursor b = ajmVar.b(format);
        if (b != null) {
            try {
                if (b.moveToFirst()) {
                    do {
                        int columnIndex = b.getColumnIndex("name");
                        if (columnIndex >= 0 && "pecan_conversation_thread_id".equals(b.getString(columnIndex))) {
                            ogl.B(b, null);
                            ((lpe) CellDatabase.r.f()).s("Column `pecan_conversation_thread_id` already exists in `echo_in_app_interaction_event`, no migration needed");
                            return;
                        }
                    } while (b.moveToNext());
                    ogl.B(b, null);
                    ajmVar.d();
                    ajmVar.g("DELETE FROM `echo_in_app_interaction_event`;");
                    ajmVar.g("ALTER TABLE `echo_in_app_interaction_event` \n  ADD COLUMN `pecan_conversation_thread_id` TEXT NOT NULL;");
                    ajmVar.h();
                    ajmVar.f();
                }
            } finally {
            }
        }
        ogl.B(b, null);
        ajmVar.d();
        ajmVar.g("DELETE FROM `echo_in_app_interaction_event`;");
        ajmVar.g("ALTER TABLE `echo_in_app_interaction_event` \n  ADD COLUMN `pecan_conversation_thread_id` TEXT NOT NULL;");
        ajmVar.h();
        ajmVar.f();
    }
}
