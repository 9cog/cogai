package defpackage;

import j$.nio.channels.DesugarChannels;
import java.io.File;
import java.io.FileInputStream;
import java.nio.channels.FileChannel;
/* compiled from: PG */
/* renamed from: jxz  reason: default package */
/* loaded from: classes.dex */
public final class jxz extends jyd implements jxq, jxp {
    private final FileInputStream a;
    private final File b;

    public jxz(FileInputStream fileInputStream, File file) {
        super(fileInputStream);
        this.a = fileInputStream;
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
