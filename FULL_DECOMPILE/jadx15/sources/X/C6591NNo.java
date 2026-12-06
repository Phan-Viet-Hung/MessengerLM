package X;

import android.content.Context;
import com.meta.metaai.shared.litho.ui.coreux.imagine.SharedVideoActionHandler;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.NNo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6591NNo extends Vuw implements Function1 {
    public final /* synthetic */ 2np $inlinePositionMs;
    public final /* synthetic */ C4713MaP $loggingInfo;
    public final /* synthetic */ String $mimeType;
    public final /* synthetic */ String $playbackUrl;
    public final /* synthetic */ boolean $shouldForwardPlaybackFallback;
    public final /* synthetic */ 2Gk $this_render;
    public final /* synthetic */ String $thumbnailUri;
    public final /* synthetic */ InterfaceC7026Nbv $videoActionHandler;
    public final /* synthetic */ String $videoId;
    public final /* synthetic */ C3334LrO this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6591NNo(2Gk r2, 2np r3, C4713MaP c4713MaP, InterfaceC7026Nbv interfaceC7026Nbv, C3334LrO c3334LrO, String str, String str2, String str3, String str4, boolean z) {
        super(1);
        this.this$0 = c3334LrO;
        this.$loggingInfo = c4713MaP;
        this.$videoActionHandler = interfaceC7026Nbv;
        this.$this_render = r2;
        this.$playbackUrl = str;
        this.$videoId = str2;
        this.$mimeType = str3;
        this.$thumbnailUri = str4;
        this.$inlinePositionMs = r3;
        this.$shouldForwardPlaybackFallback = z;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        1R7 r2 = Fv3.A0L(obj);
        AoM aoMA00 = AoL.A00(0Rv.A1G);
        1Rt r0 = C3334LrO.A04;
        AbstractC4953MeN.A00(aoMA00, 0);
        aoMA00.A05(this.$loggingInfo);
        aoMA00.A03();
        SharedVideoActionHandler sharedVideoActionHandler = this.$videoActionHandler;
        Context context = this.$this_render.A0D.A0B;
        String str = this.$playbackUrl;
        String str2 = this.$videoId;
        String str3 = this.$mimeType;
        MQ1 mq1 = this.this$0.A02.A01;
        int i = (int) mq1.A01;
        int i2 = (int) mq1.A00;
        Integer num = mq1.A03;
        long jIntValue = num != null ? num.intValue() : 0L;
        r2.A00();
        long jA04 = 001.A04(Fv3.A0u(this.$inlinePositionMs));
        SharedVideoActionHandler sharedVideoActionHandler2 = sharedVideoActionHandler;
        18n.A1B(context, str, str2, str3);
        1G9.A06(sharedVideoActionHandler2.A03, new SharedVideoActionHandler.playVideoFromUrl.1(context, sharedVideoActionHandler2, str, str3, str2, (5Bx) null, i, i2, jIntValue, jA04), sharedVideoActionHandler2.A05);
        return Unit.INSTANCE;
    }
}
