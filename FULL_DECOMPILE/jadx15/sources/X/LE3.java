package X;

import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.ComponentTree;
import com.facebook.litho.LithoView;
import java.util.List;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LE3 extends 3DA {
    public int A00;
    public FbUserSession A01;
    public C4618MWs A02;
    public LEW A03;
    public List A04;

    public /* bridge */ /* synthetic */ void EQM(5p2 r9, int i) {
        LEW lew = (LEW) r9;
        csz.A0q(lew, 0);
        String strA0y = 18k.A0y(this.A04, i);
        boolean zA0q = 002.A0q(i, this.A00);
        if (strA0y != null) {
            try {
                Uri uriA04 = 09E.A04(strA0y);
                ImageView imageView = lew.A00;
                if (imageView != null) {
                    LithoView lithoView = lew.A01;
                    1PS r6 = lithoView.A0B;
                    8f2 r5 = 8f0.A05(r6);
                    r5.A27(8f3.A01(uriA04));
                    2Qr r1 = new 2Qr(2Qp.A0i);
                    r1.A0O = 8ve.A01(120, 120);
                    r1.A08(2Qt.A01);
                    ANS.A1A(r5, r1);
                    r5.A28(LEW.A02);
                    r5.A0B();
                    20b r2 = ComponentTree.A04(r5.A00, r6);
                    r2.A02(false);
                    AbstractC1600L6t.A1S(r2, lithoView);
                    imageView.setVisibility(zA0q ? 0 : 8);
                }
            } catch (SecurityException e) {
                0sS.A0H(LEW.__redex_internal_original_name, "Cannot parse image uri", e);
            }
        }
        if (i == this.A00) {
            this.A03 = lew;
        }
        ((5p2) lew).A0I.setOnClickListener(new ViewOnClickListenerC5438Mpt(i, 2, lew, this));
    }

    public /* bridge */ /* synthetic */ 5p2 EX2(ViewGroup viewGroup, int i) {
        csz.A0q(viewGroup, 0);
        View viewInflate = AbstractC1601L6u.A0F(viewGroup).inflate(2132804893, viewGroup, false);
        csz.A0p(viewInflate);
        LEW lew = new LEW(viewInflate);
        lew.A01 = viewInflate.requireViewById(2131431029);
        ViewStub viewStub = (ViewStub) viewInflate.findViewById(2131431679);
        if (viewStub != null) {
            View viewInflate2 = viewStub.inflate();
            csz.A0t(viewInflate2, Yor.A00(1));
            ImageView imageView = (ImageView) viewInflate2;
            lew.A00 = imageView;
            imageView.setBackgroundResource(2131230770);
            lew.A00.setVisibility(8);
        }
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return lew;
    }

    public int getItemCount() {
        return this.A04.size();
    }
}
