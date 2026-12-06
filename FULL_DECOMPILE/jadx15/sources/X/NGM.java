package X;

import android.content.Context;
import app.hushmessenger.extension.TonePalette;
import com.facebook.presence.note.mentions.NotesMentionsController;
import com.facebook.presence.status.creation.mentions.StatusMentionMessageSender;
import com.meta.hatch.ui.chat.richmedia.MermaidSvgRenderer;
import com.meta.hatch.ui.settings.permissions.HatchPermissionsSettingsRepository;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NGM extends 5zr {
    public final int $t;
    public int A00;
    public long A01;
    public Object A02;
    public Object A03;
    public Object A04;
    public Object A05;
    public Object A06;
    public Object A07;
    public Object A08;
    public Object A09;
    public Object A0A;
    public final Object A0B;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NGM(Object obj, 5Bx r2, int i) {
        super(r2);
        this.$t = i;
        this.A0B = obj;
    }

    public final Object invokeSuspend(Object obj) {
        int i = this.$t;
        this.A0A = obj;
        this.A00 |= Integer.MIN_VALUE;
        switch (i) {
            case 0:
                return NotesMentionsController.A00(null, (NotesMentionsController) this.A0B, null, null, this);
            case TonePalette.NEUTRAL /* 1 */:
                return StatusMentionMessageSender.A00(null, null, (StatusMentionMessageSender) this.A0B, null, this);
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                return ((MermaidSvgRenderer) this.A0B).A03((Context) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (List) null, this);
            default:
                return ((HatchPermissionsSettingsRepository) this.A0B).A05((EIV) null, (EIV) null, this);
        }
    }
}
