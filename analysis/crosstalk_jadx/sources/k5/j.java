package k5;

import java.io.IOException;
import java.io.StringWriter;
/* loaded from: classes.dex */
public abstract class j {
    public g g() {
        if (s()) {
            return (g) this;
        }
        throw new IllegalStateException("Not a JSON Array: " + this);
    }

    public m m() {
        if (v()) {
            return (m) this;
        }
        throw new IllegalStateException("Not a JSON Object: " + this);
    }

    public o o() {
        if (w()) {
            return (o) this;
        }
        throw new IllegalStateException("Not a JSON Primitive: " + this);
    }

    public boolean s() {
        return this instanceof g;
    }

    public String toString() {
        try {
            StringWriter stringWriter = new StringWriter();
            s5.c cVar = new s5.c(stringWriter);
            cVar.J(true);
            m5.m.b(this, cVar);
            return stringWriter.toString();
        } catch (IOException e10) {
            throw new AssertionError(e10);
        }
    }

    public boolean u() {
        return this instanceof l;
    }

    public boolean v() {
        return this instanceof m;
    }

    public boolean w() {
        return this instanceof o;
    }
}
