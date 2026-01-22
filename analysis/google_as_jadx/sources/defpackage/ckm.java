package defpackage;

import android.app.NotificationManager;
import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.service.notification.StatusBarNotification;
import com.google.android.apps.miphone.aiai.captions.downloadservice.CaptionsDownloadService;
import com.google.android.as.R;
import com.google.android.libraries.barhopper.Barcode;
import j$.util.Optional;
import java.util.Locale;
import java.util.Map;
/* compiled from: PG */
/* renamed from: ckm  reason: default package */
/* loaded from: classes.dex */
public final class ckm extends bjp implements ckn {
    final /* synthetic */ CaptionsDownloadService a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ckm(CaptionsDownloadService captionsDownloadService) {
        super("com.google.android.apps.miphone.aiai.captions.downloadservice.ICaptionsDownloadService");
        this.a = captionsDownloadService;
    }

    private final void c() {
        hgz.an(o(), "multilang is disabled.");
    }

    private final void d() {
        p();
        hgz.an(false, "translate is disabled.");
    }

    private final boolean o() {
        if (this.a.h.T()) {
            this.a.g.isPresent();
            return true;
        }
        return false;
    }

    private final void p() {
        this.a.h.am();
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object, clv] */
    public final void b(ckq ckqVar) {
        ckc ckcVar = (ckc) this.a.k.remove(ckqVar);
        if (ckcVar != null) {
            this.a.g.get().n(ckcVar);
        }
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Object, clv] */
    @Override // defpackage.ckn
    public final String e() {
        c();
        return this.a.g.get().g().toLanguageTag();
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Object, clv] */
    @Override // defpackage.ckn
    public final String f() {
        c();
        return this.a.g.get().h().toLanguageTag();
    }

