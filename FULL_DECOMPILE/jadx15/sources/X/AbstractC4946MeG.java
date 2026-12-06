package X;

import android.content.Context;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.MeG, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC4946MeG {
    public static final M4P A00(gcE gce, MQG mqg, Integer num, String str, String str2, boolean z) {
        csz.A0f(str2);
        String str3 = mqg.A07;
        String str4 = mqg.A09;
        int i = mqg.A00;
        boolean z2 = mqg.A0I;
        String str5 = mqg.A0A;
        String str6 = mqg.A0E;
        String str7 = mqg.A02.A00;
        boolean z3 = mqg.A0G;
        String str8 = mqg.A0C;
        boolean z4 = mqg.A0K;
        boolean z5 = mqg.A0J;
        String str9 = mqg.A0D;
        boolean zA1T = 18m.A1T(str3, str4);
        csz.A0e(str7);
        M4P m4p = new M4P(str3, str, zA1T);
        m4p.A05 = str3;
        m4p.A06 = str2;
        m4p.A04 = str4;
        m4p.A00 = i;
        m4p.A0E = z2;
        m4p.A07 = str5;
        m4p.A0B = str6;
        m4p.A0D = z;
        m4p.A08 = str;
        m4p.A01 = gce;
        m4p.A02 = num;
        m4p.A03 = str7;
        m4p.A0C = z3;
        m4p.A09 = str8;
        m4p.A0G = z4;
        m4p.A0F = z5;
        m4p.A0A = str9;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return m4p;
    }

    public static final String A01(Context context, C5289Mld c5289Mld) {
        csz.A0o(context);
        return "RECENTS_SECTION_ID".equals(c5289Mld.A04) ? context.getString(2132018689) : String.valueOf(c5289Mld.A03);
    }
}
