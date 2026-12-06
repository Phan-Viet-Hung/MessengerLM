package X;

import androidx.fragment.app.Fragment;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KlL extends Vuw implements Function1 {
    public final int $t;
    public final int A00;
    public final Object A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KlL(Object obj, int i, int i2) {
        super(1);
        this.$t = i2;
        this.A01 = obj;
        this.A00 = i;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) throws 0S4 {
        switch (this.$t) {
            case 0:
                Throwable th = (Throwable) obj;
                csz.A0n(th);
                ((7Yi) this.A01).A05(this.A00, th);
                break;
            case TonePalette.NEUTRAL /* 1 */:
                JhC jhC = ((IyO) this.A01).A01;
                int i = this.A00;
                J3d j3d = jhC.A00;
                Integer num = j3d.A04;
                if (num == null || i != num.intValue()) {
                    if (j3d.A01 == null) {
                        csz.A0x("shareContactPrivacyControlLogger");
                        throw 0S4.createAndThrow();
                    }
                    FbUserSession fbUserSession = j3d.A00;
                    if (fbUserSession == null) {
                        csz.A0x("fbUserSession");
                        throw 0S4.createAndThrow();
                    }
                    JSA jsa = j3d.A02;
                    if (jsa == null) {
                        csz.A0x("contactCardPreferenceManager");
                        throw 0S4.createAndThrow();
                    }
                    if (!jsa.A06) {
                        2Cp.A00(jsa.A04, HqC.A0s(jsa.A01));
                        jsa.A06 = true;
                    }
                    19I.A0H(jsa.A02);
                    31m r6 = new 31m(7Bs.A0S(fbUserSession));
                    5He r0 = ((MailboxFeature) r6).mMailboxApiHandleMetaProvider.Amp(0);
                    MailboxFutureImpl mailboxFutureImplA03 = 390.A03(r0);
                    MailboxFutureImpl mailboxFutureImplA04 = 390.A03(r0);
                    Fv8.A1P(mailboxFutureImplA03, mailboxFutureImplA04, r0, new C0122KRy(i, 3, r6, mailboxFutureImplA03, mailboxFutureImplA04));
                }
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                java.util.Map map = (java.util.Map) obj;
                csz.A0n(map);
                I1J i1j = (I1J) this.A01;
                int i2 = this.A00;
                boolean zA1T = 001.A1T(((Fragment) i1j).mView);
                if (i2 == i1j.A00 && zA1T) {
                    i1j.A0K = map;
                    i1j.A0L = true;
                    I1J.A08(i1j);
                }
                break;
            case 3:
            case 4:
                boolean zA1V = 001.A1V(obj);
                09m r3 = (09m) this.A01;
                int i3 = zA1V ? this.A00 : 2132037767;
                1cg r1 = BaseMigBottomSheetDialogFragment.A00;
                ((7tO) Fv6.A13(r3, 49334)).A02(new A2j(i3));
                r3.A1O();
                break;
            default:
                IyT iyT = (IyT) this.A01;
                iyT.A01.A00(this.A00, iyT.A06);
                break;
        }
        return Unit.INSTANCE;
    }
}
