package defpackage;

import j$.nio.channels.DesugarChannels;
import java.io.File;
import java.io.FileOutputStream;
import java.nio.channels.FileChannel;
/* compiled from: PG */
/* renamed from: jya  reason: default package */
/* loaded from: classes.dex */
public final class jya extends jye implements jxq, jxp {
    public final FileOutputStream a;
    private final File b;

    public jya(FileOutputStream fileOutputStream, File file) {
        super(fileOutputStream);
        this.a = fileOutputStream;
        this.b = file;
    }

    @Override // defpackage.jxp
    public final FileChannel a() {
        return DesugarChannels.convertMaybeLegacyFileChannelFromLibrary(this.a.getChannel());
    }

    @Override // defpackage.jxq
    public final File b() {
        return this.b;
    }
}