    /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.Object, clv] */
    @Override // defpackage.ckn
    public final void g(final ckq ckqVar) {
        IBinder.DeathRecipient deathRecipient = new IBinder.DeathRecipient() { // from class: cka
            @Override // android.os.IBinder.DeathRecipient
            public final void binderDied() {
                ckm ckmVar = ckm.this;
                Map map = ckmVar.a.j;
                ckq ckqVar2 = ckqVar;
                map.remove(ckqVar2.asBinder());
                ckmVar.b(ckqVar2);
            }
        };
        ckqVar.asBinder().linkToDeath(deathRecipient, 0);
        this.a.j.put(ckqVar.asBinder(), new ckd(ckqVar, deathRecipient));
        if (!o()) {
            p();
            return;
        }
        ckc ckcVar = new ckc(ckqVar);
        this.a.g.get().m(ckcVar);
        this.a.k.put(ckqVar, ckcVar);
    }

    @Override // defpackage.ckn
    public final void h() {
        if (this.a.b.getAndSet(true)) {
            ((lpe) ((lpe) CaptionsDownloadService.a.f()).j("com/google/android/apps/miphone/aiai/captions/downloadservice/CaptionsDownloadService$2", "downloadResourceInForeground", 174, "CaptionsDownloadService.java")).s("downloadResourceInForeground(): foreground download is already in progress");
            return;
        }
        CaptionsDownloadService captionsDownloadService = this.a;
        epa epaVar = captionsDownloadService.e;
        Context context = captionsDownloadService.c;
        epaVar.b(context.getString(R.string.captions_foreground_download_notification_header_text), this.a.c.getString(R.string.captions_foreground_download_notification_text));
        NotificationManager notificationManager = (NotificationManager) context.getSystemService(NotificationManager.class);
        StatusBarNotification[] activeNotifications = notificationManager.getActiveNotifications();
        int length = activeNotifications.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            } else if (activeNotifications[i].getId() == 536704) {
                notificationManager.notify(536704, epaVar.a(context));
                break;
            } else {
                i++;
            }
        }
        CaptionsDownloadService captionsDownloadService2 = this.a;
        captionsDownloadService2.d.a(captionsDownloadService2.i);
        this.a.d.b(cre.FOREGROUND, false, false, true);
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Object, clv] */
    @Override // defpackage.ckn
    public final void i(String str) {
        this.a.g.get().c(Optional.of(str));
    }

    @Override // defpackage.ckn
    public final void j(ckq ckqVar) {
        b(ckqVar);
        ckd ckdVar = (ckd) this.a.j.get(ckqVar.asBinder());
        if (ckdVar == null) {
            ((lpe) ((lpe) CaptionsDownloadService.a.h()).j("com/google/android/apps/miphone/aiai/captions/downloadservice/CaptionsDownloadService$2", "removeListener", 332, "CaptionsDownloadService.java")).s("removeListener(): listener was not added before, will no-op");
            return;
        }
        ckqVar.asBinder().unlinkToDeath(ckdVar.b, 0);
        CaptionsDownloadService captionsDownloadService = this.a;
        captionsDownloadService.j.remove(ckqVar.asBinder());
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Object, clv] */
    @Override // defpackage.ckn
    @Deprecated
    public final void k(String str) {
        c();
        CaptionsDownloadService captionsDownloadService = this.a;
        captionsDownloadService.g.get().k(Locale.forLanguageTag(str));
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Object, clv] */
    @Override // defpackage.ckn
    public final void l(String str, cku ckuVar) {
        c();
        this.a.g.get().e(Locale.forLanguageTag(str), Optional.ofNullable(ckuVar).map(new cjx(0)));
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Object, clv] */
    @Override // defpackage.ckn
    public final void m(String str, String str2, ckk ckkVar, ckh ckhVar) {
        c();
        this.a.g.get().f(Locale.forLanguageTag(str), (cre) Enum.valueOf(cre.class, str2), Optional.ofNullable(ckkVar).map(new cjx(2)), Optional.ofNullable(ckhVar).map(new cjx(1)));
    }

    @Override // defpackage.ckn
    public final boolean n() {
        return this.a.b.get();
    }

    /* JADX WARN: Type inference failed for: r5v11, types: [java.lang.Object, clv] */
    /* JADX WARN: Type inference failed for: r5v15, types: [java.lang.Object, clv] */
    /* JADX WARN: Type inference failed for: r5v19, types: [java.lang.Object, clv] */
    /* JADX WARN: Type inference failed for: r5v25, types: [java.lang.Object, clv] */
    @Override // defpackage.bjp
    protected final boolean x(int i, Parcel parcel, Parcel parcel2) {
        ckk ckiVar;
        ckh ckhVar = null;
        ckq ckqVar = null;
        ckq ckqVar2 = null;
        ckr ckrVar = null;
        cku ckuVar = null;
        switch (i) {
            case 1:
                boolean n = n();
                parcel2.writeNoException();
                ClassLoader classLoader = bjq.a;
                parcel2.writeInt(n ? 1 : 0);
                return true;
            case 2:
                h();
                parcel2.writeNoException();
                return true;
            case 3:
                String e = e();
                parcel2.writeNoException();
                parcel2.writeString(e);
                return true;
            case 4:
                String f = f();
                parcel2.writeNoException();
                parcel2.writeString(f);
                return true;
            case Barcode.PRODUCT /* 5 */:
                String readString = parcel.readString();
                bjq.b(parcel);
                k(readString);
                parcel2.writeNoException();
                return true;
            case Barcode.SMS /* 6 */:
                String readString2 = parcel.readString();
                bjq.b(parcel);
                d();
                this.a.g.get().d(Locale.forLanguageTag(readString2));
                parcel2.writeNoException();
                return true;
            case Barcode.TEXT /* 7 */:
                d();
                this.a.g.get().i();
                parcel2.writeNoException();
                return true;
            case 8:
                d();
                this.a.g.get().j();
                parcel2.writeNoException();
                return true;
            case Barcode.WIFI /* 9 */:
                String readString3 = parcel.readString();
                String readString4 = parcel.readString();
                IBinder readStrongBinder = parcel.readStrongBinder();
                if (readStrongBinder == null) {
                    ckiVar = null;
                } else {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.apps.miphone.aiai.captions.downloadservice.ICaptionsDownloadProgressListener");
                    if (queryLocalInterface instanceof ckk) {
                        ckiVar = (ckk) queryLocalInterface;
                    } else {
                        ckiVar = new cki(readStrongBinder);
                    }
                }
                IBinder readStrongBinder2 = parcel.readStrongBinder();
                if (readStrongBinder2 != null) {
                    IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("com.google.android.apps.miphone.aiai.captions.downloadservice.ICaptionsDownloadFinishedListener");
                    if (queryLocalInterface2 instanceof ckh) {
                        ckhVar = (ckh) queryLocalInterface2;
                    } else {
                        ckhVar = new ckf(readStrongBinder2);
                    }
                }
                bjq.b(parcel);
                m(readString3, readString4, ckiVar, ckhVar);
                parcel2.writeNoException();
                return true;
            case Barcode.GEO /* 10 */:
                String readString5 = parcel.readString();
                IBinder readStrongBinder3 = parcel.readStrongBinder();
                if (readStrongBinder3 != null) {
                    IInterface queryLocalInterface3 = readStrongBinder3.queryLocalInterface("com.google.android.apps.miphone.aiai.captions.downloadservice.ICaptionsLanguageResourcesDeletionErrorListener");
                    if (queryLocalInterface3 instanceof cku) {
                        ckuVar = (cku) queryLocalInterface3;
                    } else {
                        ckuVar = new cks(readStrongBinder3);
                    }
                }
                bjq.b(parcel);
                l(readString5, ckuVar);
                parcel2.writeNoException();
                return true;
            case Barcode.CALENDAR_EVENT /* 11 */:
                String readString6 = parcel.readString();
                IBinder readStrongBinder4 = parcel.readStrongBinder();
                if (readStrongBinder4 != null) {
                    IInterface queryLocalInterface4 = readStrongBinder4.queryLocalInterface("com.google.android.apps.miphone.aiai.captions.downloadservice.ICaptionsDownloadSizeResult");
                    if (queryLocalInterface4 instanceof ckr) {
                        ckrVar = (ckr) queryLocalInterface4;
                    } else {
                        ckrVar = new ckr(readStrongBinder4);
                    }
                }
                bjq.b(parcel);
                mgb.Q(this.a.g.get().b(Locale.forLanguageTag(readString6)), new ckb(ckrVar), lzj.a);
                parcel2.writeNoException();
                return true;
            case Barcode.DRIVER_LICENSE /* 12 */:
                IBinder readStrongBinder5 = parcel.readStrongBinder();
                if (readStrongBinder5 != null) {
                    IInterface queryLocalInterface5 = readStrongBinder5.queryLocalInterface("com.google.android.apps.miphone.aiai.captions.downloadservice.ICaptionsDownloadServiceListener");
                    if (queryLocalInterface5 instanceof ckq) {
                        ckqVar2 = (ckq) queryLocalInterface5;
                    } else {
                        ckqVar2 = new cko(readStrongBinder5);
                    }
                }
                bjq.b(parcel);
                g(ckqVar2);
                parcel2.writeNoException();
                return true;
            case Barcode.BOARDING_PASS /* 13 */:
                IBinder readStrongBinder6 = parcel.readStrongBinder();
                if (readStrongBinder6 != null) {
                    IInterface queryLocalInterface6 = readStrongBinder6.queryLocalInterface("com.google.android.apps.miphone.aiai.captions.downloadservice.ICaptionsDownloadServiceListener");
                    if (queryLocalInterface6 instanceof ckq) {
                        ckqVar = (ckq) queryLocalInterface6;
                    } else {
                        ckqVar = new cko(readStrongBinder6);
                    }
                }
                bjq.b(parcel);
                j(ckqVar);
                parcel2.writeNoException();
                return true;
            case 14:
                p();
                parcel2.writeNoException();
                return true;
            case 15:
                parcel.readString();
                parcel.readInt();
                bjq.b(parcel);
                p();
                parcel2.writeNoException();
                return true;
            case 16:
                String readString7 = parcel.readString();
                bjq.b(parcel);
                i(readString7);
                parcel2.writeNoException();
                return true;
            default:
                return false;
        }
    }

    public ckm() {
        super("com.google.android.apps.miphone.aiai.captions.downloadservice.ICaptionsDownloadService");
    }
}
