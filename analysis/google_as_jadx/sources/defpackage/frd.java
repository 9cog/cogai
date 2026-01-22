package defpackage;

import android.app.contentsuggestions.ContentClassification;
import android.app.contentsuggestions.ContentSuggestionsManager;
import android.os.Bundle;
import android.os.IInterface;
import android.os.Parcel;
import java.util.ArrayList;
/* compiled from: PG */
/* renamed from: frd  reason: default package */
/* loaded from: classes.dex */
public final class frd extends bjp implements IInterface {
    final /* synthetic */ ContentSuggestionsManager.ClassificationsCallback a;

    public frd() {
        super("com.google.android.apps.miphone.aiai.matchmaker.overview.api.IEntitiesCallback");
    }

    public final void b(Bundle bundle) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new ContentClassification("placeholder_id", bundle));
        this.a.onContentClassificationsAvailable(0, arrayList);
    }

    @Override // defpackage.bjp
    protected final boolean x(int i, Parcel parcel, Parcel parcel2) {
        if (i == 1) {
            bjq.b(parcel);
            b((Bundle) bjq.a(parcel, Bundle.CREATOR));
            return true;
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public frd(ContentSuggestionsManager.ClassificationsCallback classificationsCallback) {
        super("com.google.android.apps.miphone.aiai.matchmaker.overview.api.IEntitiesCallback");
        this.a = classificationsCallback;
    }
}
