package X;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.games.dmaconsent.optoutbottomsheet.FBGamingDMAOptoutSheetActivity;
import com.facebook.messaging.browser.util.MessengerBrowserLauncher;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.neue.nux.phoneconfirmation.RequestCodeFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.xapp.messaging.browser.model.MessengerWebViewParams;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LB0 extends ClickableSpan {
    public final int $t;
    public final Object A00;
    public final Object A01;

    public LB0(Object obj, Object obj2, int i) {
        this.$t = i;
        this.A01 = obj;
        this.A00 = obj2;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Type inference failed for: r3v2, types: [android.content.Context, com.facebook.games.dmaconsent.optoutbottomsheet.FBGamingDMAOptoutSheetActivity] */
    @Override // android.text.style.ClickableSpan
    public void onClick(View view) throws 0S4 {
        switch (this.$t) {
            case 0:
                C3227Lpf.A03((C3227Lpf) this.A01);
                return;
            case TonePalette.NEUTRAL /* 1 */:
                String str = ((C2457LcO) this.A01).A01;
                if ("browser-settings://".equals(str)) {
                    emx emxVar = (emx) this.A00;
                    emxVar.A0N.A01(emxVar);
                    return;
                }
                boolean zEquals = "accounts-center://".equals(str);
                emx emxVar2 = (emx) this.A00;
                C4359MMl c4359MMl = emxVar2.A0N;
                if (zEquals) {
                    c4359MMl.A00(emxVar2);
                    return;
                } else {
                    c4359MMl.A02(emxVar2, str);
                    return;
                }
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                ?? r3 = (FBGamingDMAOptoutSheetActivity) this.A01;
                if (r3.A00 == null) {
                    18k.A1I();
                    throw 0S4.createAndThrow();
                }
                String strA01 = MobileConfigUnsafeContext.A01(1B2.A09(), 36873776047849713L);
                if (strA01 == null || strA01.length() == 0) {
                    return;
                }
                4HX.A0T().A02().A0A((Context) r3, new Intent("android.intent.action.VIEW", 09E.A04(strA01)));
                return;
            default:
                RRZ rrz = (RRZ) this.A01;
                if (rrz != null) {
                    RequestCodeFragment requestCodeFragment = rrz.A00;
                    RFD rfd = requestCodeFragment.A02;
                    csz.A0p(rfd);
                    FbUserSession fbUserSession = requestCodeFragment.A00;
                    if (fbUserSession == null) {
                        throw 001.A0P();
                    }
                    Context context = requestCodeFragment.getContext();
                    if (context != null) {
                        4uX r4 = 4uX.A1B;
                        MessengerWebViewParams messengerWebViewParamsA02 = AbstractC5185MiV.A02(null, null, 0.0d, false, false, true, true);
                        Uri.Builder builderAppendQueryParameter = ((1eA) 19I.A0F(rfd.A07)).A01().CIo().appendPath("help").appendPath("251747795694485").appendQueryParameter("ref", "qp");
                        MessengerBrowserLauncher.A0B(context, builderAppendQueryParameter.build(), fbUserSession, (MessengerBrowserLauncher) 19I.A0F(rfd.A06), (Message) null, UsI.A01(r4, messengerWebViewParamsA02), Hso.A00);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        int iA01;
        switch (this.$t) {
            case 0:
                csz.A0q(textPaint, 0);
                super.updateDrawState(textPaint);
                break;
            case TonePalette.NEUTRAL /* 1 */:
                csz.A0q(textPaint, 0);
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                csz.A0q(textPaint, 0);
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                iA01 = Fv5.A01(1js.A0E, (1PS) this.A00);
                textPaint.setColor(iA01);
                return;
            default:
                csz.A0q(textPaint, 0);
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                iA01 = ((MigColorScheme) this.A00).C4J();
                textPaint.setColor(iA01);
                return;
        }
        textPaint.setUnderlineText(false);
    }
}
