package X;

import android.text.SpannableString;
import android.text.TextUtils;
import app.hushmessenger.extension.TonePalette;
import com.facebook.messaging.closefriendsfeed.data.CloseFriendsFeedFollowSender;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NMK extends Vuw implements Function0 {
    public final int $t;
    public final int A00;
    public final Object A01;
    public final String A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NMK(String str, fum fumVar, int i, int i2) {
        super(0);
        this.$t = i2;
        this.A01 = fumVar;
        if (4 - i2 != 0) {
            this.A00 = i;
            this.A02 = str;
        } else {
            this.A02 = str;
            this.A00 = i;
        }
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        int i;
        JSONObject jSONObjectOptJSONObject;
        JSONArray jSONArrayOptJSONArray;
        fum fumVar;
        switch (this.$t) {
            case 0:
                NeX neX = ((OLn) this.A01).A02;
                if (neX != null) {
                    neX.A05((OdN) null, Odm.A0w, Integer.valueOf(this.A00), this.A02, 0L);
                }
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL /* 1 */:
                return new NMK(this.A01, this.A02, this.A00, 0);
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                CloseFriendsFeedFollowSender closeFriendsFeedFollowSender = (CloseFriendsFeedFollowSender) this.A01;
                String str = this.A02;
                synchronized (closeFriendsFeedFollowSender) {
                    XJG xjg = (XJG) closeFriendsFeedFollowSender.A00.get(str);
                    i = xjg != null ? xjg.A00 : 0;
                    break;
                }
                return Boolean.valueOf(ANS.A1Q(i, this.A00));
            case 3:
                String str2 = this.A02;
                TiG tiG = (TiG) this.A01;
                CharSequence charSequence = tiG.A02;
                CharSequence charSequence2 = tiG.A09;
                int i2 = this.A00;
                AU3 au3 = UUI.A00;
                boolean zA1Y = ANS.A1Y(str2, charSequence);
                csz.A0q(charSequence2, 2);
                SpannableString spannableStringA0I = AbstractC1600L6t.A0I(charSequence2);
                HqE.A0w(spannableStringA0I, i2, zA1Y ? 1 : 0);
                CharSequence charSequenceExpandTemplate = TextUtils.expandTemplate(str2, charSequence, spannableStringA0I);
                csz.A0a(charSequenceExpandTemplate);
                return charSequenceExpandTemplate;
            case 4:
                fumVar = (fum) this.A01;
                break;
            case 5:
                try {
                    String str3 = this.A02;
                    jSONObjectOptJSONObject = str3 != null ? new JSONObject(str3).optJSONObject("content") : null;
                    break;
                } catch (JSONException unused) {
                }
                if (this.A01 != null) {
                    return jSONObjectOptJSONObject;
                }
                if (jSONObjectOptJSONObject == null || (jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("list")) == null) {
                    return null;
                }
                int i3 = this.A00;
                1L5 r0 = 1Zw.A0G(jSONArrayOptJSONArray.length());
                ArrayList arrayListA0z = 001.A0z();
                Iterator it = r0.iterator();
                while (it.hasNext()) {
                    JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(18k.A06(it));
                    if (jSONObjectOptJSONObject2 != null) {
                        arrayListA0z.add(jSONObjectOptJSONObject2);
                    }
                }
                return QJb.A13(arrayListA0z, i3);
            case 6:
                String str4 = this.A02;
                csz.A0n(str4);
                String strA12 = 4HW.A12(str4);
                if (strA12 == null ? false : strA12.equalsIgnoreCase("yes")) {
                    return null;
                }
                return AbstractC5187MiX.A00((2Gk) this.A01, str4, this.A00);
            case 7:
                ((fum) this.A01).invoke(Integer.valueOf(this.A00), this.A02);
                return Unit.INSTANCE;
            case 8:
                fumVar = ((C2878Lk2) this.A01).A03;
                break;
            default:
                C3425Lsr c3425Lsr = (C3425Lsr) this.A01;
                long j = C3425Lsr.A08;
                fumVar = c3425Lsr.A07;
                break;
        }
        Dhg.A1N(this.A02, fumVar, this.A00);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NMK(Object obj, String str, int i, int i2) {
        super(0);
        this.$t = i2;
        this.A02 = str;
        this.A01 = obj;
        this.A00 = i;
    }
}
