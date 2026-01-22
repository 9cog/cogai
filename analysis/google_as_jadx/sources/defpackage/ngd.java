package defpackage;

import java.io.InputStream;
import java.util.zip.GZIPInputStream;
/* compiled from: PG */
/* renamed from: ngd  reason: default package */
/* loaded from: classes.dex */
public final class ngd implements nge {
    public static final nge a = new ngd(0);
    private final /* synthetic */ int b;

    public ngd(int i) {
        this.b = i;
    }

    @Override // defpackage.ngv
    public final InputStream a(InputStream inputStream) {
        if (this.b != 0) {
            return new GZIPInputStream(inputStream);
        }
        return inputStream;
    }

    @Override // defpackage.ngf, defpackage.ngv
    public final String b() {
        if (this.b != 0) {
            return "gzip";
        }
        return "identity";
    }
}
