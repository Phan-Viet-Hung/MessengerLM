package X;

import android.content.Context;
import app.hushmessenger.extension.MaterialYouTheme;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.fds.facepile.FDSFacepile;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LrJ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3329LrJ extends 1NX {
    public static final CallerContext A04 = CallerContext.A0A("QuicksilverFriendsGamingProfile");
    public 1Rt A00;
    public List A01;
    public Function0 A02;
    public boolean A03;

    public 1Jx render(2Gk r29) {
        csz.A0q(r29, 0);
        List list = this.A01;
        if (list.isEmpty()) {
            return null;
        }
        int size = list.size();
        String strA11 = Fv8.A11(r29, size, 2131886467);
        ArrayList arrayListA02 = 39B.A02(list);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String strCin = ((fth) it.next()).Cin();
            if (strCin == null) {
                strCin = "";
            }
            arrayListA02.add(new MWM(strCin));
        }
        boolean z = this.A03;
        20X r2 = this.A00;
        if (r2 == null) {
            r2 = 1Rt.A02;
        }
        if (z) {
            r2 = C6611NOi.A01(r2, this, 133);
        }
        2JS r22 = 2JS.A04;
        ArrayList arrayListA0z = 001.A0z();
        Integer num = 0Rv.A0C;
        CallerContext callerContext = A04;
        C4742Mau c4742MauA00 = z ? C6611NOi.A00(this, strA11, 132) : null;
        1PS r5 = r29.A0D;
        Context context = r5.A0B;
        int color = MaterialYouTheme.getColor(context, 2132345574);
        int color2 = MaterialYouTheme.getColor(context, 2132345574);
        C2529LeD c2529LeD = new C2529LeD();
        c2529LeD.A01 = color;
        c2529LeD.A00 = color2;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        Integer num2 = 0Rv.A01;
        Integer num3 = 0Rv.A00;
        arrayListA0z.add(FDSFacepile.A03(callerContext, null, c2529LeD, c4742MauA00, null, num, num2, num3, num3, arrayListA02, 4, size));
        2RU r4 = 1Rq.A04(r5, 0);
        r4.A2K(strA11);
        r4.A2A(12.0f);
        r4.A2C(Fv5.A01(1js.A1i, r5));
        r4.A0h(4.0f);
        Fv3.A1S(r4, arrayListA0z);
        return new 2JV(r2, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r22, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }
}
