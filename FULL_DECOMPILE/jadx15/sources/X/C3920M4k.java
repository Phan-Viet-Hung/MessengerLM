package X;

import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.meta.foa.cds.CdsBottomSheetDimmingBehaviour;
import com.meta.foa.cds.CdsOpenScreenConfig;
import java.util.Iterator;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.M4k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3920M4k extends AbstractC1702LAs {
    public final C3982M7f A00;
    public final String A01;
    public final /* synthetic */ C3923M4n A02;

    public C3920M4k(C3923M4n c3923M4n, C3982M7f c3982M7f, String str) {
        csz.A0f(str);
        this.A02 = c3923M4n;
        super.A00 = ((N1W) c3923M4n).A01;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c3982M7f;
        this.A01 = str;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        FragmentActivity fragmentActivity;
        csz.A0q(view, 0);
        C3923M4n c3923M4n = this.A02;
        C5309Mm7 c5309Mm7 = c3923M4n.A02;
        if (c5309Mm7 != null) {
            Iterator itA02 = C5309Mm7.A02(InterfaceC7029Nby.class, "get", c5309Mm7);
            while (itA02.hasNext()) {
                java.util.Map.Entry entryA1A = 001.A1A(itA02);
                5wd r0 = Fv3.A15(entryA1A);
                Object value = entryA1A.getValue();
                if (Fv4.A1b(InterfaceC7029Nby.class, r0)) {
                    if (!(value instanceof InterfaceC7029Nby)) {
                        value = null;
                    }
                    InterfaceC7029Nby interfaceC7029Nby = (InterfaceC7029Nby) value;
                    if (interfaceC7029Nby == null || !interfaceC7029Nby.E5C()) {
                        break;
                        break;
                    }
                    return;
                }
            }
        }
        FragmentActivity context = view.getContext();
        if (!(context instanceof FragmentActivity) || (fragmentActivity = context) == null) {
            return;
        }
        if (c5309Mm7 != null) {
            Iterator itA03 = C5309Mm7.A02(Hq8.class, "get", c5309Mm7);
            while (itA03.hasNext() && !Fv9.A1X(Hq8.class, itA03)) {
            }
        }
        csz.A0a(context);
        InterfaceC6707NSb interfaceC6707NSb = c3923M4n.A00;
        C3982M7f c3982M7f = this.A00;
        String str = c3982M7f.A01;
        MGZ mgzA00 = MGZ.A00(c3982M7f.A04);
        String str2 = c3982M7f.A00;
        Object obj = null;
        if (str2 == null || str2.equals(c3982M7f.A02)) {
            str2 = null;
        }
        for (Object obj2 : 18r.A0L(new String[]{str2, this.A01, c3982M7f.A02})) {
            if (!QJX.A19((String) obj2)) {
                obj = obj2;
                break;
            }
        }
        String str3 = (String) obj;
        if (str3 == null) {
            str3 = "";
        }
        String str4 = c3982M7f.A03;
        String str5 = str4.length() != 0 ? str4 : null;
        boolean z = c3982M7f.A07;
        String str6 = c3982M7f.A05;
        C4713MaP c4713MaP = c3923M4n.A01;
        csz.A0f(interfaceC6707NSb);
        csz.A0g(str);
        csz.A0l(str6);
        AoM aoMA00 = AoL.A00(0Rv.A0M);
        aoMA00.A09("entity_type", mgzA00.name());
        AbstractC1602L6v.A1M(aoMA00, c4713MaP, "entity_id", str);
        M9C m9c = new M9C(interfaceC6707NSb, 0Rv.A0N, 48);
        m9c.A00 = interfaceC6707NSb;
        m9c.A03 = str;
        m9c.A02 = mgzA00;
        m9c.A04 = str3;
        m9c.A06 = str5;
        m9c.A08 = z;
        m9c.A05 = str6;
        m9c.A07 = c5309Mm7;
        m9c.A01 = c4713MaP;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        VNK vnk = new VNK(0.9f, false);
        U9o u9o = U9o.A05;
        CdsBottomSheetDimmingBehaviour.FixedAlpha fixedAlpha = new CdsBottomSheetDimmingBehaviour.FixedAlpha();
        fixedAlpha.A00 = 0.5f;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        AbstractC4958MeS.A00(context, fragmentActivity, null, AbstractC5336Mmg.A05(MUT.A00(context, MGY.A39), fixedAlpha, T1o.A0b, new CdsOpenScreenConfig.BottomSheetMargins(0, 0, 0, 0), T0l.A03, T1o.A0d, u9o, vnk, null), null, null, m9c, 18j.A00(1391), true);
    }
}
