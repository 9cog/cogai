package defpackage;

import android.net.Uri;
import java.io.File;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
/* compiled from: PG */
/* renamed from: jyy  reason: default package */
/* loaded from: classes.dex */
public abstract class jyy implements jyx {
    protected Uri a(Uri uri) {
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public Uri b(Uri uri) {
        throw null;
    }

    protected abstract jyx c();

    @Override // defpackage.jyx
    public /* synthetic */ File d(Uri uri) {
        throw null;
    }

    @Override // defpackage.jyx
    public InputStream e(Uri uri) {
        throw null;
    }

    @Override // defpackage.jyx
    public boolean g(Uri uri) {
        throw null;
    }

    @Override // defpackage.jyx
    public final OutputStream h(Uri uri) {
        return c().h(b(uri));
    }

    @Override // defpackage.jyx
    public final Iterable i(Uri uri) {
        ArrayList arrayList = new ArrayList();
        for (Uri uri2 : c().i(b(uri))) {
            arrayList.add(a(uri2));
        }
        return arrayList;
    }

    @Override // defpackage.jyx
    public final void j(Uri uri) {
        c().j(b(uri));
    }

    @Override // defpackage.jyx
    public final void k(Uri uri) {
        c().k(b(uri));
    }

    @Override // defpackage.jyx
    public final void l(Uri uri) {
        c().l(b(uri));
    }

    @Override // defpackage.jyx
    public final void m(Uri uri, Uri uri2) {
        c().m(b(uri), b(uri2));
    }

    @Override // defpackage.jyx
    public final boolean n(Uri uri) {
        return c().n(b(uri));
    }

    @Override // defpackage.jyx
    public final long q(Uri uri) {
        return c().q(b(uri));
    }

    @Override // defpackage.jyx
    public final jxv r() {
        return ((jxo) c()).a;
    }

    @Override // defpackage.jyx
    public final OutputStream s(Uri uri) {
        return c().s(b(uri));
    }
}
