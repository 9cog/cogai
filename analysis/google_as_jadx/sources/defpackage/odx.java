package defpackage;

import java.io.Externalizable;
import java.io.InvalidObjectException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.util.Map;
/* compiled from: PG */
/* renamed from: odx  reason: default package */
/* loaded from: classes.dex */
final class odx implements Externalizable {
    private static final long serialVersionUID = 0;
    private Map a;

    public odx(Map map) {
        this.a = map;
    }

    private final Object readResolve() {
        return this.a;
    }

    @Override // java.io.Externalizable
    public final void readExternal(ObjectInput objectInput) {
        ogo.e(objectInput, "input");
        byte readByte = objectInput.readByte();
        if (readByte == 0) {
            int readInt = objectInput.readInt();
            if (readInt >= 0) {
                odt odtVar = new odt(readInt);
                for (int i = 0; i < readInt; i++) {
                    odtVar.put(objectInput.readObject(), objectInput.readObject());
                }
                this.a = odtVar.e();
                return;
            }
            throw new InvalidObjectException(a.ar(readInt, "Illegal size value: ", "."));
        }
        throw new InvalidObjectException(a.ak(readByte, "Unsupported flags value: "));
    }

    @Override // java.io.Externalizable
    public final void writeExternal(ObjectOutput objectOutput) {
        ogo.e(objectOutput, "output");
        objectOutput.writeByte(0);
        objectOutput.writeInt(this.a.size());
        for (Map.Entry entry : this.a.entrySet()) {
            objectOutput.writeObject(entry.getKey());
            objectOutput.writeObject(entry.getValue());
        }
    }

    public odx() {
        this(odd.a);
    }
}
