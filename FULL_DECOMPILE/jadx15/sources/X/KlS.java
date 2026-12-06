package X;

import android.net.Uri;
import android.text.InputFilter;
import android.text.Layout;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import app.hushmessenger.extension.TonePalette;
import com.facebook.messaging.inbox.jewel.plugins.savedmoment.actionhandler.SavedMomentJewelActionHandler;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KlS extends Vuw implements Function1 {
    public final int $t;
    public final Object A00;
    public final String A01;
    public final String A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KlS(String str, String str2, int i, Object obj) {
        super(1);
        this.$t = i;
        this.A00 = obj;
        this.A02 = str;
        this.A01 = str2;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        1Jx r1;
        Boolean bool;
        switch (this.$t) {
            case 0:
                65P r0 = (65P) obj;
                2JS r16 = Fv3.A0r(r0, 0);
                IxH ixH = (IxH) this.A00;
                String str = this.A02;
                String str2 = this.A01;
                20X r17 = 1Rt.A02;
                1Rz r9 = Fv3.A0a();
                Uri uri = ixH.A00;
                if (uri == null) {
                    r1 = null;
                } else {
                    2ui r3 = 2ug.A04(r0.BMg());
                    r3.A25(2sV.A00);
                    r3.A26(ixH.A04);
                    r3.A24(uri);
                    r3.A01.A05 = 2sZ.A03;
                    r3.A1X(r16);
                    r3.A0l(56.0f);
                    r3.A0f(140.0f);
                    r3.A0S(140.0f);
                    r1 = r3.A23();
                }
                r9.A00(r1);
                String strA0I = 2ZT.A0I(r0, 2132021304);
                2Qm r4 = 2Qk.A04(r0.BMg(), 0);
                r4.A2S(ixH.A04);
                r4.A2T(strA0I);
                r4.A25();
                r4.A0i(-ANR.A01(2QH.A05));
                r4.A2F();
                r4.A2Q(2QF.A09);
                r4.A2N(new 2LP((1PS) null, (Function0) null, C0606Klx.A01(r0, ixH, 30)));
                r9.A00(ANR.A0V(r4));
                String str3 = ixH.A08;
                Tec tecA04 = Tmk.A04(r0.BMg());
                Fv5.A1M(tecA04, 2QH.A06);
                2J8 r13 = 2J8.A03;
                2QH r14 = 2QH.A07;
                Fv5.A1S(tecA04, r14, r13);
                2J8 r7 = 2J8.A05;
                2QH r6 = 2QH.A03;
                Fv5.A1R(tecA04, r6, r7);
                Tmk tmk = tecA04.A01;
                tmk.A05 = 16385;
                U6w u6w = U6w.A02;
                tmk.A0J = u6w;
                tmk.A0V = true;
                tecA04.A29(str);
                tmk.A0N = str3;
                tecA04.A27(new 2LP((1PS) null, (Function0) null, Km1.A04(ixH, 104)));
                tecA04.A28(ixH.A04);
                tecA04.A01.A06 = 75;
                tecA04.A25(new InputFilter.LengthFilter(75));
                tecA04.A0g(90.0f);
                Tmk tmkA23 = tecA04.A23();
                csz.A0a(tmkA23);
                r9.A00(tmkA23);
                String str4 = ixH.A07;
                Tee teeA04 = Tmj.A04(r0.BMg());
                teeA04.A29(ixH.A02);
                Fv5.A1R(teeA04, r6, r7);
                Fv5.A1M(teeA04, r14);
                2QH r8 = 2QH.A04;
                Fv5.A1R(teeA04, r8, r13);
                teeA04.A24(16384);
                teeA04.A2B(u6w);
                teeA04.A2G(true);
                teeA04.A2E(str2);
                teeA04.A2D(str4);
                teeA04.A2A(new 2LP((1PS) null, (Function0) null, Km1.A04(ixH, 103)));
                teeA04.A2C(ixH.A04);
                teeA04.A25(3000);
                teeA04.A28(new InputFilter.LengthFilter(3000));
                teeA04.A0g(90.0f);
                teeA04.A26(3);
                Tmj tmjA23 = teeA04.A23();
                csz.A0a(tmjA23);
                r9.A00(tmjA23);
                if (ixH.A0A && (bool = ixH.A06) != null) {
                    boolean zBooleanValue = bool.booleanValue();
                    Jgm jgm = ixH.A03;
                    boolean zA0p = 002.A0p(ixH.A07.length());
                    K1O k1o = new K1O();
                    98x r5 = Fv3.A0g();
                    r5.A00 = -842404525L;
                    Fv3.A1U(r5, r0, 2132021313);
                    r5.A03 = 8zy.A00(2ZT.A0I(r0, 2132021312));
                    boolean z = zA0p ? zBooleanValue : false;
                    MigColorScheme migColorScheme = ixH.A04;
                    HqA.A1I(r5, 96B.A01(migColorScheme, "pin_community_intro_toggle_id", "", 0, z, zA0p));
                    r5.A02(migColorScheme);
                    r5.A0B = 2ZT.A0I(r0, zBooleanValue ? 2132021311 : 2132021310);
                    r5.A05 = new C0056KPj(7, jgm, zBooleanValue);
                    k1o.A01 = r5.A00();
                    K1O.A00(r9, k1o, r8, r7);
                }
                return new 2IP(r17, (1S9) null, (1S9) null, (2JS) null, r16, (2JR) null, (5tT) null, (String) null, r9.A00, false);
            case TonePalette.NEUTRAL /* 1 */:
                SavedMomentJewelActionHandler savedMomentJewelActionHandler = (SavedMomentJewelActionHandler) this.A00;
                JpC jpC = (JpC) 19I.A0F(savedMomentJewelActionHandler.A04);
                View view = savedMomentJewelActionHandler.A01;
                String str5 = this.A01;
                String str6 = this.A02;
                csz.A0o(view);
                csz.A0f(str5);
                jpC.A00(view, (Long) null, str5, str6, 8L);
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                2Gk r2 = (2Gk) obj;
                20X r10 = Fv3.A0S(r2, 0);
                1Rt r11 = 2H1.A02(r10);
                GPc gPc = (GPc) this.A00;
                1Rt r74 = 2Jv.A05(2QR.A07(r11, HqW.A02(gPc, 107), 0.0f, 0.0f), gPc.A05 ? 2qs.A03 : 2qs.A05);
                String str7 = this.A02;
                String str8 = this.A01;
                ArrayList arrayListA0z = 001.A0z();
                arrayListA0z.add(new IyY((View.OnClickListener) null, 1VA.A04, (1Rt) null, gPc.A01, 2ZT.A0I(r2, 2132034569), (CharSequence) null, (CharSequence) null, 1, false));
                2JS r62 = 2JS.A07;
                1Rt r57 = 2H1.A0U(r10, Fv5.A0m());
                ArrayList arrayListA0z2 = 001.A0z();
                2JS r51 = 2JS.A04;
                1S9 r47 = Fv5.A0l();
                Float fValueOf = Float.valueOf(1.0f);
                1Rt r12 = Fv6.A0N(2QL.A0Q(r10, (1S9) null, fValueOf, fValueOf, (Float) null), 2J6.A0M());
                boolean z2 = gPc.A05;
                1Rt r46 = Fv7.A0a(HqW.A00(20Y.A0e(r12, z2), gPc, 108), 2ZT.A0I(r2, 2132034567));
                ArrayList arrayListA0z3 = 001.A0z();
                MigColorScheme migColorScheme2 = gPc.A01;
                1i4 r18 = 1i4.A5M;
                1zw r19 = 1zw.A07;
                ImageView.ScaleType scaleType = ImageView.ScaleType.FIT_CENTER;
                1Rt r15 = Fv4.A0S(r10, 2J6.A0A());
                Float fValueOf2 = Float.valueOf(0.0f);
                arrayListA0z3.add(new 8zP(scaleType, r18, r19, 2QL.A0Q(r15, (1S9) null, (Float) null, fValueOf2, (Float) null), 2HT.A0J, migColorScheme2, 0Rv.A00));
                1Rt r64 = 2Jv.A01(2QL.A0Q(r10, (1S9) null, fValueOf, fValueOf, (Float) null));
                ArrayList arrayListA0z4 = 001.A0z();
                2QF r24 = 2QF.A0B;
                20V r26 = 20V.A09;
                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
                5dD r110 = 1VA.A03;
                2QN r23 = 2QN.A04;
                arrayListA0z4.add(new 2QO(alignment, truncateAt, r110, (5nA) null, (1Rt) null, (2Qs) null, r23, r24, (5Dq) null, r26, migColorScheme2, (4Yd) null, (4Yc) null, str7, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, Integer.MAX_VALUE, 0, -1, true, false, true, false, false, false, false));
                arrayListA0z4.add(new 2QO(alignment, truncateAt, r110, (5nA) null, (1Rt) null, (2Qs) null, r23, 2QF.A0D, (5Dq) null, 20V.A04, migColorScheme2, (4Yd) null, (4Yc) null, str8, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, Integer.MAX_VALUE, 0, -1, true, false, true, false, false, false, false));
                arrayListA0z3.add(new 2IP(r64, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z4, false));
                arrayListA0z2.add(new 2JV(r46, r47, (1S9) null, (1S9) null, (2JS) null, r51, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false));
                arrayListA0z2.add(new FzO(new 2LP((1PS) null, (Function0) null, HqW.A02(gPc, 109)), 2QL.A0Q(r10, (1S9) null, (Float) null, fValueOf2, (Float) null), B4p.A04, migColorScheme2, 2ZT.A0I(r2, 2132034568), z2, false));
                arrayListA0z.add(new 2JV(r57, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r62, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
                return new 2IP(r74, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
            default:
                0dB r20 = (0dB) obj;
                HqD.A1D(r20, this.A00);
                r20.A0E("other_user_id", 18l.A0Z(this.A02));
                r20.A0F("source", "GROUP_THREAD");
                r20.A0E("thread_id", 18l.A0Z(this.A01));
                return r20;
        }
    }
}
