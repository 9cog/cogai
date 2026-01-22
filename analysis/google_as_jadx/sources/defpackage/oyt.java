package defpackage;

import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.util.logging.Logger;
/* compiled from: PG */
/* renamed from: oyt  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class oyt {
    public static final Logger a = Logger.getLogger("okio.Okio");

    public static final ozg a(OutputStream outputStream) {
        return new oyv(outputStream, new ozk());
    }

    public static final ozg b(Socket socket) {
        ogo.e(socket, "<this>");
        ozh ozhVar = new ozh(socket);
        OutputStream outputStream = socket.getOutputStream();
        ogo.d(outputStream, "getOutputStream(...)");
        return new oyf(ozhVar, new oyv(outputStream, ozhVar));
    }

    public static final ozi c(InputStream inputStream) {
        ogo.e(inputStream, "<this>");
        return new oys(inputStream, new ozk());
    }

    public static final ozi d(Socket socket) {
        ogo.e(socket, "<this>");
        ozh ozhVar = new ozh(socket);
        InputStream inputStream = socket.getInputStream();
        ogo.d(inputStream, "getInputStream(...)");
        return new oyg(ozhVar, new oys(inputStream, ozhVar));
    }

    public static final boolean e(AssertionError assertionError) {
        String message;
        if (assertionError.getCause() != null && (message = assertionError.getMessage()) != null && ogy.y(message, "getsockname failed")) {
            return true;
        }
        return false;
    }
}
