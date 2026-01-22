package androidx.fragment.app;

import android.util.Log;
import com.google.android.libraries.barhopper.RecognitionOptions;
import java.io.Writer;
/* loaded from: classes.dex */
final class t0 extends Writer {

    /* renamed from: e  reason: collision with root package name */
    private final String f4505e;

    /* renamed from: f  reason: collision with root package name */
    private StringBuilder f4506f = new StringBuilder((int) RecognitionOptions.ITF);

    /* JADX INFO: Access modifiers changed from: package-private */
    public t0(String str) {
        this.f4505e = str;
    }

    private void a() {
        if (this.f4506f.length() > 0) {
            Log.d(this.f4505e, this.f4506f.toString());
            StringBuilder sb = this.f4506f;
            sb.delete(0, sb.length());
        }
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        a();
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() {
        a();
    }

    @Override // java.io.Writer
    public void write(char[] cArr, int i10, int i11) {
        for (int i12 = 0; i12 < i11; i12++) {
            char c10 = cArr[i10 + i12];
            if (c10 == '\n') {
                a();
            } else {
                this.f4506f.append(c10);
            }
        }
    }
}
