package X;

import android.net.Uri;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import app.hushmessenger.extension.TonePalette;
import java.text.Normalizer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.NKh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6508NKh extends Vuw implements Function0 {
    public final int $t;
    public final String A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6508NKh(String str, int i) {
        super(0);
        this.$t = i;
        this.A00 = str;
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return new P3J(this.A00, 0);
            case TonePalette.NEUTRAL /* 1 */:
                String str = this.A00;
                if (str != null) {
                    Uri uriA04 = null;
                    try {
                        uriA04 = 09E.A04(str);
                        break;
                    } catch (SecurityException | UnsupportedOperationException unused) {
                    }
                    if (uriA04 != null) {
                        return 8f3.A03(uriA04, (java.util.Map) null);
                    }
                }
                return null;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                return new SpannableStringBuilder().append((CharSequence) "… ").append((CharSequence) this.A00);
            case 3:
                String str2 = this.A00;
                csz.A0n(str2);
                return Vll.A01(str2);
            case 4:
                return this.A00;
            case 5:
                MKG mkg = eZ8.A10;
                String strNormalize = Normalizer.normalize(this.A00, Normalizer.Form.NFC);
                csz.A0a(strNormalize);
                ArrayList arrayListA06 = enB.A06(strNormalize.replace((char) 8217, '\''));
                ArrayList arrayListA0z = 001.A0z();
                for (Object obj : arrayListA06) {
                    if (QJX.A1B((String) obj, '\'')) {
                        arrayListA0z.add(obj);
                    }
                }
                LinkedHashMap linkedHashMapA0m = Dhg.A0m(Dhq.A0M(arrayListA0z));
                Iterator it = arrayListA0z.iterator();
                while (it.hasNext()) {
                    String strA15 = 4HW.A15(001.A0n(it));
                    StringBuilder sbA0q = 001.A0q();
                    int length = strA15.length();
                    for (int i = 0; i < length; i++) {
                        AbstractC1603L6w.A1S(strA15, sbA0q, i);
                    }
                    String string = sbA0q.toString();
                    List listA07 = enB.A07(strA15);
                    ArrayList arrayListA02 = 39B.A02(listA07);
                    Iterator it2 = listA07.iterator();
                    while (it2.hasNext()) {
                        String strA0n = 001.A0n(it2);
                        StringBuilder sbA0q2 = 001.A0q();
                        int length2 = strA0n.length();
                        for (int i2 = 0; i2 < length2; i2++) {
                            AbstractC1603L6w.A1S(strA0n, sbA0q2, i2);
                        }
                        arrayListA02.add(sbA0q2.toString());
                    }
                    linkedHashMapA0m.put(string, arrayListA02);
                }
                return linkedHashMapA0m;
            case 6:
                return 8f3.A04(this.A00, (java.util.Map) null);
            case 7:
                String str3 = this.A00;
                if (str3 != null) {
                    return 8f3.A04(str3, (java.util.Map) null);
                }
                return null;
            case 8:
                SpannableString spannableStringA0I = AbstractC1600L6t.A0I(this.A00);
                spannableStringA0I.setSpan(new W0i(), 0, spannableStringA0I.length(), 33);
                return spannableStringA0I;
            default:
                String str4 = this.A00;
                csz.A0n(str4);
                AbstractC4585MVk.A00.remove(str4);
                return Unit.INSTANCE;
        }
    }
}
