package defpackage;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.regex.Pattern;
/* compiled from: PG */
/* renamed from: jxj  reason: default package */
/* loaded from: classes.dex */
public final class jxj extends jyy {
    private final Context a;
    private final jyx b;
    private final Object c = new Object();
    private String d;

    public jxj(icq icqVar) {
        this.b = new jxo((jxv) icqVar.b);
        this.a = (Context) icqVar.a;
    }

    private final boolean o(Uri uri) {
        if (!TextUtils.isEmpty(uri.getAuthority()) && !this.a.getPackageName().equals(uri.getAuthority())) {
            return true;
        }
        return false;
    }

    private static final void p() {
        throw new jxr("Android backend cannot perform remote operations without a remote backend");
    }

    @Override // defpackage.jyy
    protected final Uri a(Uri uri) {
        try {
            Context context = this.a;
            Pattern pattern = jxl.a;
            jxk jxkVar = new jxk(context);
            jxkVar.b(uri.getPath());
            return jxkVar.a();
        } catch (IllegalArgumentException e) {
            throw new jxw(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.jyy
    public final Uri b(Uri uri) {
        if (!o(uri)) {
            File d = d(uri);
            Uri.Builder path = new Uri.Builder().scheme("file").authority("").path("/");
            int i = lgq.d;
            lgl lglVar = new lgl();
            path.path(d.getAbsolutePath());
            return hfc.D(path, lglVar);
        }
        throw new jxw("Operation across authorities is not allowed.");
    }

    @Override // defpackage.jyy
    protected final jyx c() {
        return this.b;
    }

    @Override // defpackage.jyy, defpackage.jyx
    public final File d(Uri uri) {
        String str;
        if (!o(uri)) {
            File e = jro.e(uri, this.a);
            if (!hsw.a(this.a)) {
                synchronized (this.c) {
                    if (this.d == null) {
                        this.d = jro.f(this.a).getAbsolutePath();
                    }
                    str = this.d;
                }
                if (!e.getAbsolutePath().startsWith(str)) {
                    throw new jxr("Cannot access credential-protected data from direct boot");
                }
            }
            return e;
        }
        throw new IOException("operation is not permitted in other authorities.");
    }

    @Override // defpackage.jyy, defpackage.jyx
    public final InputStream e(Uri uri) {
        if (!o(uri)) {
            return this.b.e(b(uri));
        }
        p();
        throw null;
    }

    @Override // defpackage.jyx
    public final String f() {
        return "android";
    }

    @Override // defpackage.jyy, defpackage.jyx
    public final boolean g(Uri uri) {
        if (!o(uri)) {
            return this.b.g(b(uri));
        }
        p();
        throw null;
    }
}
