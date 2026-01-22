package defpackage;

import android.content.ContentValues;
import android.database.Cursor;
import j$.time.Instant;
import java.util.ArrayList;
import java.util.List;
/* compiled from: PG */
/* renamed from: fct  reason: default package */
/* loaded from: classes.dex */
public final class fct extends aij {
    public fct() {
        super(1, 2);
    }

    @Override // defpackage.aij
    public final void a(ajm ajmVar) {
        ajmVar.g("CREATE TABLE IF NOT EXISTS \"echo_events\" (\"event_id\" INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, \"entity_type\" INTEGER NOT NULL, \"entity_version\" INTEGER NOT NULL, \"trigger_time\" INTEGER NOT NULL, \"blob\" BLOB NOT NULL);");
        Cursor b = ajmVar.b("SELECT * from echo_app_target_event_table;");
        ArrayList<ewk> arrayList = new ArrayList();
        while (true) {
            ewi ewiVar = null;
            if (!b.moveToNext()) {
                break;
            }
            String string = b.getString(b.getColumnIndex("str_echo_app_target"));
            int i = b.getInt(b.getColumnIndex("event_action_type"));
            String string2 = b.getString(b.getColumnIndex("event_launch_location"));
            Instant ofEpochMilli = Instant.ofEpochMilli(b.getLong(b.getColumnIndex("event_trigger_time")));
            ogo.d(ofEpochMilli, "ofEpochMilli(...)");
            ogo.b(string);
            List O = ogy.O(string, new String[]{":#"});
            if (O.size() == 3 && ogy.l((String) O.get(2)) != null) {
                ewiVar = new ewi(evx.b, (String) O.get(0), (String) O.get(1), Integer.parseInt((String) O.get(2)), null, 0.0f, 48);
            }
            if (ewiVar != null) {
                ogo.b(string2);
                arrayList.add(new ewk(i, ewiVar, string2, ofEpochMilli));
            }
        }
        ((lpe) flv.a.g()).v("Events fetched: %s", arrayList);
        if (arrayList.isEmpty()) {
            return;
        }
        for (ewk ewkVar : arrayList) {
            ContentValues contentValues = new ContentValues();
            contentValues.put("entity_type", Integer.valueOf(ewkVar.g.s));
            int i2 = ewkVar.g.t;
            contentValues.put("entity_version", (Integer) 0);
            contentValues.put("trigger_time", Long.valueOf(ewkVar.e.toEpochMilli()));
            contentValues.put("blob", ewkVar.d());
            ((ajx) ajmVar).d.insertWithOnConflict("echo_events", null, contentValues, 5);
        }
        ajmVar.g("DROP TABLE IF EXISTS echo_app_target_event_table;");
    }
}
