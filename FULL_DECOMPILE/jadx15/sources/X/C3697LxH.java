package X;

import android.R;
import android.graphics.Typeface;
import android.text.Layout;
import com.facebook.common.util.StringLocaleUtil;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;

/* JADX INFO: renamed from: X.LxH, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3697LxH extends 1Nm {

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public Vln A00;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public 9Ae A01;

    public C3697LxH() {
        super("FBMessengerCallToActionButtonComponent");
    }

    public 1Jx A0w(1PS r9) {
        Layout.Alignment alignment;
        9Ae r6 = this.A01;
        Vln vln = this.A00;
        Fv6.A1X(r9, r6, vln);
        boolean z = vln.getBoolean(61, false);
        String string = vln.getString(56);
        String string2 = vln.getString(51);
        if ("LEFT".equals(string2)) {
            alignment = Layout.Alignment.ALIGN_NORMAL;
        } else {
            alignment = ("RIGHT".equals(string2) || !"CENTER".equals(string2)) ? Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_CENTER;
        }
        8fu r3 = 8ft.A04(r9);
        r3.A00.A0F = StringLocaleUtil.toUpperCaseLocaleSafe(string);
        int iBI7 = z ? 1124073472 : vln.BI7(r6, 57, 65, -16743169);
        8ft r2 = r3.A00;
        r2.A00 = iBI7;
        r2.A05 = ((3DF) r3).A03.A03(14.0f);
        r3.A1x(!z);
        r3.A0S(44.0f);
        r3.A00.A0A = alignment;
        Typeface typefaceA00 = 1ms.A00(r9.A0B, 0Rv.A0C);
        8ft r1 = r3.A00;
        r1.A08 = typefaceA00;
        r1.A0D = C4977Mel.A00;
        r3.A1I(r9.A0A(C3697LxH.class, "FBMessengerCallToActionButtonComponent"));
        if (!z) {
            r3.A0u(R.attr.selectableItemBackground);
        }
        r3.A0B();
        8ft r0 = r3.A00;
        csz.A0a(r0);
        return r0;
    }

    public Object A11(5nA r5, Object obj) {
        int i = r5.A01;
        if (i == -1351902487) {
            C3697LxH c3697LxH = r5.A00.A01;
            Vln vln = c3697LxH.A00;
            9Ae r1 = c3697LxH.A01;
            csz.A0o(vln);
            csz.A0f(r1);
            Vln vlnCIu = vln.CIu(41);
            if (vlnCIu != null) {
                Ssq.A03(vlnCIu, r1).A05();
                return null;
            }
        } else if (i == -1048037474) {
            7Bs.A1G(r5, obj);
        }
        return null;
    }

    public final Object[] getProps() {
        return new Object[]{this.A01, this.A00};
    }
}
