package defpackage;

import java.io.File;
import java.io.FilenameFilter;
/* compiled from: PG */
/* renamed from: bji  reason: default package */
/* loaded from: classes.dex */
public final class bji implements FilenameFilter {
    final /* synthetic */ String a;

    public bji(String str) {
        this.a = str;
    }

    @Override // java.io.FilenameFilter
    public final boolean accept(File file, String str) {
        return str.startsWith(this.a);
    }
}
