package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Resources;
/* compiled from: PG */
/* renamed from: fzx  reason: default package */
/* loaded from: classes.dex */
public final class fzx extends ekv {
    public fzx(Context context, maq maqVar) {
        super(context, maqVar);
    }

    @Override // defpackage.ekv
    public final /* bridge */ /* synthetic */ Object a(SharedPreferences sharedPreferences, Resources resources) {
        ogo.e(sharedPreferences, "prefs");
        ogo.e(resources, "res");
        return fzw.a;
    }

    @Override // defpackage.ekv
    public final /* bridge */ /* synthetic */ Object b(Resources resources) {
        ogo.e(resources, "resources");
        return fzw.a;
    }
}
