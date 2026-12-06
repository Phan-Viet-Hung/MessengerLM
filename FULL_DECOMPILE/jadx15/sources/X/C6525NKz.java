package X;

import androidx.savedstate.SavedStateRegistry;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.presence.status.data.model.StatusElementModel;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.NKz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6525NKz extends Vuw implements Function0 {
    public final int $t;
    public final Object A00;
    public final String A01;
    public final boolean A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6525NKz(Object obj, String str, int i, boolean z) {
        super(0);
        this.$t = i;
        this.A02 = z;
        this.A00 = obj;
        this.A01 = str;
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        Function1 function1;
        switch (this.$t) {
            case 0:
                if (this.A02) {
                    SavedStateRegistry savedStateRegistry = (SavedStateRegistry) this.A00;
                    String str = this.A01;
                    csz.A0n(str);
                    savedStateRegistry.A01.A06(str);
                }
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL /* 1 */:
                if (this.A02) {
                    return null;
                }
                String str2 = this.A01;
                if (str2.length() > 0) {
                    return C3617Lvy.A05(Fv3.A06(this.A00), str2);
                }
                return null;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                C3576LvJ c3576LvJ = (C3576LvJ) this.A00;
                FbUserSession fbUserSession = c3576LvJ.A00;
                StatusElementModel.StatusMusicElementModel statusMusicElementModel = c3576LvJ.A03;
                boolean z = this.A02;
                C6516NKq c6516NKq = new C6516NKq(this.A01, c3576LvJ, 9);
                C5326MmW c5326MmW = c3576LvJ.A04;
                csz.A0n(fbUserSession);
                csz.A0o(statusMusicElementModel);
                MMI mmi = new MMI();
                mmi.A02 = fbUserSession;
                mmi.A03 = statusMusicElementModel;
                mmi.A00 = 30000;
                mmi.A0B = c6516NKq;
                mmi.A05 = c5326MmW;
                mmi.A04 = AbstractC1602L6v.A0m();
                mmi.A09 = statusMusicElementModel.A02();
                mmi.A06 = z ? new PlayerOrigin(7tT.A0i, 0SF.A0b("messenger_note_", statusMusicElementModel.A0A)) : PlayerOrigin.A0O;
                mmi.A0A = String.valueOf(statusMusicElementModel.A0F);
                mmi.A01 = (int) statusMusicElementModel.A00;
                mmi.A08 = 18k.A1Y(1B2.A06(), 72342522171633002L) ? statusMusicElementModel.A09 : null;
                3Bf r1 = Dhg.A11(EnumC4096MBq.STOPPED);
                mmi.A0C = r1;
                mmi.A0D = Dhg.A10((5Jf) null, r1);
                mmi.A07 = new M2O(mmi, 3);
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return mmi;
            case 3:
                if (this.A02 || (function1 = ((C3630LwC) this.A00).A0D) == null) {
                    return null;
                }
                function1.invoke(this.A01);
                return null;
            case 4:
                String str3 = this.A01;
                if (str3 != null) {
                    C1746LCy.A09((C1746LCy) this.A00, null, null, str3, null);
                }
                return Unit.INSTANCE;
            default:
                if (this.A02) {
                    return Fv3.A0K(C6563NMl.A03(1G9.A05(new Fai(this.A00, (5Bx) null, 20), AbstractC1603L6w.A0u()), 161));
                }
                C3586LvT.A04.remove(this.A01);
                Fv3.A1X(this.A00);
                return null;
        }
    }
}
