package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.messaging.msys.thread.xma.statusreply.ctahandler.StatusReplyClickHandlerKt;
import com.facebook.messaging.wellbeing.unknowncontact.messagerequests.mrlimit.common.repo.VerifyReachabilityBannerEligibleRepository;
import com.facebook.presence.note.ui.consumption.common.NotesFeedbackFetcher;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KeE extends 5zr {
    public final int $t;
    public int A00;
    public long A01;
    public Object A02;
    public Object A03;
    public Object A04;
    public Object A05;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KeE(5Bx r2) {
        super(r2);
        this.$t = 0;
    }

    public final Object invokeSuspend(Object obj) {
        switch (this.$t) {
            case 0:
                this.A05 = obj;
                this.A00 |= Integer.MIN_VALUE;
                return StatusReplyClickHandlerKt.A00((0qG) null, this, (Function0) null, (Function0) null, (Function1) null, (Function1) null, 0L);
            case TonePalette.NEUTRAL /* 1 */:
                this.A04 = obj;
                this.A00 |= Integer.MIN_VALUE;
                return ((VerifyReachabilityBannerEligibleRepository) this.A05).A00((2TO) null, this, 0L);
            default:
                this.A04 = obj;
                this.A00 |= Integer.MIN_VALUE;
                return ((NotesFeedbackFetcher) this.A05).A01(this, 0L);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KeE(Object obj, 5Bx r2, int i) {
        super(r2);
        this.$t = i;
        this.A05 = obj;
    }
}
