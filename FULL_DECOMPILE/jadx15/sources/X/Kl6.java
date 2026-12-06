package X;

import android.content.Context;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.presence.api.model.Note;
import com.facebook.presence.api.model.NoteWithUserInfo;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class Kl6 extends Vuw implements Function0 {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Kl6(int i, Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        super(0);
        this.$t = i;
        this.A03 = obj3;
        this.A02 = obj2;
        this.A04 = obj5;
        this.A00 = obj4;
        this.A01 = obj;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0023  */
    public /* bridge */ /* synthetic */ Object invoke() {
        HqK hqKA01;
        FbUserSession fbUserSession;
        User user;
        1BH r0;
        Function1 function1;
        switch (this.$t) {
            case 0:
                IzI izI = (IzI) this.A04;
                2Vu r3 = (2Vu) this.A02;
                2Vu r4 = (2Vu) this.A00;
                2Vu r5 = (2Vu) this.A01;
                Jsr jsr = (Jsr) this.A03;
                KJ3 kj3 = new KJ3(r3, r4, r5, jsr, izI);
                jsr.A0A.add(kj3);
                String strA0j = 18m.A0j(izI.A02);
                csz.A0n(strA0j);
                Fv4.A1H(r5, jsr.A07.containsKey(strA0j));
                hqKA01 = HqZ.A01(kj3, jsr, 61);
                return new 2ac(hqKA01);
            case TonePalette.NEUTRAL /* 1 */:
                HqA.A1M(this.A03);
                Jwh.A01((Context) this.A01, (IpV) this.A00);
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                Ay6 ay6 = (Ay6) this.A04;
                NoteWithUserInfo noteWithUserInfo = (NoteWithUserInfo) this.A02;
                Note note = noteWithUserInfo.A00;
                User user2 = noteWithUserInfo.A01;
                Ay6.A01((View) this.A03, (FragmentActivity) this.A00, (5KX) this.A01, ay6, note, (C2470Lce) null, user2, true);
                return Unit.INSTANCE;
            case 3:
                UserKey userKey = (UserKey) this.A03;
                if (userKey != null) {
                    ((2Sn) this.A00).A00(Fv3.A06(this.A02), ((Tiv) this.A04).A01, userKey).A03(new KKW(this.A01, 3));
                }
                hqKA01 = HqK.A06(96);
                return new 2ac(hqKA01);
            case 4:
                InterfaceC0778KpT interfaceC0778KpT = (InterfaceC0778KpT) this.A03;
                if (interfaceC0778KpT != null) {
                    interfaceC0778KpT.FEX(false);
                    interfaceC0778KpT.EgT(1BH.A05);
                }
                HCs.A01((FbUserSession) this.A02, 1BH.A05, (User) this.A04);
                InterfaceC0670Knj interfaceC0670Knj = (InterfaceC0670Knj) this.A00;
                if (interfaceC0670Knj != null) {
                    interfaceC0670Knj.EMj(true);
                }
                return Unit.INSTANCE;
            case 5:
                InterfaceC0778KpT interfaceC0778KpT2 = (InterfaceC0778KpT) this.A02;
                if (interfaceC0778KpT2 != null) {
                    interfaceC0778KpT2.EgT(1BH.A05);
                }
                fbUserSession = (FbUserSession) this.A01;
                user = (User) this.A04;
                r0 = 1BH.A05;
                HCs.A01(fbUserSession, r0, user);
                function1 = (Function1) this.A03;
                if (function1 != null) {
                    18l.A1V(false, function1);
                }
                return Unit.INSTANCE;
            case 6:
                InterfaceC0778KpT interfaceC0778KpT3 = (InterfaceC0778KpT) this.A03;
                if (interfaceC0778KpT3 != null) {
                    interfaceC0778KpT3.FEX(false);
                    interfaceC0778KpT3.EgT(1BH.A03);
                }
                HCs.A01((FbUserSession) this.A02, 1BH.A03, (User) this.A04);
                InterfaceC0670Knj interfaceC0670Knj2 = (InterfaceC0670Knj) this.A00;
                if (interfaceC0670Knj2 != null) {
                    interfaceC0670Knj2.EMj(false);
                }
                return Unit.INSTANCE;
            default:
                InterfaceC0778KpT interfaceC0778KpT4 = (InterfaceC0778KpT) this.A02;
                if (interfaceC0778KpT4 != null) {
                    interfaceC0778KpT4.EgT(1BH.A03);
                }
                fbUserSession = (FbUserSession) this.A01;
                user = (User) this.A04;
                r0 = 1BH.A03;
                HCs.A01(fbUserSession, r0, user);
                function1 = (Function1) this.A03;
                if (function1 != null) {
                    18l.A1V(false, function1);
                }
                return Unit.INSTANCE;
        }
    }
}
