package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.messaging.aibot.botpicker.ugcbot.immersive.repository.AiBotImmersiveRepository;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
@DebugMetadata(c = "com.facebook.messaging.aibot.botpicker.ugcbot.immersive.repository.AiBotImmersiveRepository", f = "AiBotImmersiveRepository.kt", l = {121, 132}, m = "fetchAiBotPreviewItems", v = TonePalette.NEUTRAL_VARIANT)
public final class NGC extends 5zr {
    public boolean Z$0;
    public boolean Z$1;
    public boolean Z$2;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ AiBotImmersiveRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NGC(AiBotImmersiveRepository aiBotImmersiveRepository, 5Bx r2) {
        super(r2);
        this.this$0 = aiBotImmersiveRepository;
    }

    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.A03(this, false, false);
    }
}
