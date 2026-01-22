package defpackage;

import android.os.StatFs;
import java.io.File;
/* compiled from: PG */
/* renamed from: imm  reason: default package */
/* loaded from: classes.dex */
public final class imm {
    public static final imm a = new imm();

    private imm() {
    }

    public static final long a(File file) {
        try {
            return new StatFs(file.getPath()).getAvailableBytes();
        } catch (IllegalArgumentException unused) {
            return 0L;
        }
    }
}
