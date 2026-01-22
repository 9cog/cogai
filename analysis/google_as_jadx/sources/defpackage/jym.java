package defpackage;

import android.net.Uri;
import android.os.ParcelFileDescriptor;
import java.io.File;
/* compiled from: PG */
/* renamed from: jym  reason: default package */
/* loaded from: classes.dex */
public final class jym implements jxh {
    @Override // defpackage.jxh
    public final /* bridge */ /* synthetic */ Object a(mby mbyVar) {
        jyq jyqVar = new jyq();
        jyqVar.b();
        ParcelFileDescriptor open = ParcelFileDescriptor.open((File) ((nzn) mbyVar.c).j((Uri) mbyVar.f, jyqVar), 805306368);
        try {
            open.getFd();
            if (open != null) {
                open.close();
                return null;
            }
            return null;
        } catch (Throwable th) {
            if (open != null) {
                try {
                    open.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }
}
