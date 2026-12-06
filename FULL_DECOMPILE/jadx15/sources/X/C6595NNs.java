package X;

import java.util.Collections;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.NNs, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6595NNs extends Vuw implements Function1 {
    public final /* synthetic */ Long $activityId;
    public final /* synthetic */ String $activityName;
    public final /* synthetic */ String $botCapability;
    public final /* synthetic */ 7HZ $entryPoint;
    public final /* synthetic */ String $eventName;
    public final /* synthetic */ java.util.Map $extraData;
    public final /* synthetic */ Long $personaId;
    public final /* synthetic */ int $screenType;
    public final /* synthetic */ String $sessionId;
    public final /* synthetic */ String $tracePolicy = null;
    public final /* synthetic */ C5313MmG this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6595NNs(7HZ r2, C5313MmG c5313MmG, Long l, Long l2, String str, String str2, String str3, String str4, java.util.Map map, int i) {
        super(1);
        this.$eventName = str;
        this.this$0 = c5313MmG;
        this.$personaId = l;
        this.$activityId = l2;
        this.$activityName = str2;
        this.$sessionId = str3;
        this.$entryPoint = r2;
        this.$screenType = i;
        this.$extraData = map;
        this.$botCapability = str4;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        02y r0;
        2Or r4 = (2Or) obj;
        Fv3.A1K(r4, this.$eventName);
        r4.A0F("immersive_mode", (String) 18k.A0q(this.this$0.A01));
        r4.A0E("persona_id", this.$personaId);
        r4.A0E("activity_id", this.$activityId);
        r4.A0F(000.A00(65), this.$activityName);
        r4.A0F("session_id", this.$sessionId);
        r4.A0F("trace_policy", this.$tracePolicy);
        r4.A0B(this.$entryPoint, "entrypoint");
        r4.A0F("session_id", this.$sessionId);
        int i = this.$screenType;
        if (i != Integer.MIN_VALUE) {
            ((0dB) r4).A00.A8A("screentype", Integer.valueOf(i));
        } else {
            r4.A0F("screentype", (String) null);
        }
        java.util.Map map = this.$extraData;
        String str = this.$botCapability;
        r4.A0J(4NS.A0B(map, 4NS.A0E((str == null || (r0 = 02y.A00("bot_capability", str)) == null) ? QJZ.A00 : Collections.singleton(r0))));
        return r4;
    }
}
