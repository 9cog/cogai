package defpackage;

import java.util.Arrays;
/* compiled from: PG */
/* renamed from: fwf  reason: default package */
/* loaded from: classes.dex */
final class fwf extends ogp implements ofi {
    public static final fwf a = new fwf();

    public fwf() {
        super(0);
    }

    @Override // defpackage.ofi
    public final /* bridge */ /* synthetic */ Object a() {
        String format = String.format("[%s][dispatchConversationFragmentOnActiveSessions] illegal state detected", Arrays.copyOf(new Object[]{fwi.a}, 1));
        ogo.d(format, "format(...)");
        return format;
    }
}
