package X;

import android.content.Context;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.aibot.botpicker.ugcbot.immersive.services.AiBotImmersivePreviewFetchService;
import com.facebook.messaging.aibot.botpicker.ugcbot.immersive.services.AiBotImmersivePreviewFetchService$loadAiBotsCoRanked$1;
import com.meta.hatch.ui.settings.permissions.HatchPermissionsSettingsRepository;
import com.meta.metaai.writewithai.creation.impl.data.WriteSuggestionsRepository;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NGL extends 5zr {
    public final int $t;
    public int A00;
    public Object A01;
    public Object A02;
    public Object A03;
    public Object A04;
    public Object A05;
    public Object A06;
    public Object A07;
    public Object A08;
    public Object A09;
    public final Object A0A;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NGL(Object obj, 5Bx r2, int i) {
        super(r2);
        this.$t = i;
        this.A0A = obj;
    }

    public final Object invokeSuspend(Object obj) {
        int i = this.$t;
        this.A03 = obj;
        this.A00 |= Integer.MIN_VALUE;
        switch (i) {
            case 0:
                return ((AiBotImmersivePreviewFetchService$loadAiBotsCoRanked$1.1) this.A0A).emit(new 04J((Object) null), this);
            case TonePalette.NEUTRAL /* 1 */:
                return ((AiBotImmersivePreviewFetchService) this.A0A).A09((Context) null, (FbUserSession) null, (String) null, this);
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                return ((HatchPermissionsSettingsRepository) this.A0A).A07((String) null, (String) null, this);
            default:
                return WriteSuggestionsRepository.A01((WriteSuggestionsRepository) this.A0A, this);
        }
    }
}
