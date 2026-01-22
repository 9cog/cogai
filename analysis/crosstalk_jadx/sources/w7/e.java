package w7;

import java.io.File;
import java.io.IOException;
/* loaded from: classes.dex */
public class e extends IOException {

    /* renamed from: e  reason: collision with root package name */
    private final File f15905e;

    /* renamed from: f  reason: collision with root package name */
    private final File f15906f;

    /* renamed from: g  reason: collision with root package name */
    private final String f15907g;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public e(File file, File file2, String str) {
        super(r0);
        String b10;
        kotlin.jvm.internal.k.e(file, "file");
        b10 = c.b(file, file2, str);
        this.f15905e = file;
        this.f15906f = file2;
        this.f15907g = str;
    }
}
