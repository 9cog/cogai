package defpackage;

import android.net.Uri;
import android.os.Process;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.OutputStream;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
/* compiled from: PG */
/* renamed from: jyv  reason: default package */
/* loaded from: classes.dex */
public final class jyv implements jxh {
    public nfq[] a;
    private final mpk b;

    public jyv(mpk mpkVar) {
        this.b = mpkVar;
    }

    /* JADX WARN: Type inference failed for: r10v3, types: [jyx, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v6, types: [jyx, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v4, types: [jyx, java.lang.Object] */
    @Override // defpackage.jxh
    public final /* synthetic */ Object a(mby mbyVar) {
        AtomicLong atomicLong = jyu.a;
        String str = ".mobstore_tmp-" + Process.myPid() + "-" + Thread.currentThread().getId() + "-" + System.currentTimeMillis() + "-" + jyu.a.getAndIncrement();
        Uri uri = (Uri) mbyVar.f;
        Uri build = uri.buildUpon().path(String.valueOf(uri.getPath()).concat(str)).build();
        List a = mbyVar.a(mbyVar.e.h(build));
        nfq[] nfqVarArr = this.a;
        if (nfqVarArr != null) {
            nfqVarArr[0].i(a);
        }
        try {
            OutputStream outputStream = (OutputStream) a.get(0);
            this.b.writeTo(outputStream);
            nfq[] nfqVarArr2 = this.a;
            if (nfqVarArr2 != null) {
                nfqVarArr2[0].j();
            }
            if (outputStream != null) {
                outputStream.close();
            }
            mbyVar.e.m(build, (Uri) mbyVar.f);
            return null;
        } catch (Exception e) {
            try {
                mbyVar.e.l(build);
            } catch (FileNotFoundException unused) {
            }
            if (e instanceof IOException) {
                throw ((IOException) e);
            }
            throw new IOException(e);
        }
    }
}
