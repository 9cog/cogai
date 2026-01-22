package defpackage;

import android.database.Cursor;
import androidx.work.impl.WorkDatabase;
import java.util.ArrayList;
/* compiled from: PG */
/* renamed from: axq  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class axq implements Runnable {
    public final /* synthetic */ WorkDatabase a;
    public final /* synthetic */ String b;
    public final /* synthetic */ ask c;
    private final /* synthetic */ int d;

    public /* synthetic */ axq(WorkDatabase workDatabase, String str, ask askVar, int i) {
        this.d = i;
        this.a = workDatabase;
        this.b = str;
        this.c = askVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        agx a;
        Cursor p;
        if (this.d != 0) {
            WorkDatabase workDatabase = this.a;
            String str = this.b;
            awq E = workDatabase.E();
            a = agx.a("SELECT id FROM workspec WHERE state NOT IN (2, 3, 5) AND id IN (SELECT work_spec_id FROM workname WHERE name=?)", 1);
            a.g(1, str);
            axj axjVar = (axj) E;
            axjVar.a.o();
            p = wl.p(axjVar.a, a, false);
            try {
                ArrayList<String> arrayList = new ArrayList(p.getCount());
                while (p.moveToNext()) {
                    arrayList.add(p.getString(0));
                }
                p.close();
                a.j();
                for (String str2 : arrayList) {
                    wn.z(this.c, str2);
                }
                return;
            } finally {
            }
        }
        WorkDatabase workDatabase2 = this.a;
        String str3 = this.b;
        awq E2 = workDatabase2.E();
        a = agx.a("SELECT id FROM workspec WHERE state NOT IN (2, 3, 5) AND id IN (SELECT work_spec_id FROM worktag WHERE tag=?)", 1);
        a.g(1, str3);
        axj axjVar2 = (axj) E2;
        axjVar2.a.o();
        p = wl.p(axjVar2.a, a, false);
        try {
            ArrayList<String> arrayList2 = new ArrayList(p.getCount());
            while (p.moveToNext()) {
                arrayList2.add(p.getString(0));
            }
            p.close();
            a.j();
            for (String str4 : arrayList2) {
                wn.z(this.c, str4);
            }
        } finally {
        }
    }
}
