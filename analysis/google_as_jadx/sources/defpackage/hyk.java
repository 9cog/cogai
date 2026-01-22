package defpackage;

import android.net.Uri;
import java.util.List;
/* compiled from: PG */
/* renamed from: hyk  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class hyk implements kza {
    public final /* synthetic */ Object a;
    private final /* synthetic */ int b;

    public /* synthetic */ hyk(Object obj, int i) {
        this.b = i;
        this.a = obj;
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [java.util.List, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.util.List, java.lang.Object] */
    @Override // defpackage.kza
    public final Object a(Object obj) {
        int i = this.b;
        if (i != 0) {
            if (i != 1) {
                this.a.addAll((List) obj);
                return null;
            }
            if (!((Boolean) obj).booleanValue()) {
                ((hym) this.a).e.k(1036);
                iey.d("%s: Failed to remove expired groups!", "ExpirationHandler");
            }
            return null;
        }
        Uri uri = (Uri) obj;
        if (uri != null) {
            this.a.add(uri);
        }
        return null;
    }
}
