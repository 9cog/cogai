package defpackage;

import android.net.Uri;
/* compiled from: PG */
/* renamed from: vh  reason: default package */
/* loaded from: classes.dex */
public final class vh {
    public final int a;
    public final int b;
    public final boolean c;
    public final int d;
    public final Object e;

    public vh(int i, boolean z, String str, int i2, int i3) {
        this.b = i;
        this.c = z;
        this.e = str;
        this.a = i2;
        this.d = i3;
    }

    @Deprecated
    public vh(Uri uri, int i, int i2, boolean z, int i3) {
        wl.s(uri);
        this.e = uri;
        this.a = i;
        this.b = i2;
        this.c = z;
        this.d = i3;
    }
}
