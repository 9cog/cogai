package defpackage;

import java.io.File;
import java.util.Comparator;
/* compiled from: PG */
/* renamed from: iia  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class iia implements Comparator {
    private final /* synthetic */ int a;

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        if (this.a != 0) {
            return -Long.compare(((File) obj).lastModified(), ((File) obj2).lastModified());
        }
        return Long.compare(((File) obj2).lastModified(), ((File) obj).lastModified());
    }
}
