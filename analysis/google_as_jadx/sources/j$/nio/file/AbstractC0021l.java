package j$.nio.file;

import java.net.URI;
import java.security.AccessController;
import java.security.PrivilegedAction;
/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: j$.nio.file.l  reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC0021l {
    static final AbstractC0019j a = ((j$.nio.file.spi.d) AccessController.doPrivileged((PrivilegedAction<Object>) new Object())).j(URI.create("file:///"));
}
