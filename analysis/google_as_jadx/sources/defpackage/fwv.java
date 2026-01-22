package defpackage;

import java.util.Arrays;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: fwv  reason: default package */
/* loaded from: classes.dex */
public final class fwv extends ogp implements oft {
    public static final fwv a = new fwv();

    public fwv() {
        super(1);
    }

    @Override // defpackage.oft
    public final /* bridge */ /* synthetic */ Object a(Object obj) {
        fxj fxjVar = (fxj) obj;
        ogo.e(fxjVar, "it");
        String format = String.format("| %s", Arrays.copyOf(new Object[]{fxjVar}, 1));
        ogo.d(format, "format(...)");
        return format;
    }
}
