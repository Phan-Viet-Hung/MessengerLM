package X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.chatheads.plugins.core.mesetting.ChatHeadsMeSetting;
import com.facebook.prefs.shared.FbSharedPreferences;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.KPr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0064KPr implements InterfaceC0805Kpv {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ 19I A02;
    public final /* synthetic */ InterfaceC0677Knq A03;
    public final /* synthetic */ boolean A04;
    public final /* synthetic */ boolean A05;

    public C0064KPr(Context context, FbUserSession fbUserSession, 19I r3, InterfaceC0677Knq interfaceC0677Knq, boolean z, boolean z2) {
        this.A01 = fbUserSession;
        this.A05 = z;
        this.A00 = context;
        this.A03 = interfaceC0677Knq;
        this.A04 = z2;
        this.A02 = r3;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0034  */
    @Override // X.InterfaceC0805Kpv
    public final void onClick(View view) {
        InterfaceC0677Knq interfaceC0677Knq;
        boolean z;
        190.A03(115174);
        FbUserSession fbUserSession = this.A01;
        K2T.A00(fbUserSession, "ChatHeadMeSetting");
        boolean z2 = this.A05;
        Context context = this.A00;
        if (z2) {
            1Dh r3 = 2Kp.A0E;
            if (((FbSharedPreferences) 195.A02(163914)).BA7(r3, true)) {
                z = ((Jtz) 19I.A0F(this.A02)).A02() ? false : true;
            }
            if (!ChatHeadsMeSetting.A01()) {
                z = false;
            }
            interfaceC0677Knq = this.A03;
            Jtz jtz = (Jtz) 19I.A0F(this.A02);
            if (z) {
                0qG r4 = ANS.A0K();
                Km5 km5 = new Km5(0, fbUserSession, jtz, interfaceC0677Knq);
                HqK hqKA06 = HqK.A06(42);
                csz.A0f(r4);
                JUV juv = new JUV();
                juv.A00 = context;
                juv.A01 = fbUserSession;
                juv.A02 = r4;
                juv.A04 = km5;
                juv.A03 = hqKA06;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                juv.A00();
                return;
            }
            190.A03(114853);
            ChatHeadsMeSetting.A00(fbUserSession, false, true, ChatHeadsMeSetting.A01());
            jtz.A01();
            18l.A1M(((FbSharedPreferences) 195.A02(163914)).edit(), r3, true);
        } else {
            boolean z3 = this.A04;
            interfaceC0677Knq = this.A03;
            Jtz jtz2 = (Jtz) 19I.A0F(this.A02);
            if (!z3) {
                190.A03(114853);
            }
            boolean z4 = !z3;
            ChatHeadsMeSetting.A00(fbUserSession, z3, z4, ChatHeadsMeSetting.A01());
            18l.A1M(18m.A0K().edit(), 2Kp.A0E, z4);
            if (!z3) {
                jtz2.A01();
            }
        }
        interfaceC0677Knq.G4Y();
    }
}
