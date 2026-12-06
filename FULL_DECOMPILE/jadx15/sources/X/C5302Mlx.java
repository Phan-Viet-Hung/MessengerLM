package X;

import android.os.SystemClock;
import com.facebook.rsys.appdrivenaudio.gen.AppDrivenAudioDevice;
import com.facebook.rsys.appdrivenaudio.gen.AppDrivenAudioTransport;
import com.facebook.rsys.appdrivenaudio.gen.AudioStateManagerListener;
import java.util.LinkedHashMap;
import java.util.concurrent.ExecutorService;

/* JADX INFO: renamed from: X.Mlx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5302Mlx {
    public static final Object A0C = 001.A0V();
    public static volatile C5302Mlx A0D;
    public int A00;
    public long A01;
    public long A02;
    public AppDrivenAudioDevice A03;
    public ExecutorService A04;
    public 5zU A05;
    public 3CM A06;
    public 5xu A07;
    public CiX A08;
    public volatile long A09;
    public volatile AppDrivenAudioTransport A0A;
    public volatile String A0B;

    public static final void A00(C5302Mlx c5302Mlx) {
        4de.A01("AndroidAudioStateManager", "startRecordingInternal::begin");
        c5302Mlx.A03.startRecording();
        4de.A01("AndroidAudioStateManager", "startRecordingInternal::end");
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void A01(C5302Mlx c5302Mlx, C2490Lcy c2490Lcy, AudioStateManagerListener audioStateManagerListener, CiX ciX, String str, boolean z) {
        4de.A01("AndroidAudioStateManager", "setupAudioStateForRtcInternal::begin");
        long jNanoTime = System.nanoTime();
        long j = c5302Mlx.A00;
        c5302Mlx.A01 = jNanoTime / j;
        c5302Mlx.A0B = str;
        c5302Mlx.A08 = ciX;
        if (ciX != null) {
            ciX.A01(z);
        }
        AppDrivenAudioDevice appDrivenAudioDevice = c5302Mlx.A03;
        appDrivenAudioDevice.setListener(audioStateManagerListener);
        LinkedHashMap linkedHashMapA13 = 18k.A13();
        String str2 = c2490Lcy.A07;
        if (str2 != null && str2.length() > 0) {
            linkedHashMapA13.put("startEarconFilePath", str2);
        }
        String str3 = c2490Lcy.A06;
        if (str3 != null && str3.length() > 0) {
            linkedHashMapA13.put("endEarconFilePath", str3);
        }
        LinkedHashMap linkedHashMapA14 = 18k.A13();
        Integer num = c2490Lcy.A03;
        if (num != null) {
            linkedHashMapA14.put("androidAudioSource", num);
        }
        Integer num2 = c2490Lcy.A04;
        if (num2 != null) {
            linkedHashMapA14.put("androidPlayoutStreamType", num2);
        }
        Integer num3 = c2490Lcy.A05;
        if (num3 != null && num3.intValue() > 0) {
            linkedHashMapA14.put("playoutBufferSamples", num3);
        }
        appDrivenAudioDevice.setup(linkedHashMapA13, linkedHashMapA14, 4NS.A0M(new 02y[]{02y.A00("preBufferingEnabled", Boolean.valueOf(c2490Lcy.A0C)), 02y.A00("ARCv2OnAsmQueueEnabled", Boolean.valueOf(c2490Lcy.A08)), 02y.A00("useMediaStreamForPlayout", Boolean.valueOf(c2490Lcy.A0E)), 02y.A00("useMarvinAudio", Boolean.valueOf(c2490Lcy.A0D)), 02y.A00("deferRtcAudioAtStart", Boolean.valueOf(c2490Lcy.A09)), 02y.A00("deferStartEarcon", Boolean.valueOf(c2490Lcy.A0A)), 02y.A00("recordingFeederDisabled", false)}));
        if (c2490Lcy.A0B) {
            appDrivenAudioDevice.enableBuiltInNs(false);
        }
        Boolean bool = c2490Lcy.A00;
        if (bool != null) {
            appDrivenAudioDevice.enableBuiltInAec(bool.booleanValue());
        }
        Boolean bool2 = c2490Lcy.A01;
        if (bool2 != null) {
            appDrivenAudioDevice.enableBuiltInAgc(bool2.booleanValue());
        }
        Boolean bool3 = c2490Lcy.A02;
        if (bool3 != null) {
            appDrivenAudioDevice.enableBuiltInNs(bool3.booleanValue());
        }
        c5302Mlx.A02 = System.nanoTime() / j;
        4de.A01("AndroidAudioStateManager", "setupAudioStateForRtcInternal::end");
    }

    public static final void A02(C5302Mlx c5302Mlx, String str, boolean z) {
        4de.A01("AndroidAudioStateManager", 0SF.A1V("teardownAudioStateForRtcInternal::begin, playEndEarcon=", z));
        if (csz.areEqual(str, c5302Mlx.A0B)) {
            c5302Mlx.A03.reset(z);
            CiX ciX = c5302Mlx.A08;
            if (ciX != null) {
                boolean zA1W = 001.A1W(ciX.A00.A0N(), 8pM.A02);
                ciX.A00();
                ciX.A00.A0Q();
                if (zA1W) {
                    c5302Mlx.A09 = SystemClock.elapsedRealtime();
                }
            }
            c5302Mlx.A08 = null;
            c5302Mlx.A0A = null;
            c5302Mlx.A01 = 0L;
            c5302Mlx.A02 = 0L;
            c5302Mlx.A0B = null;
            4de.A01("AndroidAudioStateManager", "teardownAudioStateForRtcInternal::end");
        }
    }

    public static final boolean A03(C5302Mlx c5302Mlx, String str) {
        if (c5302Mlx.A0B == null) {
            return true;
        }
        4de.A00.A05("AndroidAudioStateManager", 0SF.A0y("setupAudioStateForRtc called more than once without a corresponding shutdown. Current localCallId: ", c5302Mlx.A0B, ", new localCallId: ", str), (Throwable) null);
        if (csz.areEqual(c5302Mlx.A0B, str)) {
            return false;
        }
        String str2 = c5302Mlx.A0B;
        if (str2 == null) {
            return true;
        }
        A02(c5302Mlx, str2, false);
        return true;
    }
}
