package io.flutter.embedding.android;

import android.util.LongSparseArray;
import android.view.MotionEvent;
import java.util.PriorityQueue;
import java.util.concurrent.atomic.AtomicLong;
/* loaded from: classes.dex */
public final class d0 {

    /* renamed from: c  reason: collision with root package name */
    private static d0 f9846c;

    /* renamed from: a  reason: collision with root package name */
    private final LongSparseArray<MotionEvent> f9847a = new LongSparseArray<>();

    /* renamed from: b  reason: collision with root package name */
    private final PriorityQueue<Long> f9848b = new PriorityQueue<>();

    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: b  reason: collision with root package name */
        private static final AtomicLong f9849b = new AtomicLong(0);

        /* renamed from: a  reason: collision with root package name */
        private final long f9850a;

        private a(long j10) {
            this.f9850a = j10;
        }

        public static a b() {
            return c(f9849b.incrementAndGet());
        }

        public static a c(long j10) {
            return new a(j10);
        }

        public long d() {
            return this.f9850a;
        }
    }

    private d0() {
    }

    public static d0 a() {
        if (f9846c == null) {
            f9846c = new d0();
        }
        return f9846c;
    }

    public MotionEvent b(a aVar) {
        while (!this.f9848b.isEmpty() && this.f9848b.peek().longValue() < aVar.f9850a) {
            this.f9847a.remove(this.f9848b.poll().longValue());
        }
        if (!this.f9848b.isEmpty() && this.f9848b.peek().longValue() == aVar.f9850a) {
            this.f9848b.poll();
        }
        MotionEvent motionEvent = this.f9847a.get(aVar.f9850a);
        this.f9847a.remove(aVar.f9850a);
        return motionEvent;
    }

    public a c(MotionEvent motionEvent) {
        a b10 = a.b();
        this.f9847a.put(b10.f9850a, MotionEvent.obtain(motionEvent));
        this.f9848b.add(Long.valueOf(b10.f9850a));
        return b10;
    }
}
