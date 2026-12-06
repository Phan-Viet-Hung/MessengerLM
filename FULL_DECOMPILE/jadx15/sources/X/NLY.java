package X;

import android.os.Handler;
import com.facebook.fury.context.ReqContextTypeResolver;
import com.facebook.presence.note.music.player.NotesMusicGrootComponent;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import java.util.Timer;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NLY extends Vuw implements Function0 {
    public final /* synthetic */ boolean $isLyricEditorScrollingValue;
    public final /* synthetic */ boolean $isSongPausedValue;
    public final /* synthetic */ boolean $isWaveformScrollingValue;
    public final /* synthetic */ 2Vu $shouldRestart;
    public final /* synthetic */ boolean $shouldRestartValue;
    public final /* synthetic */ long $startingTimeMsValue;
    public final /* synthetic */ 2np $timer;
    public final /* synthetic */ TkS this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NLY(2np r2, 2Vu r3, TkS tkS, long j, boolean z, boolean z2, boolean z3, boolean z4) {
        super(0);
        this.$isWaveformScrollingValue = z;
        this.$isSongPausedValue = z2;
        this.$isLyricEditorScrollingValue = z3;
        this.this$0 = tkS;
        this.$timer = r2;
        this.$shouldRestartValue = z4;
        this.$shouldRestart = r3;
        this.$startingTimeMsValue = j;
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        if (this.$isWaveformScrollingValue || this.$isSongPausedValue || this.$isLyricEditorScrollingValue) {
            NotesMusicGrootComponent.Companion.A00(PlayerOrigin.A0i, String.valueOf(this.this$0.A06.A01));
            ((Timer) Fv3.A0u(this.$timer)).cancel();
        } else if (this.$shouldRestartValue) {
            NotesMusicGrootComponent.Companion.A00(PlayerOrigin.A0i, String.valueOf(this.this$0.A06.A01));
            this.$shouldRestart.A01();
        } else {
            195.A02(16420);
            new Handler().post(12T.A01(new NAU(this.this$0, this.$startingTimeMsValue), "DefaultAndroidThreadUtil_postToCurrentHandlerThread", ReqContextTypeResolver.resolveName(000.A00(484))));
            ((Timer) Fv3.A0u(this.$timer)).cancel();
            this.$timer.A03(new Timer());
            ((Timer) Fv3.A0u(this.$timer)).schedule(new C6430NFc(this.$shouldRestart), this.this$0.A00);
        }
        return C1664L9f.A00(this.$timer, this.this$0, 21);
    }
}
