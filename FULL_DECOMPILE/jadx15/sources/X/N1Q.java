package X;

import android.text.Editable;
import app.hushmessenger.extension.TonePalette;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N1Q implements InterfaceC6710NSe {
    public final int $t;
    public final Object A00;

    public N1Q(C5303Mly c5303Mly, int i) {
        this.$t = i;
        this.A00 = c5303Mly;
    }

    @Override // X.InterfaceC6710NSe
    public List BVJ(Editable editable, C4419MOu c4419MOu) {
        1nX r4;
        switch (this.$t) {
            case 0:
                boolean zA1S = 18m.A1S(editable, c4419MOu);
                Pattern patternA17 = AbstractC1601L6u.A17((C5303Mly) this.A00, "(^ *[*-] +)(.*?$)");
                int i = c4419MOu.A01;
                Matcher matcherA15 = AbstractC1601L6u.A15(editable, patternA17, i, c4419MOu.A00);
                r4 = 39B.A05();
                while (matcherA15.find()) {
                    18o.A0e(r4, matcherA15, zA1S ? 1 : 0, i);
                }
                break;
            case TonePalette.NEUTRAL /* 1 */:
                boolean zA1Q = 18m.A1Q(editable, c4419MOu);
                C5303Mly c5303Mly = (C5303Mly) this.A00;
                Pattern patternA01 = C5303Mly.A01(c5303Mly, 18j.A00(1457), 0);
                Pattern patternA02 = C5303Mly.A01(c5303Mly, "\\]\\(([^()]*(?:\\([^()]*\\)[^()]*)*)\\)", 0);
                int i2 = c4419MOu.A01;
                int i3 = c4419MOu.A00;
                Matcher matcherA16 = AbstractC1601L6u.A15(editable, patternA01, i2, i3);
                Matcher matcherA17 = AbstractC1601L6u.A15(editable, patternA02, i2, i3);
                csz.A0a(matcherA17);
                r4 = 39B.A05();
                while (matcherA17.find() && matcherA16.find()) {
                    r4.add(new 4Lz((i2 + matcherA16.start(zA1Q ? 1 : 0)) - (zA1Q ? 1 : 0), i2 + matcherA16.start(zA1Q ? 1 : 0)));
                    r4.add(new 4Lz(i2 + matcherA16.end(zA1Q ? 1 : 0), matcherA16.end(zA1Q ? 1 : 0) + i2 + 1));
                    r4.add(new 4Lz((i2 + matcherA17.start(zA1Q ? 1 : 0)) - (zA1Q ? 1 : 0), matcherA17.end(zA1Q ? 1 : 0) + i2 + 1));
                }
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                boolean zA1S2 = 18m.A1S(editable, c4419MOu);
                Pattern patternA18 = AbstractC1601L6u.A17((C5303Mly) this.A00, "(^(?:> ?)+)(.*?$)");
                int i4 = c4419MOu.A01;
                Matcher matcherA18 = AbstractC1601L6u.A15(editable, patternA18, i4, c4419MOu.A00);
                r4 = 39B.A05();
                while (matcherA18.find()) {
                    18o.A0e(r4, matcherA18, zA1S2 ? 1 : 0, i4);
                }
                break;
            case 3:
                boolean zA1S3 = 18m.A1S(editable, c4419MOu);
                Pattern patternA19 = AbstractC1601L6u.A17((C5303Mly) this.A00, "(^ *([0-9]{1,2})\\.\\s+)(.*?$)");
                int i5 = c4419MOu.A01;
                Matcher matcherA19 = AbstractC1601L6u.A15(editable, patternA19, i5, c4419MOu.A00);
                r4 = 39B.A05();
                while (matcherA19.find()) {
                    18o.A0e(r4, matcherA19, zA1S3 ? 1 : 0, i5);
                }
                break;
            default:
                boolean zA1S4 = 18m.A1S(editable, c4419MOu);
                Pattern patternA110 = AbstractC1601L6u.A17((C5303Mly) this.A00, "(^([0-9]{1,2})\\.\\s+)(.*?$)");
                int i6 = c4419MOu.A01;
                Matcher matcherA110 = AbstractC1601L6u.A15(editable, patternA110, i6, c4419MOu.A00);
                r4 = 39B.A05();
                while (matcherA110.find()) {
                    18o.A0e(r4, matcherA110, zA1S4 ? 1 : 0, i6);
                }
                break;
        }
        return 39B.A07(r4);
    }
}
