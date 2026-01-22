package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.os.Build;
import j$.time.Instant;
import j$.time.LocalDate;
import java.util.Collection;
import java.util.HashMap;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
/* compiled from: PG */
/* renamed from: ehs  reason: default package */
/* loaded from: classes.dex */
public final class ehs {
    public static final lph a = fmc.a;
    private static final TimeUnit h = TimeUnit.HOURS;
    public final ehp b;
    public final hdy c;
    public final SharedPreferences d;
    public final egr e;
    public man f;
    public int g = 0;
    private final mar i;
    private final hnd j;

    public ehs(Context context, mar marVar, ehp ehpVar, hdy hdyVar, hnd hndVar, egr egrVar) {
        this.i = marVar;
        this.b = ehpVar;
        this.c = hdyVar;
        this.j = hndVar;
        this.e = egrVar;
        this.d = context.getSharedPreferences("active_users_logging_shared_preferences_key", 0);
    }

    public final void a() {
        man manVar = this.f;
        if (manVar != null && !manVar.isDone()) {
            this.f.cancel(false);
        }
    }

    public final void b() {
        if (((egu) this.c.f()).b && ((egu) this.c.f()).c) {
            if (this.f != null) {
                ((lpe) ((lpe) a.f()).j("com/google/android/apps/miphone/aiai/common/logging/activeusers/schedule/ScheduledExecutorScheduler", "scheduleUploadingAtoms", 76, "ScheduledExecutorScheduler.java")).s("Tasks have been scheduled but not executed -- cancelling and rescheduling.");
                a();
            }
            man x = knj.x(new Runnable() { // from class: ehq
                @Override // java.lang.Runnable
                public final void run() {
                    lgy lgyVar;
                    ehc[] ehcVarArr;
                    int i;
                    HashMap hashMap;
                    int i2;
                    int i3;
                    mns createBuilder = bgp.a.createBuilder();
                    mrz mrzVar = mrz.AIAI_USAGE_SCHEDULED_EXECUTOR_START;
                    if (!createBuilder.b.isMutable()) {
                        createBuilder.o();
                    }
                    ehs ehsVar = ehs.this;
                    bgp bgpVar = (bgp) createBuilder.b;
                    bgpVar.c = mrzVar.bu;
                    bgpVar.b |= 1;
                    ehsVar.e.s((bgp) createBuilder.m());
                    LocalDate minusDays = Instant.now().atZone(lxv.a).c().minusDays(1L);
                    LocalDate parse = LocalDate.parse(ehsVar.d.getString("active_users_logging_last_uploaded_date", minusDays.minusDays(1L).toString()));
                    if (parse.isEqual(minusDays)) {
                        ((lpe) ((lpe) ehs.a.f()).j("com/google/android/apps/miphone/aiai/common/logging/activeusers/schedule/ScheduledExecutorScheduler", "scheduleUploadingAtoms", 100, "ScheduledExecutorScheduler.java")).v("No op: the most recent atoms from the date %s have been uploaded.", parse);
                        ehsVar.g = 0;
                        return;
                    }
                    LocalDate plusDays = parse.plusDays(1L);
                    int i4 = 0;
                    while (!plusDays.isAfter(minusDays)) {
                        ehp ehpVar = ehsVar.b;
                        ehf ehfVar = ehpVar.b;
                        lhj lhjVar = new lhj();
                        HashMap a2 = ehfVar.a(ehe.USED, plusDays);
                        HashMap a3 = ehfVar.a(ehe.ENABLED, plusDays);
                        ehc[] values = ehc.values();
                        int length = values.length;
                        int i5 = 0;
                        while (i5 < length) {
                            ehc ehcVar = values[i5];
                            LocalDate localDate = minusDays;
                            ehs ehsVar2 = ehsVar;
                            if (a2.containsKey(ehcVar)) {
                                LocalDate localDate2 = (LocalDate) a2.get(ehcVar);
                                if (localDate2.isEqual(plusDays)) {
                                    lhjVar.f(ehcVar, ehe.USED);
                                }
                                hashMap = a2;
                                i2 = length;
                                i3 = i4;
                                if (plusDays.minusDays(7L).isBefore(localDate2)) {
                                    lhjVar.f(ehcVar, ehe.USED_IN_LAST_7_DAYS);
                                }
                            } else {
                                hashMap = a2;
                                i2 = length;
                                i3 = i4;
                            }
                            if (a3.containsKey(ehcVar)) {
                                LocalDate localDate3 = (LocalDate) a3.get(ehcVar);
                                if (localDate3.isEqual(plusDays)) {
                                    lhjVar.f(ehcVar, ehe.ENABLED);
                                }
                                if (plusDays.minusDays(7L).isBefore(localDate3)) {
                                    lhjVar.f(ehcVar, ehe.ENABLED_IN_LAST_7_DAYS);
                                }
                            }
                            i5++;
                            i4 = i3;
                            length = i2;
                            ehsVar = ehsVar2;
                            minusDays = localDate;
                            a2 = hashMap;
                        }
                        LocalDate localDate4 = minusDays;
                        ehs ehsVar3 = ehsVar;
                        int i6 = i4;
                        lgy lgyVar2 = lhjVar.d().map;
                        int year = (plusDays.getYear() * 10000) + (plusDays.getMonthValue() * 100) + plusDays.getDayOfMonth();
                        ehc[] values2 = ehc.values();
                        int length2 = values2.length;
                        int i7 = 0;
                        int i8 = 0;
                        int i9 = 0;
                        while (i7 < length2) {
                            ehc ehcVar2 = values2[i7];
                            if (!ehcVar2.equals(ehc.OVERALL)) {
                                Collection collection = (Collection) lgyVar2.getOrDefault(ehcVar2, lmi.a);
                                lgyVar = lgyVar2;
                                if (collection.contains(ehe.USED)) {
                                    i8++;
                                }
                                if (collection.contains(ehe.ENABLED)) {
                                    i9++;
                                }
                                egr egrVar = ehpVar.c;
                                ehcVarArr = values2;
                                mns createBuilder2 = bgq.a.createBuilder();
                                int i10 = i8;
                                int i11 = i9;
                                long j = ehcVar2.P;
                                if (!createBuilder2.b.isMutable()) {
                                    createBuilder2.o();
                                }
                                bgq bgqVar = (bgq) createBuilder2.b;
                                i = length2;
                                bgqVar.b |= 1;
                                bgqVar.c = j;
                                boolean contains = collection.contains(ehe.USED);
                                if (!createBuilder2.b.isMutable()) {
                                    createBuilder2.o();
                                }
                                bgq bgqVar2 = (bgq) createBuilder2.b;
                                bgqVar2.b |= 8;
                                bgqVar2.f = contains;
                                boolean contains2 = collection.contains(ehe.USED_IN_LAST_7_DAYS);
                                if (!createBuilder2.b.isMutable()) {
                                    createBuilder2.o();
                                }
                                bgq bgqVar3 = (bgq) createBuilder2.b;
                                bgqVar3.b |= 16;
                                bgqVar3.g = contains2;
                                boolean contains3 = collection.contains(ehe.ENABLED);
                                if (!createBuilder2.b.isMutable()) {
                                    createBuilder2.o();
                                }
                                bgq bgqVar4 = (bgq) createBuilder2.b;
                                bgqVar4.b |= 2;
                                bgqVar4.d = contains3;
                                boolean contains4 = collection.contains(ehe.ENABLED_IN_LAST_7_DAYS);
                                if (!createBuilder2.b.isMutable()) {
                                    createBuilder2.o();
                                }
                                mnz mnzVar = createBuilder2.b;
                                bgq bgqVar5 = (bgq) mnzVar;
                                bgqVar5.b |= 4;
                                bgqVar5.e = contains4;
                                if (!mnzVar.isMutable()) {
                                    createBuilder2.o();
                                }
                                bgq bgqVar6 = (bgq) createBuilder2.b;
                                bgqVar6.b |= 32;
                                bgqVar6.h = year;
                                long a4 = ehpVar.a();
                                if (!createBuilder2.b.isMutable()) {
                                    createBuilder2.o();
                                }
                                bgq bgqVar7 = (bgq) createBuilder2.b;
                                bgqVar7.b |= 64;
                                bgqVar7.i = a4;
                                int i12 = Build.VERSION.SDK_INT;
                                if (!createBuilder2.b.isMutable()) {
                                    createBuilder2.o();
                                }
                                bgq bgqVar8 = (bgq) createBuilder2.b;
                                bgqVar8.b |= 128;
                                bgqVar8.j = i12;
                                String substring = Build.ID.substring(0, 4);
                                if (!createBuilder2.b.isMutable()) {
                                    createBuilder2.o();
                                }
                                bgq bgqVar9 = (bgq) createBuilder2.b;
                                substring.getClass();
                                bgqVar9.b |= 256;
                                bgqVar9.k = substring;
                                String str = Build.DEVICE;
                                if (!createBuilder2.b.isMutable()) {
                                    createBuilder2.o();
                                }
                                bgq bgqVar10 = (bgq) createBuilder2.b;
                                str.getClass();
                                bgqVar10.b |= 512;
                                bgqVar10.l = str;
                                String str2 = Build.MANUFACTURER;
                                if (!createBuilder2.b.isMutable()) {
                                    createBuilder2.o();
                                }
                                bgq bgqVar11 = (bgq) createBuilder2.b;
                                str2.getClass();
                                bgqVar11.b |= 1024;
                                bgqVar11.m = str2;
                                egrVar.t((bgq) createBuilder2.m());
                                i8 = i10;
                                i9 = i11;
                            } else {
                                lgyVar = lgyVar2;
                                ehcVarArr = values2;
                                i = length2;
                            }
                            i7++;
                            lgyVar2 = lgyVar;
                            values2 = ehcVarArr;
                            length2 = i;
                        }
                        mns createBuilder3 = bgq.a.createBuilder();
                        long j2 = ehc.OVERALL.P;
                        if (!createBuilder3.b.isMutable()) {
                            createBuilder3.o();
                        }
                        mnz mnzVar2 = createBuilder3.b;
                        bgq bgqVar12 = (bgq) mnzVar2;
                        bgqVar12.b |= 1;
                        bgqVar12.c = j2;
                        if (!mnzVar2.isMutable()) {
                            createBuilder3.o();
                        }
                        mnz mnzVar3 = createBuilder3.b;
                        bgq bgqVar13 = (bgq) mnzVar3;
                        bgqVar13.b |= 8;
                        bgqVar13.f = true;
                        if (!mnzVar3.isMutable()) {
                            createBuilder3.o();
                        }
                        mnz mnzVar4 = createBuilder3.b;
                        bgq bgqVar14 = (bgq) mnzVar4;
                        bgqVar14.b |= 16;
                        bgqVar14.g = true;
                        if (!mnzVar4.isMutable()) {
                            createBuilder3.o();
                        }
                        bgq bgqVar15 = (bgq) createBuilder3.b;
                        bgqVar15.b |= 32;
                        bgqVar15.h = year;
                        long a5 = ehpVar.a();
                        if (!createBuilder3.b.isMutable()) {
                            createBuilder3.o();
                        }
                        bgq bgqVar16 = (bgq) createBuilder3.b;
                        bgqVar16.b |= 64;
                        bgqVar16.i = a5;
                        int i13 = Build.VERSION.SDK_INT;
                        if (!createBuilder3.b.isMutable()) {
                            createBuilder3.o();
                        }
                        bgq bgqVar17 = (bgq) createBuilder3.b;
                        bgqVar17.b |= 128;
                        bgqVar17.j = i13;
                        String substring2 = Build.ID.substring(0, 4);
                        if (!createBuilder3.b.isMutable()) {
                            createBuilder3.o();
                        }
                        bgq bgqVar18 = (bgq) createBuilder3.b;
                        substring2.getClass();
                        bgqVar18.b |= 256;
                        bgqVar18.k = substring2;
                        String str3 = Build.DEVICE;
                        if (!createBuilder3.b.isMutable()) {
                            createBuilder3.o();
                        }
                        bgq bgqVar19 = (bgq) createBuilder3.b;
                        str3.getClass();
                        bgqVar19.b |= 512;
                        bgqVar19.l = str3;
                        String str4 = Build.MANUFACTURER;
                        if (!createBuilder3.b.isMutable()) {
                            createBuilder3.o();
                        }
                        bgq bgqVar20 = (bgq) createBuilder3.b;
                        str4.getClass();
                        bgqVar20.b |= 1024;
                        bgqVar20.m = str4;
                        ehpVar.c.t((bgq) createBuilder3.m());
                        ((lpe) ((lpe) ehp.a.f()).j("com/google/android/apps/miphone/aiai/common/logging/activeusers/schedule/ActiveUsersLoggerAtomUploader", "uploadAllMetrics", 94, "ActiveUsersLoggerAtomUploader.java")).K("Usage metrics: %d features enabled, %d features used for date %s.", Integer.valueOf(i9), Integer.valueOf(i8), plusDays);
                        ((lpe) ((lpe) ehp.a.f()).j("com/google/android/apps/miphone/aiai/common/logging/activeusers/schedule/ActiveUsersLoggerAtomUploader", "uploadAllMetrics", 97, "ActiveUsersLoggerAtomUploader.java")).K("AiAi is used for the day (%s): %s, the week: %s", plusDays, Boolean.valueOf(((bgq) createBuilder3.b).f), Boolean.valueOf(((bgq) createBuilder3.b).g));
                        ehf ehfVar2 = ehpVar.b;
                        String format = String.format(Locale.US, "date(%s) < date('now', '-8 days')", "feature_date");
                        try {
                            SQLiteDatabase writableDatabase = ehfVar2.getWritableDatabase();
                            writableDatabase.delete("active_users_logger", format, null);
                            if (writableDatabase != null) {
                                writableDatabase.close();
                            }
                        } catch (SQLiteException e) {
                            ((lpe) ((lpe) ((lpe) ehf.a.h()).i(e)).j("com/google/android/apps/miphone/aiai/common/logging/activeusers/databasehelper/ActiveUsersLoggerDbHelper", "deleteExpiredDataFromDb", 140, "ActiveUsersLoggerDbHelper.java")).v("Unable to get writable database: %s", e);
                        }
                        ((lpe) ehp.a.l().j("com/google/android/apps/miphone/aiai/common/logging/activeusers/schedule/ActiveUsersLoggerAtomUploader", "uploadAllMetrics", 103, "ActiveUsersLoggerAtomUploader.java")).s("Successfully reset DB.");
                        ((lpe) ((lpe) ehs.a.f()).j("com/google/android/apps/miphone/aiai/common/logging/activeusers/schedule/ScheduledExecutorScheduler", "scheduleUploadingAtoms", 113, "ScheduledExecutorScheduler.java")).v("Uploading atoms for date: %s.", plusDays);
                        i4 = i6 + 1;
                        plusDays = plusDays.plusDays(1L);
                        ehsVar = ehsVar3;
                        minusDays = localDate4;
                    }
                    LocalDate localDate5 = minusDays;
                    ehs ehsVar4 = ehsVar;
                    int i14 = i4;
                    ehsVar4.d.edit().putString("active_users_logging_last_uploaded_date", localDate5.toString()).apply();
                    ((lpe) ((lpe) ehs.a.f()).j("com/google/android/apps/miphone/aiai/common/logging/activeusers/schedule/ScheduledExecutorScheduler", "scheduleUploadingAtoms", 119, "ScheduledExecutorScheduler.java")).t("Total days uploaded: %d days.", i14);
                    egr egrVar2 = ehsVar4.e;
                    mns createBuilder4 = bgx.a.createBuilder();
                    if (!createBuilder4.b.isMutable()) {
                        createBuilder4.o();
                    }
                    mnz mnzVar5 = createBuilder4.b;
                    bgx bgxVar = (bgx) mnzVar5;
                    bgxVar.c = 1;
                    bgxVar.b |= 1;
                    if (!mnzVar5.isMutable()) {
                        createBuilder4.o();
                    }
                    bgx bgxVar2 = (bgx) createBuilder4.b;
                    bgxVar2.b |= 2;
                    bgxVar2.d = i14;
                    egrVar2.A((bgx) createBuilder4.m());
                    egr egrVar3 = ehsVar4.e;
                    mns createBuilder5 = bgp.a.createBuilder();
                    mrz mrzVar2 = mrz.AIAI_USAGE_SCHEDULED_EXECUTOR_SUCCESS;
                    if (!createBuilder5.b.isMutable()) {
                        createBuilder5.o();
                    }
                    bgp bgpVar2 = (bgp) createBuilder5.b;
                    bgpVar2.c = mrzVar2.bu;
                    bgpVar2.b |= 1;
                    egrVar3.s((bgp) createBuilder5.m());
                    ehsVar4.g = 0;
                }
            }, ((egu) this.c.f()).d, ((egu) this.c.f()).e, h, this.i);
            this.f = x;
            mgb.Q(x, new ehr(this), this.i);
        }
    }
}
