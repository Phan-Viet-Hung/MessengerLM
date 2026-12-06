package X;

import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import com.meta.metaai.aistudio.home.model.AiStudioHomeParams;
import java.lang.reflect.InvocationTargetException;
import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: X.LCi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C1737LCi extends AndroidViewModel {
    public Application A00;
    public C5335Mmf A01;
    public AiStudioHomeParams A02;
    public Set A03;
    public Yoq A04;
    public Fuk A05;

    public static final void A00(C1737LCi c1737LCi) {
        Set set = c1737LCi.A03;
        if (set.isEmpty()) {
            return;
        }
        C5335Mmf c5335Mmf = c1737LCi.A01;
        List listA1O = QJb.A1O(set);
        csz.A0n(listA1O);
        C5117MhH c5117MhH = c5335Mmf.A01;
        1bk r3 = AbstractC1600L6t.A0N(234);
        r3.A0G("persona_ids", listA1O);
        try {
            Object objA0p = 7Bt.A0p(C4870Md1.class);
            csz.A0t(objA0p, "null cannot be cast to non-null type com.meta.metaai.aistudio.home.graphql.AiHomeAiPersonaSeenStateMutation.BuilderForInput");
            C5677Mtl c5677Mtl = (C5677Mtl) objA0p;
            c5677Mtl.A01.A01(r3, "input");
            1dx r4 = C5677Mtl.A00(c5677Mtl);
            c5117MhH.A00.Ank(C5647MtH.A00, C5655MtP.A00, r4, 1Ip.A01);
            set.clear();
        } catch (Exception e) {
            if (!(e instanceof ClassNotFoundException) && !(e instanceof IllegalAccessException) && !(e instanceof InstantiationException) && !(e instanceof InvocationTargetException) && !(e instanceof NoSuchMethodException)) {
                throw e;
            }
            throw 001.A0Y(e);
        }
    }
}
