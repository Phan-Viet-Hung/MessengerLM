package X;

import android.net.Uri;
import com.facebook.messaging.aibot.botpicker.ugcbot.immersive.preview.viewmodel.AiBotImmersivePreviewTabViewModel;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.NCf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6356NCf implements Sen {
    public final /* synthetic */ AiBotImmersivePreviewTabViewModel A00;
    public final /* synthetic */ boolean A01;

    public C6356NCf(AiBotImmersivePreviewTabViewModel aiBotImmersivePreviewTabViewModel, boolean z) {
        this.A00 = aiBotImmersivePreviewTabViewModel;
        this.A01 = z;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0033  */
    public /* bridge */ /* synthetic */ Object emit(Object obj, 5Bx r73) {
        Object value;
        Yod yodA05;
        String str;
        NQU nqu;
        int i;
        boolean z;
        int i2;
        boolean z2;
        boolean z3;
        C2502LdD c2502LdD = (C2502LdD) obj;
        Yoq yoq = this.A00.A0C;
        boolean z4 = this.A01;
        do {
            value = yoq.getValue();
            C2511LdM c2511LdM = (C2511LdM) value;
            List<C2495Ld6> list = c2502LdD.A02;
            ArrayList arrayListA02 = 39B.A02(list);
            for (C2495Ld6 c2495Ld6 : list) {
                if (c2495Ld6.A0a) {
                    z3 = z4;
                }
                ThreadKey threadKey = c2495Ld6.A0B;
                String str2 = c2495Ld6.A0I;
                String str3 = c2495Ld6.A0D;
                Uri uri = c2495Ld6.A05;
                Uri uri2 = c2495Ld6.A03;
                Uri uri3 = c2495Ld6.A02;
                String str4 = c2495Ld6.A0H;
                String str5 = c2495Ld6.A0K;
                int i3 = c2495Ld6.A01;
                boolean z5 = c2495Ld6.A0d;
                boolean z6 = c2495Ld6.A0Z;
                GCo gCo = c2495Ld6.A0A;
                String str6 = c2495Ld6.A0L;
                5ve r0 = c2495Ld6.A08;
                String str7 = c2495Ld6.A0E;
                String str8 = c2495Ld6.A0J;
                String str9 = c2495Ld6.A0P;
                String str10 = c2495Ld6.A0Q;
                String str11 = c2495Ld6.A0R;
                String str12 = c2495Ld6.A0F;
                String str13 = c2495Ld6.A0G;
                String str14 = c2495Ld6.A0M;
                String str15 = c2495Ld6.A0N;
                String str16 = c2495Ld6.A0O;
                boolean z7 = c2495Ld6.A0f;
                boolean z8 = c2495Ld6.A0e;
                List list2 = c2495Ld6.A0T;
                int i4 = c2495Ld6.A00;
                List list3 = c2495Ld6.A0S;
                java.util.Map map = c2495Ld6.A0U;
                JG2 jg2 = c2495Ld6.A09;
                acE ace = c2495Ld6.A07;
                boolean z9 = c2495Ld6.A0b;
                Uri uri4 = c2495Ld6.A06;
                Uri uri5 = c2495Ld6.A04;
                02y r1 = c2495Ld6.A0W;
                02y r2 = c2495Ld6.A0V;
                Integer num = c2495Ld6.A0C;
                boolean z10 = c2495Ld6.A0Y;
                boolean z11 = c2495Ld6.A0c;
                boolean z12 = c2495Ld6.A0X;
                boolean z13 = c2495Ld6.A0g;
                csz.A0n(threadKey);
                AbstractC1604L6x.A0y(str4, gCo, list2, list3, map);
                C2495Ld6 c2495Ld7 = new C2495Ld6(uri, uri2, uri3, uri4, uri5, ace, r0, jg2, gCo, threadKey, num, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11, str12, str13, str14, str15, str16, list2, list3, map, r1, r2, i3, i4, z5, z6, z7, z8, z3, z9, z10, z11, z12, z13);
                Object obj2 = uri;
                if (threadKey.A1C()) {
                    obj2 = str8;
                }
                String string = null;
                if (uri4 == null || str11 == null || str11.length() == 0) {
                    if (obj2 != null) {
                    }
                    C5158Mhx c5158Mhx = new C5158Mhx(string, null, str11, str10, false, false, false, 001.A1T(str3), false, false);
                    String strValueOf = String.valueOf(threadKey.A02);
                    C3826LzO c3826LzO = new C3826LzO();
                    ((AbstractC4281MJe) c3826LzO).A00 = strValueOf;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c3826LzO.A00 = c2495Ld7;
                    c3826LzO.A01 = c5158Mhx;
                    c3826LzO.A02 = strValueOf;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA02.add(c3826LzO);
                } else {
                    obj2 = uri4;
                }
                string = obj2.toString();
                C5158Mhx c5158Mhx2 = new C5158Mhx(string, null, str11, str10, false, false, false, 001.A1T(str3), false, false);
                String strValueOf2 = String.valueOf(threadKey.A02);
                C3826LzO c3826LzO2 = new C3826LzO();
                ((AbstractC4281MJe) c3826LzO2).A00 = strValueOf2;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                c3826LzO2.A00 = c2495Ld7;
                c3826LzO2.A01 = c5158Mhx2;
                c3826LzO2.A02 = strValueOf2;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA02.add(c3826LzO2);
            }
            yodA05 = EyS.A05(arrayListA02);
            str = c2502LdD.A01;
            if (str != null || (c2502LdD.A00 instanceof C5755Mv1)) {
                String strA0f = 18l.A0f();
                C3825LzN c3825LzN = new C3825LzN();
                ((AbstractC4281MJe) c3825LzN).A00 = strA0f;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                c3825LzN.A00 = strA0f;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                yodA05 = yodA05.A6o(c3825LzN);
            }
            nqu = c2502LdD.A00;
            i = c2511LdM.A00;
            z = c2511LdM.A05;
            i2 = c2511LdM.A01;
            z2 = c2511LdM.A06;
            csz.A0n(nqu);
            csz.A0o(yodA05);
        } while (!yoq.AYl(value, new C2511LdM(nqu, str, yodA05, i, i2, z, z2)));
        return Unit.INSTANCE;
    }
}
