package defpackage;

import android.net.Uri;
import android.os.ParcelFileDescriptor;
import com.google.android.libraries.storage.protostore.MappedCounterCacheVersion;
import java.io.File;
import java.io.IOException;
/* compiled from: PG */
/* renamed from: jzs  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class jzs implements lzb {
    public final /* synthetic */ jzx a;
    private final /* synthetic */ int b;

    public /* synthetic */ jzs(jzx jzxVar, int i) {
        this.b = i;
        this.a = jzxVar;
    }

    @Override // defpackage.lzb
    public final man a() {
        if (this.b != 0) {
            jzx jzxVar = this.a;
            return hfc.z(lys.h(jzxVar.a, new jzt(jzxVar, 0), lzj.a));
        }
        jzx jzxVar2 = this.a;
        Uri build = hfc.y((Uri) mgb.P(jzxVar2.a), ".version").buildUpon().fragment("").build();
        new jzu(1).a();
        jyq jyqVar = new jyq();
        jyqVar.b();
        File file = (File) jzxVar2.i.j(build, jyqVar);
        lre.i(file);
        ParcelFileDescriptor open = ParcelFileDescriptor.open(file, 939524096);
        try {
            int fd = open.getFd();
            if (MappedCounterCacheVersion.nativeFileTruncate(fd) == 0) {
                long nativeMmap = MappedCounterCacheVersion.nativeMmap(fd, true);
                if (nativeMmap >= 0) {
                    MappedCounterCacheVersion mappedCounterCacheVersion = new MappedCounterCacheVersion(nativeMmap);
                    if (open != null) {
                        open.close();
                    }
                    return mgb.I(mappedCounterCacheVersion);
                }
                throw new IOException("Failed to mmap counter file");
            }
            throw new IOException("Failed to truncate counter file");
        } catch (Throwable th) {
            if (open != null) {
                try {
                    open.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }
}
