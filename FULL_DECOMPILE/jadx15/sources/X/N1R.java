package X;

import android.text.Editable;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N1R implements InterfaceC6710NSe {
    public final /* synthetic */ C5303Mly A00;
    public final /* synthetic */ String A01;

    public N1R(C5303Mly c5303Mly, String str) {
        this.A00 = c5303Mly;
        this.A01 = str;
    }

    @Override // X.InterfaceC6710NSe
    public List BVJ(Editable editable, C4419MOu c4419MOu) {
        boolean zA1S = 18m.A1S(editable, c4419MOu);
        Pattern patternA17 = AbstractC1601L6u.A17(this.A00, 0SF.A0o("(^", this.A01, "\\s)(.*?$)"));
        int i = c4419MOu.A01;
        Matcher matcherA15 = AbstractC1601L6u.A15(editable, patternA17, i, c4419MOu.A00);
        1nX r1 = 39B.A05();
        while (matcherA15.find()) {
            18o.A0e(r1, matcherA15, zA1S ? 1 : 0, i);
        }
        return 39B.A07(r1);
    }
}
