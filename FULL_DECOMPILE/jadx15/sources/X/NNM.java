package X;

import com.facebook.messaging.groups.invitelink.join.model.GroupInviteLinkData;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NNM extends Vuw implements Function1 {
    public final int $t;
    public final float A00;
    public final float A01;
    public final float A02;
    public final Object A03;
    public final Object A04;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NNM(Object obj, Object obj2, float f, float f2, float f3, int i) {
        super(1);
        this.$t = i;
        this.A04 = obj2;
        this.A03 = obj;
        this.A00 = f;
        this.A01 = f2;
        this.A02 = f3;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        if (this.$t == 0) {
            65P r7 = (65P) obj;
            20X r9 = Fv3.A0S(r7, 0);
            1Rt r21 = 2H1.A0l(r9, Fv8.A0n(), 1S9.A07(2QH.A07));
            IzW izW = (IzW) this.A04;
            1zx r10 = (1zx) this.A03;
            float f = this.A00;
            float f2 = this.A01;
            float f3 = this.A02;
            1Rz r4 = Fv3.A0a();
            MigColorScheme migColorScheme = izW.A03;
            csz.A0a(izW.A02.A0E);
            r4.A00(IzW.A08(r10, r7, izW, migColorScheme));
            MigColorScheme migColorScheme2 = izW.A03;
            GroupInviteLinkData groupInviteLinkData = izW.A02;
            r4.A00(IzW.A03(groupInviteLinkData.A03, r10, r7, migColorScheme2, 140.0f - f, 56.0f - f2));
            String str = groupInviteLinkData.A0G;
            csz.A0a(str);
            r4.A00(IzW.A0C(migColorScheme2, str, 24.0f - f3));
            r4.A00(IzW.A0B(r7, migColorScheme2, groupInviteLinkData.A00));
            r4.A00(IzW.A05(migColorScheme2, groupInviteLinkData.A08));
            r4.A00(IzW.A04(r7, migColorScheme2, groupInviteLinkData.A02));
            r4.A00(new 2IP(2QL.A0Q(r9, (1S9) null, 7Bs.A0d(), (Float) null, (Float) null), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, Fv3.A0a().A00, false));
            return new 2IP(r21, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, Fv3.A10(IzW.A06(migColorScheme2, groupInviteLinkData.A0C), r4), false);
        }
        eif eifVar = (eif) obj;
        csz.A0n(eifVar);
        eif eifVar2 = (eif) this.A03;
        long jA03 = eifVar2.A03();
        float f4 = this.A01;
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(f4);
        65P r6 = (65P) this.A04;
        1PW r5 = r6.Ctt();
        csz.A0o(r5);
        eif.A01(eifVar, new dMc(AbstractC5346Mmq.A06(r6, MGY.A1f, null)), new dMh(jA03, (2J6.A00(r5, jDoubleToRawLongBits) + r6.Fzs(2J6.A0E())) / 2.0f), 3);
        long jA04 = eifVar2.A03();
        float f5 = this.A02;
        long jDoubleToRawLongBits2 = Double.doubleToRawLongBits(f4 - f5);
        1PW r2 = r6.Ctt();
        csz.A0q(r2, 1);
        dMg dmgA00 = eAj.A00(2J6.A00(r2, jDoubleToRawLongBits2) / 2.0f, 0.0f, 360.0f, jA04);
        long jDoubleToRawLongBits3 = Double.doubleToRawLongBits(f5);
        eif.A00(eifVar, new dMc(AbstractC5346Mmq.A06(r6, MGY.A1j, null)), dmgA00, r6.Fzs(jDoubleToRawLongBits3), 1);
        long jA05 = eifVar2.A03();
        1PW r11 = r6.Ctt();
        csz.A0o(r11);
        eif.A00(eifVar, new dMc(AbstractC5346Mmq.A06(r6, MGY.A3V, null)), eAj.A00(2J6.A00(r11, jDoubleToRawLongBits2) / 2.0f, -90.0f, this.A00, jA05), r6.Fzs(jDoubleToRawLongBits3), 1);
        return Unit.INSTANCE;
    }
}
