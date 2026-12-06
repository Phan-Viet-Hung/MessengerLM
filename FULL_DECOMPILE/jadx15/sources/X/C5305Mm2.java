package X;

import app.hushmessenger.extension.TonePalette;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: renamed from: X.Mm2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5305Mm2 {
    public static final Integer A0A = 0Rv.A0T;
    public C4377MNe A00;
    public boolean A01;
    public boolean A02;
    public boolean A03;
    public final Integer A04;
    public final Integer A05;
    public final String A06;
    public final String A07;
    public final String A08;
    public final Set A09;

    public /* synthetic */ C5305Mm2(C4377MNe c4377MNe, Integer num, Integer num2, String str, String str2, int i) {
        num2 = (i & 4) != 0 ? null : num2;
        String strA0f = 18l.A0f();
        str2 = (i & 32) != 0 ? null : str2;
        c4377MNe = (i & 64) != 0 ? null : c4377MNe;
        csz.A0n(str);
        this.A08 = str;
        this.A05 = num;
        this.A04 = num2;
        this.A07 = strA0f;
        this.A06 = str2;
        this.A00 = c4377MNe;
        this.A09 = 4HW.A18();
    }

    public static final void A00(C5305Mm2 c5305Mm2, AoM aoM, String str, java.util.Map map) {
        String strA00;
        switch (c5305Mm2.A05.intValue()) {
            case 0:
                strA00 = 18j.A00(1964);
                break;
            case TonePalette.NEUTRAL /* 1 */:
                strA00 = "composer_moments_entrypoint";
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                strA00 = "scheduled_send_sheet";
                break;
            case 3:
                strA00 = "scheduled_send_editor";
                break;
            case 4:
                strA00 = "scheduled_messages_list";
                break;
            case 5:
                strA00 = "thread_banner";
                break;
            case 6:
                strA00 = "thread_details_row";
                break;
            default:
                strA00 = "upcoming_moments_sheet";
                break;
        }
        aoM.A07(strA00);
        aoM.A06(str);
        aoM.A04(MGM.ThreadId, c5305Mm2.A08);
        aoM.A04(MGM.PromptSessionId, c5305Mm2.A07);
        Integer num = c5305Mm2.A04;
        if (num != null) {
            aoM.A09("entry_point", AbstractC4525MTc.A00(num));
        }
        String str2 = c5305Mm2.A06;
        if (str2 != null) {
            aoM.A09("parent_surface_session_id", str2);
        }
        C4377MNe c4377MNe = c5305Mm2.A00;
        if (c4377MNe != null) {
            if (!map.containsKey("suggestion_id")) {
                aoM.A09("suggestion_id", c4377MNe.A01);
            }
            if (map.containsKey("suggestion_type")) {
                return;
            }
            aoM.A09("suggestion_type", AbstractC4526MTd.A00(c4377MNe.A00));
        }
    }

    public static final void A01(C5305Mm2 c5305Mm2, String str, java.util.Map map) {
        if (c5305Mm2.A02) {
            return;
        }
        c5305Mm2.A02 = true;
        AoM aoMA02 = AoL.A02(A0A);
        A00(c5305Mm2, aoMA02, str, map);
        A02(aoMA02, map);
        aoMA02.A03();
    }

    public static final void A02(AoM aoM, java.util.Map map) {
        Iterator itA17 = 001.A17(map);
        while (itA17.hasNext()) {
            java.util.Map.Entry entryA1A = 001.A1A(itA17);
            aoM.A09(001.A0p(entryA1A), (String) entryA1A.getValue());
        }
    }

    public final void A03(String str, java.util.Map map) {
        csz.A0o(map);
        AoM aoMA00 = AoL.A00(A0A);
        A00(this, aoMA00, str, map);
        A02(aoMA00, map);
        aoMA00.A03();
    }

    public final void A04(String str, java.util.Map map) {
        csz.A0q(map, 1);
        if (this.A03) {
            return;
        }
        this.A03 = true;
        AoM aoMA0u = AbstractC1601L6u.A0u(A0A);
        A00(this, aoMA0u, str, map);
        A02(aoMA0u, map);
        aoMA0u.A03();
    }
}
