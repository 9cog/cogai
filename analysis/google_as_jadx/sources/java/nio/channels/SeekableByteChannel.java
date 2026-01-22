package java.nio.channels;

import java.io.IOException;
/* loaded from: classes2.dex */
public interface SeekableByteChannel extends ByteChannel {
    long size() throws IOException;
}
