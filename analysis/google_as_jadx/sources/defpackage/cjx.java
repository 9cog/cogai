package defpackage;

import android.os.RemoteException;
import com.google.android.apps.miphone.aiai.captions.downloadservice.CaptionsDownloadService;
import j$.util.function.Function$CC;
import java.util.Locale;
import java.util.function.Function;
/* compiled from: PG */
/* renamed from: cjx  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class cjx implements Function {
    private final /* synthetic */ int a;

    public /* synthetic */ cjx(int i) {
        this.a = i;
    }

    @Override // java.util.function.Function
    /* renamed from: andThen */
    public final /* synthetic */ Function mo39andThen(Function function) {
        int i = this.a;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    return Function$CC.$default$andThen(this, function);
                }
                return Function$CC.$default$andThen(this, function);
            }
            return Function$CC.$default$andThen(this, function);
        }
        return Function$CC.$default$andThen(this, function);
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        int i = this.a;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    return ((Locale) obj).toLanguageTag();
                }
                final ckk ckkVar = (ckk) obj;
                lph lphVar = CaptionsDownloadService.a;
                return new cln() { // from class: cjy
                    @Override // defpackage.cln
                    public final void a(long j, long j2) {
                        lph lphVar2 = CaptionsDownloadService.a;
                        try {
                            ckk.this.e(j, j2);
                        } catch (RemoteException e) {
                            ((lpe) ((lpe) ((lpe) CaptionsDownloadService.a.g()).i(e)).j("com/google/android/apps/miphone/aiai/captions/downloadservice/CaptionsDownloadService", "createOptionalDownloadProgressListener", (char) 572, "CaptionsDownloadService.java")).s("createOptionalDownloadProgressListener(): error updating remote listener");
                        }
                    }
                };
            }
            final ckh ckhVar = (ckh) obj;
            lph lphVar2 = CaptionsDownloadService.a;
            return new clm() { // from class: cjw
                @Override // defpackage.clm
                public final void a(int i2) {
                    String str;
                    lph lphVar3 = CaptionsDownloadService.a;
                    ckh ckhVar2 = ckh.this;
                    if (i2 != 1) {
                        if (i2 != 2) {
                            str = "CANCELLED";
                        } else {
                            str = "FAILURE";
                        }
                    } else {
                        str = "SUCCESS";
                    }
                    try {
                        ckhVar2.e(str);
                    } catch (RemoteException e) {
                        ((lpe) ((lpe) ((lpe) CaptionsDownloadService.a.g()).i(e)).j("com/google/android/apps/miphone/aiai/captions/downloadservice/CaptionsDownloadService", "createOptionalDownloadFinishedListener", (char) 556, "CaptionsDownloadService.java")).s("createOptionalDownloadFinishedListener(): error updating remote error listener.");
                    }
                }
            };
        }
        final cku ckuVar = (cku) obj;
        lph lphVar3 = CaptionsDownloadService.a;
        return new clp() { // from class: cjv
            @Override // defpackage.clp
            public final void a() {
                lph lphVar4 = CaptionsDownloadService.a;
                try {
                    cku.this.e();
                } catch (RemoteException e) {
                    ((lpe) ((lpe) ((lpe) CaptionsDownloadService.a.g()).i(e)).j("com/google/android/apps/miphone/aiai/captions/downloadservice/CaptionsDownloadService", "createOptionalLanguageResourcesErrorListener", (char) 540, "CaptionsDownloadService.java")).s("createOptionalResourceErrorListener(): error updating remote error listener.");
                }
            }
        };
    }

    public final /* synthetic */ Function compose(Function function) {
        int i = this.a;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    return Function$CC.$default$compose(this, function);
                }
                return Function$CC.$default$compose(this, function);
            }
            return Function$CC.$default$compose(this, function);
        }
        return Function$CC.$default$compose(this, function);
    }
}
