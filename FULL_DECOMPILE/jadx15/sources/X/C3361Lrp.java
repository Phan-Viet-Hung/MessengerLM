package X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.model.GraphQLTextWithEntities;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lrp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3361Lrp extends 1NX {
    public static final ArrayList A05 = 001.A11(7Bs.A11("UNSUPPORTED_GAME_TAKEN_DOWN", "UNSUPPORTED_GENERIC"));
    public View.OnClickListener A00;
    public View.OnClickListener A01;
    public FbUserSession A02;
    public MigColorScheme A03;
    public eUU A04;

    public 1Jx render(2Gk r32) {
        1Rt r21;
        2JS r25;
        csz.A0q(r32, 0);
        1PS r4 = r32.A0D;
        Context context = r4.A0B;
        csz.A0o(context);
        Object objOrNull = 1FV.A00(context, 489).orNull();
        1FV.A00(context, 16783).orNull();
        if (objOrNull == null) {
            return null;
        }
        ArrayList arrayList = A05;
        eUU euu = this.A04;
        if (arrayList.contains(euu.A00())) {
            FbUserSession fbUserSession = this.A02;
            GraphQLTextWithEntities graphQLTextWithEntities = euu.A00;
            String str = euu.A09;
            String str2 = euu.A07;
            String str3 = euu.A0A;
            String str4 = euu.A05;
            View.OnClickListener onClickListener = this.A01;
            View.OnClickListener onClickListener2 = this.A00;
            csz.A0q(fbUserSession, 0);
            C3423Lsp c3423Lsp = new C3423Lsp();
            c3423Lsp.A02 = fbUserSession;
            c3423Lsp.A03 = graphQLTextWithEntities;
            c3423Lsp.A06 = str;
            c3423Lsp.A05 = str2;
            c3423Lsp.A07 = str3;
            c3423Lsp.A04 = str4;
            c3423Lsp.A01 = onClickListener;
            c3423Lsp.A00 = onClickListener2;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c3423Lsp;
        }
        195.A02(99001);
        boolean zA04 = 8M6.A04();
        20X r10 = 1Rt.A02;
        if (zA04) {
            r21 = Fv6.A0X(Fv5.A0X(r10, this.A03), 2ZT.A06(r32));
            r25 = null;
        } else {
            r21 = Fv6.A0X(AbstractC5343Mmn.A0F(1js.A2N, r4, r10), 2ZT.A0C(r32, 2132410458));
            r25 = 2JS.A04;
        }
        String str5 = euu.A0B;
        GraphQLTextWithEntities graphQLTextWithEntities2 = euu.A00;
        String strA0F = graphQLTextWithEntities2 != null ? graphQLTextWithEntities2.A0F(3556653) : null;
        String str6 = euu.A05;
        2JR r26 = 2JR.A03;
        ArrayList arrayListA0z = 001.A0z();
        if (str5 != null && str5.length() != 0) {
            MigColorScheme migColorSchemeA0h = Fv8.A0h();
            2Qm r0 = Fv3.A0h(r4, migColorSchemeA0h, 0);
            r0.A2Z(false);
            r0.A2T(str5);
            r0.A2E();
            r0.A27();
            r0.A2S(migColorSchemeA0h);
            1Jx r1 = r0.A22();
            if (r1 != null) {
                arrayListA0z.add(r1);
            }
        }
        if (strA0F != null && strA0F.length() != 0) {
            MigColorScheme migColorSchemeA0h2 = Fv8.A0h();
            2Qm r7 = Fv3.A0h(r4, migColorSchemeA0h2, 0);
            r7.A2Z(false);
            r7.A2T(strA0F);
            r7.A2G();
            r7.A26();
            r7.A2S(migColorSchemeA0h2);
            r7.A1e(2J8.A09, 2132410373);
            1Jx r2 = r7.A22();
            if (r2 != null) {
                arrayListA0z.add(r2);
            }
        }
        if (str6 != null && str6.length() != 0) {
            ArrayList arrayListA0z2 = 001.A0z();
            MigColorScheme migColorSchemeA0h3 = Fv8.A0h();
            G0h g0hA04 = G0i.A04(r4);
            g0hA04.A28(str6);
            g0hA04.A27("");
            g0hA04.A26(migColorSchemeA0h3);
            g0hA04.A27("");
            Fv3.A1N(g0hA04);
            g0hA04.A1e(2J8.A09, 2132410395);
            g0hA04.A1I(new 2LP((1PS) null, (Function0) null, C6611NOi.A03(this, 131)));
            arrayListA0z2.add(g0hA04.A23());
            arrayListA0z.add(new 2JV(r10, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
        }
        return new 2IP(r21, (1S9) null, (1S9) null, (2JS) null, r25, r26, (5tT) null, (String) null, arrayListA0z, false);
    }
}
