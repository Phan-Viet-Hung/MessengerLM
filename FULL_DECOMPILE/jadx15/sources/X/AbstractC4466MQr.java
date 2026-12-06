package X;

import android.content.Context;
import android.text.SpannableStringBuilder;
import java.util.List;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.MQr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC4466MQr {
    public static final C5415MpW A00(1PS r5, Integer num, Function1 function1) {
        Context context = r5.A0B;
        4sq r3 = 4sq.A01(r5);
        Integer num2 = 0Rv.A00;
        EnumC4090MBk enumC4090MBk = EnumC4090MBk.LEVEL_2;
        csz.A0n(context);
        MME mme = new MME();
        mme.A00 = context;
        mme.A03 = r3;
        mme.A04 = num;
        mme.A05 = num2;
        mme.A02 = enumC4090MBk;
        mme.A01 = new SpannableStringBuilder();
        mme.A06 = 001.A0z();
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        function1.invoke(mme);
        SpannableStringBuilder spannableStringBuilder = mme.A01;
        List listA1O = QJb.A1O(mme.A06);
        csz.A0n(spannableStringBuilder);
        csz.A0o(listA1O);
        C5415MpW c5415MpW = new C5415MpW();
        c5415MpW.A02 = spannableStringBuilder;
        c5415MpW.A01 = listA1O;
        c5415MpW.A00 = spannableStringBuilder;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c5415MpW;
    }
}
