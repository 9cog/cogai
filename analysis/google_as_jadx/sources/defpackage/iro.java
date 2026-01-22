package defpackage;

import android.database.sqlite.SQLiteException;
import java.io.IOException;
/* compiled from: PG */
/* renamed from: iro  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class iro implements lzc {
    public final /* synthetic */ ily a;
    public final /* synthetic */ ily b;
    public final /* synthetic */ ino c;
    public final /* synthetic */ osh d;
    private final /* synthetic */ int e;

    public /* synthetic */ iro(osh oshVar, ily ilyVar, ily ilyVar2, ino inoVar, int i) {
        this.e = i;
        this.d = oshVar;
        this.a = ilyVar;
        this.b = ilyVar2;
        this.c = inoVar;
    }

    @Override // defpackage.lzc
    public final man a(Object obj) {
        int i = this.e;
        if (i != 0) {
            if (i != 1) {
                final ily ilyVar = this.b;
                String str = ((ikq) ilyVar).b;
                final Throwable th = (Throwable) obj;
                ilh.a();
                final ino inoVar = this.c;
                final osh oshVar = this.d;
                final ily ilyVar2 = this.a;
                ((ilm) oshVar.d).c(new ihn() { // from class: irt
                    @Override // defpackage.ihn
                    public final void a(Object obj2) {
                        if (r6 != 0) {
                            osh oshVar2 = oshVar;
                            ino inoVar2 = inoVar;
                            ily ilyVar3 = ilyVar2;
                            ((irv) obj2).s(ilyVar, inoVar2.e(), ((ips) oshVar2.e).j(ilyVar3), th);
                            return;
                        }
                        osh oshVar3 = oshVar;
                        ino inoVar3 = inoVar;
                        ily ilyVar4 = ilyVar2;
                        ((irv) obj2).r(ilyVar, inoVar3.e(), ((ips) oshVar3.e).j(ilyVar4), th);
                    }
                });
                return mgb.H(th);
            }
            Void r10 = (Void) obj;
            ily ilyVar3 = this.b;
            ily ilyVar4 = this.a;
            ino inoVar2 = this.c;
            this.d.i(inoVar2, ilyVar4, ilyVar3);
            return osh.k(inoVar2);
        }
        final Throwable th2 = (Throwable) obj;
        final ily ilyVar5 = this.a;
        final osh oshVar2 = this.d;
        ioh iohVar = ((ips) oshVar2.e).e;
        try {
            ((ipa) iohVar).b.getWritableDatabase().execSQL("UPDATE file_metadata SET validation_count=validation_count+1 WHERE namespace=? AND name=?", new String[]{((ikq) ilyVar5).a, ((ikq) ilyVar5).b});
            final ino inoVar3 = this.c;
            final ily ilyVar6 = this.b;
            ((ilm) oshVar2.d).c(new ihn() { // from class: irt
                @Override // defpackage.ihn
                public final void a(Object obj2) {
                    if (r6 != 0) {
                        osh oshVar22 = oshVar2;
                        ino inoVar22 = inoVar3;
                        ily ilyVar32 = ilyVar5;
                        ((irv) obj2).s(ilyVar6, inoVar22.e(), ((ips) oshVar22.e).j(ilyVar32), th2);
                        return;
                    }
                    osh oshVar3 = oshVar2;
                    ino inoVar32 = inoVar3;
                    ily ilyVar42 = ilyVar5;
                    ((irv) obj2).r(ilyVar6, inoVar32.e(), ((ips) oshVar3.e).j(ilyVar42), th2);
                }
            });
            return mgb.H(th2);
        } catch (SQLiteException e) {
            iod iodVar = ((ipa) iohVar).b;
            IOException iOException = new IOException("SqliteFileMetadataTable#incrementValidationFailureCount, SQL update failed, name: ".concat(ilyVar5.toString()), e);
            iodVar.a(iOException);
            throw iOException;
        }
    }

    public /* synthetic */ iro(osh oshVar, ino inoVar, ily ilyVar, ily ilyVar2, int i) {
        this.e = i;
        this.d = oshVar;
        this.c = inoVar;
        this.a = ilyVar;
        this.b = ilyVar2;
    }
}
