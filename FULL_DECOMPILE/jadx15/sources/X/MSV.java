package X;

import android.content.Context;
import android.text.format.DateFormat;
import com.facebook.xapp.messaging.aibot.psi.model.PsiSearchMessage;
import com.facebook.xapp.messaging.aibot.psi.model.PsiSearchThread;
import com.meta.metaai.psi.model.MetaAIPsiConversationModel;
import com.meta.metaai.psi.model.MetaAiPsiMessageModel;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class MSV {
    public static final List A00(Context context, List list) {
        csz.A0q(context, 0);
        if (list == null) {
            return QJa.A00;
        }
        ArrayList arrayListA02 = 39B.A02(list);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            PsiSearchThread psiSearchThread = (PsiSearchThread) it.next();
            List<PsiSearchMessage> list2 = psiSearchThread.A02;
            ArrayList arrayListA03 = 39B.A02(list2);
            for (PsiSearchMessage psiSearchMessage : list2) {
                String str = psiSearchMessage.A06;
                String str2 = psiSearchMessage.A05;
                String str3 = psiSearchMessage.A03;
                long j = psiSearchMessage.A01;
                3Bm r9 = (3Bm) 195.A02(16562);
                Date date = new Date(j);
                String str4 = DateFormat.is24HourFormat(context) ? "HH:mm" : "h:mm a";
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("MMM dd", r9.B0k());
                SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat(str4, r9.B0k());
                String str5 = simpleDateFormat.format(date);
                csz.A0a(str5);
                Locale locale = Locale.ROOT;
                String upperCase = str5.toUpperCase(locale);
                String str6 = simpleDateFormat2.format(date);
                csz.A0a(str6);
                String strA0l = Fv4.A0l(context, upperCase, str6.toLowerCase(locale), 2132035663);
                18n.A1B(str, str2, str3, strA0l);
                MetaAiPsiMessageModel metaAiPsiMessageModel = new MetaAiPsiMessageModel();
                metaAiPsiMessageModel.A01 = str;
                metaAiPsiMessageModel.A02 = str2;
                metaAiPsiMessageModel.A00 = str3;
                metaAiPsiMessageModel.A03 = strA0l;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA03.add(metaAiPsiMessageModel);
            }
            String str7 = psiSearchThread.A01;
            List list3 = psiSearchThread.A03;
            csz.A0n(str7);
            csz.A0o(list3);
            MetaAIPsiConversationModel metaAIPsiConversationModel = new MetaAIPsiConversationModel();
            metaAIPsiConversationModel.A00 = str7;
            metaAIPsiConversationModel.A01 = list3;
            metaAIPsiConversationModel.A02 = arrayListA03;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA02.add(metaAIPsiConversationModel);
        }
        return arrayListA02;
    }
}
