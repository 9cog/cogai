package j$.nio.file.attribute;

import java.nio.file.attribute.BasicFileAttributeView;
import java.nio.file.attribute.DosFileAttributes;
import java.nio.file.attribute.PosixFileAttributeView;
/* renamed from: j$.nio.file.attribute.b  reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract /* synthetic */ class AbstractC0004b {
    public static /* bridge */ /* synthetic */ boolean A(Object obj) {
        return obj instanceof BasicFileAttributeView;
    }

    public static /* bridge */ /* synthetic */ BasicFileAttributeView h(Object obj) {
        return (BasicFileAttributeView) obj;
    }

    public static /* bridge */ /* synthetic */ DosFileAttributes k(Object obj) {
        return (DosFileAttributes) obj;
    }

    public static /* bridge */ /* synthetic */ PosixFileAttributeView o(Object obj) {
        return (PosixFileAttributeView) obj;
    }

    public static /* bridge */ /* synthetic */ java.nio.file.attribute.PosixFileAttributes p(Object obj) {
        return (java.nio.file.attribute.PosixFileAttributes) obj;
    }

    public static /* bridge */ /* synthetic */ boolean s(Object obj) {
        return obj instanceof DosFileAttributes;
    }

    public static /* bridge */ /* synthetic */ boolean w(Object obj) {
        return obj instanceof java.nio.file.attribute.PosixFileAttributes;
    }
}
