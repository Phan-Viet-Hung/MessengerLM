package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.messaging.aibot.rpg.ScenesRPGInfoLoader;
import com.facebook.messaging.homebase.customwidget.HomebaseCustomWidgetActionQueue;
import com.facebook.presence.note.graphql.mutator.GraphQLNotesMutator;
import com.facebook.presence.note.mentions.NotesMentionsController;
import com.facebook.presence.status.creation.mentions.StatusMentionMessageSender;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NGW extends 5zr {
    public final int $t;
    public int A00;
    public long A01;
    public Object A02;
    public Object A03;
    public Object A04;
    public Object A05;
    public Object A06;
    public final Object A07;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NGW(Object obj, 5Bx r2, int i) {
        super(r2);
        this.$t = i;
        this.A07 = obj;
    }

    public static Object A00(Object obj, NGW ngw) {
        ngw.A06 = obj;
        ngw.A00 |= Integer.MIN_VALUE;
        return ngw.A07;
    }

    public final Object invokeSuspend(Object obj) {
        switch (this.$t) {
            case 0:
                return ((ScenesRPGInfoLoader) A00(obj, this)).A00((Gqe) null, this, 0L);
            case TonePalette.NEUTRAL /* 1 */:
                return ((HomebaseCustomWidgetActionQueue) A00(obj, this)).A00(null, null, null, this, 0L);
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                return ((GraphQLNotesMutator) A00(obj, this)).A01(null, this, 0L);
            case 3:
                return NotesMentionsController.A01(null, (NotesMentionsController) A00(obj, this), this, 0L);
            default:
                return StatusMentionMessageSender.A01(null, (StatusMentionMessageSender) A00(obj, this), this, 0L);
        }
    }
}
