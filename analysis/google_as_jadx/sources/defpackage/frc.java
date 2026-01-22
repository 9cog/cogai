package defpackage;

import android.app.contentsuggestions.ContentSelection;
import android.app.contentsuggestions.ContentSuggestionsManager;
import android.os.Bundle;
import android.os.IInterface;
import android.os.Parcel;
import java.util.ArrayList;
/* compiled from: PG */
/* renamed from: frc  reason: default package */
/* loaded from: classes.dex */
public final class frc extends bjp implements IInterface {
    final /* synthetic */ ContentSuggestionsManager.SelectionsCallback a;

    public frc() {
        super("com.google.android.apps.miphone.aiai.matchmaker.overview.api.IContentCallback");
    }

    public final void b(Bundle bundle) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new ContentSelection("placeholder_id", bundle));
        this.a.onContentSelectionsAvailable(0, arrayList);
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
    public frc(ContentSuggestionsManager.SelectionsCallback selectionsCallback) {
        super("com.google.android.apps.miphone.aiai.matchmaker.overview.api.IContentCallback");
        this.a = selectionsCallback;
    }
}
