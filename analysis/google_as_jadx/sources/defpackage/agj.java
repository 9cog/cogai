package defpackage;

import java.util.List;
/* compiled from: PG */
/* renamed from: agj  reason: default package */
/* loaded from: classes.dex */
public final class agj extends ajn {
    final /* synthetic */ jbg a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public agj(jbg jbgVar, int i) {
        super(i);
        this.a = jbgVar;
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Type inference failed for: r7v3, types: [java.lang.Object, java.lang.Iterable] */
    @Override // defpackage.ajn
    public final void a(ajm ajmVar) {
        bdx bdxVar = new bdx(ajmVar, (byte[]) null);
        aih l = bdxVar.l("SELECT count(*) FROM sqlite_master WHERE name != 'android_metadata'");
        try {
            boolean z = false;
            if (l.m()) {
                if (l.c(0) == 0) {
                    z = true;
                }
            }
            jbg jbgVar = this.a;
            l.j();
            ((agt) jbgVar.a).c(bdxVar);
            if (!z) {
                ngw g = ((agt) jbgVar.a).g(bdxVar);
                if (!g.a) {
                    throw new IllegalStateException("Pre-packaged database has an invalid schema: ".concat(String.valueOf(g.b)));
                }
            }
            jbgVar.c(bdxVar);
            ((agt) jbgVar.a).a();
            for (xm xmVar : jbgVar.e) {
            }
        } catch (Throwable th) {
            l.j();
            throw th;
        }
    }

    @Override // defpackage.ajn
    public final void b(ajm ajmVar, int i, int i2) {
        d(ajmVar, i, i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00dc A[LOOP:0: B:40:0x00d6->B:42:0x00dc, LOOP_END] */
    /* JADX WARN: Type inference failed for: r0v13, types: [java.lang.Object, java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r3v4, types: [ajm, java.lang.Object] */
    @Override // defpackage.ajn
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(ajm ajmVar) {
        boolean z;
        Object j;
        ngw g;
        String str = null;
        bdx bdxVar = new bdx(ajmVar, (byte[]) null);
        aih l = bdxVar.l("SELECT 1 FROM sqlite_master WHERE type = 'table' AND name = 'room_master_table'");
        try {
            if (l.m()) {
                if (l.c(0) != 0) {
                    z = true;
                    jbg jbgVar = this.a;
                    if (!z) {
                        l = bdxVar.l("SELECT identity_hash FROM room_master_table WHERE id = 42 LIMIT 1");
                        try {
                            if (l.m()) {
                                str = l.e(0);
                            }
                            l.j();
                            if (!ogo.i(((agt) jbgVar.a).b, str) && !ogo.i(((agt) jbgVar.a).c, str)) {
                                throw new IllegalStateException("Room cannot verify the data integrity. Looks like you've changed schema but forgot to update the version number. You can simply fix this by increasing the version number. Expected identity hash: " + ((agt) jbgVar.a).b + ", found: " + str);
                            }
                        } finally {
                        }
                    } else {
                        wp.x(bdxVar, "BEGIN EXCLUSIVE TRANSACTION");
                        try {
                        } catch (Throwable th) {
                            j = obr.j(th);
                        }
                        if (((agt) jbgVar.a).g(bdxVar).a) {
                            ((agt) jbgVar.a).b();
                            jbgVar.c(bdxVar);
                            j = ocn.a;
                            if (ocd.b(j)) {
                                ocn ocnVar = (ocn) j;
                                wp.x(bdxVar, "END TRANSACTION");
                            }
                            Throwable a = ocd.a(j);
                            if (a != null) {
                                wp.x(bdxVar, "ROLLBACK TRANSACTION");
                                throw a;
                            }
                        } else {
                            throw new IllegalStateException("Pre-packaged database has an invalid schema: " + ((String) g.b));
                        }
                    }
                    ((agt) jbgVar.a).e(bdxVar);
                    for (xm xmVar : jbgVar.e) {
                        xmVar.c(bdxVar.a);
                    }
                    this.a.d = ajmVar;
                }
            }
            z = false;
            jbg jbgVar2 = this.a;
            if (!z) {
            }
            ((agt) jbgVar2.a).e(bdxVar);
            while (r0.hasNext()) {
            }
            this.a.d = ajmVar;
        } finally {
        }
    }

    /* JADX WARN: Type inference failed for: r3v12, types: [java.lang.Object, java.lang.Iterable] */
    @Override // defpackage.ajn
    public final void d(ajm ajmVar, int i, int i2) {
        bdx bdxVar = new bdx(ajmVar, (byte[]) null);
        jbg jbgVar = this.a;
        List<aij> S = wn.S(((afn) jbgVar.c).n, i, i2);
        if (S != null) {
            ((agt) jbgVar.a).f(bdxVar);
            for (aij aijVar : S) {
                aijVar.b(bdxVar);
            }
            ngw g = ((agt) jbgVar.a).g(bdxVar);
            if (g.a) {
                ((agt) jbgVar.a).b();
                jbgVar.c(bdxVar);
                return;
            }
            throw new IllegalStateException("Migration didn't properly handle: ".concat(String.valueOf(g.b)));
        } else if (!wn.y((afn) jbgVar.c, i, i2)) {
            ((agt) jbgVar.a).d(bdxVar);
            for (xm xmVar : jbgVar.e) {
            }
            ((agt) jbgVar.a).c(bdxVar);
        } else {
            throw new IllegalStateException("A migration from " + i + " to " + i2 + " was required but not found. Please provide the necessary Migration path via RoomDatabase.Builder.addMigration(...) or allow for destructive migrations via one of the RoomDatabase.Builder.fallbackToDestructiveMigration* methods.");
        }
    }
}
