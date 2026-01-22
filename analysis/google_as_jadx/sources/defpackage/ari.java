package defpackage;

import android.content.Context;
/* compiled from: PG */
/* renamed from: ari  reason: default package */
/* loaded from: classes.dex */
public final class ari extends aij {
    private final Context c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ari(Context context, int i, int i2) {
        super(i, i2);
        ogo.e(context, "mContext");
        this.c = context;
    }

    @Override // defpackage.aij
    public final void a(ajm ajmVar) {
        if (this.b >= 10) {
            ajmVar.l(new Object[]{"reschedule_needed", 1});
        } else {
            this.c.getSharedPreferences("androidx.work.util.preferences", 0).edit().putBoolean("reschedule_needed", true).apply();
        }
    }
}
