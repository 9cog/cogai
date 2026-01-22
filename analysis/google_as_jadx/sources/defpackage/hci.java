package defpackage;

import android.os.ParcelFileDescriptor;
import android.service.contentcapture.DataShareReadAdapter;
import java.io.IOException;
/* compiled from: PG */
/* renamed from: hci  reason: default package */
/* loaded from: classes.dex */
final class hci implements DataShareReadAdapter {
    final /* synthetic */ brl a;

    public hci(brl brlVar) {
        this.a = brlVar;
    }

    public final void onError(int i) {
        ((lpe) ((lpe) hcj.a.g()).j("com/google/android/apps/miphone/aiai/visualcortex/datashare/DataShareRouter$1", "onError", 98, "DataShareRouter.java")).t("Error: Session failed with error %d", i);
    }

    public final void onStart(ParcelFileDescriptor parcelFileDescriptor) {
        try {
            this.a.d(parcelFileDescriptor);
        } catch (IOException e) {
            ((lpe) ((lpe) ((lpe) hcj.a.g()).i(e)).j("com/google/android/apps/miphone/aiai/visualcortex/datashare/DataShareRouter$1", "onStart", '\\', "DataShareRouter.java")).s("Failed to process file.");
        }
    }
}
