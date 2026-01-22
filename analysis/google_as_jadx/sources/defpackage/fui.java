package defpackage;

import android.content.Context;
/* compiled from: PG */
/* renamed from: fui  reason: default package */
/* loaded from: classes.dex */
public final class fui implements ned {
    public static fto b(Context context, fuh fuhVar, nco ncoVar, ekz ekzVar, hdy hdyVar, fqf fqfVar) {
        int i = fuf.a;
        hgz.aa(true);
        if (!fuhVar.a) {
            fuhVar.c();
        }
        if (ekzVar != null) {
            return new fuf(context, fuhVar, ncoVar, ekzVar, hdyVar, fqfVar);
        }
        throw new NullPointerException("Invalid settings.");
    }

    @Override // defpackage.obt, defpackage.obs
    public final /* bridge */ /* synthetic */ Object a() {
        throw null;
    }
}
