package defpackage;

import java.io.IOException;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.util.Objects;
import java.util.logging.Level;
import java.util.logging.Logger;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: ozh  reason: default package */
/* loaded from: classes.dex */
public final class ozh extends oyh {
    private final Socket a;

    public ozh(Socket socket) {
        ogo.e(socket, "socket");
        this.a = socket;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.oyh
    public final void a() {
        try {
            this.a.close();
        } catch (AssertionError e) {
            if (oyt.e(e)) {
                Socket socket = this.a;
                Logger logger = oyt.a;
                Level level = Level.WARNING;
                Objects.toString(socket);
                logger.log(level, "Failed to close timed out socket ".concat(String.valueOf(socket)), (Throwable) e);
                return;
            }
            throw e;
        } catch (Exception e2) {
            Socket socket2 = this.a;
            Logger logger2 = oyt.a;
            Level level2 = Level.WARNING;
            Objects.toString(socket2);
            logger2.log(level2, "Failed to close timed out socket ".concat(String.valueOf(socket2)), (Throwable) e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.oyh
    public final IOException d(IOException iOException) {
        SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
        if (iOException != null) {
            socketTimeoutException.initCause(iOException);
        }
        return socketTimeoutException;
    }
}
