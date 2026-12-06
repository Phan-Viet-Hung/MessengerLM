package X;

import android.content.res.Resources;
import android.os.Handler;
import androidx.fragment.app.FragmentActivity;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.aibot.threading.chats.MetaAiThreadingChatsViewModel;
import com.facebook.messaging.communitymessaging.plugins.memberactions.resetcommunitynicknamemenuitem.ResetCommunityNicknameMenuItemImplementation;
import com.facebook.messaging.homebase.repository.HomebaseNuxConsentSync;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.user.model.UserKey;
import java.util.concurrent.Executor;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KlM extends Vuw implements Function1 {
    public final int $t;
    public final Object A00;
    public final String A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KlM(String str, Object obj, int i) {
        super(1);
        this.$t = i;
        this.A01 = str;
        this.A00 = obj;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0148 A[PHI: r12
      0x0148: PHI (r12v4 X.KmT) = (r12v3 X.KmT), (r12v6 X.KmT) binds: [B:31:0x0146, B:28:0x013c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:34:0x0154  */
    /* JADX WARN: Code duplicated, block: B:36:0x015b  */
    /* JADX WARN: Instruction removed from duplicated block: B:34:0x0154, please report this as an issue */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        KmT kmT;
        IrQ irQ;
        boolean z;
        FragmentActivity activity;
        Function1 function1;
        switch (this.$t) {
            case 0:
                String strA0u = ANR.A0u(obj);
                MetaAiThreadingChatsViewModel metaAiThreadingChatsViewModelA0O = HqD.A0O(this.A00);
                String str = this.A01;
                csz.A0n(str);
                MetaAiThreadingChatsViewModel.A02(metaAiThreadingChatsViewModelA0O, "renameFolder", new C0423Keq(str, strA0u, null));
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL /* 1 */:
                kmT = (KmT) obj;
                csz.A0n(kmT);
                if (kmT instanceof IrQ) {
                    irQ = (IrQ) kmT;
                    if (csz.areEqual(irQ.A01, this.A01)) {
                        z = irQ.A00 == this.A00;
                    }
                }
                return Boolean.valueOf(z);
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                kmT = (KmT) obj;
                csz.A0n(kmT);
                if (kmT instanceof IrQ) {
                    irQ = (IrQ) kmT;
                    if (csz.areEqual(irQ.A01, this.A01)) {
                        if (irQ.A00 == this.A00) {
                        }
                    }
                }
                return Boolean.valueOf(z);
            case 3:
                function1 = (Function1) this.A00;
                function1.invoke(this.A01);
                return Unit.INSTANCE;
            case 4:
                function1 = ((IyB) this.A00).A00;
                function1.invoke(this.A01);
                return Unit.INSTANCE;
            case 5:
                190.A03(82008);
                ResetCommunityNicknameMenuItemImplementation resetCommunityNicknameMenuItemImplementation = (ResetCommunityNicknameMenuItemImplementation) this.A00;
                HvU hvUA03 = 7lj.A03(resetCommunityNicknameMenuItemImplementation.A00, resetCommunityNicknameMenuItemImplementation.A08);
                long jA01 = HqF.A0D().A01(resetCommunityNicknameMenuItemImplementation.A06);
                InterfaceC0811Kq1 interfaceC0811Kq1 = resetCommunityNicknameMenuItemImplementation.A0A;
                5v9[] r6 = ResetCommunityNicknameMenuItemImplementation.A0B;
                InterfaceC0811Kq1.A02(interfaceC0811Kq1, r6, 1, jA01);
                JUN jun = (JUN) 19I.A0F(resetCommunityNicknameMenuItemImplementation.A03);
                String str2 = resetCommunityNicknameMenuItemImplementation.A09.A18;
                Long lA0Z = str2 != null ? 18l.A0Z(str2) : null;
                Long lValueOf = Long.valueOf(InterfaceC0811Kq1.A00(resetCommunityNicknameMenuItemImplementation.A0A, r6, 1));
                jun.A02 = lA0Z;
                jun.A01 = lValueOf;
                jun.A03 = 18l.A0f();
                JUN jun2 = (JUN) 19I.A0F(resetCommunityNicknameMenuItemImplementation.A03);
                FbUserSession fbUserSession = resetCommunityNicknameMenuItemImplementation.A02;
                String str3 = this.A01;
                jun2.A00(fbUserSession, str3, "", 1, 2);
                HqB.A0q(resetCommunityNicknameMenuItemImplementation.A00.getResources(), hvUA03, 2132036417);
                Resources resources = resetCommunityNicknameMenuItemImplementation.A00.getResources();
                String strA0v = HqA.A0v(resetCommunityNicknameMenuItemImplementation.A09);
                if (strA0v == null) {
                    strA0v = "";
                }
                hvUA03.A0C(0wV.A00(resources, new String[]{str3, strA0v}, 2132036415));
                hvUA03.A0J(new K6f(str3, resetCommunityNicknameMenuItemImplementation, 4), resetCommunityNicknameMenuItemImplementation.A00.getResources().getString(2132036414));
                hvUA03.A0H(K7U.A00, resetCommunityNicknameMenuItemImplementation.A00.getResources().getString(2132036413));
                Fv4.A12(hvUA03);
                return Unit.INSTANCE;
            case 6:
                ThreadKey threadKey = (ThreadKey) obj;
                csz.A0n(threadKey);
                K1z k1z = (K1z) this.A00;
                J0p j0p = k1z.A07;
                if (j0p != null) {
                    j0p.A09();
                }
                FbUserSession fbUserSession2 = k1z.A05;
                String str4 = this.A01;
                2Ec r7 = HqD.A0J();
                4qS r5 = (4qS) 1DJ.A04(fbUserSession2, 164205);
                7Ft r3 = new 7Ft(r5);
                20L r2 = new 20L(r5);
                B56 b56 = new B56(r5);
                B55 b55 = new B55(r5);
                JQ9 jq9 = new JQ9();
                jq9.A02 = r3;
                jq9.A01 = r2;
                jq9.A00 = b56;
                jq9.A03 = b55;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                58Y r4 = (58Y) 195.A02(98616);
                Executor executorA1B = 7Br.A1B(16433);
                Handler handlerA07 = 001.A07();
                HuN huNA01 = HuN.A01(r4, fbUserSession2, threadKey, 22);
                18m.A19(str4, r7, r5);
                csz.A0j(r4);
                csz.A0k(executorA1B);
                J0p j0p2 = new J0p(r7, threadKey);
                j0p2.A02 = fbUserSession2;
                j0p2.A04 = threadKey;
                j0p2.A08 = str4;
                j0p2.A06 = r5;
                j0p2.A03 = jq9;
                j0p2.A07 = r4;
                j0p2.A09 = executorA1B;
                j0p2.A01 = handlerA07;
                j0p2.A0A = huNA01;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                k1z.A07 = j0p2;
                return j0p2;
            case 7:
                UserKey userKey = (UserKey) obj;
                csz.A0n(userKey);
                AqG aqG = (AqG) this.A00;
                String str5 = userKey.id;
                if (str5 == null) {
                    str5 = "";
                }
                return aqG.A04(str5, this.A01);
            case 8:
                if (!001.A1V(obj)) {
                    ((HomebaseNuxConsentSync) 1DJ.A06(((BCm) this.A00).A02, 115333)).A03(this.A01);
                }
                return Unit.INSTANCE;
            case 9:
                Boolean bool = (Boolean) obj;
                boolean zBooleanValue = bool.booleanValue();
                I0e.A08.put(this.A01, bool);
                I0e i0e = (I0e) this.A00;
                if (i0e.isAdded() && (activity = i0e.getActivity()) != null) {
                    activity.runOnUiThread(new RunnableC0343Kaq(i0e, zBooleanValue));
                }
                return Unit.INSTANCE;
            default:
                ((3ET) this.A00).A0C(this.A01);
                return Unit.INSTANCE;
        }
    }
}
