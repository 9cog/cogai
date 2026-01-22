package defpackage;

import android.window.BackEvent;
/* compiled from: PG */
/* renamed from: mx  reason: default package */
/* loaded from: classes.dex */
public final class mx {
    public final float a;
    private final float b;
    private final float c;
    private final int d;

    public mx(BackEvent backEvent) {
        ogo.e(backEvent, "backEvent");
        ogo.e(backEvent, "backEvent");
        float touchX = backEvent.getTouchX();
        ogo.e(backEvent, "backEvent");
        float touchY = backEvent.getTouchY();
        ogo.e(backEvent, "backEvent");
        float progress = backEvent.getProgress();
        ogo.e(backEvent, "backEvent");
        int swipeEdge = backEvent.getSwipeEdge();
        this.b = touchX;
        this.c = touchY;
        this.a = progress;
        this.d = swipeEdge;
    }

    public final String toString() {
        return "BackEventCompat{touchX=" + this.b + ", touchY=" + this.c + ", progress=" + this.a + ", swipeEdge=" + this.d + '}';
    }
}
