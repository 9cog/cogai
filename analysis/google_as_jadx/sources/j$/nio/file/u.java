package j$.nio.file;

import java.nio.file.DirectoryStream;
/* loaded from: classes2.dex */
final class u implements DirectoryStream.Filter {
    static final u a = new Object();

    @Override // java.nio.file.DirectoryStream.Filter
    public final /* bridge */ /* synthetic */ boolean accept(Object obj) {
        Path path = (Path) obj;
        return true;
    }
}
