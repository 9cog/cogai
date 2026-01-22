package defpackage;

import android.os.ParcelFileDescriptor;
import android.view.contentcapture.DataRemovalRequest;
import j$.util.Collection;
import j$.util.function.Function$CC;
import j$.util.stream.Stream;
import java.util.function.Function;
/* compiled from: PG */
/* renamed from: hce  reason: default package */
/* loaded from: classes.dex */
public final class hce implements brl {
    private static final lph a = flg.a;

    @Override // defpackage.brl
    public final void a(DataRemovalRequest dataRemovalRequest) {
        String packageName = dataRemovalRequest.getPackageName();
        Stream map = Collection.EL.stream(dataRemovalRequest.getLocusIdRequests()).map(new Function() { // from class: hcd
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo39andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((DataRemovalRequest.LocusIdRequest) obj).getLocusId();
            }

            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        });
        int i = lgq.d;
        ((lpe) a.l().j("com/google/android/apps/miphone/aiai/visualcortex/datashare/DataShareDebugHandler", "processRemoval", 55, "DataShareDebugHandler.java")).G("Received removal request from %s for locusIds %s.", packageName, map.collect(led.a));
    }

    @Override // defpackage.brl
    public final boolean b(hcf hcfVar) {
        if (hcfVar.b().equals("com.google.android.apps.miphone.aiai.visualcortex.testapps.reconvapp") && "data_share_tester_accept".equals(hcfVar.a())) {
            return true;
        }
        return false;
    }

    @Override // defpackage.brl
    public final void d(ParcelFileDescriptor parcelFileDescriptor) {
        ((lpe) a.l().j("com/google/android/apps/miphone/aiai/visualcortex/datashare/DataShareDebugHandler", "processFile", 42, "DataShareDebugHandler.java")).s("Received DataShare FileDescriptor.");
        ParcelFileDescriptor.AutoCloseInputStream autoCloseInputStream = new ParcelFileDescriptor.AutoCloseInputStream(parcelFileDescriptor);
        do {
            try {
            } catch (Throwable th) {
                try {
                    autoCloseInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } while (autoCloseInputStream.read() != -1);
        autoCloseInputStream.close();
    }

    @Override // defpackage.brl
    public final /* synthetic */ void c() {
    }
}
