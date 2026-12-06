package X;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KlO extends Vuw implements Function1 {
    public final /* synthetic */ String $pageId;
    public final /* synthetic */ int $source = 4;
    public final /* synthetic */ long $threadId;
    public final /* synthetic */ int $type;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KlO(int i, String str, long j) {
        super(1);
        this.$type = i;
        this.$pageId = str;
        this.$threadId = j;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        0dB r5 = (0dB) obj;
        Hws hws = new Hws();
        int i = this.$source;
        if (i != Integer.MIN_VALUE) {
            Fv4.A14(hws, "source", i);
        } else {
            hws.A07("source", (String) null);
        }
        int i2 = this.$type;
        if (i2 != Integer.MIN_VALUE) {
            Fv4.A14(hws, "type", i2);
        } else {
            hws.A07("type", (String) null);
        }
        r5.A0C(hws, "action");
        r5.A0F("page_id", this.$pageId);
        r5.A0F("thread_id", String.valueOf(this.$threadId));
        return r5;
    }
}
