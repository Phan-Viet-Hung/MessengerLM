package X;

import android.content.Context;
import com.facebook.account.login.helper.credentialmanager.CredentialManagerFetchHelper;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class MSo {
    public static final void A00(65P r11, C5283MlA c5283MlA, C5090Mgp c5090Mgp, String str, Function0 function0, Function0 function1) {
        18n.A1B(r11, c5090Mgp, function0, function1);
        csz.A0i(c5283MlA);
        Context contextA05 = Fv3.A05(r11);
        FhA fhA = new FhA(r11, c5090Mgp, function0, c5283MlA, function1, str, 0);
        19I r0 = UoM.A00;
        csz.A0q(contextA05, 0);
        19I.A0H(r0);
        CredentialManagerFetchHelper.initCredentialManagerFetch$default((CredentialManagerFetchHelper) 1FV.A01(contextA05, 166390), contextA05, new C5537MrU(fhA), (List) null, false, false, 28, (Object) null);
    }
}
