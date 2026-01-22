package io.flutter.embedding.android;

import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
/* loaded from: classes.dex */
public class w {

    /* renamed from: a  reason: collision with root package name */
    long f9946a;

    /* renamed from: b  reason: collision with root package name */
    b f9947b;

    /* renamed from: c  reason: collision with root package name */
    long f9948c;

    /* renamed from: d  reason: collision with root package name */
    long f9949d;

    /* renamed from: e  reason: collision with root package name */
    boolean f9950e;

    /* renamed from: f  reason: collision with root package name */
    a f9951f;

    /* renamed from: g  reason: collision with root package name */
    String f9952g;

    /* loaded from: classes.dex */
    public enum a {
        kKeyboard(0),
        kDirectionalPad(1),
        kGamepad(2),
        kJoystick(3),
        kHdmi(4);
        
        private final long value;

        a(long j10) {
            this.value = j10;
        }

        public long i() {
            return this.value;
        }
    }

    /* loaded from: classes.dex */
    public enum b {
        kDown(0),
        kUp(1),
        kRepeat(2);
        
        private long value;

        b(long j10) {
            this.value = j10;
        }

        public long i() {
            return this.value;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ByteBuffer a() {
        try {
            String str = this.f9952g;
            byte[] bytes = str == null ? null : str.getBytes("UTF-8");
            int length = bytes == null ? 0 : bytes.length;
            ByteBuffer allocateDirect = ByteBuffer.allocateDirect(length + 56);
            allocateDirect.order(ByteOrder.LITTLE_ENDIAN);
            allocateDirect.putLong(length);
            allocateDirect.putLong(this.f9946a);
            allocateDirect.putLong(this.f9947b.i());
            allocateDirect.putLong(this.f9948c);
            allocateDirect.putLong(this.f9949d);
            allocateDirect.putLong(this.f9950e ? 1L : 0L);
            allocateDirect.putLong(this.f9951f.i());
            if (bytes != null) {
                allocateDirect.put(bytes);
            }
            return allocateDirect;
        } catch (UnsupportedEncodingException unused) {
            throw new AssertionError("UTF-8 not supported");
        }
    }
}
