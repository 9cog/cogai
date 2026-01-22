package defpackage;

import j$.nio.file.FileVisitResult;
import j$.nio.file.Path;
import j$.nio.file.PathMatcher;
import java.io.FileFilter;
import java.io.FilenameFilter;
/* compiled from: PG */
/* renamed from: pah  reason: default package */
/* loaded from: classes.dex */
public interface pah extends FileFilter, FilenameFilter, PathMatcher, ozy {
    FileVisitResult a(Path path);
}
