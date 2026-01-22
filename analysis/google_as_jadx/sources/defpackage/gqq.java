package defpackage;
/* compiled from: PG */
/* renamed from: gqq  reason: default package */
/* loaded from: classes.dex */
public final class gqq implements gqi {
    @Override // defpackage.gqi
    public final int a(int i, String str) {
        int i2 = ltd.b;
        int i3 = lto.a;
        String str2 = str + i;
        int i4 = 0;
        for (int i5 = 1; i5 < str2.length(); i5 += 2) {
            i4 = lto.d(i4, lto.e(str2.charAt(i5 - 1) | (str2.charAt(i5) << 16)));
        }
        if ((str2.length() & 1) == 1) {
            i4 ^= lto.e(str2.charAt(str2.length() - 1));
        }
        int length = str2.length();
        return ((lsx) lto.f(i4, length + length)).a >>> 1;
    }

    @Override // defpackage.gqi
    public final String b(gqh gqhVar) {
        int i = us.a;
        int ordinal = gqhVar.ordinal();
        if (ordinal != 0) {
            if (ordinal != 1) {
                if (ordinal != 2) {
                    return "";
                }
                return "textclassifier/lang_id.model";
            }
            return "textclassifier/actions_suggestions.universal.model";
        }
        return "textclassifier/annotator.universal.model";
    }
}
