package X;

import android.content.Context;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.Mh9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5109Mh9 {
    public final Context A00;
    public final Integer A01;

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public C5109Mh9(Context context, MEJ mej) throws 0Up {
        Integer num;
        this.A00 = context;
        int iOrdinal = mej.ordinal();
        if (iOrdinal == 0) {
            num = 0Rv.A0C;
        } else if (iOrdinal == 1) {
            num = 0Rv.A01;
        } else {
            if (iOrdinal != 2) {
                throw 18k.A1A();
            }
            num = 0Rv.A00;
        }
        this.A01 = num;
    }

    public static final C5314MmH A00(EnumC4097MBr enumC4097MBr, NR5 nr5, C5109Mh9 c5109Mh9, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, Function0 function0) {
        Integer num = c5109Mh9.A01;
        csz.A0i(num);
        C5314MmH c5314MmH = new C5314MmH();
        c5314MmH.A03 = charSequence;
        c5314MmH.A04 = charSequence2;
        c5314MmH.A00 = enumC4097MBr;
        c5314MmH.A02 = charSequence3;
        c5314MmH.A06 = function0;
        c5314MmH.A05 = num;
        c5314MmH.A01 = nr5;
        return c5314MmH;
    }

    public final C5314MmH A01(Function0 function0) {
        EnumC4097MBr enumC4097MBr = EnumC4097MBr.Error;
        Context context = this.A00;
        String string = context.getString(2132029485);
        String string2 = context.getString(2132029486);
        String string3 = context.getString(2132029512);
        if (function0 == null) {
            string3 = null;
        }
        return A00(enumC4097MBr, N0A.A00, this, string, string2, string3, function0);
    }

    public final C5314MmH A02(Function0 function0) {
        EnumC4097MBr enumC4097MBr = EnumC4097MBr.Error;
        Context context = this.A00;
        return A00(enumC4097MBr, N0A.A00, this, context.getString(2132029476), context.getString(2132029477), context.getString(2132029512), function0);
    }

    public final C5314MmH A03(Function0 function0) {
        EnumC4097MBr enumC4097MBr = EnumC4097MBr.Error;
        Context context = this.A00;
        return A00(enumC4097MBr, N09.A00, this, context.getString(2132029489), context.getString(2132029490), context.getString(2132029512), function0);
    }
}
