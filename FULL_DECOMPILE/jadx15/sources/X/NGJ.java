package X;

import android.content.Context;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.aibot.botpicker.ugcbot.creation.services.AiBotCreationService;
import com.facebook.messaging.appswitch.msgrtofb.platform.strategy.autologin.FacebookAutoLoginStrategy;
import com.meta.hatch.api.HatchSession;
import com.meta.metaai.imagine.video.data.ImagineVideoRepository;
import com.meta.metaai.imagine.video.model.ImagineVideoGeneration;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NGJ extends 5zr {
    public final int $t;
    public int A00;
    public Object A01;
    public Object A02;
    public Object A03;
    public Object A04;
    public Object A05;
    public Object A06;
    public Object A07;
    public boolean A08;
    public final Object A09;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NGJ(Object obj, 5Bx r2, int i) {
        super(r2);
        this.$t = i;
        this.A09 = obj;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public final Object invokeSuspend(Object obj) throws 0Up {
        String strBdh;
        InterfaceC6932NaN interfaceC6932NaNDcr;
        int i = this.$t;
        this.A03 = obj;
        switch (i) {
            case 0:
                this.A00 |= Integer.MIN_VALUE;
                return ((AiBotCreationService) this.A09).A04((Context) null, (FbUserSession) null, (String) null, (String) null, (String) null, (String) null, (List) null, (02y) null, this, false);
            case TonePalette.NEUTRAL /* 1 */:
                this.A00 |= Integer.MIN_VALUE;
                return ((FacebookAutoLoginStrategy) this.A09).AnX((Context) null, (cI9) null, (QmW) null, this);
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                this.A00 |= Integer.MIN_VALUE;
                return HatchSession.A02((HatchSession) this.A09, this);
            case 3:
                this.A00 |= Integer.MIN_VALUE;
                return ((ImagineVideoRepository) this.A09).A02(null, null, null, null, null, null, null, this, false);
            default:
                int i2 = this.A00 | Integer.MIN_VALUE;
                this.A00 = i2;
                int i3 = i2 - Integer.MIN_VALUE;
                this.A00 = i3;
                if (i3 == 0) {
                    04M.A01(obj);
                    throw 001.A0O("Either prompt or promptPieceIds must be provided");
                }
                if (i3 != 1) {
                    throw 18k.A0i();
                }
                04M.A01(obj);
                afs afsVar = (afs) obj;
                if (afsVar instanceof 8Jm) {
                    NXM nxm = (NXM) HqD.A0n(afsVar);
                    if (nxm != null && (interfaceC6932NaNDcr = nxm.Dcr()) != null) {
                        ImagineVideoGeneration imagineVideoGenerationA01 = AbstractC5191Mib.A01(interfaceC6932NaNDcr);
                        if (interfaceC6932NaNDcr.DBa() && imagineVideoGenerationA01 != null) {
                            return AbstractC1600L6t.A0e(imagineVideoGenerationA01);
                        }
                        strBdh = interfaceC6932NaNDcr.Bdh();
                        if (strBdh == null || QJX.A19(strBdh)) {
                        }
                    }
                    return M4F.A00(strBdh);
                }
                if (!(afsVar instanceof M4F)) {
                    throw 18k.A1A();
                }
                0sS.A0H("ImagineVideoRepository", "Failed to create video project and start video generation", (Throwable) ((M4F) afsVar).A00);
                strBdh = null;
                return M4F.A00(strBdh);
        }
    }
}
