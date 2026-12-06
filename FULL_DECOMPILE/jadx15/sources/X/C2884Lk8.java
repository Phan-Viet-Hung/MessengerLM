package X;

import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.meta.metaai.imagine.service.model.ImagineSuggestion;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Lk8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2884Lk8 extends 1NX {
    public int A00;
    public 1Rt A01;
    public ImagineSuggestion A02;
    public Function1 A03;

    public 1Jx render(2Gk r42) {
        csz.A0q(r42, 0);
        ImagineSuggestion imagineSuggestion = this.A02;
        String str = imagineSuggestion.A08;
        String str2 = imagineSuggestion.A05;
        Y8I y8i = new Y8I(0Rv.A0C, 1.0f, 0.98f);
        1Rt r31 = Fv7.A0a(this.A01, str2);
        2JR r36 = 2JR.A03;
        2JS r35 = 2JS.A04;
        ArrayList arrayListA0z = 001.A0z();
        Fqo fqoA04 = 8f3.A04(str, (java.util.Map) null);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER_CROP;
        20X r2 = 1Rt.A02;
        arrayListA0z.add(new TlG((ColorFilter) null, (Drawable) null, (Drawable) null, scaleType, (InterfaceC6733NTb) null, (8f6) null, fqoA04, (5Tr) null, AbstractC1604L6x.A0I(r2, 40.0f, 1.0f), "StickerSuggestionComponent", 150, false, true, false, false));
        String strA0o = 0SF.A0o("\"", str2, "\"");
        1QN r12 = 1QN.A01;
        MGV mgv = MGV.A05;
        arrayListA0z.add(new C3489Ltt(null, null, Fv6.A0Y(r2, Fv5.A0o(), 2J6.A0M()), r12, null, 1RT.A03, MGY.A2p, mgv, GqK.A00, strA0o, null, null, null, null, null, 0, 0, 0, false, false, false, false));
        return AbstractC1600L6t.A0c(new 2IP(r31, (1S9) null, (1S9) null, (2JS) null, r35, r36, (5tT) null, (String) null, arrayListA0z, false), r2, y8i, C6613NOk.A04(this, 55), null);
    }
}
