package X;

import android.text.Layout;
import android.text.Spannable;
import android.text.SpannedString;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.meta.metaai.coreux.richresponse.inlineentity.RichResponseInlineEntityManagerImpl;
import java.util.List;

/* JADX INFO: renamed from: X.Lv9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3566Lv9 extends 1NX {
    public final FbUserSession A00;
    public final MigColorScheme A01;
    public final Capabilities A02;
    public final DXk A03;
    public final 6Bf A04;
    public final HoE A05;
    public final 6FR A06;
    public final Integer A07;
    public final String A08;
    public final List A09;
    public final boolean A0A;

    public /* synthetic */ C3566Lv9(FbUserSession fbUserSession, MigColorScheme migColorScheme, Capabilities capabilities, 6Bf r8, HoE hoE, 6FR r10, Integer num, String str, List list, int i, boolean z) {
        z = (i & 256) != 0 ? true : z;
        Aod aod = new Aod();
        num = (i & 1024) != 0 ? null : num;
        csz.A0n(fbUserSession);
        7Bs.A17(1, migColorScheme, hoE, r10);
        csz.A0h(r8);
        csz.A0k(capabilities);
        this.A00 = fbUserSession;
        this.A01 = migColorScheme;
        this.A05 = hoE;
        this.A06 = r10;
        this.A04 = r8;
        this.A08 = str;
        this.A09 = list;
        this.A02 = capabilities;
        this.A0A = z;
        this.A03 = aod;
        this.A07 = num;
    }

    public static final 2QO A03(65P r27, C3566Lv9 c3566Lv9, CharSequence charSequence) {
        20V r10 = 20V.A09;
        int iDFT = c3566Lv9.A05.DFT(Fv3.A05(r27), c3566Lv9.A04);
        4av r8 = new 4av(iDFT, iDFT);
        DCv dCv = DCv.A00;
        MigColorScheme migColorScheme = c3566Lv9.A01;
        return new 2QO(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, 1VA.A03, (5nA) null, (1Rt) null, (2Qs) null, 2QN.A04, r8, (5Dq) null, r10, migColorScheme, (4Yd) null, dCv, charSequence, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, Integer.MAX_VALUE, 0, -1, true, false, true, false, false, false, false);
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0015  */
    public 1Jx render(2Gk r20) {
        boolean z;
        Object objA0I;
        Object objA0I2;
        AbstractC4347MLs abstractC4347MLs;
        String strA00;
        AbstractC4347MLs abstractC4347MLs2;
        String strA01;
        csz.A0q(r20, 0);
        if (this.A0A) {
            z = 4rm.A0H(this.A04);
        }
        4w8 r2 = this.A04;
        if (!(r2 instanceof AZ7)) {
            return null;
        }
        4w8 r3 = r2;
        6FR r4 = this.A06;
        String str = this.A08;
        5tQ r0 = r4.A04(this.A02, r3, str).CHL(5qE.A00);
        CharSequence charSequence = r0 != null ? r0.A00 : str;
        r20.A09(1746412696, 0);
        try {
            QJa qJa = this.A09;
            QJa qJa2 = qJa;
            if (qJa == null) {
                qJa = QJa.A00;
            }
            if (qJa.isEmpty() || (abstractC4347MLs2 = (AbstractC4347MLs) QJb.A0y(qJa)) == null || (strA01 = abstractC4347MLs2.A00()) == null || strA01.length() <= 0) {
                objA0I = AbstractC1600L6t.A0I(charSequence);
            } else {
                r20.A09(1147916683, 0);
                try {
                    RichResponseInlineEntityManagerImpl richResponseInlineEntityManagerImpl = (RichResponseInlineEntityManagerImpl) C1664L9f.A02(r20, this, new Object[0], 99);
                    r20.A07();
                    r20.A09(1147916684, 0);
                    CharSequence charSequence2 = (CharSequence) 2Gp.A00(r20, L7M.A00(richResponseInlineEntityManagerImpl, r20, qJa, charSequence, 31), new Object[]{str, qJa});
                    r20.A07();
                    r20.A09(1147916685, 0);
                    2Vu r11 = 2Vk.A01(r20, L7G.A03(charSequence2, 83), 1OA.A00);
                    r20.A07();
                    r20.A09(1147916686, 0);
                    2nS.A00(r20, new NID(charSequence2, r11, r20, qJa, richResponseInlineEntityManagerImpl, null, 7), new Object[]{qJa, str});
                    objA0I = Fv4.A0i(r20, r11);
                } catch (Throwable th) {
                    r20.A07();
                    throw th;
                }
            }
            Spannable spannable = (Spannable) objA0I;
            r20.A07();
            r20.A09(1746412697, 0);
            if (qJa2 == null) {
                qJa2 = QJa.A00;
            }
            if (qJa2.isEmpty() || !((abstractC4347MLs = (AbstractC4347MLs) QJb.A0y(qJa2)) == null || (strA00 = abstractC4347MLs.A00()) == null || strA00.length() <= 0)) {
                objA0I2 = AbstractC1600L6t.A0I(spannable);
            } else {
                r20.A09(1876128849, 0);
                2Vu r5 = 2Vk.A01(r20, C1664L9f.A03(spannable, qJa2, 98), 1OA.A00);
                r20.A07();
                r20.A09(1876128850, 0);
                2nS.A00(r20, new NeE(r20, r5, this, spannable, qJa2, (5Bx) null, 1), new Object[]{qJa2, str});
                objA0I2 = Fv4.A0i(r20, r5);
            }
            CharSequence charSequence3 = (Spannable) objA0I2;
            r20.A07();
            Integer num = this.A07;
            if (num != null) {
                int length = charSequence3.length();
                int iIntValue = num.intValue();
                if (length > iIntValue) {
                    charSequence3 = AbstractC4552MUd.A00(charSequence3, iIntValue, true).A00;
                }
            }
            SpannedString spannedString = new SpannedString(charSequence3);
            return z ? new C3379Ls7(spannedString, this.A00, C6615NOm.A04(r20, this, 21), this.A05.DFT(r20.A0D.A0B, r3), 16, 1000L) : A03(r20, this, spannedString);
        } catch (Throwable th2) {
            r20.A07();
            throw th2;
        }
    }
}
