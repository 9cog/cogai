package defpackage;

import android.content.res.Resources;
/* compiled from: PG */
/* renamed from: nz  reason: default package */
/* loaded from: classes.dex */
public final class nz extends ogp implements oft {
    public static final nz a = new nz();

    public nz() {
        super(1);
    }

    @Override // defpackage.oft
    public final /* bridge */ /* synthetic */ Object a(Object obj) {
        boolean z;
        Resources resources = (Resources) obj;
        ogo.e(resources, "resources");
        if ((resources.getConfiguration().uiMode & 48) == 32) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }
}
