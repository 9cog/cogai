package defpackage;

import android.net.Uri;
/* compiled from: PG */
/* renamed from: jyh  reason: default package */
/* loaded from: classes.dex */
public final class jyh implements jxh {
    @Override // defpackage.jxh
    public final /* bridge */ /* synthetic */ Object a(mby mbyVar) {
        if (!mbyVar.b()) {
            return new jyg((nzn) mbyVar.c, (Uri) mbyVar.b);
        }
        throw new jxy("Transforms are not supported by this Opener: ".concat(String.valueOf(String.valueOf(mbyVar.b))));
    }
}
