package com.google.android.libraries.assistant.soda;

import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioRecord;
import android.media.audiofx.AcousticEchoCanceler;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
/* compiled from: PG */
/* loaded from: classes.dex */
class AudioInput {
    private static final lob a = lob.m("com/google/android/libraries/assistant/soda/AudioInput");
    private final long b;
    private final int c;
    private final int d;
    private final int e;
    private final int f;
    private int g;
    private final int h;
    private final boolean i;
    private final boolean j;
    private AudioRecord l;
    private ByteBuffer m;
    private ByteBuffer n;
    private final int o;
    private final boolean p;
    private int k = 0;
    private boolean q = false;
    private jkd r = null;
    private jkc s = null;

    public AudioInput(long j, int i, int i2, int i3, int i4, int i5, int i6, boolean z, boolean z2, boolean z3) {
        this.b = j;
        this.h = i;
        this.c = i2;
        this.d = i3;
        this.e = i4;
        this.f = i5;
        this.o = i6;
        this.p = z;
        this.i = z2;
        this.j = z3;
        ((lnz) ((lnz) a.f()).j("com/google/android/libraries/assistant/soda/AudioInput", "<init>", 142, "AudioInput.java")).Q("Ctor: nativeAudioInput = %d chunkSizeMs=%d source=%d sampleRate=%d channels=%d bytesPerSample=%d dspCaptureSession=%d isLoopbackSession=%b allowNonBlockingApiUse=%b acousticEchoCanellerEnabled=%b", Long.valueOf(j), Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5), Integer.valueOf(i6), Boolean.valueOf(z), Boolean.valueOf(z2), Boolean.valueOf(z3));
    }

    private final void a() {
        AudioRecord audioRecord = this.l;
        if (audioRecord != null) {
            audioRecord.release();
            this.l = null;
        }
    }

    private final boolean b(int i, int i2, int i3) {
        lob lobVar = a;
        ((lnz) ((lnz) lobVar.c()).j("com/google/android/libraries/assistant/soda/AudioInput", "createAudioRecord", 371, "AudioInput.java")).t("Creating AudioRecord for source : %d", this.c);
        try {
            AudioRecord build = new AudioRecord.Builder().setAudioSource(this.c).setAudioFormat(new AudioFormat.Builder().setSampleRate(this.d).setChannelMask(i).setEncoding(i2).build()).setBufferSizeInBytes(i3).build();
            this.l = build;
            if (build == null) {
                ((lnz) ((lnz) lobVar.g()).j("com/google/android/libraries/assistant/soda/AudioInput", "createAudioRecord", 389, "AudioInput.java")).s("Init: Cannot create AudioRecord instance!");
                return false;
            } else if (build.getState() != 1) {
                ((lnz) ((lnz) lobVar.g()).j("com/google/android/libraries/assistant/soda/AudioInput", "createAudioRecord", 394, "AudioInput.java")).s("Init: AudioRecord instance state not INITIALIZED");
                a();
                return false;
            } else {
                if (this.j) {
                    if (!AcousticEchoCanceler.isAvailable()) {
                        ((lnz) ((lnz) lobVar.g()).j("com/google/android/libraries/assistant/soda/AudioInput", "applyAcousticEchoCancellerAudioEffect", 350, "AudioInput.java")).s("Init: AcousticEchoCanceler is not available");
                    } else {
                        AcousticEchoCanceler create = AcousticEchoCanceler.create(this.l.getAudioSessionId());
                        if (create == null) {
                            ((lnz) ((lnz) lobVar.h()).j("com/google/android/libraries/assistant/soda/AudioInput", "applyAcousticEchoCancellerAudioEffect", 357, "AudioInput.java")).s("Init: AcousticEchoCanceler is null");
                        } else if (create.setEnabled(true) != 0) {
                            ((lnz) ((lnz) lobVar.g()).j("com/google/android/libraries/assistant/soda/AudioInput", "applyAcousticEchoCancellerAudioEffect", 361, "AudioInput.java")).s("Init: AcousticEchoCanceler.setEnabled failed");
                        } else {
                            ((lnz) ((lnz) lobVar.f()).j("com/google/android/libraries/assistant/soda/AudioInput", "applyAcousticEchoCancellerAudioEffect", 365, "AudioInput.java")).s("Init: Enabled AcousticEchoCanceler");
                        }
                    }
                    a();
                    return false;
                }
                return true;
            }
        } catch (IllegalArgumentException | UnsupportedOperationException e) {
            ((lnz) ((lnz) a.g()).j("com/google/android/libraries/assistant/soda/AudioInput", "createAudioRecord", 385, "AudioInput.java")).v("Init: Cannot create AudioRecord instance: %s", e.getMessage());
            return false;
        }
    }

    private final boolean c(int i, int i2, int i3, int i4) {
        try {
            Constructor constructor = AudioRecord.class.getConstructor(AudioAttributes.class, AudioFormat.class, Integer.TYPE, Integer.TYPE);
            Method method = AudioAttributes.Builder.class.getMethod("setInternalCapturePreset", Integer.TYPE);
            AudioFormat build = new AudioFormat.Builder().setChannelMask(i).setEncoding(i2).setSampleRate(this.d).build();
            AudioAttributes.Builder builder = new AudioAttributes.Builder();
            method.invoke(builder, Integer.valueOf(this.c));
            try {
                AudioRecord audioRecord = (AudioRecord) constructor.newInstance(builder.build(), build, Integer.valueOf(i3), Integer.valueOf(i4));
                this.l = audioRecord;
                if (audioRecord == null || audioRecord.getState() == 1) {
                    return true;
                }
                ((lnz) ((lnz) a.g()).j("com/google/android/libraries/assistant/soda/AudioInput", "createHotwordSourceAudioRecord", 458, "AudioInput.java")).s("Failed to initialize AudioRecord");
                a();
                return false;
            } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
                ((lnz) ((lnz) a.g()).j("com/google/android/libraries/assistant/soda/AudioInput", "createHotwordSourceAudioRecord", 453, "AudioInput.java")).s("Exception while invoking new AudioRecord");
                return false;
            }
        } catch (Exception unused2) {
            ((lnz) ((lnz) a.g()).j("com/google/android/libraries/assistant/soda/AudioInput", "createHotwordSourceAudioRecord", 464, "AudioInput.java")).t("Failed to construct AudioRecord for capture session %d", this.o);
            return false;
        }
    }

    private final boolean d(int i, int i2) {
        AudioRecord audioRecord;
        int i3 = this.g * 5;
        try {
            Constructor constructor = AudioRecord.class.getConstructor(AudioAttributes.class, AudioFormat.class, Integer.TYPE, Integer.TYPE);
            Method method = AudioAttributes.Builder.class.getMethod("setInternalCapturePreset", Integer.TYPE);
            AudioFormat.Builder builder = new AudioFormat.Builder();
            try {
                if (i != 16 && i != 12) {
                    if (i == 15) {
                        builder.setChannelIndexMask(15);
                        builder.setEncoding(i2);
                        builder.setSampleRate(this.d);
                        AudioFormat build = builder.build();
                        AudioAttributes.Builder builder2 = new AudioAttributes.Builder();
                        method.invoke(builder2, Integer.valueOf(this.c));
                        audioRecord = (AudioRecord) constructor.newInstance(builder2.build(), build, Integer.valueOf(i3), 0);
                        this.l = audioRecord;
                        if (audioRecord != null || audioRecord.getState() == 1) {
                            return true;
                        }
                        ((lnz) ((lnz) a.g()).j("com/google/android/libraries/assistant/soda/AudioInput", "createLoopbackAudioRecord", 334, "AudioInput.java")).s("Failed to initialize AudioRecord for loopback");
                        a();
                        return false;
                    }
                    ((lnz) ((lnz) a.g()).j("com/google/android/libraries/assistant/soda/AudioInput", "createLoopbackAudioRecord", 310, "AudioInput.java")).t("Invalid loopback channelConfig: %d", i);
                    return false;
                }
                audioRecord = (AudioRecord) constructor.newInstance(builder2.build(), build, Integer.valueOf(i3), 0);
                this.l = audioRecord;
                if (audioRecord != null) {
                }
                return true;
            } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
                ((lnz) ((lnz) a.g()).j("com/google/android/libraries/assistant/soda/AudioInput", "createLoopbackAudioRecord", 329, "AudioInput.java")).s("Exception while invoking new AudioRecord for loopback");
                return false;
            }
            builder.setChannelMask(i);
            builder.setEncoding(i2);
            builder.setSampleRate(this.d);
            AudioFormat build2 = builder.build();
            AudioAttributes.Builder builder22 = new AudioAttributes.Builder();
            method.invoke(builder22, Integer.valueOf(this.c));
        } catch (Exception unused2) {
            ((lnz) ((lnz) a.g()).j("com/google/android/libraries/assistant/soda/AudioInput", "createLoopbackAudioRecord", 340, "AudioInput.java")).s("Failed to construct AudioRecord for loopback session");
            return false;
        }
    }

    private native void nativeCacheDirectBufferAddress(long j, ByteBuffer byteBuffer, ByteBuffer byteBuffer2);

    private int readBuffer() {
        int read;
        this.m.clear();
        AudioRecord audioRecord = this.l;
        if (audioRecord == null) {
            ((lnz) ((lnz) a.g()).j("com/google/android/libraries/assistant/soda/AudioInput", "readBuffer", 546, "AudioInput.java")).s("Cannot read audio, no audio record!");
            return -1;
        }
        if (this.i) {
            int capacity = this.m.capacity();
            ByteBuffer allocateDirect = ByteBuffer.allocateDirect(capacity);
            read = 0;
            int i = 0;
            while (true) {
                if (this.q) {
                    break;
                }
                allocateDirect.clear();
                AudioRecord audioRecord2 = this.l;
                if (audioRecord2 == null) {
                    break;
                }
                int read2 = audioRecord2.read(allocateDirect, capacity - read, 1);
                if (read2 < 0) {
                    read = read2;
                    break;
                }
                if (read2 == 0) {
                    i++;
                    if (i >= 6) {
                        break;
                    }
                } else {
                    allocateDirect.position(read2);
                    allocateDirect.flip();
                    this.m.put(allocateDirect);
                    read += read2;
                    if (read == this.m.capacity()) {
                        break;
                    }
                    i = 0;
                }
                try {
                    Thread.sleep(this.h);
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                }
            }
        } else {
            ByteBuffer byteBuffer = this.m;
            read = audioRecord.read(byteBuffer, byteBuffer.capacity());
        }
        if (read < 0) {
            ((lnz) ((lnz) a.g()).j("com/google/android/libraries/assistant/soda/AudioInput", "readBuffer", 556, "AudioInput.java")).t("ReadBuffer: read failed with error: %d", read);
            return -1;
        } else if (read == 0) {
            int i2 = this.k;
            if (i2 >= 10) {
                ((lnz) ((lnz) a.g()).j("com/google/android/libraries/assistant/soda/AudioInput", "readBuffer", 560, "AudioInput.java")).s("ReadBuffer: too many consecutive zero byte buffers.");
                this.k = 0;
                return -1;
            }
            this.k = i2 + 1;
            return 0;
        } else {
            this.k = 0;
            this.n.position(0);
            this.n.putLong(((hnd.K().toEpochMilli() * 1000000) - (hqu.a() - this.r.a(read).a)) / 1000);
            if (read != this.m.capacity()) {
                ((lnz) ((lnz) a.c()).j("com/google/android/libraries/assistant/soda/AudioInput", "readBuffer", 571, "AudioInput.java")).x("ReadBuffer: got only %d/%d", read, this.m.capacity());
            }
            return read;
        }
    }

    private void stop() {
        this.q = true;
        if (this.l != null) {
            ((lnz) ((lnz) a.f()).j("com/google/android/libraries/assistant/soda/AudioInput", "stop", 508, "AudioInput.java")).s("Stopping recording");
        }
        AudioRecord audioRecord = this.l;
        if (audioRecord != null) {
            audioRecord.stop();
        }
        a();
        this.r = null;
        this.q = false;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(12:1|(1:3)(1:(1:71)(3:72|9|10))|4|(1:(1:(3:8|9|10)(1:12))(1:68))(1:69)|13|14|15|16|(1:18)(13:19|(1:21)|22|(1:24)|25|(1:27)|28|(1:30)|31|(1:33)|34|(1:36)(2:50|(1:64)(4:54|(1:56)|57|(1:59)(2:60|(1:62)(1:63))))|(2:38|(4:42|43|44|45)(2:40|41)))|9|10|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0219, code lost:
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x021a, code lost:
        ((defpackage.lnz) ((defpackage.lnz) com.google.android.libraries.assistant.soda.AudioInput.a.g()).j("com/google/android/libraries/assistant/soda/AudioInput", "initialize", 204, "AudioInput.java")).v("Init: Cannot create mPcmBuffer: %s", r0.getMessage());
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean start() {
        int i;
        int i2;
        boolean b;
        int i3 = this.f;
        if (i3 == 2) {
            i = 2;
        } else if (i3 == 4) {
            i = 4;
        } else {
            ((lnz) ((lnz) a.g()).j("com/google/android/libraries/assistant/soda/AudioInput", "initialize", 170, "AudioInput.java")).t("Unsupported sample size %d", this.f);
            ((lnz) ((lnz) a.g()).j("com/google/android/libraries/assistant/soda/AudioInput", "start", 477, "AudioInput.java")).s("Cannot start, initialization failed!");
            return false;
        }
        int i4 = this.e;
        if (i4 != 1) {
            if (i4 != 2) {
                if (i4 != 4) {
                    ((lnz) ((lnz) a.g()).j("com/google/android/libraries/assistant/soda/AudioInput", "initialize", 190, "AudioInput.java")).t("Unsupported number of channels: %d", this.e);
                    ((lnz) ((lnz) a.g()).j("com/google/android/libraries/assistant/soda/AudioInput", "start", 477, "AudioInput.java")).s("Cannot start, initialization failed!");
                    return false;
                }
                i2 = 15;
            } else {
                i2 = 12;
            }
        } else {
            i2 = 16;
        }
        int i5 = i4 * i3;
        int i6 = (this.d * this.h) / 1000;
        int i7 = i5 * i6;
        this.g = i7;
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(i7);
        this.m = allocateDirect;
        if (this.g != allocateDirect.capacity()) {
            ((lnz) ((lnz) a.g()).j("com/google/android/libraries/assistant/soda/AudioInput", "initialize", 208, "AudioInput.java")).x("Init: Allocated buffer's size=%d is different from requested size=%d", this.m.capacity(), this.g);
        } else {
            this.m.order(ByteOrder.nativeOrder());
            ByteBuffer allocateDirect2 = ByteBuffer.allocateDirect(8);
            this.n = allocateDirect2;
            allocateDirect2.order(ByteOrder.BIG_ENDIAN);
            mns createBuilder = jkc.a.createBuilder();
            int i8 = this.d;
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            mnz mnzVar = createBuilder.b;
            jkc jkcVar = (jkc) mnzVar;
            jkcVar.b = 2 | jkcVar.b;
            jkcVar.c = i8;
            if (!mnzVar.isMutable()) {
                createBuilder.o();
            }
            mnz mnzVar2 = createBuilder.b;
            jkc jkcVar2 = (jkc) mnzVar2;
            jkcVar2.b = 4 | jkcVar2.b;
            jkcVar2.d = i2;
            if (!mnzVar2.isMutable()) {
                createBuilder.o();
            }
            jkc jkcVar3 = (jkc) createBuilder.b;
            jkcVar3.b |= 8;
            jkcVar3.e = i;
            mns createBuilder2 = jkb.a.createBuilder();
            int i9 = this.h;
            if (!createBuilder2.b.isMutable()) {
                createBuilder2.o();
            }
            jkb jkbVar = (jkb) createBuilder2.b;
            jkbVar.b |= 1;
            jkbVar.c = i9 * 100;
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            jkc jkcVar4 = (jkc) createBuilder.b;
            jkb jkbVar2 = (jkb) createBuilder2.m();
            jkbVar2.getClass();
            jkcVar4.f = jkbVar2;
            jkcVar4.b |= 256;
            this.s = (jkc) createBuilder.m();
            if (this.p) {
                b = d(i2, i);
            } else {
                int minBufferSize = AudioRecord.getMinBufferSize(this.d, i2, i);
                if (minBufferSize != -1 && minBufferSize != -2) {
                    int i10 = minBufferSize * 5;
                    if (i10 < this.g * 5) {
                        ((lnz) ((lnz) a.f()).j("com/google/android/libraries/assistant/soda/AudioInput", "initialize", 252, "AudioInput.java")).x("Init: calculated AudioRecord internal buffer size (%d) is smaller than expected buffer size (%d). Rounding up.", i10, this.g * 5);
                        i10 = this.g * 5;
                    }
                    ((lnz) ((lnz) a.f()).j("com/google/android/libraries/assistant/soda/AudioInput", "initialize", 259, "AudioInput.java")).M("Init: mPcmBuffer capacity=%d(%d frames) internalBufferSize=%d minInternalBufferSize=%d mBytesPerReadBuffer=%d", Integer.valueOf(this.m.capacity()), Integer.valueOf(i6), Integer.valueOf(i10), Integer.valueOf(minBufferSize), Integer.valueOf(this.g));
                    int i11 = this.o;
                    if (i11 >= 0) {
                        b = c(i2, i, 320000, i11);
                    } else if (this.c == 1999) {
                        b = c(i2, i, i10, 0);
                    } else {
                        b = b(i2, i, i10);
                    }
                } else {
                    ((lnz) ((lnz) a.g()).j("com/google/android/libraries/assistant/soda/AudioInput", "initialize", 246, "AudioInput.java")).s("Init: AudioRecord.getMinBufferSize returned error!");
                }
            }
            if (b) {
                nativeCacheDirectBufferAddress(this.b, this.m, this.n);
                AudioRecord audioRecord = this.l;
                if (audioRecord != null) {
                    try {
                        audioRecord.startRecording();
                        this.k = 0;
                        this.r = new jkd(this.l, this.s);
                        return true;
                    } catch (IllegalStateException e) {
                        a();
                        ((lnz) ((lnz) a.g()).j("com/google/android/libraries/assistant/soda/AudioInput", "start", 490, "AudioInput.java")).v("Cannot start, startRecording() failed: %s", e.getMessage());
                        return false;
                    }
                }
                ((lnz) ((lnz) a.g()).j("com/google/android/libraries/assistant/soda/AudioInput", "start", 482, "AudioInput.java")).s("Cannot start, no audio record!");
                return false;
            }
        }
        ((lnz) ((lnz) a.g()).j("com/google/android/libraries/assistant/soda/AudioInput", "start", 477, "AudioInput.java")).s("Cannot start, initialization failed!");
        return false;
    }
}
