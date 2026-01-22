package defpackage;

import android.app.PendingIntent;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteAccessPermException;
import android.database.sqlite.SQLiteCantOpenDatabaseException;
import android.database.sqlite.SQLiteConstraintException;
import android.database.sqlite.SQLiteDatabaseCorruptException;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.database.sqlite.SQLiteDiskIOException;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteFullException;
import android.database.sqlite.SQLiteTableLockedException;
import android.os.UserManager;
import android.text.TextUtils;
import android.util.Log;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.utils.ForceStopRunnable$BroadcastReceiver;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
/* compiled from: PG */
/* renamed from: axs  reason: default package */
/* loaded from: classes.dex */
public final class axs implements Runnable {
    private final Context c;
    private final ask d;
    private int e = 0;
    private final bdx f;
    private static final String b = apt.a("ForceStopRunnable");
    public static final long a = TimeUnit.DAYS.toMillis(3650);

    public axs(Context context, ask askVar) {
        this.c = context.getApplicationContext();
        this.d = askVar;
        this.f = askVar.i;
    }

    public static PendingIntent a(Context context, int i) {
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(context, ForceStopRunnable$BroadcastReceiver.class));
        intent.setAction("ACTION_FORCE_STOP_RESCHEDULE");
        return PendingIntent.getBroadcast(context, -1, intent, i);
    }

    /* JADX WARN: Code restructure failed: missing block: B:112:0x02c6, code lost:
        r10 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x02c8, code lost:
        r6 = ((android.app.ActivityManager) r17.c.getSystemService("activity")).getHistoricalProcessExitReasons(null, 0, 0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x02cc, code lost:
        if (r6 == null) goto L166;
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x02d2, code lost:
        if (r6.isEmpty() != false) goto L166;
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x02d4, code lost:
        r11 = ((androidx.work.impl.WorkDatabase) r17.f.a).A().a("last_force_stop_ms");
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x02e2, code lost:
        if (r11 == null) goto L149;
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x02e4, code lost:
        r7 = r11.longValue();
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x02ec, code lost:
        if (r10 >= r6.size()) goto L164;
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x02ee, code lost:
        r11 = r6.get(r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x02fa, code lost:
        if (r11.getReason() != 10) goto L163;
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x0302, code lost:
        if (r11.getTimestamp() < r7) goto L161;
     */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x0305, code lost:
        r10 = r10 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x0308, code lost:
        if (r5 == false) goto L159;
     */
    /* JADX WARN: Code restructure failed: missing block: B:130:0x030a, code lost:
        defpackage.apt.b();
        r5 = r17.d;
        defpackage.arm.a(r5.c, r5.d, r5.e);
     */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x0319, code lost:
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x031d, code lost:
        r5 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0020, code lost:
        if (r5 == false) goto L159;
     */
    /* JADX WARN: Removed duplicated region for block: B:179:0x03b9 A[Catch: all -> 0x03da, TRY_LEAVE, TryCatch #18 {all -> 0x03da, blocks: (B:3:0x0008, B:5:0x0013, B:9:0x0024, B:11:0x0035, B:13:0x006c, B:14:0x00a8, B:15:0x00b9, B:17:0x00bf, B:19:0x00d7, B:21:0x00dd, B:22:0x00f2, B:24:0x00f8, B:26:0x0105, B:25:0x00ff, B:28:0x0109, B:29:0x010c, B:37:0x0152, B:39:0x015a, B:44:0x0165, B:46:0x016c, B:48:0x0172, B:49:0x0176, B:51:0x017c, B:53:0x0188, B:54:0x018e, B:56:0x0196, B:57:0x019a, B:59:0x01a0, B:61:0x01ac, B:65:0x01b6, B:71:0x01d4, B:73:0x01d9, B:74:0x01dd, B:75:0x01de, B:90:0x025a, B:96:0x0265, B:99:0x0279, B:101:0x0283, B:105:0x02aa, B:107:0x02b4, B:111:0x02bc, B:113:0x02c8, B:115:0x02ce, B:117:0x02d4, B:119:0x02e4, B:120:0x02e8, B:122:0x02ee, B:124:0x02fc, B:137:0x0328, B:130:0x030a, B:136:0x031e, B:171:0x038d, B:173:0x0396, B:177:0x03ab, B:178:0x03b8, B:179:0x03b9, B:181:0x03c2, B:160:0x037a, B:161:0x037d, B:164:0x0381, B:165:0x0387, B:185:0x03ca, B:186:0x03d9, B:6:0x0017), top: B:225:0x0008, inners: #11 }] */
    /* JADX WARN: Removed duplicated region for block: B:199:0x02b4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:217:0x0279 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:231:0x0396 A[SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        Throwable th;
        int i;
        String str;
        Throwable th2;
        int size;
        boolean z;
        Throwable th3;
        boolean z2;
        Long a2;
        PendingIntent a3;
        try {
            aot aotVar = this.d.c;
            Object obj = null;
            if (TextUtils.isEmpty(null)) {
                apt.b();
            } else {
                boolean a4 = axx.a(this.c, aotVar);
                apt.b();
            }
            while (true) {
                try {
                    Context context = this.c;
                    ogo.e(context, "context");
                    Object obj2 = null;
                    if (abo.e(context).exists()) {
                        apt.b();
                        String str2 = ary.a;
                        ogo.e(context, "context");
                        File e = abo.e(context);
                        ogo.e(context, "context");
                        ogo.e(context, "context");
                        File noBackupFilesDir = context.getNoBackupFilesDir();
                        ogo.d(noBackupFilesDir, "context.noBackupFilesDir");
                        File file = new File(noBackupFilesDir, "androidx.work.workdb");
                        String[] strArr = ary.b;
                        int length = strArr.length;
                        LinkedHashMap linkedHashMap = new LinkedHashMap(ogl.i(obr.B(3), 16));
                        int i2 = 0;
                        for (int i3 = 3; i2 < i3; i3 = 3) {
                            String str3 = strArr[i2];
                            ocb ocbVar = new ocb(new File(String.valueOf(e.getPath()).concat(String.valueOf(str3))), new File(String.valueOf(file.getPath()).concat(String.valueOf(str3))));
                            linkedHashMap.put(ocbVar.a, ocbVar.b);
                            i2++;
                        }
                        for (Map.Entry entry : obr.E(linkedHashMap, new ocb(e, file)).entrySet()) {
                            File file2 = (File) entry.getKey();
                            File file3 = (File) entry.getValue();
                            if (file2.exists()) {
                                if (file3.exists()) {
                                    apt.b();
                                    String str4 = ary.a;
                                    Objects.toString(file3);
                                    Log.w(str4, "Over-writing contents of ".concat(String.valueOf(file3)));
                                }
                                if (file2.renameTo(file3)) {
                                    Objects.toString(file2);
                                    Objects.toString(file3);
                                } else {
                                    Objects.toString(file2);
                                    Objects.toString(file3);
                                }
                                apt.b();
                            }
                        }
                    }
                    apt.b();
                    try {
                        try {
                            Context context2 = this.c;
                            WorkDatabase workDatabase = this.d.d;
                            int i4 = atv.a;
                            JobScheduler a5 = att.a(context2);
                            List<JobInfo> e2 = atv.e(context2, a5);
                            avz B = workDatabase.B();
                            agx a6 = agx.a("SELECT DISTINCT work_spec_id FROM SystemIdInfo", 0);
                            ((awd) B).a.o();
                            Cursor p = wl.p(((awd) B).a, a6, false);
                            try {
                                ArrayList<String> arrayList = new ArrayList(p.getCount());
                                while (p.moveToNext()) {
                                    try {
                                        arrayList.add(p.getString(0));
                                    } catch (Throwable th4) {
                                        th2 = th4;
                                        p.close();
                                        a6.j();
                                        throw th2;
                                    }
                                }
                                p.close();
                                a6.j();
                                if (e2 != null) {
                                    try {
                                        size = e2.size();
                                    } catch (SQLiteAccessPermException | SQLiteCantOpenDatabaseException | SQLiteConstraintException | SQLiteDatabaseCorruptException | SQLiteDatabaseLockedException | SQLiteDiskIOException | SQLiteFullException | SQLiteTableLockedException e3) {
                                        th = e3;
                                        obj2 = obj;
                                        i = this.e + 1;
                                        this.e = i;
                                        if (i >= 3) {
                                        }
                                    }
                                } else {
                                    size = 0;
                                }
                                HashSet hashSet = new HashSet(size);
                                if (e2 != null && !e2.isEmpty()) {
                                    for (JobInfo jobInfo : e2) {
                                        awe a7 = atv.a(jobInfo);
                                        if (a7 != null) {
                                            hashSet.add(a7.a);
                                        } else {
                                            atv.f(a5, jobInfo.getId());
                                        }
                                    }
                                }
                                Iterator it = arrayList.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        if (!hashSet.contains((String) it.next())) {
                                            apt.b();
                                            z = true;
                                            break;
                                        }
                                    } else {
                                        z = false;
                                        break;
                                    }
                                }
                                if (z) {
                                    workDatabase.p();
                                    try {
                                        awq E = workDatabase.E();
                                        for (String str5 : arrayList) {
                                            E.l(str5, -1L);
                                        }
                                        workDatabase.s();
                                        workDatabase.q();
                                    } catch (Throwable th5) {
                                        workDatabase.q();
                                        throw th5;
                                        break;
                                    }
                                }
                                WorkDatabase workDatabase2 = this.d.d;
                                awq E2 = workDatabase2.E();
                                awi D = workDatabase2.D();
                                workDatabase2.p();
                                try {
                                    List<awp> c = E2.c();
                                    boolean isEmpty = c.isEmpty();
                                    if (!isEmpty) {
                                        try {
                                            for (awp awpVar : c) {
                                                E2.m(aqg.ENQUEUED, awpVar.a);
                                                E2.j(awpVar.a, -512);
                                                E2.l(awpVar.a, -1L);
                                            }
                                        } catch (Throwable th6) {
                                            th3 = th6;
                                            workDatabase2.q();
                                            throw th3;
                                        }
                                    }
                                    try {
                                        ((awm) D).a.o();
                                        akg d = ((awm) D).b.d();
                                        try {
                                            ((awm) D).a.p();
                                            try {
                                                d.a();
                                                ((awm) D).a.s();
                                                ((awm) D).a.q();
                                                ((awm) D).b.f(d);
                                                workDatabase2.s();
                                                try {
                                                    workDatabase2.q();
                                                    try {
                                                        if (isEmpty && !z) {
                                                            z2 = false;
                                                            a2 = ((WorkDatabase) this.d.i.a).A().a("reschedule_needed");
                                                            long j = 0;
                                                            if (a2 != null) {
                                                                try {
                                                                    if (a2.longValue() == 1) {
                                                                        apt.b();
                                                                        this.d.f();
                                                                        ((WorkDatabase) this.d.i.a).A().b(new avt("reschedule_needed", 0L));
                                                                        break;
                                                                    }
                                                                } catch (SQLiteAccessPermException | SQLiteCantOpenDatabaseException | SQLiteConstraintException | SQLiteDatabaseCorruptException | SQLiteDatabaseLockedException | SQLiteDiskIOException | SQLiteFullException | SQLiteTableLockedException e4) {
                                                                    th = e4;
                                                                    obj2 = null;
                                                                    i = this.e + 1;
                                                                    this.e = i;
                                                                    if (i >= 3) {
                                                                    }
                                                                }
                                                            }
                                                            a3 = a(this.c, 570425344);
                                                            if (a3 != null) {
                                                                try {
                                                                    a3.cancel();
                                                                } catch (IllegalArgumentException | SecurityException e5) {
                                                                    Throwable th7 = e5;
                                                                    apt.b();
                                                                    Log.w(b, "Ignoring exception", th7);
                                                                    apt.b();
                                                                    this.d.f();
                                                                    bdx bdxVar = this.f;
                                                                    aaw aawVar = this.d.c.h;
                                                                    ((WorkDatabase) bdxVar.a).A().b(new avt("last_force_stop_ms", Long.valueOf(System.currentTimeMillis())));
                                                                    return;
                                                                }
                                                            }
                                                            break;
                                                        }
                                                        a3 = a(this.c, 570425344);
                                                        if (a3 != null) {
                                                        }
                                                        break;
                                                        break;
                                                    } catch (IllegalArgumentException | SecurityException e6) {
                                                        e = e6;
                                                    }
                                                    z2 = true;
                                                    a2 = ((WorkDatabase) this.d.i.a).A().a("reschedule_needed");
                                                    long j2 = 0;
                                                    if (a2 != null) {
                                                    }
                                                } catch (SQLiteAccessPermException | SQLiteCantOpenDatabaseException | SQLiteConstraintException | SQLiteDatabaseCorruptException | SQLiteDatabaseLockedException | SQLiteDiskIOException | SQLiteFullException | SQLiteTableLockedException e7) {
                                                    e = e7;
                                                    obj2 = null;
                                                    th = e;
                                                    i = this.e + 1;
                                                    this.e = i;
                                                    if (i >= 3) {
                                                        if (((UserManager) this.c.getSystemService(UserManager.class)).isUserUnlocked()) {
                                                            str = "The file system on the device is in a bad state. WorkManager cannot access the app's internal data store.";
                                                        } else {
                                                            str = "WorkManager can't be accessed from direct boot, because credential encrypted storage isn't accessible.\nDon't access or initialise WorkManager from directAware components. See https://developer.android.com/training/articles/direct-boot";
                                                        }
                                                        apt.b();
                                                        Log.e(b, str, th);
                                                        throw new IllegalStateException(str, th);
                                                    }
                                                    apt.b();
                                                    try {
                                                        Thread.sleep(this.e * 300);
                                                    } catch (InterruptedException unused) {
                                                    }
                                                    obj = obj2;
                                                }
                                            } finally {
                                                try {
                                                    ((awm) D).a.q();
                                                } catch (Throwable th8) {
                                                    th = th8;
                                                    Throwable th9 = th;
                                                    try {
                                                        ((awm) D).b.f(d);
                                                        throw th9;
                                                    } catch (Throwable th10) {
                                                        th = th10;
                                                        th3 = th;
                                                        workDatabase2.q();
                                                        throw th3;
                                                    }
                                                }
                                            }
                                        } catch (Throwable th11) {
                                            th = th11;
                                        }
                                    } catch (Throwable th12) {
                                        th = th12;
                                    }
                                } catch (Throwable th13) {
                                    th = th13;
                                }
                            } catch (Throwable th14) {
                                th2 = th14;
                            }
                        } catch (SQLiteAccessPermException | SQLiteCantOpenDatabaseException | SQLiteConstraintException | SQLiteDatabaseCorruptException | SQLiteDatabaseLockedException | SQLiteDiskIOException | SQLiteFullException | SQLiteTableLockedException e8) {
                            e = e8;
                        }
                    } catch (SQLiteAccessPermException | SQLiteCantOpenDatabaseException | SQLiteConstraintException | SQLiteDatabaseCorruptException | SQLiteDatabaseLockedException | SQLiteDiskIOException | SQLiteFullException | SQLiteTableLockedException e9) {
                        e = e9;
                        obj2 = obj;
                    }
                    obj = obj2;
                } catch (SQLiteException e10) {
                    apt.b();
                    Log.e(b, "Unexpected SQLite exception during migrations");
                    throw new IllegalStateException("Unexpected SQLite exception during migrations", e10);
                }
            }
        } finally {
            this.d.e();
        }
    }
}
