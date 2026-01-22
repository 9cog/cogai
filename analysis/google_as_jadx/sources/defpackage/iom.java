package defpackage;

import android.content.ContentValues;
import android.database.Cursor;
import java.io.File;
import java.util.Collections;
import java.util.List;
/* compiled from: PG */
/* renamed from: iom  reason: default package */
/* loaded from: classes.dex */
public final class iom {
    public static final String[] a = {"download_id", "priority", "urls", "start_timestamp_millis", "requires_unmetered_network", "requires_charging", "file_path", "completed", "failure", "next_retry_time_millis", "retry_count", "superpack_name", "superpack_version", "ttl_millis", "scheduling_flags", "requires_idle", "requires_battery_not_low"};
    public final ioo b;
    public final boolean c;
    public String d;
    public long e;
    public long f;

    public iom(ioo iooVar, boolean z, String str, long j, long j2) {
        this.b = iooVar;
        this.c = z;
        this.d = str;
        this.e = j;
        this.f = j2;
    }

    public static iom h(Cursor cursor) {
        int i;
        List c;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        long j = cursor.getLong(3);
        try {
            i = cursor.getInt(14);
            int i2 = ina.a;
        } catch (IllegalArgumentException e) {
            ((lpe) ((lpe) ilj.a.h()).i(e)).s("Invalid scheduling flags value found in the table, ignoring value...");
            i = 0;
        }
        if ((i & (-4)) != 0) {
            throw new IllegalArgumentException("Invalid scheduling flags value: " + i);
        }
        ion n = ioo.n();
        n.c(cursor.getString(0));
        n.d(cursor.getInt(1));
        String string = cursor.getString(2);
        if (string == null) {
            c = Collections.emptyList();
        } else {
            c = mjx.e('|').h().d().c(string);
        }
        n.l(lgq.j(c));
        if (j == 0) {
            j = System.currentTimeMillis();
        }
        n.j(j);
        if (cursor.getInt(4) != 0) {
            z = true;
        } else {
            z = false;
        }
        n.h(z);
        if (cursor.getInt(5) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        n.f(z2);
        if (cursor.getInt(15) != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        n.g(z3);
        if (cursor.getInt(16) != 0) {
            z4 = true;
        } else {
            z4 = false;
        }
        n.e(z4);
        n.b(cursor.getString(6));
        n.k(cursor.getLong(13));
        n.i(i);
        String string2 = cursor.getString(11);
        if (string2 != null) {
            n.a = inc.c(string2, cursor.getInt(12));
        }
        ioo a2 = n.a();
        if (cursor.getInt(7) != 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        String string3 = cursor.getString(8);
        long j2 = cursor.getLong(9);
        long j3 = cursor.getLong(10);
        ina.s("nextRetryTimeMillis", j2);
        ina.s("retryCount", j3);
        return new iom(a2, z5, string3, j2, j3);
    }

    public final int a() {
        return ((ioa) this.b).c;
    }

    public final int b() {
        return ((ioa) this.b).j;
    }

    public final long c() {
        return ((ioa) this.b).e;
    }

    public final long d() {
        return ((ioa) this.b).l;
    }

    public final ContentValues e() {
        ContentValues contentValues = new ContentValues(12);
        contentValues.put("download_id", ((ioa) this.b).a);
        inc incVar = ((ioa) this.b).b;
        if (incVar != null) {
            contentValues.put("superpack_name", incVar.b());
            contentValues.put("superpack_version", Integer.valueOf(incVar.a()));
        } else {
            contentValues.putNull("superpack_name");
            contentValues.put("superpack_version", (Integer) 0);
        }
        contentValues.put("priority", Integer.valueOf(((ioa) this.b).c));
        ioo iooVar = this.b;
        kze b = kze.b('|');
        contentValues.put("urls", new kzd(b, b).c(((ioa) iooVar).d));
        contentValues.put("start_timestamp_millis", Long.valueOf(((ioa) this.b).e));
        contentValues.put("requires_unmetered_network", Integer.valueOf(((ioa) this.b).f ? 1 : 0));
        contentValues.put("requires_charging", Integer.valueOf(((ioa) this.b).g ? 1 : 0));
        contentValues.put("requires_idle", Integer.valueOf(((ioa) this.b).h ? 1 : 0));
        contentValues.put("requires_battery_not_low", Integer.valueOf(((ioa) this.b).i ? 1 : 0));
        contentValues.put("file_path", ((ioa) this.b).k);
        contentValues.put("completed", Integer.valueOf(this.c ? 1 : 0));
        String str = this.d;
        if (str != null) {
            contentValues.put("failure", str);
        } else {
            contentValues.putNull("failure");
        }
        contentValues.put("next_retry_time_millis", Long.valueOf(this.e));
        contentValues.put("retry_count", Long.valueOf(this.f));
        contentValues.put("ttl_millis", Long.valueOf(((ioa) this.b).l));
        contentValues.put("scheduling_flags", Integer.valueOf(((ioa) this.b).j));
        return contentValues;
    }

    public final ily f() {
        ioo iooVar = this.b;
        ioa ioaVar = (ioa) iooVar;
        if (ioaVar.m == null) {
            synchronized (iooVar) {
                if (((ioa) iooVar).m == null) {
                    ((ioa) iooVar).m = ily.d(((ioa) iooVar).a);
                    if (((ioa) iooVar).m == null) {
                        throw new NullPointerException("qualifiedName() cannot return null");
                    }
                }
            }
        }
        return ioaVar.m;
    }

    public final inc g() {
        return ((ioa) this.b).b;
    }

    public final lgq i() {
        return ((ioa) this.b).d;
    }

    public final File j() {
        return new File(k());
    }

    public final String k() {
        return ((ioa) this.b).k;
    }

    public final String l() {
        return ((ioa) this.b).a;
    }

    public final void m(long j) {
        boolean z;
        if (j > 0) {
            z = true;
        } else {
            z = false;
        }
        hgz.aa(z);
        this.e = j;
    }

    public final boolean n() {
        return ((ioa) this.b).i;
    }

    public final boolean o() {
        return ((ioa) this.b).g;
    }

    public final boolean p() {
        return ((ioa) this.b).h;
    }

    public final boolean q() {
        return ((ioa) this.b).f;
    }

    public final String toString() {
        ioo iooVar = this.b;
        ioa ioaVar = (ioa) iooVar;
        int i = ioaVar.j;
        String m = iooVar.m();
        String m2 = ina.m(i);
        int a2 = a();
        return "{" + ioaVar.a + ", " + m + ", " + m2 + ", p" + a2 + "}";
    }
}
