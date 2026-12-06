package X;

import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LrE, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3324LrE extends 1NX {
    public static final CallerContext A04 = CallerContext.A0A("UgcProfileCreationProfileImageComponent");
    public 1PX A00;
    public GDr A01;
    public MigColorScheme A02;
    public boolean A03;

    public 1Jx render(2Gk r25) {
        Fqo fqoA03;
        8f0 ids;
        String str;
        csz.A0q(r25, 0);
        GDr gDr = this.A01;
        Uri uriA04 = (gDr == null || (str = gDr.A07) == null) ? null : 09E.A04(str);
        2Qt r2 = 2Qt.A01;
        if (uriA04 != null) {
            fqoA03 = 8f3.A03(uriA04, (java.util.Map) null);
        } else {
            ColorDrawable colorDrawableA08 = Fv3.A08(this.A02.ChO());
            8f4 r0 = 8f3.A04;
            fqoA03 = new 8vz(colorDrawableA08);
        }
        20X r9 = 1Rt.A02;
        2JS r5 = 2JS.A04;
        1Rt r13 = 2H1.A0F(Fv5.A0W(2QL.A0R(r9, r5), 2J6.A0c(140.0f)), Fv8.A0n());
        2Qr r1 = new 2Qr(2Qp.A0i);
        r1.A08(r2);
        r1.A0M = 8f6.A05;
        r1.A0a = true;
        2Qp r3 = Fv3.A0I(r1);
        2JR r19 = 2JR.A03;
        ArrayList arrayListA0z = 001.A0z();
        if (gDr == null || gDr.A09) {
            ids = new iDS(this.A00, 24.0f, 140.0f, this.A02.ChO());
        } else {
            8f2 r6 = Fv9.A0J(r3, fqoA03, r25.A0D);
            r6.A0O(1.0f);
            r6.A28(A04);
            r6.A0S(140.0f);
            r6.A1I(new 2LP((1PS) null, (Function0) null, new FzH(this, 97)));
            r6.A0B();
            ids = r6.A00;
            csz.A0a(ids);
        }
        arrayListA0z.add(ids);
        if (this.A03) {
            MC8 mc8 = MC8.TOP_LEFT;
            MB5 mb5 = MB5.GRAY;
            1Rt r7 = Fv5.A0R(2QL.A07(2QL.A06(r9), 1.0f), 244.0f);
            C3686Lx6 c3686Lx6 = new C3686Lx6();
            c3686Lx6.A03 = mc8;
            c3686Lx6.A02 = mb5;
            c3686Lx6.A00 = 300L;
            c3686Lx6.A04 = true;
            c3686Lx6.A05 = true;
            c3686Lx6.A01 = r7;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0z.add(c3686Lx6);
        }
        return new 2JV(r13, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r5, r19, (5tT) null, (String) null, arrayListA0z, false);
    }
}
