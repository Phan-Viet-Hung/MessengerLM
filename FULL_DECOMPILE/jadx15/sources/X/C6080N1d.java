package X;

import android.content.Context;
import android.view.ViewOutlineProvider;
import java.util.Iterator;
import java.util.List;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.N1d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6080N1d implements InterfaceC6750NTu {
    public InterfaceC6707NSb A00;
    public C6403NEb A01;

    @Override // X.InterfaceC6750NTu
    public /* synthetic */ long C0p() {
        return ANS.A07();
    }

    @Override // X.InterfaceC6750NTu
    public /* synthetic */ long C0z(C5307Mm5 c5307Mm5) {
        return ANS.A07();
    }

    @Override // X.InterfaceC6750NTu
    public /* synthetic */ 1Jx Din(65P r2, Integer num, long j, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        return null;
    }

    @Override // X.InterfaceC6750NTu
    public C4777MbU FZB(Context context, List list, C5309Mm7 c5309Mm7, NTK ntk, int i, boolean z) {
        List list2;
        1Jx c3613Lvu;
        csz.A0q(context, 0);
        csz.A0g(c5309Mm7);
        InterfaceC6732NTa interfaceC6732NTa = ((C5307Mm5) list.get(i)).A00;
        if (!(interfaceC6732NTa instanceof N69)) {
            if (interfaceC6732NTa instanceof C6178N5i) {
                list2 = ((C6178N5i) interfaceC6732NTa).A04;
            }
            return iOO.A00(context, list, c5309Mm7, ntk, i);
        }
        list2 = ((N69) interfaceC6732NTa).A02;
        if (list2 != null && !list2.isEmpty()) {
            Iterator itA0i = Fv9.A0i(InterfaceC7010Nbf.class, c5309Mm7);
            while (itA0i.hasNext() && !Fv9.A1X(InterfaceC7010Nbf.class, itA0i)) {
            }
            List listA01 = AbstractC5260Mkm.A01(list2);
            L89 l89 = new L89(context, this);
            NPS npsA02 = AbstractC5260Mkm.A02(this.A00);
            C6403NEb c6403NEb = this.A01;
            if (c6403NEb.A19) {
                java.util.Map map = c6403NEb.A0V;
                ViewOutlineProvider viewOutlineProvider = C3550Lut.A08;
                Integer num = 0Rv.A07;
                20X r0 = 1Rt.A02;
                csz.A0i(map);
                c3613Lvu = new C3550Lut();
                c3613Lvu.A04 = listA01;
                c3613Lvu.A06 = l89;
                c3613Lvu.A01 = null;
                c3613Lvu.A02 = null;
                c3613Lvu.A03 = num;
                c3613Lvu.A05 = map;
                c3613Lvu.A07 = npsA02;
                c3613Lvu.A00 = r0;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
            } else {
                1Y8.A0C();
                c3613Lvu = new C3613Lvu(1Rt.A02, null, null, new C5167Mi6(false, false, true, true, true, true, true, false, true, false, true, false, false, false, false, true, false, false), listA01, c6403NEb.A0V, l89, npsA02);
            }
            return new C4777MbU(c3613Lvu, 1, false);
        }
        return iOO.A00(context, list, c5309Mm7, ntk, i);
    }
}
