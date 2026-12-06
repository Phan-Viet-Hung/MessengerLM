package X;

import android.content.Context;
import android.text.TextPaint;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import java.util.Iterator;
import java.util.LinkedHashMap;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.M2d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3889M2d extends AbstractC1671L9n {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ LHp A01;

    public C3889M2d(Context context, LHp lHp) {
        this.A01 = lHp;
        this.A00 = context;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    @Override // android.text.style.ClickableSpan
    public void onClick(View view) throws 0S4 {
        csz.A0q(view, 0);
        LHp lHp = this.A01;
        FbUserSession fbUserSession = lHp.A05;
        if (fbUserSession == null) {
            18k.A1I();
        } else {
            EnumC4218MGt enumC4218MGt = EnumC4218MGt.CFL_EDIT;
            String str = lHp.A0C;
            if (str != null) {
                8kF.A00(2Or.A02(1Nf.A00(fbUserSession)), new NON(enumC4218MGt, lHp.A03, str, 4));
                Context contextA08 = 18l.A08(view);
                LinkedHashMap linkedHashMapA13 = 18k.A13();
                if (Fv3.A0y(0).nextClearBit(0) < 0) {
                    throw 4HW.A0h();
                }
                LinkedHashMap linkedHashMapA14 = 18k.A13();
                Iterator itA15 = 001.A15(linkedHashMapA13);
                while (itA15.hasNext()) {
                    java.util.Map.Entry entryA1A = 001.A1A(itA15);
                    4HX.A1U(entryA1A.getKey(), linkedHashMapA14, entryA1A, AbstractC5527MrK.A00);
                }
                V2k v2k = new V2k(true, (Integer) null, "com.bloks.www.screen_query.fb.close_friends.onboarding_bottom_sheet", (String) null, (String) null, 4NS.A0I(linkedHashMapA13), linkedHashMapA14, 719983200, 0L, true);
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                HGc hGc = new HGc();
                hGc.A00 = null;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                csz.A0n(contextA08);
                4HX.A12(contextA08, v2k, hGc, AbstractC1603L6w.A0c(contextA08), 1);
                return;
            }
            csz.A0x("sessionId");
        }
        throw 0S4.createAndThrow();
    }

    @Override // X.AbstractC1671L9n, android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        csz.A0n(textPaint);
        super.updateDrawState(textPaint);
        textPaint.setColor(Fv3.A01(this.A00, 1js.A0E));
    }
}
