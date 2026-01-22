package defpackage;

import android.content.ComponentName;
import android.text.TextUtils;
import android.util.LruCache;
import j$.util.Map;
import java.util.Collections;
import java.util.Map;
import java.util.regex.Pattern;
/* compiled from: PG */
/* renamed from: fqy  reason: default package */
/* loaded from: classes.dex */
public final class fqy implements fqr {
    private static final lph a = flo.a;
    private final ftc f;
    private final fqf g;
    private final LruCache d = new LruCache(16);
    private final Map c = new fqu();
    private String e = null;
    private final Object b = new Object();

    public fqy(ftc ftcVar, fqf fqfVar) {
        this.f = ftcVar;
        this.g = fqfVar;
    }

    @Override // defpackage.fqr
    public final void a(ComponentName componentName, long j, String str) {
        fqv fqvVar = new fqv(this.f, this.g, componentName.getPackageName(), j, str);
        ((lpe) a.l().j("com/google/android/apps/miphone/aiai/matchmaker/logging/impl/MatchmakerSessionLoggerImpl", "cacheSession", 67, "MatchmakerSessionLoggerImpl.java")).v("Caching SessionInfo for sessionId=%s", str);
        synchronized (this.b) {
            if (!TextUtils.isEmpty(str) && !str.equals("null_session_id")) {
                this.c.put(str, fqvVar);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:79:0x015c, code lost:
        if (r0 != 5) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0173, code lost:
        if (r0 != 8) goto L92;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0178, code lost:
        if (r20.c != 7) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x017a, code lost:
        r0 = (defpackage.fok) r20.d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x017f, code lost:
        r0 = defpackage.fok.a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x0181, code lost:
        r0 = r0.d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x0183, code lost:
        if (r0 != null) goto L86;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x0185, code lost:
        r0 = defpackage.foz.a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x0187, code lost:
        r1.c = r0;
     */
    @Override // defpackage.fqr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(long j, String str, foc focVar) {
        fok fokVar;
        String e;
        fqv fqvVar;
        fqv fqvVar2;
        foc a2;
        foc focVar2;
        fok fokVar2;
        fok fokVar3;
        fnw fnwVar;
        fnw fnwVar2;
        fnw fnwVar3;
        fol folVar;
        int i = focVar.c;
        int ad = dor.ad(i);
        if (ad != 0) {
            int i2 = ad - 1;
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 4) {
                        e = "null_session_id";
                    } else {
                        if (i == 10) {
                            folVar = (fol) focVar.d;
                        } else {
                            folVar = fol.a;
                        }
                        e = ftc.e(folVar.e);
                    }
                } else {
                    if (i == 8) {
                        fnwVar3 = (fnw) focVar.d;
                    } else {
                        fnwVar3 = fnw.a;
                    }
                    e = ftc.e(fnwVar3.k);
                }
            } else {
                if (i == 7) {
                    fokVar = (fok) focVar.d;
                } else {
                    fokVar = fok.a;
                }
                e = ftc.e(fokVar.i);
            }
            if (!TextUtils.isEmpty(e) && !e.equals("null_session_id") && focVar.c == 10) {
                ComponentName unflattenFromString = ComponentName.unflattenFromString(fqx.a.matcher(((fol) focVar.d).f).replaceAll(""));
                if (unflattenFromString != null) {
                    String packageName = unflattenFromString.getPackageName();
                    if (true == TextUtils.isEmpty(packageName)) {
                        packageName = "UNKNOWN_PACKAGE_NAME";
                    }
                    this.d.put(e, packageName);
                }
            }
            String str2 = (String) this.d.get(e);
            if (this.c.get(str) == null) {
                ((lpe) a.l().j("com/google/android/apps/miphone/aiai/matchmaker/logging/impl/MatchmakerSessionLoggerImpl", "logFeedback", 104, "MatchmakerSessionLoggerImpl.java")).v("No SessionInfo in cache for sessionId=%s", str);
            }
            synchronized (this.b) {
                String str3 = this.e;
                if (str3 != null && !str.equals(str3)) {
                    fqvVar = (fqv) this.c.get(this.e);
                } else {
                    fqvVar = null;
                }
                fqvVar2 = (fqv) Map.EL.getOrDefault(this.c, str, new fqv(this.f, this.g, str2, j, str));
                if (!TextUtils.isEmpty(str) && !str.equals("null_session_id")) {
                    this.c.put(str, fqvVar2);
                }
                this.e = str;
            }
            synchronized (fqvVar2.a) {
                Pattern pattern = fqx.a;
                int i3 = focVar.c;
                if (dor.ad(i3) == 3) {
                    if (i3 == 8) {
                        fnwVar = (fnw) focVar.d;
                    } else {
                        fnwVar = fnw.a;
                    }
                    if (fqx.c(fnwVar)) {
                        if (focVar.c == 8) {
                            fnwVar2 = (fnw) focVar.d;
                        } else {
                            fnwVar2 = fnw.a;
                        }
                        fou fouVar = fnwVar2.f;
                        if (fouVar == null) {
                            fouVar = fou.a;
                        }
                        fqvVar2.b.put(fouVar.c, fouVar);
                        a2 = fqx.a(focVar, fqvVar2.c, Collections.emptyList());
                        fqvVar2.d = focVar;
                        focVar2 = null;
                    }
                }
                int i4 = focVar.c;
                if (dor.ad(i4) == 2) {
                    if (i4 == 7) {
                        fokVar2 = (fok) focVar.d;
                    } else {
                        fokVar2 = fok.a;
                    }
                    int D = dor.D(fokVar2.f);
                    if (D != 0) {
                    }
                    if (focVar.c == 7) {
                        fokVar3 = (fok) focVar.d;
                    } else {
                        fokVar3 = fok.a;
                    }
                    int D2 = dor.D(fokVar3.f);
                    if (D2 != 0) {
                    }
                }
                a2 = fqx.a(focVar, fqvVar2.c, fqvVar2.b.values());
                foc a3 = fqvVar2.a();
                fqvVar2.d = null;
                focVar2 = a3;
            }
            fqvVar2.c(focVar2);
            fqvVar2.c(a2);
            if (fqvVar != null) {
                fqvVar.b();
                return;
            }
            return;
        }
        throw null;
    }
}
