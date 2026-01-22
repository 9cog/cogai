package com.google.mediapipe.framework;
/* compiled from: PG */
/* loaded from: classes.dex */
public class PacketCreator {
    public final Graph a;

    public PacketCreator(Graph graph) {
        this.a = graph;
    }

    private void releaseWithSyncToken(long j, TextureReleaseCallback textureReleaseCallback) {
        textureReleaseCallback.release(new GraphGlSyncToken(j));
    }

    public native long nativeCreateAudioPacket(long j, byte[] bArr, int i, int i2, int i3);

    public native long nativeCreateProto(long j, ProtoUtil$SerializedMessage protoUtil$SerializedMessage);

    public native long nativeCreateTimeSeriesHeader(long j, int i, double d);
}
