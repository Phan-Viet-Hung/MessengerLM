package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.homebase.HomebaseDashboardViewModel;
import com.facebook.messaging.quicksnap.creation.audiencedial.audience.datasource.MsgrQuicksnapAudienceOptionLoader;
import com.facebook.presence.note.settings.ui.NotesSettingsCreationController;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NGG extends 5zr {
    public final int $t;
    public int A00;
    public int A01;
    public Object A02;
    public Object A03;
    public Object A04;
    public Object A05;
    public boolean A06;
    public final Object A07;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NGG(Object obj, 5Bx r2, int i) {
        super(r2);
        this.$t = i;
        this.A07 = obj;
    }

    public final Object invokeSuspend(Object obj) {
        int i = this.$t;
        this.A05 = obj;
        this.A01 |= Integer.MIN_VALUE;
        switch (i) {
            case 0:
                return HomebaseDashboardViewModel.A08((HomebaseDashboardViewModel) this.A07, this, false);
            case TonePalette.NEUTRAL /* 1 */:
                Object objA05 = MsgrQuicksnapAudienceOptionLoader.A05((FbUserSession) null, (MsgrQuicksnapAudienceOptionLoader) this.A07, (String) null, (String) null, this, 0, false);
                return objA05 == 1HI.A02 ? objA05 : new 04J(objA05);
            default:
                return NotesSettingsCreationController.A02(null, (NotesSettingsCreationController) this.A07, this, 0, false);
        }
    }
}
