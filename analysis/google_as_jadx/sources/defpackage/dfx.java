package defpackage;

import android.content.Context;
/* compiled from: PG */
/* renamed from: dfx  reason: default package */
/* loaded from: classes.dex */
public final class dfx implements ned {
    public static dch b(Context context) {
        if (new cjg(context, cje.PRIVILEGED_PERMISSIONS_VOIP_CAPTURE).a().a) {
            chv chvVar = chv.AUDIO_SOURCE_VOIP_CALL;
            ftc N = ftc.N(context);
            lph lphVar = dwy.a;
            return new dcs(context, N, dvi.a, chvVar);
        }
        return dcp.c(context, chv.AUDIO_SOURCE_VOIP_CALL);
    }

    @Override // defpackage.obt, defpackage.obs
    public final /* bridge */ /* synthetic */ Object a() {
        throw null;
    }
}
