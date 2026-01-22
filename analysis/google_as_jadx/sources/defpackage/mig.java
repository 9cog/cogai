package defpackage;

import android.content.res.AssetFileDescriptor;
import java.io.Closeable;
/* compiled from: PG */
/* renamed from: mig  reason: default package */
/* loaded from: classes.dex */
public final class mig extends AssetFileDescriptor implements Closeable {
    private mig() {
        super(null, 0L, 0L);
    }

    public static mig a(AssetFileDescriptor assetFileDescriptor) {
        if (assetFileDescriptor == null) {
            return null;
        }
        return new mig(assetFileDescriptor);
    }

    private mig(AssetFileDescriptor assetFileDescriptor) {
        super(assetFileDescriptor.getParcelFileDescriptor(), assetFileDescriptor.getStartOffset(), assetFileDescriptor.getLength());
    }
}
