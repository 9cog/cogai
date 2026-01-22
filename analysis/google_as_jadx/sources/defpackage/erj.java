package defpackage;

import android.appwidget.AppWidgetProviderInfo;
import android.os.UserHandle;
import j$.time.Instant;
import java.util.ArrayList;
import java.util.List;
/* compiled from: PG */
/* renamed from: erj  reason: default package */
/* loaded from: classes.dex */
final class erj extends ofb implements ofx {
    int a;
    final /* synthetic */ erm b;
    private final /* synthetic */ int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public erj(erm ermVar, oei oeiVar, int i) {
        super(2, oeiVar);
        this.c = i;
        this.b = ermVar;
    }

    @Override // defpackage.ofx
    public final /* synthetic */ Object a(Object obj, Object obj2) {
        int i = this.c;
        if (i != 0) {
            if (i != 1) {
                return ((erj) c((okh) obj, (oei) obj2)).b(ocn.a);
            }
            return ((erj) c((okh) obj, (oei) obj2)).b(ocn.a);
        }
        return ((erj) c((okh) obj, (oei) obj2)).b(ocn.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x003b, code lost:
        if (r7.a(r6) == r0) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00b2, code lost:
        if (defpackage.ocn.a == r0) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00b4, code lost:
        return r0;
     */
    @Override // defpackage.oev
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) {
        int i = this.c;
        if (i != 0) {
            if (i != 1) {
                oeq oeqVar = oeq.a;
                int i2 = this.a;
                obr.k(obj);
                if (i2 == 0) {
                    erm ermVar = this.b;
                    this.a = 1;
                    if (ermVar.a(this) == oeqVar) {
                        return oeqVar;
                    }
                }
                return ocn.a;
            }
            oeq oeqVar2 = oeq.a;
            int i3 = this.a;
            if (i3 != 0) {
                if (i3 != 1) {
                    obr.k(obj);
                    return ocn.a;
                }
                obr.k(obj);
            } else {
                obr.k(obj);
                erm ermVar2 = this.b;
                this.a = 1;
            }
            if (((exb) this.b.b.f()).P) {
                erm ermVar3 = this.b;
                this.a = 2;
                synchronized (ermVar3) {
                    List list = ermVar3.f;
                    list.clear();
                    fjp fjpVar = ermVar3.h;
                    List<UserHandle> userProfiles = fjpVar.a.getUserProfiles();
                    ogo.d(userProfiles, "getUserProfiles(...)");
                    ArrayList<AppWidgetProviderInfo> arrayList = new ArrayList();
                    for (UserHandle userHandle : userProfiles) {
                        List<AppWidgetProviderInfo> installedProvidersForProfile = fjpVar.d.getInstalledProvidersForProfile(userHandle);
                        ogo.d(installedProvidersForProfile, "getInstalledProvidersForProfile(...)");
                        obr.aA(arrayList, installedProvidersForProfile);
                    }
                    ArrayList arrayList2 = new ArrayList(obr.aC(arrayList));
                    for (AppWidgetProviderInfo appWidgetProviderInfo : arrayList) {
                        arrayList2.add(erm.c(appWidgetProviderInfo, Instant.EPOCH));
                    }
                    list.addAll(arrayList2);
                }
            }
            return ocn.a;
        }
        oeq oeqVar3 = oeq.a;
        if (this.a != 0) {
            obr.k(obj);
        } else {
            obr.k(obj);
            erm ermVar4 = this.b;
            this.a = 1;
            if (ermVar4.a(this) == oeqVar3) {
                return oeqVar3;
            }
        }
        return ocn.a;
    }

    @Override // defpackage.oev
    public final oei c(Object obj, oei oeiVar) {
        int i = this.c;
        if (i != 0) {
            if (i != 1) {
                return new erj(this.b, oeiVar, 2, (char[]) null);
            }
            return new erj(this.b, oeiVar, 1, (byte[]) null);
        }
        return new erj(this.b, oeiVar, 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public erj(erm ermVar, oei oeiVar, int i, byte[] bArr) {
        super(2, oeiVar);
        this.c = i;
        this.b = ermVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public erj(erm ermVar, oei oeiVar, int i, char[] cArr) {
        super(2, oeiVar);
        this.c = i;
        this.b = ermVar;
    }
}
