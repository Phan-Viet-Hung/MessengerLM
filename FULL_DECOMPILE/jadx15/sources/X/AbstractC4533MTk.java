package X;

import android.content.Context;
import android.text.SpannableStringBuilder;
import com.meta.metaai.shared.consentnux.data.MAITextWithEntitiesModel;
import java.util.ArrayList;
import java.util.List;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.MTk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC4533MTk {
    public static final CharSequence A00(Context context, 65P r10, InterfaceC6707NSb interfaceC6707NSb, MAITextWithEntitiesModel mAITextWithEntitiesModel) {
        18m.A1C(interfaceC6707NSb, mAITextWithEntitiesModel, context);
        List list = mAITextWithEntitiesModel.A01;
        if (list.isEmpty()) {
            return mAITextWithEntitiesModel.A00;
        }
        String str = mAITextWithEntitiesModel.A00;
        SpannableStringBuilder spannableStringBuilderA0A = Fv3.A0A(str);
        int length = str.length();
        int iA06 = AbstractC5346Mmq.A06(r10, MGY.A1x, null);
        ArrayList<86f> arrayListA0z = 001.A0z();
        for (Object obj : list) {
            if (((86f) obj).A02 != null) {
                arrayListA0z.add(obj);
            }
        }
        for (86f r1 : arrayListA0z) {
            int i = r1.A01;
            int i2 = i + r1.A00;
            if (i >= 0 && i < length && i + 1 <= i2 && i2 <= length) {
                C6571NMt c6571NMtA02 = C6571NMt.A02(r1, context, interfaceC6707NSb, 134);
                C3869M1b c3869M1b = new C3869M1b(null, null);
                c3869M1b.A00 = c6571NMtA02;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                spannableStringBuilderA0A.setSpan(c3869M1b, i, i2, 17);
                AbstractC1601L6u.A1G(spannableStringBuilderA0A, iA06, i, i2, 17);
            }
        }
        return spannableStringBuilderA0A;
    }
}
