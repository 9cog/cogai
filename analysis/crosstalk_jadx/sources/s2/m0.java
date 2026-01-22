package s2;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.os.SystemClock;
import android.util.Base64;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import k2.i;
import n2.a;
import n2.c;
import t2.b;
/* loaded from: classes.dex */
public class m0 implements s2.d, t2.b, s2.c {

    /* renamed from: j  reason: collision with root package name */
    private static final i2.b f15325j = i2.b.b("proto");

    /* renamed from: e  reason: collision with root package name */
    private final t0 f15326e;

    /* renamed from: f  reason: collision with root package name */
    private final u2.a f15327f;

    /* renamed from: g  reason: collision with root package name */
    private final u2.a f15328g;

    /* renamed from: h  reason: collision with root package name */
    private final e f15329h;

    /* renamed from: i  reason: collision with root package name */
    private final n7.a<String> f15330i;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public interface b<T, U> {
        U apply(T t9);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class c {

        /* renamed from: a  reason: collision with root package name */
        final String f15331a;

        /* renamed from: b  reason: collision with root package name */
        final String f15332b;

        private c(String str, String str2) {
            this.f15331a = str;
            this.f15332b = str2;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public interface d<T> {
        T a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public m0(u2.a aVar, u2.a aVar2, e eVar, t0 t0Var, n7.a<String> aVar3) {
        this.f15326e = t0Var;
        this.f15327f = aVar;
        this.f15328g = aVar2;
        this.f15329h = eVar;
        this.f15330i = aVar3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object A0(Cursor cursor) {
        while (cursor.moveToNext()) {
            int i10 = cursor.getInt(0);
            c(i10, c.b.MAX_RETRIES_REACHED, cursor.getString(1));
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object B0(String str, String str2, SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.compileStatement(str).execute();
        O0(sQLiteDatabase.rawQuery(str2, null), new b() { // from class: s2.x
            @Override // s2.m0.b
            public final Object apply(Object obj) {
                Object A0;
                A0 = m0.this.A0((Cursor) obj);
                return A0;
            }
        });
        sQLiteDatabase.compileStatement("DELETE FROM events WHERE num_attempts >= 16").execute();
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean C0(Cursor cursor) {
        return Boolean.valueOf(cursor.getCount() > 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object D0(String str, c.b bVar, long j10, SQLiteDatabase sQLiteDatabase) {
        if (((Boolean) O0(sQLiteDatabase.rawQuery("SELECT 1 FROM log_event_dropped WHERE log_source = ? AND reason = ?", new String[]{str, Integer.toString(bVar.d())}), new b() { // from class: s2.v
            @Override // s2.m0.b
            public final Object apply(Object obj) {
                Boolean C0;
                C0 = m0.C0((Cursor) obj);
                return C0;
            }
        })).booleanValue()) {
            sQLiteDatabase.execSQL("UPDATE log_event_dropped SET events_dropped_count = events_dropped_count + " + j10 + " WHERE log_source = ? AND reason = ?", new String[]{str, Integer.toString(bVar.d())});
        } else {
            ContentValues contentValues = new ContentValues();
            contentValues.put("log_source", str);
            contentValues.put("reason", Integer.valueOf(bVar.d()));
            contentValues.put("events_dropped_count", Long.valueOf(j10));
            sQLiteDatabase.insert("log_event_dropped", null, contentValues);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object E0(long j10, k2.o oVar, SQLiteDatabase sQLiteDatabase) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("next_request_ms", Long.valueOf(j10));
        if (sQLiteDatabase.update("transport_contexts", contentValues, "backend_name = ? and priority = ?", new String[]{oVar.b(), String.valueOf(v2.a.a(oVar.d()))}) < 1) {
            contentValues.put("backend_name", oVar.b());
            contentValues.put("priority", Integer.valueOf(v2.a.a(oVar.d())));
            sQLiteDatabase.insert("transport_contexts", null, contentValues);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object F0(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.compileStatement("DELETE FROM log_event_dropped").execute();
        sQLiteDatabase.compileStatement("UPDATE global_log_event_state SET last_metrics_upload_ms=" + this.f15327f.a()).execute();
        return null;
    }

    private List<k> G0(SQLiteDatabase sQLiteDatabase, final k2.o oVar, int i10) {
        final ArrayList arrayList = new ArrayList();
        Long d02 = d0(sQLiteDatabase, oVar);
        if (d02 == null) {
            return arrayList;
        }
        O0(sQLiteDatabase.query("events", new String[]{"_id", "transport_name", "timestamp_ms", "uptime_ms", "payload_encoding", "payload", "code", "inline"}, "context_id = ?", new String[]{d02.toString()}, null, null, null, String.valueOf(i10)), new b() { // from class: s2.y
            @Override // s2.m0.b
            public final Object apply(Object obj) {
                Object w02;
                w02 = m0.this.w0(arrayList, oVar, (Cursor) obj);
                return w02;
            }
        });
        return arrayList;
    }

    private Map<Long, Set<c>> H0(SQLiteDatabase sQLiteDatabase, List<k> list) {
        final HashMap hashMap = new HashMap();
        StringBuilder sb = new StringBuilder("event_id IN (");
        for (int i10 = 0; i10 < list.size(); i10++) {
            sb.append(list.get(i10).c());
            if (i10 < list.size() - 1) {
                sb.append(',');
            }
        }
        sb.append(')');
        O0(sQLiteDatabase.query("event_metadata", new String[]{"event_id", "name", "value"}, sb.toString(), null, null, null, null), new b() { // from class: s2.t
            @Override // s2.m0.b
            public final Object apply(Object obj) {
                Object x02;
                x02 = m0.x0(hashMap, (Cursor) obj);
                return x02;
            }
        });
        return hashMap;
    }

    private static byte[] I0(String str) {
        if (str == null) {
            return null;
        }
        return Base64.decode(str, 0);
    }

    private void J0(a.C0183a c0183a, Map<String, List<n2.c>> map) {
        for (Map.Entry<String, List<n2.c>> entry : map.entrySet()) {
            c0183a.a(n2.d.c().c(entry.getKey()).b(entry.getValue()).a());
        }
    }

    private byte[] K0(long j10) {
        return (byte[]) O0(Y().query("event_payloads", new String[]{"bytes"}, "event_id = ?", new String[]{String.valueOf(j10)}, null, null, "sequence_num"), new b() { // from class: s2.a0
            @Override // s2.m0.b
            public final Object apply(Object obj) {
                byte[] z02;
                z02 = m0.z0((Cursor) obj);
                return z02;
            }
        });
    }

    private <T> T L0(d<T> dVar, b<Throwable, T> bVar) {
        long a10 = this.f15328g.a();
        while (true) {
            try {
                return dVar.a();
            } catch (SQLiteDatabaseLockedException e10) {
                if (this.f15328g.a() >= this.f15329h.b() + a10) {
                    return bVar.apply(e10);
                }
                SystemClock.sleep(50L);
            }
        }
    }

    private static i2.b M0(String str) {
        return str == null ? f15325j : i2.b.b(str);
    }

    private static String N0(Iterable<k> iterable) {
        StringBuilder sb = new StringBuilder("(");
        Iterator<k> it = iterable.iterator();
        while (it.hasNext()) {
            sb.append(it.next().c());
            if (it.hasNext()) {
                sb.append(',');
            }
        }
        sb.append(')');
        return sb.toString();
    }

    static <T> T O0(Cursor cursor, b<Cursor, T> bVar) {
        try {
            return bVar.apply(cursor);
        } finally {
            cursor.close();
        }
    }

    private c.b U(int i10) {
        c.b bVar = c.b.REASON_UNKNOWN;
        if (i10 == bVar.d()) {
            return bVar;
        }
        c.b bVar2 = c.b.MESSAGE_TOO_OLD;
        if (i10 == bVar2.d()) {
            return bVar2;
        }
        c.b bVar3 = c.b.CACHE_FULL;
        if (i10 == bVar3.d()) {
            return bVar3;
        }
        c.b bVar4 = c.b.PAYLOAD_TOO_BIG;
        if (i10 == bVar4.d()) {
            return bVar4;
        }
        c.b bVar5 = c.b.MAX_RETRIES_REACHED;
        if (i10 == bVar5.d()) {
            return bVar5;
        }
        c.b bVar6 = c.b.INVALID_PAYLOD;
        if (i10 == bVar6.d()) {
            return bVar6;
        }
        c.b bVar7 = c.b.SERVER_ERROR;
        if (i10 == bVar7.d()) {
            return bVar7;
        }
        o2.a.b("SQLiteEventStore", "%n is not valid. No matched LogEventDropped-Reason found. Treated it as REASON_UNKNOWN", Integer.valueOf(i10));
        return bVar;
    }

    private void V(final SQLiteDatabase sQLiteDatabase) {
        L0(new d() { // from class: s2.g0
            @Override // s2.m0.d
            public final Object a() {
                Object j02;
                j02 = m0.j0(sQLiteDatabase);
                return j02;
            }
        }, new b() { // from class: s2.h0
            @Override // s2.m0.b
            public final Object apply(Object obj) {
                Object k02;
                k02 = m0.k0((Throwable) obj);
                return k02;
            }
        });
    }

    private long W(SQLiteDatabase sQLiteDatabase, k2.o oVar) {
        Long d02 = d0(sQLiteDatabase, oVar);
        if (d02 != null) {
            return d02.longValue();
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("backend_name", oVar.b());
        contentValues.put("priority", Integer.valueOf(v2.a.a(oVar.d())));
        contentValues.put("next_request_ms", (Integer) 0);
        if (oVar.c() != null) {
            contentValues.put("extras", Base64.encodeToString(oVar.c(), 0));
        }
        return sQLiteDatabase.insert("transport_contexts", null, contentValues);
    }

    private n2.b Z() {
        return n2.b.b().b(n2.e.c().b(X()).c(e.f15309a.f()).a()).a();
    }

    private long a0() {
        return Y().compileStatement("PRAGMA page_count").simpleQueryForLong();
    }

    private long b0() {
        return Y().compileStatement("PRAGMA page_size").simpleQueryForLong();
    }

    private n2.f c0() {
        final long a10 = this.f15327f.a();
        return (n2.f) e0(new b() { // from class: s2.c0
            @Override // s2.m0.b
            public final Object apply(Object obj) {
                n2.f o02;
                o02 = m0.o0(a10, (SQLiteDatabase) obj);
                return o02;
            }
        });
    }

    private Long d0(SQLiteDatabase sQLiteDatabase, k2.o oVar) {
        StringBuilder sb = new StringBuilder("backend_name = ? and priority = ?");
        ArrayList arrayList = new ArrayList(Arrays.asList(oVar.b(), String.valueOf(v2.a.a(oVar.d()))));
        if (oVar.c() != null) {
            sb.append(" and extras = ?");
            arrayList.add(Base64.encodeToString(oVar.c(), 0));
        } else {
            sb.append(" and extras is null");
        }
        return (Long) O0(sQLiteDatabase.query("transport_contexts", new String[]{"_id"}, sb.toString(), (String[]) arrayList.toArray(new String[0]), null, null, null), new b() { // from class: s2.s
            @Override // s2.m0.b
            public final Object apply(Object obj) {
                Long p02;
                p02 = m0.p0((Cursor) obj);
                return p02;
            }
        });
    }

    private boolean f0() {
        return a0() * b0() >= this.f15329h.f();
    }

    private List<k> g0(List<k> list, Map<Long, Set<c>> map) {
        ListIterator<k> listIterator = list.listIterator();
        while (listIterator.hasNext()) {
            k next = listIterator.next();
            if (map.containsKey(Long.valueOf(next.c()))) {
                i.a l10 = next.b().l();
                for (c cVar : map.get(Long.valueOf(next.c()))) {
                    l10.c(cVar.f15331a, cVar.f15332b);
                }
                listIterator.set(k.a(next.c(), next.d(), l10.d()));
            }
        }
        return list;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object h0(Cursor cursor) {
        while (cursor.moveToNext()) {
            int i10 = cursor.getInt(0);
            c(i10, c.b.MESSAGE_TOO_OLD, cursor.getString(1));
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Integer i0(long j10, SQLiteDatabase sQLiteDatabase) {
        String[] strArr = {String.valueOf(j10)};
        O0(sQLiteDatabase.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE timestamp_ms < ? GROUP BY transport_name", strArr), new b() { // from class: s2.r
            @Override // s2.m0.b
            public final Object apply(Object obj) {
                Object h02;
                h02 = m0.this.h0((Cursor) obj);
                return h02;
            }
        });
        return Integer.valueOf(sQLiteDatabase.delete("events", "timestamp_ms < ?", strArr));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object j0(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.beginTransaction();
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object k0(Throwable th) {
        throw new t2.a("Timed out while trying to acquire the lock.", th);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ SQLiteDatabase l0(Throwable th) {
        throw new t2.a("Timed out while trying to open db.", th);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Long m0(Cursor cursor) {
        return Long.valueOf(cursor.moveToNext() ? cursor.getLong(0) : 0L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ n2.f n0(long j10, Cursor cursor) {
        cursor.moveToNext();
        return n2.f.c().c(cursor.getLong(0)).b(j10).a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ n2.f o0(final long j10, SQLiteDatabase sQLiteDatabase) {
        return (n2.f) O0(sQLiteDatabase.rawQuery("SELECT last_metrics_upload_ms FROM global_log_event_state LIMIT 1", new String[0]), new b() { // from class: s2.d0
            @Override // s2.m0.b
            public final Object apply(Object obj) {
                n2.f n02;
                n02 = m0.n0(j10, (Cursor) obj);
                return n02;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Long p0(Cursor cursor) {
        if (cursor.moveToNext()) {
            return Long.valueOf(cursor.getLong(0));
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean q0(k2.o oVar, SQLiteDatabase sQLiteDatabase) {
        Long d02 = d0(sQLiteDatabase, oVar);
        return d02 == null ? Boolean.FALSE : (Boolean) O0(Y().rawQuery("SELECT 1 FROM events WHERE context_id = ? LIMIT 1", new String[]{d02.toString()}), new b() { // from class: s2.z
            @Override // s2.m0.b
            public final Object apply(Object obj) {
                return Boolean.valueOf(((Cursor) obj).moveToNext());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ List r0(SQLiteDatabase sQLiteDatabase) {
        return (List) O0(sQLiteDatabase.rawQuery("SELECT distinct t._id, t.backend_name, t.priority, t.extras FROM transport_contexts AS t, events AS e WHERE e.context_id = t._id", new String[0]), new b() { // from class: s2.k0
            @Override // s2.m0.b
            public final Object apply(Object obj) {
                List s02;
                s02 = m0.s0((Cursor) obj);
                return s02;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ List s0(Cursor cursor) {
        ArrayList arrayList = new ArrayList();
        while (cursor.moveToNext()) {
            arrayList.add(k2.o.a().b(cursor.getString(1)).d(v2.a.b(cursor.getInt(2))).c(I0(cursor.getString(3))).a());
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ List t0(k2.o oVar, SQLiteDatabase sQLiteDatabase) {
        i2.d[] values;
        List<k> G0 = G0(sQLiteDatabase, oVar, this.f15329h.d());
        for (i2.d dVar : i2.d.values()) {
            if (dVar != oVar.d()) {
                int d10 = this.f15329h.d() - G0.size();
                if (d10 <= 0) {
                    break;
                }
                G0.addAll(G0(sQLiteDatabase, oVar.f(dVar), d10));
            }
        }
        return g0(G0, H0(sQLiteDatabase, G0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ n2.a u0(Map map, a.C0183a c0183a, Cursor cursor) {
        while (cursor.moveToNext()) {
            String string = cursor.getString(0);
            c.b U = U(cursor.getInt(1));
            long j10 = cursor.getLong(2);
            if (!map.containsKey(string)) {
                map.put(string, new ArrayList());
            }
            ((List) map.get(string)).add(n2.c.c().c(U).b(j10).a());
        }
        J0(c0183a, map);
        c0183a.e(c0());
        c0183a.d(Z());
        c0183a.c(this.f15330i.get());
        return c0183a.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ n2.a v0(String str, final Map map, final a.C0183a c0183a, SQLiteDatabase sQLiteDatabase) {
        return (n2.a) O0(sQLiteDatabase.rawQuery(str, new String[0]), new b() { // from class: s2.b0
            @Override // s2.m0.b
            public final Object apply(Object obj) {
                n2.a u02;
                u02 = m0.this.u0(map, c0183a, (Cursor) obj);
                return u02;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object w0(List list, k2.o oVar, Cursor cursor) {
        while (cursor.moveToNext()) {
            long j10 = cursor.getLong(0);
            boolean z9 = cursor.getInt(7) != 0;
            i.a k10 = k2.i.a().j(cursor.getString(1)).i(cursor.getLong(2)).k(cursor.getLong(3));
            k10.h(z9 ? new k2.h(M0(cursor.getString(4)), cursor.getBlob(5)) : new k2.h(M0(cursor.getString(4)), K0(j10)));
            if (!cursor.isNull(6)) {
                k10.g(Integer.valueOf(cursor.getInt(6)));
            }
            list.add(k.a(j10, oVar, k10.d()));
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object x0(Map map, Cursor cursor) {
        while (cursor.moveToNext()) {
            long j10 = cursor.getLong(0);
            Set set = (Set) map.get(Long.valueOf(j10));
            if (set == null) {
                set = new HashSet();
                map.put(Long.valueOf(j10), set);
            }
            set.add(new c(cursor.getString(1), cursor.getString(2)));
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Long y0(k2.i iVar, k2.o oVar, SQLiteDatabase sQLiteDatabase) {
        if (f0()) {
            c(1L, c.b.CACHE_FULL, iVar.j());
            return -1L;
        }
        long W = W(sQLiteDatabase, oVar);
        int e10 = this.f15329h.e();
        byte[] a10 = iVar.e().a();
        boolean z9 = a10.length <= e10;
        ContentValues contentValues = new ContentValues();
        contentValues.put("context_id", Long.valueOf(W));
        contentValues.put("transport_name", iVar.j());
        contentValues.put("timestamp_ms", Long.valueOf(iVar.f()));
        contentValues.put("uptime_ms", Long.valueOf(iVar.k()));
        contentValues.put("payload_encoding", iVar.e().b().a());
        contentValues.put("code", iVar.d());
        contentValues.put("num_attempts", (Integer) 0);
        contentValues.put("inline", Boolean.valueOf(z9));
        contentValues.put("payload", z9 ? a10 : new byte[0]);
        long insert = sQLiteDatabase.insert("events", null, contentValues);
        if (!z9) {
            int ceil = (int) Math.ceil(a10.length / e10);
            for (int i10 = 1; i10 <= ceil; i10++) {
                byte[] copyOfRange = Arrays.copyOfRange(a10, (i10 - 1) * e10, Math.min(i10 * e10, a10.length));
                ContentValues contentValues2 = new ContentValues();
                contentValues2.put("event_id", Long.valueOf(insert));
                contentValues2.put("sequence_num", Integer.valueOf(i10));
                contentValues2.put("bytes", copyOfRange);
                sQLiteDatabase.insert("event_payloads", null, contentValues2);
            }
        }
        for (Map.Entry<String, String> entry : iVar.i().entrySet()) {
            ContentValues contentValues3 = new ContentValues();
            contentValues3.put("event_id", Long.valueOf(insert));
            contentValues3.put("name", entry.getKey());
            contentValues3.put("value", entry.getValue());
            sQLiteDatabase.insert("event_metadata", null, contentValues3);
        }
        return Long.valueOf(insert);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ byte[] z0(Cursor cursor) {
        ArrayList arrayList = new ArrayList();
        int i10 = 0;
        while (cursor.moveToNext()) {
            byte[] blob = cursor.getBlob(0);
            arrayList.add(blob);
            i10 += blob.length;
        }
        byte[] bArr = new byte[i10];
        int i11 = 0;
        for (int i12 = 0; i12 < arrayList.size(); i12++) {
            byte[] bArr2 = (byte[]) arrayList.get(i12);
            System.arraycopy(bArr2, 0, bArr, i11, bArr2.length);
            i11 += bArr2.length;
        }
        return bArr;
    }

    @Override // s2.d
    public k A(final k2.o oVar, final k2.i iVar) {
        o2.a.c("SQLiteEventStore", "Storing event with priority=%s, name=%s for destination %s", oVar.d(), iVar.j(), oVar.b());
        long longValue = ((Long) e0(new b() { // from class: s2.i0
            @Override // s2.m0.b
            public final Object apply(Object obj) {
                Long y02;
                y02 = m0.this.y0(iVar, oVar, (SQLiteDatabase) obj);
                return y02;
            }
        })).longValue();
        if (longValue < 1) {
            return null;
        }
        return k.a(longValue, oVar, iVar);
    }

    @Override // s2.d
    public Iterable<k> C(final k2.o oVar) {
        return (Iterable) e0(new b() { // from class: s2.p
            @Override // s2.m0.b
            public final Object apply(Object obj) {
                List t02;
                t02 = m0.this.t0(oVar, (SQLiteDatabase) obj);
                return t02;
            }
        });
    }

    @Override // s2.d
    public void L(Iterable<k> iterable) {
        if (iterable.iterator().hasNext()) {
            final String str = "UPDATE events SET num_attempts = num_attempts + 1 WHERE _id in " + N0(iterable);
            e0(new b() { // from class: s2.q
                @Override // s2.m0.b
                public final Object apply(Object obj) {
                    Object B0;
                    B0 = m0.this.B0(str, r3, (SQLiteDatabase) obj);
                    return B0;
                }
            });
        }
    }

    long X() {
        return a0() * b0();
    }

    SQLiteDatabase Y() {
        final t0 t0Var = this.f15326e;
        Objects.requireNonNull(t0Var);
        return (SQLiteDatabase) L0(new d() { // from class: s2.w
            @Override // s2.m0.d
            public final Object a() {
                return t0.this.getWritableDatabase();
            }
        }, new b() { // from class: s2.e0
            @Override // s2.m0.b
            public final Object apply(Object obj) {
                SQLiteDatabase l02;
                l02 = m0.l0((Throwable) obj);
                return l02;
            }
        });
    }

    @Override // s2.c
    public void a() {
        e0(new b() { // from class: s2.o
            @Override // s2.m0.b
            public final Object apply(Object obj) {
                Object F0;
                F0 = m0.this.F0((SQLiteDatabase) obj);
                return F0;
            }
        });
    }

    @Override // s2.c
    public n2.a b() {
        final a.C0183a e10 = n2.a.e();
        final HashMap hashMap = new HashMap();
        return (n2.a) e0(new b() { // from class: s2.u
            @Override // s2.m0.b
            public final Object apply(Object obj) {
                n2.a v02;
                v02 = m0.this.v0(r2, hashMap, e10, (SQLiteDatabase) obj);
                return v02;
            }
        });
    }

    @Override // s2.c
    public void c(final long j10, final c.b bVar, final String str) {
        e0(new b() { // from class: s2.m
            @Override // s2.m0.b
            public final Object apply(Object obj) {
                Object D0;
                D0 = m0.D0(str, bVar, j10, (SQLiteDatabase) obj);
                return D0;
            }
        });
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f15326e.close();
    }

    @Override // s2.d
    public int d() {
        final long a10 = this.f15327f.a() - this.f15329h.c();
        return ((Integer) e0(new b() { // from class: s2.j0
            @Override // s2.m0.b
            public final Object apply(Object obj) {
                Integer i02;
                i02 = m0.this.i0(a10, (SQLiteDatabase) obj);
                return i02;
            }
        })).intValue();
    }

    <T> T e0(b<SQLiteDatabase, T> bVar) {
        SQLiteDatabase Y = Y();
        Y.beginTransaction();
        try {
            T apply = bVar.apply(Y);
            Y.setTransactionSuccessful();
            return apply;
        } finally {
            Y.endTransaction();
        }
    }

    @Override // s2.d
    public void f(Iterable<k> iterable) {
        if (iterable.iterator().hasNext()) {
            Y().compileStatement("DELETE FROM events WHERE _id in " + N0(iterable)).execute();
        }
    }

    @Override // t2.b
    public <T> T g(b.a<T> aVar) {
        SQLiteDatabase Y = Y();
        V(Y);
        try {
            T a10 = aVar.a();
            Y.setTransactionSuccessful();
            return a10;
        } finally {
            Y.endTransaction();
        }
    }

    @Override // s2.d
    public Iterable<k2.o> k() {
        return (Iterable) e0(new b() { // from class: s2.l
            @Override // s2.m0.b
            public final Object apply(Object obj) {
                List r02;
                r02 = m0.r0((SQLiteDatabase) obj);
                return r02;
            }
        });
    }

    @Override // s2.d
    public boolean m(final k2.o oVar) {
        return ((Boolean) e0(new b() { // from class: s2.l0
            @Override // s2.m0.b
            public final Object apply(Object obj) {
                Boolean q02;
                q02 = m0.this.q0(oVar, (SQLiteDatabase) obj);
                return q02;
            }
        })).booleanValue();
    }

    @Override // s2.d
    public long q(k2.o oVar) {
        return ((Long) O0(Y().rawQuery("SELECT next_request_ms FROM transport_contexts WHERE backend_name = ? and priority = ?", new String[]{oVar.b(), String.valueOf(v2.a.a(oVar.d()))}), new b() { // from class: s2.f0
            @Override // s2.m0.b
            public final Object apply(Object obj) {
                Long m02;
                m02 = m0.m0((Cursor) obj);
                return m02;
            }
        })).longValue();
    }

    @Override // s2.d
    public void s(final k2.o oVar, final long j10) {
        e0(new b() { // from class: s2.n
            @Override // s2.m0.b
            public final Object apply(Object obj) {
                Object E0;
                E0 = m0.E0(j10, oVar, (SQLiteDatabase) obj);
                return E0;
            }
        });
    }
}
