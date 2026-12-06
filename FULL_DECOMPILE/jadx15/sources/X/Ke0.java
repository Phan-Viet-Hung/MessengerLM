package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.messaging.wellbeing.harmfulcontent.advancedsafebrowsing.sync.AdvancedSafeBrowsingTeeHandshakeHandler;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
@DebugMetadata(c = "com.facebook.messaging.wellbeing.harmfulcontent.advancedsafebrowsing.sync.AdvancedSafeBrowsingTeeHandshakeHandler", f = "AdvancedSafeBrowsingTeeHandshakeHandler.kt", l = {124}, m = "fetchTeePublicKey", v = TonePalette.NEUTRAL_VARIANT)
public final class Ke0 extends 5zr {
    public int I$0;
    public long J$0;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public Object L$5;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ AdvancedSafeBrowsingTeeHandshakeHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Ke0(AdvancedSafeBrowsingTeeHandshakeHandler advancedSafeBrowsingTeeHandshakeHandler, 5Bx r2) {
        super(r2);
        this.this$0 = advancedSafeBrowsingTeeHandshakeHandler;
    }

    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return AdvancedSafeBrowsingTeeHandshakeHandler.A00(this.this$0, (J6C) null, (Number) null, this, (fum) null);
    }
}
