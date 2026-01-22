package defpackage;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioDeviceInfo;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.AudioTrack;
import java.util.ArrayList;
/* compiled from: PG */
/* renamed from: ixd  reason: default package */
/* loaded from: classes.dex */
public final class ixd implements ixb {
    private static final lob a = lob.m("com/google/android/libraries/micore/telephony/common/audio/voicecall/VoiceCallUplinkAudioTrackFactory");
    private final ico b;

    public ixd(Context context) {
        ico icoVar = new ico(context, (char[]) null);
        if (context.checkCallingOrSelfPermission("android.permission.MODIFY_PHONE_STATE") == 0) {
            this.b = icoVar;
            return;
        }
        throw new SecurityException("android.permission.MODIFY_PHONE_STATE permission is missing");
    }

    private static AudioTrack c(AudioFormat audioFormat, int i) {
        try {
            AudioTrack.Builder audioFormat2 = new AudioTrack.Builder().setBufferSizeInBytes(i).setAudioFormat(audioFormat);
            ((lnz) ((lnz) a.f()).j("com/google/android/libraries/micore/telephony/common/audio/voicecall/VoiceCallUplinkAudioTrackFactory", "createAudioAttributesForUplinkPlayback", 121, "VoiceCallUplinkAudioTrackFactory.java")).s("Creating playback attributes with VC usage");
            return audioFormat2.setAudioAttributes(new AudioAttributes.Builder().setUsage(2).build()).build();
        } catch (UnsupportedOperationException e) {
            throw new iwz(e);
        }
    }

    @Override // defpackage.ixb
    public final ixa a(AudioFormat audioFormat) {
        Object obj;
        AudioDeviceInfo[] devices = ((AudioManager) this.b.a).getDevices(2);
        ArrayList arrayList = new ArrayList();
        int length = devices.length;
        int i = 0;
        int i2 = 0;
        while (true) {
            obj = null;
            if (i2 >= length) {
                break;
            }
            arrayList.add(new ggp(devices[i2], (byte[]) null));
            i2++;
        }
        lgq j = lgq.j(arrayList);
        int size = j.size();
        while (true) {
            if (i >= size) {
                break;
            }
            ggp ggpVar = (ggp) j.get(i);
            i++;
            if (((AudioDeviceInfo) ggpVar.a).getType() == 18) {
                obj = ggpVar.a;
                break;
            }
        }
        if (obj != null) {
            AudioTrack c = c(audioFormat, AudioTrack.getMinBufferSize(audioFormat.getSampleRate(), audioFormat.getChannelMask(), audioFormat.getEncoding()));
            if (c.setPreferredDevice((AudioDeviceInfo) obj)) {
                return new iwv(c);
            }
            c.release();
            throw new iwz("Failed to set telephony device as preferred device");
        }
        throw new iwz("Could not find telephony output device");
    }

    @Override // defpackage.ixb
    public final void b() {
    }
}
