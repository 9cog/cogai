package defpackage;

import androidx.work.impl.WorkDatabase;
import java.util.UUID;
/* compiled from: PG */
/* renamed from: axp  reason: default package */
/* loaded from: classes.dex */
public final class axp extends ogp implements ofi {
    final /* synthetic */ ask a;
    final /* synthetic */ Object b;
    private final /* synthetic */ int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public axp(ask askVar, Object obj, int i) {
        super(0);
        this.c = i;
        this.a = askVar;
        this.b = obj;
    }

    @Override // defpackage.ofi
    public final /* synthetic */ Object a() {
        int i = this.c;
        if (i != 0) {
            if (i != 1) {
                WorkDatabase workDatabase = this.a.d;
                ogo.d(workDatabase, "workManagerImpl.workDatabase");
                workDatabase.r(new axq(workDatabase, (String) this.b, this.a, 0));
                wn.B(this.a);
                return ocn.a;
            }
            WorkDatabase workDatabase2 = this.a.d;
            ogo.d(workDatabase2, "workManagerImpl.workDatabase");
            Object obj = this.b;
            final ask askVar = this.a;
            final UUID uuid = (UUID) obj;
            workDatabase2.r(new Runnable() { // from class: axo
                @Override // java.lang.Runnable
                public final void run() {
                    String uuid2 = uuid.toString();
                    ogo.d(uuid2, "id.toString()");
                    wn.z(ask.this, uuid2);
                }
            });
            wn.B(this.a);
            return ocn.a;
        }
        wn.A((String) this.b, this.a);
        wn.B(this.a);
        return ocn.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public axp(String str, ask askVar, int i) {
        super(0);
        this.c = i;
        this.b = str;
        this.a = askVar;
    }
}
