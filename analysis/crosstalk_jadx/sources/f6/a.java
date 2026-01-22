package f6;

import android.os.SystemClock;
import b3.j;
import b3.r;
import java.util.LinkedList;
import java.util.concurrent.TimeUnit;
/* loaded from: classes.dex */
public class a {

    /* renamed from: c  reason: collision with root package name */
    private static final j f8832c = new j("StreamingFormatChecker", "");

    /* renamed from: a  reason: collision with root package name */
    private final LinkedList f8833a = new LinkedList();

    /* renamed from: b  reason: collision with root package name */
    private long f8834b = -1;

    public void a(e6.a aVar) {
        if (aVar.f() != -1) {
            return;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        this.f8833a.add(Long.valueOf(elapsedRealtime));
        if (this.f8833a.size() > 5) {
            this.f8833a.removeFirst();
        }
        if (this.f8833a.size() != 5 || elapsedRealtime - ((Long) r.k((Long) this.f8833a.peekFirst())).longValue() >= 5000) {
            return;
        }
        long j10 = this.f8834b;
        if (j10 == -1 || elapsedRealtime - j10 >= TimeUnit.SECONDS.toMillis(5L)) {
            this.f8834b = elapsedRealtime;
            f8832c.f("StreamingFormatChecker", "ML Kit has detected that you seem to pass camera frames to the detector as a Bitmap object. This is inefficient. Please use YUV_420_888 format for camera2 API or NV21 format for (legacy) camera API and directly pass down the byte array to ML Kit.");
        }
    }
}
