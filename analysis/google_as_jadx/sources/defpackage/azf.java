package defpackage;

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
/* compiled from: PG */
/* renamed from: azf  reason: default package */
/* loaded from: classes.dex */
public final class azf extends bga {
    final /* synthetic */ biw a;

    public azf(biw biwVar) {
        this.a = biwVar;
    }

    @Override // defpackage.bga
    public final Object a(bfz bfzVar) {
        int i = bix.a;
        return new PorterDuffColorFilter(this.a.a, PorterDuff.Mode.SRC_ATOP);
    }
}
