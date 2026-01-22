package defpackage;

import android.net.Uri;
import java.io.FileNotFoundException;
import java.util.ArrayDeque;
/* compiled from: PG */
/* renamed from: jyt  reason: default package */
/* loaded from: classes.dex */
public final class jyt implements jxh {
    @Override // defpackage.jxh
    public final /* bridge */ /* synthetic */ Object a(mby mbyVar) {
        ArrayDeque arrayDeque = new ArrayDeque();
        Uri build = ((Uri) mbyVar.b).buildUpon().fragment(null).build();
        nzn nznVar = (nzn) mbyVar.c;
        hgz.z(arrayDeque, nznVar.i(build));
        long j = 0;
        while (!arrayDeque.isEmpty()) {
            Uri uri = (Uri) arrayDeque.remove();
            if (nznVar.p(uri)) {
                hgz.z(arrayDeque, nznVar.i(uri));
            } else if (nznVar.o(uri)) {
                j += nznVar.h(uri);
            } else {
                throw new FileNotFoundException(String.format("Child %s could not be opened", uri));
            }
        }
        return Long.valueOf(j);
    }
}
