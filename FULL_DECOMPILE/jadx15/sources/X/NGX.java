package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.presence.note.graphql.mutator.GraphQLNotesMutator;
import com.facebook.presence.status.creation.voice.StatusVoiceRecorderViewModel;
import com.meta.metaai.imagine.video.data.ImagineVideoRepository;
import com.meta.metaai.shared.feedback.data.FeedbackRepository;
import com.meta.metaai.shared.feedback.data.MetaAIFeedbackNetworkService;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NGX extends 5zr {
    public final int $t;
    public int A00;
    public Object A01;
    public Object A02;
    public Object A03;
    public Object A04;
    public Object A05;
    public Object A06;
    public final Object A07;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NGX(Object obj, 5Bx r2, int i) {
        super(r2);
        this.$t = i;
        this.A07 = obj;
    }

    public static Object A00(Object obj, NGX ngx) {
        ngx.A06 = obj;
        ngx.A00 |= Integer.MIN_VALUE;
        return ngx.A07;
    }

    public final Object invokeSuspend(Object obj) {
        switch (this.$t) {
            case 0:
                return ((GraphQLNotesMutator) A00(obj, this)).A00(null, null, null, null, null, this);
            case TonePalette.NEUTRAL /* 1 */:
                return StatusVoiceRecorderViewModel.A00((StatusVoiceRecorderViewModel) A00(obj, this), this);
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                return ((ImagineVideoRepository) A00(obj, this)).A03(null, this);
            case 3:
                return FeedbackRepository.A01((FeedbackRepository) A00(obj, this), null, null, null, null, null, null, this);
            default:
                return ((MetaAIFeedbackNetworkService) A00(obj, this)).A00(null, null, null, null, null, null, this);
        }
    }
}
