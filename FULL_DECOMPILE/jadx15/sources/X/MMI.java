package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.presence.status.data.model.StatusElementModel;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MMI {
    public int A00;
    public int A01;
    public FbUserSession A02;
    public StatusElementModel.StatusMusicElementModel A03;
    public 2OW A04;
    public C5326MmW A05;
    public PlayerOrigin A06;
    public 9Sz A07;
    public String A08;
    public String A09;
    public String A0A;
    public Function0 A0B;
    public Yoq A0C;
    public Fuk A0D;

    public final void A00() {
        if (this.A0D.getValue() == EnumC4096MBq.STOPPED && this.A03.A0K && this.A09 != null) {
            Dhh.A1I(this.A0C, EnumC4096MBq.LOADING);
        }
    }
}
