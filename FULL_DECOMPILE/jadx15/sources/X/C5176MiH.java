package X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import dalvik.annotation.optimization.NeverInline;

/* JADX INFO: renamed from: X.MiH, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5176MiH {
    public static final C5176MiH A01 = new C5176MiH();
    public static final C5707MuF A00 = new C5707MuF();

    public int A00(InterfaceC6707NSb interfaceC6707NSb, MCR mcr) {
        return C5269Mkv.A00(mcr, 18m.A0O(18l.A0M(interfaceC6707NSb), 72343600205150256L));
    }

    public int A01(InterfaceC6707NSb interfaceC6707NSb, Integer num) {
        csz.A0n(interfaceC6707NSb);
        csz.A0o(num);
        return C5269Mkv.A01(num);
    }

    @NeverInline
    public int A02(MCR mcr, Boolean bool) {
        csz.A0n(mcr);
        return C5269Mkv.A00(mcr, Boolean.valueOf(bool != null ? bool.booleanValue() : 18k.A1Y(1B2.A06(), 72343600205150256L)));
    }

    public int A03(Integer num) {
        return C5269Mkv.A01(num);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public Drawable A04(Context context, InterfaceC6707NSb interfaceC6707NSb, MCR mcr, Boolean bool) throws 0Up {
        18m.A1A(context, interfaceC6707NSb, mcr);
        Boolean boolValueOf = Boolean.valueOf(bool != null ? bool.booleanValue() : 18k.A1Y(1B2.A06(), 72343600205150256L));
        18m.A1A(context, interfaceC6707NSb, mcr);
        int iA00 = C5269Mkv.A00(mcr, boolValueOf);
        Drawable drawable = context.getDrawable(iA00);
        if (drawable != null) {
            return drawable;
        }
        throw 001.A0O(002.A0J(mcr, " for MetaAI asset ", 001.A0s(iA00, "Failed to resolve resId ")));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public void A05(Context context, InterfaceC6707NSb interfaceC6707NSb, Integer num) throws 0Up {
        csz.A0n(interfaceC6707NSb);
        csz.A0o(num);
        int iA01 = C5269Mkv.A01(num);
        C5707MuF c5707MuF = A00;
        try {
            Drawable drawable = context.getDrawable(iA01);
            if (drawable != null) {
                while (drawable instanceof 2VB) {
                    Drawable drawable2 = ((2VB) drawable).A00;
                    if (drawable2 != null) {
                        drawable = drawable2;
                    }
                }
                if (drawable instanceof 6D8) {
                    6D8 r1 = (679) drawable;
                    r1.mutate();
                    r1.A09(c5707MuF);
                    return;
                }
            }
        } catch (Resources.NotFoundException unused) {
        }
        throw 001.A0O(0SF.A0j("Failed to resolve resId ", " for MetaAI asset", iA01));
    }
}
