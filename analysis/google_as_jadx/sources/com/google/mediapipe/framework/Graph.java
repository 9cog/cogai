package com.google.mediapipe.framework;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
/* compiled from: PG */
/* loaded from: classes.dex */
public class Graph {
    private static final lob a = lob.m("com/google/mediapipe/framework/Graph");
    private final List c = new ArrayList();
    private final Map d = new HashMap();
    private final Map e = new HashMap();
    private boolean f = false;
    private boolean g = false;
    private final Map h = new HashMap();
    private final Object i = new Object();
    private long b = nativeCreateGraph();

    private static void k(Map map, String[] strArr, long[] jArr) {
        if (map.size() == strArr.length && map.size() == jArr.length) {
            int i = 0;
            for (Map.Entry entry : map.entrySet()) {
                strArr[i] = (String) entry.getKey();
                jArr[i] = ((Packet) entry.getValue()).getNativeHandle();
                i++;
            }
            return;
        }
        throw new RuntimeException("Input array length doesn't match the map size!");
    }

    private final boolean l() {
        for (Map.Entry entry : this.e.entrySet()) {
            if (entry.getValue() == null) {
                return false;
            }
        }
        return true;
    }

    private native void nativeAddPacketCallback(long j, String str, PacketCallback packetCallback);

    private native void nativeCloseAllInputStreams(long j);

    private native long nativeCreateGraph();

    private native void nativeLoadBinaryGraphTemplate(long j, byte[] bArr);

    private native void nativeMovePacketToInputStream(long j, String str, long j2, long j3);

    private native void nativeReleaseGraph(long j);

    private native void nativeSetGraphOptions(long j, byte[] bArr);

    private native void nativeStartRunningGraph(long j, String[] strArr, long[] jArr, String[] strArr2, long[] jArr2);

    public final synchronized long a() {
        return this.b;
    }

    public final synchronized void b(String str, Packet packet, long j) {
        boolean z;
        if (this.b != 0) {
            z = true;
        } else {
            z = false;
        }
        hgz.an(z, "Invalid context, tearDown() might have been called.");
        if (!this.g) {
            Packet a2 = packet.a();
            if (!this.h.containsKey(str)) {
                this.h.put(str, new ArrayList());
            }
            List list = (List) this.h.get(str);
            if (list.size() > 20) {
                for (Map.Entry entry : this.e.entrySet()) {
                    if (entry.getValue() == null) {
                        ((lnz) ((lnz) a.g()).j("com/google/mediapipe/framework/Graph", "addPacketToBuffer", 578, "Graph.java")).v("Stream: %s might be missing.", entry.getKey());
                    }
                }
                throw new RuntimeException("Graph is not started because of missing streams");
            }
            list.add(new par(a2, Long.valueOf(j), (byte[]) null));
            packet.release();
            return;
        }
        nativeMovePacketToInputStream(this.b, str, packet.getNativeHandle(), j);
        packet.release();
    }

    public final synchronized void c() {
        boolean z;
        if (this.b != 0) {
            z = true;
        } else {
            z = false;
        }
        hgz.an(z, "Invalid context, tearDown() might have been called.");
        nativeCloseAllInputStreams(this.b);
    }

    public final synchronized void d(mbp mbpVar) {
        nativeLoadBinaryGraphTemplate(this.b, mbpVar.toByteArray());
    }

    public final synchronized void e(mbo mboVar) {
        nativeSetGraphOptions(this.b, mboVar.toByteArray());
    }

    public final synchronized void f() {
        boolean z;
        if (this.b != 0) {
            z = true;
        } else {
            z = false;
        }
        hgz.an(z, "Invalid context, tearDown() might have been called.");
        this.f = true;
        if (!l()) {
            ((lnz) ((lnz) a.f()).j("com/google/mediapipe/framework/Graph", "startRunningGraph", 333, "Graph.java")).s("MediaPipe graph won't start until all stream headers are available.");
            return;
        }
        String[] strArr = new String[this.d.size()];
        long[] jArr = new long[this.d.size()];
        k(this.d, strArr, jArr);
        String[] strArr2 = new String[this.e.size()];
        long[] jArr2 = new long[this.e.size()];
        k(this.e, strArr2, jArr2);
        nativeStartRunningGraph(this.b, strArr, jArr, strArr2, jArr2);
        this.g = true;
        if (!this.h.isEmpty()) {
            for (Map.Entry entry : this.h.entrySet()) {
                ArrayList arrayList = (ArrayList) entry.getValue();
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    par parVar = (par) arrayList.get(i);
                    try {
                        nativeMovePacketToInputStream(this.b, (String) entry.getKey(), ((Packet) parVar.b).getNativeHandle(), ((Long) parVar.a).longValue());
                        ((Packet) parVar.b).release();
                    } catch (MediaPipeException e) {
                        ((lnz) ((lnz) a.g()).j("com/google/mediapipe/framework/Graph", "moveBufferedPacketsToInputStream", 597, "Graph.java")).G("AddPacket for stream: %s failed: %s.", entry.getKey(), e.getMessage());
                        throw e;
                    }
                }
            }
            this.h.clear();
        }
    }

    public final synchronized void g() {
        boolean z;
        if (this.b != 0) {
            z = true;
        } else {
            z = false;
        }
        hgz.an(z, "Invalid context, tearDown() might have been called already.");
        for (Map.Entry entry : this.d.entrySet()) {
            ((Packet) entry.getValue()).release();
        }
        this.d.clear();
        for (Map.Entry entry2 : this.e.entrySet()) {
            if (entry2.getValue() != null) {
                ((Packet) entry2.getValue()).release();
            }
        }
        this.e.clear();
        for (Map.Entry entry3 : this.h.entrySet()) {
            ArrayList arrayList = (ArrayList) entry3.getValue();
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ((Packet) ((par) arrayList.get(i)).b).release();
            }
        }
        this.h.clear();
        synchronized (this.i) {
            long j = this.b;
            if (j != 0) {
                nativeReleaseGraph(j);
                this.b = 0L;
            }
        }
        this.c.clear();
    }

    public final synchronized void h(PacketCallback packetCallback) {
        boolean z;
        boolean z2 = true;
        if (this.b != 0) {
            z = true;
        } else {
            z = false;
        }
        hgz.an(z, "Invalid context, tearDown() might have been called already.");
        if (this.g || this.f) {
            z2 = false;
        }
        hgz.am(z2);
        this.c.add(packetCallback);
        nativeAddPacketCallback(this.b, "emotion_results", packetCallback);
    }

    public final synchronized void i(Packet packet) {
        j(packet);
    }

    public final synchronized void j(Packet packet) {
        if (((Packet) this.e.get("input_audio")) == null) {
            this.e.put("input_audio", packet.a());
            if (!this.g && this.f && l()) {
                f();
            }
        }
    }
}
