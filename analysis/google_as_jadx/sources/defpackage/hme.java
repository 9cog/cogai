package defpackage;

import android.net.Uri;
/* compiled from: PG */
/* renamed from: hme  reason: default package */
/* loaded from: classes.dex */
public final class hme {
    public static final /* synthetic */ int a = 0;
    private static final Uri b;

    static {
        Uri parse = Uri.parse("https://plus.google.com/");
        b = parse;
        parse.buildUpon().appendPath("circles").appendPath("find").build();
    }
}
