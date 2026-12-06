package X;

import com.facebook.xapp.messaging.message.quizstate.host.StudyQuizArgs;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* JADX INFO: renamed from: X.MSa, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC4499MSa {
    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public static final N5W A00(StudyQuizArgs studyQuizArgs, InterfaceC6707NSb interfaceC6707NSb) throws 0S4 {
        String str = studyQuizArgs.A07;
        if (str.length() > 131072) {
            return null;
        }
        try {
            LM5 lm5 = new LM5(new JSONObject(str));
            C5315MmI c5315MmI = new C5315MmI();
            MGN mgn = MGN.A06;
            long j = studyQuizArgs.A01;
            C4855Mcm c4855McmA05 = c5315MmI.A05(interfaceC6707NSb, lm5, new C4818McA(null, mgn, j, j, false, false));
            if (c4855McmA05 == null) {
                return null;
            }
            List list = c4855McmA05.A06;
            ArrayList arrayListA0z = 001.A0z();
            int i = 0;
            for (Object obj : list) {
                int i2 = i + 1;
                if (i < 0) {
                    3Bc.A0L();
                    throw 0S4.createAndThrow();
                }
                InterfaceC6732NTa interfaceC6732NTa = ((C5307Mm5) obj).A00;
                if (interfaceC6732NTa instanceof N5W) {
                    18l.A1P(Integer.valueOf(i), interfaceC6732NTa, arrayListA0z);
                }
                i = i2;
            }
            02y r0 = (02y) QJb.A12(arrayListA0z);
            if (r0 == null) {
                return null;
            }
            int iA0E = AbstractC1602L6v.A0E(r0);
            N5W n5w = (N5W) r0.second;
            if (iA0E == studyQuizArgs.A00) {
                return n5w;
            }
            return null;
        } catch (Exception e) {
            String strA0e = 001.A0e(e);
            StackTraceElement[] stackTrace = e.getStackTrace();
            csz.A0a(stackTrace);
            0od.A0G("StudyQuizSource", "Quiz snapshot restore failure [%s]\n%s", new Object[]{strA0e, 18r.A07("\n", "", "", (Function1) null, stackTrace)});
            return null;
        }
    }
}
