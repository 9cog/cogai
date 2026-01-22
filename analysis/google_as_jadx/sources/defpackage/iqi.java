package defpackage;

import android.database.sqlite.SQLiteAccessPermException;
import android.database.sqlite.SQLiteCantOpenDatabaseException;
import android.database.sqlite.SQLiteDatabaseCorruptException;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.database.sqlite.SQLiteMisuseException;
import com.google.android.libraries.barhopper.Barcode;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.List;
import java.util.zip.ZipException;
/* compiled from: PG */
/* renamed from: iqi  reason: default package */
/* loaded from: classes.dex */
public final class iqi {
    public static final /* synthetic */ int a = 0;
    private static final lvg b = a(itr.FAILURE_REASON_UNSPECIFIED);
    private static final lgy c;

    static {
        lgu lguVar = new lgu();
        lguVar.h(ink.class, a(itr.PACK_VALIDATION_ERROR));
        lguVar.h(SQLiteAccessPermException.class, a(itr.SQLITE_ACCESS_PERMS));
        lguVar.h(SQLiteDatabaseCorruptException.class, a(itr.SQLITE_DATABASE_CORRUPT));
        lguVar.h(SQLiteDatabaseLockedException.class, a(itr.SQLITE_DATABASE_LOCKED));
        lguVar.h(SQLiteCantOpenDatabaseException.class, a(itr.SQLITE_DATABASE_OPEN_ERROR));
        lguVar.h(SQLiteMisuseException.class, a(itr.SQLITE_MISUSE_ERROR));
        lguVar.h(ZipException.class, a(itr.ZIP_ERROR));
        lguVar.h(iiv.class, a(itr.MANIFEST_PARSE_ERROR));
        lguVar.h(ilq.class, a(itr.NOT_ENOUGH_QUOTA));
        lguVar.h(ilr.class, a(itr.NOT_ENOUGH_SPACE));
        lguVar.h(ilp.class, a(itr.NO_MANIFEST_REGISTERED));
        lguVar.h(irw.class, a(itr.FILE_SIZE_VERIFICATION_ERROR));
        c = lguVar.b();
    }

    public static lvg a(itr itrVar) {
        mns createBuilder = lvg.a.createBuilder();
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        ((lvg) createBuilder.b).b = itrVar.a();
        return (lvg) createBuilder.m();
    }

    public static lvg b(Throwable th) {
        itr itrVar;
        Class<?> cls = th.getClass();
        if (cls == irz.class) {
            ixw ixwVar = ((irz) th).a;
            mns createBuilder = lvg.a.createBuilder();
            int i = ixwVar.d;
            int i2 = i - 1;
            if (i != 0) {
                switch (i2) {
                    case 1:
                        itrVar = itr.DOWNLOAD_FAILED_CANCELED;
                        break;
                    case 2:
                        itrVar = itr.DOWNLOAD_FAILED_HTTP_INVALID_REQUEST;
                        break;
                    case 3:
                        itrVar = itr.DOWNLOAD_FAILED_HTTP_ERROR;
                        break;
                    case 4:
                        itrVar = itr.DOWNLOAD_FAILED_HTTP_REQUEST_ERROR;
                        break;
                    case Barcode.PRODUCT /* 5 */:
                        itrVar = itr.DOWNLOAD_FAILED_HTTP_RESPONSE_OPEN_ERROR;
                        break;
                    case Barcode.SMS /* 6 */:
                        itrVar = itr.DOWNLOAD_FAILED_HTTP_RESPONSE_CLOSE_ERROR;
                        break;
                    case Barcode.TEXT /* 7 */:
                        itrVar = itr.DOWNLOAD_FAILED_NETWORK_IO_ERROR;
                        break;
                    case 8:
                        itrVar = itr.DOWNLOAD_FAILED_DISK_IO_ERROR;
                        break;
                    case Barcode.WIFI /* 9 */:
                        itrVar = itr.DOWNLOAD_FAILED_FILE_SYSTEM_ERROR;
                        break;
                    case Barcode.GEO /* 10 */:
                        itrVar = itr.DOWNLOAD_FAILED_UNKNOWN_IO_ERROR;
                        break;
                    default:
                        itrVar = itr.FAILURE_REASON_UNSPECIFIED;
                        break;
                }
                if (!createBuilder.b.isMutable()) {
                    createBuilder.o();
                }
                ((lvg) createBuilder.b).b = itrVar.a();
                int i3 = ixwVar.a;
                if (i3 > 0) {
                    if (!createBuilder.b.isMutable()) {
                        createBuilder.o();
                    }
                    ((lvg) createBuilder.b).c = i3;
                }
                return (lvg) createBuilder.m();
            }
            throw null;
        } else if (cls == ivb.class) {
            return a(itr.SCHEDULER_BAD_SERVICE);
        } else {
            lvg lvgVar = (lvg) c.get(cls);
            if (lvgVar != null) {
                return lvgVar;
            }
            return b;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0058, code lost:
        r10 = r3.a(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0060, code lost:
        if (r4.a(r10) == false) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0062, code lost:
        r1.a(r10);
        r9 = r9 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0067, code lost:
        r6.add(r5);
        r5 = r5.getCause();
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x006e, code lost:
        if (r5 == null) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0070, code lost:
        if (r9 >= r2) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0076, code lost:
        if (r6.size() < 5) goto L14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static List c(Throwable th) {
        int i;
        final ArrayList arrayList = new ArrayList();
        Objects.requireNonNull(arrayList);
        ihn ihnVar = new ihn() { // from class: iqf
            @Override // defpackage.ihn
            public final void a(Object obj) {
                arrayList.add((lvg) obj);
            }
        };
        if (th != null) {
            lvg b2 = b(th);
            itr b3 = itr.b(b2.b);
            if (b3 == null) {
                b3 = itr.UNRECOGNIZED;
            }
            if (b3 != itr.FAILURE_REASON_UNSPECIFIED) {
                ihnVar.a(b2);
                i = 2;
            } else {
                i = 3;
            }
            kza kzaVar = new kza() { // from class: iqg
                @Override // defpackage.kza
                public final Object a(Object obj) {
                    return iqi.b((Throwable) obj);
                }
            };
            kzk kzkVar = new kzk() { // from class: iqh
                @Override // defpackage.kzk
                public final boolean a(Object obj) {
                    int i2 = iqi.a;
                    itr b4 = itr.b(((lvg) obj).b);
                    if (b4 == null) {
                        b4 = itr.UNRECOGNIZED;
                    }
                    if (b4 != itr.FAILURE_REASON_UNSPECIFIED) {
                        return true;
                    }
                    return false;
                }
            };
            Throwable cause = th.getCause();
            if (cause != null && !cause.equals(th)) {
                ArrayList arrayList2 = new ArrayList(5);
                int i2 = 0;
                loop0: while (cause != th) {
                    int i3 = 0;
                    while (true) {
                        if (i3 >= arrayList2.size()) {
                            break;
                        } else if (cause == arrayList2.get(i3)) {
                            break loop0;
                        } else {
                            i3++;
                        }
                    }
                }
            }
        }
        return arrayList;
    }
}
