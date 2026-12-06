package X;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.share.SentShareAttachment;
import com.facebook.messaging.model.share.Share;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.notify.minos.plugins.mutatemessagepushdatahandler.MessengerMinosMutateMessagePushDataHandlerImpl;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.composer.broadcast.transportagnostic.sender.xma.data.SendTamXMAMessageParams;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NOX extends Vuw implements Function1 {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;
    public final String A06;
    public final String A07;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NOX(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, String str, String str2, int i) {
        super(1);
        this.$t = i;
        this.A05 = obj5;
        this.A02 = obj3;
        this.A06 = str;
        this.A07 = str2;
        this.A04 = obj6;
        this.A00 = obj4;
        this.A01 = obj;
        this.A03 = obj2;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) throws 0Up {
        String str;
        switch (this.$t) {
            case 0:
                WJ4 wj4 = (Wu9) obj;
                csz.A0n(wj4);
                if (!18m.A1b((Function0) this.A02)) {
                    ((C1806LFy) this.A04).A00 = null;
                    ((e7w) this.A03).A00();
                    emx emxVar = (emx) this.A00;
                    emxVar.A0L = null;
                    if (!(wj4 instanceof WJ4)) {
                        if (wj4 instanceof WJ6) {
                            str = "INCOMPLETE_TOKEN_RECEIVED";
                        } else {
                            if (!(wj4 instanceof WJ5)) {
                                throw 18k.A1A();
                            }
                            str = "FPAN_RECEIVED";
                        }
                        eky.A06(emxVar, str);
                        elx.A06((dKu) this.A05, emxVar, str);
                    } else {
                        eky.A03(emxVar);
                        EnumC4215MGl enumC4215MGl = (EnumC4215MGl) this.A01;
                        elx.A07(enumC4215MGl, emxVar, elx.A00(enumC4215MGl, wj4), this.A07, this.A06, "src_fallback");
                    }
                } else {
                    eky.A06((emx) this.A00, css.A00(51));
                }
                break;
            case TonePalette.NEUTRAL /* 1 */:
                ThreadKey threadKey = (ThreadKey) obj;
                String strA00 = 7Bq.A00(60);
                csz.A0n(threadKey);
                try {
                    PM8 pm8 = (PM8) 18n.A0Q((Context) this.A00, 149143);
                    FbUserSession fbUserSession = (FbUserSession) this.A01;
                    5qo r3 = new 5qo(pm8.A0K(fbUserSession, threadKey, this.A07));
                    r3.A0b = SentShareAttachment.A00((Bundle) null, (Share) null, (SendTamXMAMessageParams) this.A03);
                    r3.A1r = this.A06;
                    PM1.A07((PM1) this.A05, threadKey, ((9QC) 1DJ.A06(fbUserSession, 149135)).A0L(5GM.A00(strA00), PM1.A01((U8U) this.A04, new Message(r3)), NavigationTrigger.A05(Nc0.A00(160)), strA00), "Story XMA reply", (Function1) this.A02);
                } catch (Throwable th) {
                    0sS.A0H(Nc0.A00(5), "Failed to start Story XMA reply send", th);
                    ((Function1) this.A02).invoke(V9A.A00);
                }
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                String strA0u = ANR.A0u(obj);
                try {
                    fum fumVar = (fum) this.A02;
                    String str2 = this.A06;
                    fumVar.invoke(str2, Vll.A01(strA0u));
                    Xf5.A03((FbUserSession) this.A00, (TbX) this.A05, this.A07, str2, strA0u);
                    4HW.A1R(this.A01);
                } finally {
                    4HW.A1R(this.A04);
                }
                break;
            case 3:
                Number number = (Number) obj;
                FbUserSession fbUserSession2 = (FbUserSession) this.A02;
                String strA0p = number != null ? 18l.A0p(number) : this.A06;
                H9J.A00((Context) this.A01, (0YG) this.A03, fbUserSession2, (HBl) this.A00, (User) this.A04, strA0p, this.A07);
                break;
            case 4:
                long jA04 = 001.A04(obj);
                java.util.Map map = C5271Mkx.A01;
                ThreadKey threadKey2 = (ThreadKey) this.A04;
                map.put(threadKey2, Long.valueOf(jA04));
                View view = (View) this.A05;
                FragmentActivity fragmentActivity = (FragmentActivity) this.A02;
                FbUserSession fbUserSession3 = (FbUserSession) this.A03;
                MigColorScheme migColorScheme = (MigColorScheme) this.A01;
                5Hh r7 = (5Hh) this.A00;
                String str3 = this.A07;
                String str4 = this.A06;
                ((5o8) 1DJ.A06(fbUserSession3, 81953)).A02(fragmentActivity, 18k.A0N(fragmentActivity), 7HZ.A0x, threadKey2, CaQ.A0R, B5K.A0L, (Integer) null, new C6535NLj(view, fragmentActivity, fbUserSession3, threadKey2, migColorScheme, r7, threadKey2.A1R() ? "ONE_TO_ONE" : "GROUP", str3, str4, jA04), L75.A04(39), false);
                break;
            case 5:
                String str5 = (String) obj;
                csz.A0q(str5, 0);
                Context context = (Context) this.A00;
                InterfaceC6707NSb interfaceC6707NSb = (InterfaceC6707NSb) this.A02;
                ThreadKey threadKey3 = (ThreadKey) this.A05;
                String str6 = this.A07;
                String str7 = this.A06;
                MCN mcn = (MCN) this.A01;
                NT8 nt8 = (NT8) this.A03;
                MUO.A00(context, null, (NT7) this.A04, new M9G(interfaceC6707NSb, nt8, new C5175MiF(4Sn.A00(threadKey3), mcn, new C5164Mi3(0.0f, 2047, false, false), null, str7, str6, str5, null, 512015, !threadKey3.A1n(), threadKey3.A1L(), threadKey3.A1I())));
                break;
            case 6:
                byte[] bArr = (byte[]) obj;
                csz.A0q(bArr, 0);
                5b8 r14 = (5b8) this.A02;
                Ncp ncp = (Ncp) this.A03;
                byte[] bArr2 = (byte[]) this.A04;
                String str8 = this.A06;
                MessengerMinosMutateMessagePushDataHandlerImpl messengerMinosMutateMessagePushDataHandlerImpl = (MessengerMinosMutateMessagePushDataHandlerImpl) this.A05;
                Nco.A05(MessengerMinosMutateMessagePushDataHandlerImpl.A00(messengerMinosMutateMessagePushDataHandlerImpl), ncp, r14, str8, Nc0.A00(48), (Function0) null, new Q42(this.A00, ncp, bArr, r14, messengerMinosMutateMessagePushDataHandlerImpl, bArr2, this.A01, this.A07, str8, 0), bArr, bArr2, false);
                break;
            default:
                byte[] bArr3 = (byte[]) obj;
                csz.A0n(bArr3);
                Nco.A05((Q9P) this.A02, (Ncp) this.A00, (5b8) this.A01, this.A07, this.A06, (Function0) this.A04, (Function1) this.A03, bArr3, (byte[]) this.A05, true);
                break;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NOX(Q9P q9p, Ncp ncp, 5b8 r4, String str, Function0 function0, Function1 function1, byte[] bArr) {
        super(1);
        this.$t = 7;
        String strA00 = Nc0.A00(48);
        this.A01 = r4;
        this.A00 = ncp;
        this.A05 = bArr;
        this.A07 = str;
        this.A02 = q9p;
        this.A06 = strA00;
        this.A04 = function0;
        this.A03 = function1;
    }
}
