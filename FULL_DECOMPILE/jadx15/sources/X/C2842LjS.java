package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.fds.FDSListCell;
import java.util.ArrayList;
import java.util.List;
import kotlin.Deprecated;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LjS, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
@Deprecated(message = "Please use FDSToggleListCell instead.")
public final class C2842LjS extends 1NX {
    public int A00;
    public FbUserSession A01;
    public 5nA A02;
    public List A03;

    public 1Jx render(2Gk r47) {
        csz.A0q(r47, 0);
        02y[] r12 = Fv9.A1b();
        20X r36 = 1Rt.A02;
        ArrayList arrayListA0z = 001.A0z();
        List list = this.A03;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            C4309MKg c4309MKg = (C4309MKg) list.get(i);
            boolean zA0q = 002.A0q(i, this.A00);
            FbUserSession fbUserSession = this.A01;
            1PS r14 = r47.A0D;
            2LP r9 = new 2LP((1PS) null, (Function0) null, new NNC(i, 1, r47, this));
            csz.A0q(fbUserSession, 0);
            Integer num = 0Rv.A01;
            CharSequence charSequence = c4309MKg.A01;
            C6610NOh c6610NOhA03 = null;
            C5078Mgb c5078MgbA00 = charSequence != null ? C5078Mgb.A00(charSequence, null, 0Rv.A00) : null;
            CharSequence charSequence2 = c4309MKg.A00;
            C5072MgU c5072MgU = charSequence2 != null ? new C5072MgU(charSequence2, null) : null;
            boolean z = c4309MKg.A02;
            boolean z2 = !z;
            C5596MsS c5596MsS = new C5596MsS();
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            if (!z) {
                c6610NOhA03 = C6610NOh.A03(r9, 117);
            }
            Boolean boolValueOf = Boolean.valueOf(zA0q);
            EnumC4107MCb enumC4107MCb = EnumC4107MCb.A02;
            Integer num2 = 0Rv.A00;
            arrayListA0z.add(new FDSListCell(CallerContext.A08, null, enumC4107MCb, null, c5596MsS, 1js.A2N, null, c5072MgU, c5078MgbA00, null, r14, boolValueOf, num, num2, num2, num2, num2, c6610NOhA03, null, z2));
        }
        return Fv3.A0Y(new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false), (02y[]) null, r12);
    }
}
